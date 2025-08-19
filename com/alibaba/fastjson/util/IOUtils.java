package com.alibaba.fastjson.util;

import com.alibaba.fastjson.JSONException;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.lego.experiment.ReportExperiment;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import java.io.Closeable;
import java.io.IOException;
import java.io.InputStream;
import java.io.Reader;
import java.nio.ByteBuffer;
import java.nio.CharBuffer;
import java.nio.charset.CharacterCodingException;
import java.nio.charset.Charset;
import java.nio.charset.CharsetDecoder;
import java.nio.charset.CoderResult;
import java.security.AccessController;
import java.security.PrivilegedAction;
import java.util.Properties;

/* loaded from: classes41.dex */
public class IOUtils {
    public static final char[] ASCII_CHARS;
    public static final char[] CA;
    public static final char[] DigitOnes;
    public static final char[] DigitTens;
    public static final int[] IA;
    public static final char[] digits;
    public static final char[] replaceChars;
    public static final int[] sizeTable;
    public static final byte[] specicalFlags_doubleQuotes;
    public static final boolean[] specicalFlags_doubleQuotesFlags;
    public static final byte[] specicalFlags_singleQuotes;
    public static final boolean[] specicalFlags_singleQuotesFlags;
    public static final Properties DEFAULT_PROPERTIES = new Properties();
    public static final Charset UTF8 = Charset.forName("UTF-8");
    public static final char[] DIGITS = {'0', '1', '2', '3', '4', '5', '6', '7', '8', '9', 'A', 'B', 'C', 'D', 'E', 'F'};
    public static final boolean[] firstIdentifierFlags = new boolean[256];
    public static final boolean[] identifierFlags = new boolean[256];

    public static int stringSize(long j) {
        int i = 1;
        long j2 = 10;
        while (j >= j2) {
            j2 *= 10;
            i++;
            if (i >= 19) {
                return 19;
            }
        }
        return i;
    }

    public static void loadPropertiesFromFile() throws IOException {
        InputStream inputStream = (InputStream) AccessController.doPrivileged(new PrivilegedAction<InputStream>() { // from class: com.alibaba.fastjson.util.IOUtils.1
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // java.security.PrivilegedAction
            public InputStream run() {
                ClassLoader contextClassLoader = ThreadMethodProxy.currentThread().getContextClassLoader();
                if (contextClassLoader != null) {
                    return contextClassLoader.getResourceAsStream("fastjson.properties");
                }
                return ClassLoader.getSystemResourceAsStream("fastjson.properties");
            }
        });
        if (inputStream != null) {
            try {
                DEFAULT_PROPERTIES.load(inputStream);
                inputStream.close();
            } catch (IOException unused) {
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x0049  */
    /* JADX WARN: Removed duplicated region for block: B:17:0x004d  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x0070  */
    static {
        /*
            Method dump skipped, instructions count: 850
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.alibaba.fastjson.util.IOUtils.<clinit>():void");
    }

    public static void close(Closeable closeable) {
        if (closeable != null) {
            try {
                closeable.close();
            } catch (Exception unused) {
            }
        }
    }

    public static boolean firstIdentifier(char c) {
        boolean[] zArr = firstIdentifierFlags;
        if (c < zArr.length && zArr[c]) {
            return true;
        }
        return false;
    }

    public static String getStringProperty(String str) {
        String property;
        try {
            property = System.getProperty(str);
        } catch (SecurityException unused) {
            property = null;
        }
        if (property == null) {
            return DEFAULT_PROPERTIES.getProperty(str);
        }
        return property;
    }

    public static boolean isIdent(char c) {
        boolean[] zArr = identifierFlags;
        if (c < zArr.length && zArr[c]) {
            return true;
        }
        return false;
    }

    public static int stringSize(int i) {
        int i2 = 0;
        while (i > sizeTable[i2]) {
            i2++;
        }
        return i2 + 1;
    }

    public static boolean isValidJsonpQueryParam(String str) {
        if (str == null || str.length() == 0) {
            return false;
        }
        int length = str.length();
        for (int i = 0; i < length; i++) {
            char cCharAt = str.charAt(i);
            if (cCharAt != '.' && !isIdent(cCharAt)) {
                return false;
            }
        }
        return true;
    }

    public static String readAll(Reader reader) throws IOException {
        StringBuilder sb = new StringBuilder();
        try {
            char[] cArr = new char[2048];
            while (true) {
                int i = reader.read(cArr, 0, 2048);
                if (i >= 0) {
                    sb.append(cArr, 0, i);
                } else {
                    return sb.toString();
                }
            }
        } catch (Exception e) {
            throw new JSONException("read string from reader error", e);
        }
    }

    public static byte[] decodeBase64(String str) {
        int i;
        int i2;
        int i3;
        int length = str.length();
        int i4 = 0;
        if (length == 0) {
            return new byte[0];
        }
        int i5 = length - 1;
        int i6 = 0;
        while (i6 < i5 && IA[str.charAt(i6) & 255] < 0) {
            i6++;
        }
        while (i5 > 0 && IA[str.charAt(i5) & 255] < 0) {
            i5--;
        }
        if (str.charAt(i5) == '=') {
            if (str.charAt(i5 - 1) == '=') {
                i = 2;
            } else {
                i = 1;
            }
        } else {
            i = 0;
        }
        int i7 = (i5 - i6) + 1;
        if (length > 76) {
            if (str.charAt(76) == '\r') {
                i3 = i7 / 78;
            } else {
                i3 = 0;
            }
            i2 = i3 << 1;
        } else {
            i2 = 0;
        }
        int i8 = (((i7 - i2) * 6) >> 3) - i;
        byte[] bArr = new byte[i8];
        int i9 = (i8 / 3) * 3;
        int i10 = 0;
        int i11 = 0;
        while (i10 < i9) {
            int[] iArr = IA;
            int i12 = i6 + 1;
            int i13 = iArr[str.charAt(i6)] << 18;
            int i14 = i12 + 1;
            int i15 = i13 | (iArr[str.charAt(i12)] << 12);
            int i16 = i14 + 1;
            int i17 = i15 | (iArr[str.charAt(i14)] << 6);
            i6 = i16 + 1;
            int i18 = i17 | iArr[str.charAt(i16)];
            int i19 = i10 + 1;
            bArr[i10] = (byte) (i18 >> 16);
            int i20 = i19 + 1;
            bArr[i19] = (byte) (i18 >> 8);
            i10 = i20 + 1;
            bArr[i20] = (byte) i18;
            if (i2 > 0 && (i11 = i11 + 1) == 19) {
                i6 += 2;
                i11 = 0;
            }
        }
        if (i10 < i8) {
            int i21 = 0;
            while (i6 <= i5 - i) {
                i4 |= IA[str.charAt(i6)] << (18 - (i21 * 6));
                i21++;
                i6++;
            }
            int i22 = 16;
            while (i10 < i8) {
                bArr[i10] = (byte) (i4 >> i22);
                i22 -= 8;
                i10++;
            }
        }
        return bArr;
    }

    public static void decode(CharsetDecoder charsetDecoder, ByteBuffer byteBuffer, CharBuffer charBuffer) {
        try {
            CoderResult coderResultDecode = charsetDecoder.decode(byteBuffer, charBuffer, true);
            if (!coderResultDecode.isUnderflow()) {
                coderResultDecode.throwException();
            }
            CoderResult coderResultFlush = charsetDecoder.flush(charBuffer);
            if (!coderResultFlush.isUnderflow()) {
                coderResultFlush.throwException();
            }
        } catch (CharacterCodingException e) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("utf8 decode error, ");
            sb.append(e.getMessage());
            throw new JSONException(StringBuilderCache.release(sb), e);
        }
    }

    public static void getChars(byte b, int i, char[] cArr) {
        char c;
        int i2;
        if (b < 0) {
            c = '-';
            i2 = -b;
        } else {
            c = 0;
            i2 = b;
        }
        while (true) {
            int i3 = (52429 * i2) >>> 19;
            i--;
            cArr[i] = digits[i2 - ((i3 << 3) + (i3 << 1))];
            if (i3 == 0) {
                break;
            } else {
                i2 = i3;
            }
        }
        if (c != 0) {
            cArr[i - 1] = c;
        }
    }

    public static void getChars(int i, int i2, char[] cArr) {
        char c;
        if (i < 0) {
            i = -i;
            c = '-';
        } else {
            c = 0;
        }
        while (i >= 65536) {
            int i3 = i / 100;
            int i4 = i - (((i3 << 6) + (i3 << 5)) + (i3 << 2));
            int i5 = i2 - 1;
            cArr[i5] = DigitOnes[i4];
            i2 = i5 - 1;
            cArr[i2] = DigitTens[i4];
            i = i3;
        }
        while (true) {
            int i6 = (52429 * i) >>> 19;
            i2--;
            cArr[i2] = digits[i - ((i6 << 3) + (i6 << 1))];
            if (i6 == 0) {
                break;
            } else {
                i = i6;
            }
        }
        if (c != 0) {
            cArr[i2 - 1] = c;
        }
    }

    public static void getChars(long j, int i, char[] cArr) {
        char c;
        if (j < 0) {
            j = -j;
            c = '-';
        } else {
            c = 0;
        }
        while (j > 2147483647L) {
            long j2 = j / 100;
            int i2 = (int) (j - (((j2 << 6) + (j2 << 5)) + (j2 << 2)));
            int i3 = i - 1;
            cArr[i3] = DigitOnes[i2];
            i = i3 - 1;
            cArr[i] = DigitTens[i2];
            j = j2;
        }
        int i4 = (int) j;
        while (i4 >= 65536) {
            int i5 = i4 / 100;
            int i6 = i4 - (((i5 << 6) + (i5 << 5)) + (i5 << 2));
            int i7 = i - 1;
            cArr[i7] = DigitOnes[i6];
            i = i7 - 1;
            cArr[i] = DigitTens[i6];
            i4 = i5;
        }
        while (true) {
            int i8 = (52429 * i4) >>> 19;
            i--;
            cArr[i] = digits[i4 - ((i8 << 3) + (i8 << 1))];
            if (i8 == 0) {
                break;
            } else {
                i4 = i8;
            }
        }
        if (c != 0) {
            cArr[i - 1] = c;
        }
    }

    public static byte[] decodeBase64(char[] cArr, int i, int i2) {
        int i3;
        int i4;
        int i5;
        int i6 = 0;
        if (i2 == 0) {
            return new byte[0];
        }
        int i7 = (i + i2) - 1;
        while (i < i7 && IA[cArr[i]] < 0) {
            i++;
        }
        while (i7 > 0 && IA[cArr[i7]] < 0) {
            i7--;
        }
        if (cArr[i7] == '=') {
            if (cArr[i7 - 1] == '=') {
                i3 = 2;
            } else {
                i3 = 1;
            }
        } else {
            i3 = 0;
        }
        int i8 = (i7 - i) + 1;
        if (i2 > 76) {
            if (cArr[76] == '\r') {
                i5 = i8 / 78;
            } else {
                i5 = 0;
            }
            i4 = i5 << 1;
        } else {
            i4 = 0;
        }
        int i9 = (((i8 - i4) * 6) >> 3) - i3;
        byte[] bArr = new byte[i9];
        int i10 = (i9 / 3) * 3;
        int i11 = 0;
        int i12 = 0;
        while (i11 < i10) {
            int[] iArr = IA;
            int i13 = i + 1;
            int i14 = i13 + 1;
            int i15 = (iArr[cArr[i]] << 18) | (iArr[cArr[i13]] << 12);
            int i16 = i14 + 1;
            i = i16 + 1;
            int i17 = i15 | (iArr[cArr[i14]] << 6) | iArr[cArr[i16]];
            int i18 = i11 + 1;
            bArr[i11] = (byte) (i17 >> 16);
            int i19 = i18 + 1;
            bArr[i18] = (byte) (i17 >> 8);
            i11 = i19 + 1;
            bArr[i19] = (byte) i17;
            if (i4 > 0 && (i12 = i12 + 1) == 19) {
                i += 2;
                i12 = 0;
            }
        }
        if (i11 < i9) {
            int i20 = 0;
            while (i <= i7 - i3) {
                i6 |= IA[cArr[i]] << (18 - (i20 * 6));
                i20++;
                i++;
            }
            int i21 = 16;
            while (i11 < i9) {
                bArr[i11] = (byte) (i6 >> i21);
                i21 -= 8;
                i11++;
            }
        }
        return bArr;
    }

    public static byte[] decodeBase64(String str, int i, int i2) {
        int i3;
        int i4;
        int i5;
        int i6 = 0;
        if (i2 == 0) {
            return new byte[0];
        }
        int i7 = (i + i2) - 1;
        while (i < i7 && IA[str.charAt(i)] < 0) {
            i++;
        }
        while (i7 > 0 && IA[str.charAt(i7)] < 0) {
            i7--;
        }
        if (str.charAt(i7) == '=') {
            if (str.charAt(i7 - 1) == '=') {
                i3 = 2;
            } else {
                i3 = 1;
            }
        } else {
            i3 = 0;
        }
        int i8 = (i7 - i) + 1;
        if (i2 > 76) {
            if (str.charAt(76) == '\r') {
                i5 = i8 / 78;
            } else {
                i5 = 0;
            }
            i4 = i5 << 1;
        } else {
            i4 = 0;
        }
        int i9 = (((i8 - i4) * 6) >> 3) - i3;
        byte[] bArr = new byte[i9];
        int i10 = (i9 / 3) * 3;
        int i11 = 0;
        int i12 = 0;
        while (i11 < i10) {
            int[] iArr = IA;
            int i13 = i + 1;
            int i14 = i13 + 1;
            int i15 = (iArr[str.charAt(i)] << 18) | (iArr[str.charAt(i13)] << 12);
            int i16 = i14 + 1;
            i = i16 + 1;
            int i17 = i15 | (iArr[str.charAt(i14)] << 6) | iArr[str.charAt(i16)];
            int i18 = i11 + 1;
            bArr[i11] = (byte) (i17 >> 16);
            int i19 = i18 + 1;
            bArr[i18] = (byte) (i17 >> 8);
            i11 = i19 + 1;
            bArr[i19] = (byte) i17;
            if (i4 > 0 && (i12 = i12 + 1) == 19) {
                i += 2;
                i12 = 0;
            }
        }
        if (i11 < i9) {
            int i20 = 0;
            while (i <= i7 - i3) {
                i6 |= IA[str.charAt(i)] << (18 - (i20 * 6));
                i20++;
                i++;
            }
            int i21 = 16;
            while (i11 < i9) {
                bArr[i11] = (byte) (i6 >> i21);
                i21 -= 8;
                i11++;
            }
        }
        return bArr;
    }

    public static int decodeUTF8(byte[] bArr, int i, int i2, char[] cArr) {
        int i3 = i + i2;
        int iMin = Math.min(i2, cArr.length);
        int i4 = 0;
        while (i4 < iMin) {
            byte b = bArr[i];
            if (b < 0) {
                break;
            }
            i++;
            cArr[i4] = (char) b;
            i4++;
        }
        while (i < i3) {
            int i5 = i + 1;
            byte b2 = bArr[i];
            if (b2 >= 0) {
                cArr[i4] = (char) b2;
                i = i5;
                i4++;
            } else if ((b2 >> 5) == -2 && (b2 & 30) != 0) {
                if (i5 >= i3) {
                    return -1;
                }
                i = i5 + 1;
                byte b3 = bArr[i5];
                if ((b3 & 192) != 128) {
                    return -1;
                }
                cArr[i4] = (char) (((b2 << 6) ^ b3) ^ 3968);
                i4++;
            } else {
                if ((b2 >> 4) == -2) {
                    int i6 = i5 + 1;
                    if (i6 < i3) {
                        byte b4 = bArr[i5];
                        i = i6 + 1;
                        byte b5 = bArr[i6];
                        if ((b2 != -32 || (b4 & 224) != 128) && (b4 & 192) == 128 && (b5 & 192) == 128) {
                            char c = (char) (((b2 << 12) ^ (b4 << 6)) ^ ((-123008) ^ b5));
                            if (c >= 55296 && c < 57344) {
                                return -1;
                            }
                            cArr[i4] = c;
                            i4++;
                        }
                    }
                    return -1;
                }
                if ((b2 >> 3) == -2 && i5 + 2 < i3) {
                    int i7 = i5 + 1;
                    byte b6 = bArr[i5];
                    int i8 = i7 + 1;
                    byte b7 = bArr[i7];
                    i = i8 + 1;
                    byte b8 = bArr[i8];
                    int i9 = (((b2 << 18) ^ (b6 << 12)) ^ (b7 << 6)) ^ (3678080 ^ b8);
                    if ((b6 & 192) == 128 && (b7 & 192) == 128 && (b8 & 192) == 128 && i9 >= 65536 && i9 < 1114112) {
                        int i10 = i4 + 1;
                        cArr[i4] = (char) ((i9 >>> 10) + 55232);
                        i4 = i10 + 1;
                        cArr[i10] = (char) ((i9 & 1023) + 56320);
                    }
                }
                return -1;
            }
        }
        return i4;
    }

    public static int encodeUTF8(char[] cArr, int i, int i2, byte[] bArr) {
        int i3;
        int i4;
        char c;
        int i5;
        char c2;
        int i6 = i + i2;
        int iMin = Math.min(i2, bArr.length);
        int i7 = 0;
        while (i7 < iMin && (c2 = cArr[i]) < 128) {
            i++;
            bArr[i7] = (byte) c2;
            i7++;
        }
        while (i < i6) {
            int i8 = i + 1;
            char c3 = cArr[i];
            if (c3 < 128) {
                i3 = i7 + 1;
                bArr[i7] = (byte) c3;
            } else {
                if (c3 < 2048) {
                    int i9 = i7 + 1;
                    bArr[i7] = (byte) ((c3 >> 6) | 192);
                    i7 = i9 + 1;
                    bArr[i9] = (byte) ((c3 & '?') | 128);
                } else if (c3 >= 55296 && c3 < 57344) {
                    int i10 = i8 - 1;
                    if (c3 < 56320 && i6 - i10 >= 2 && (c = cArr[i10 + 1]) >= 56320 && c < 57344 && ((c3 << '\n') + c) - 56613888 >= 0) {
                        int i11 = i7 + 1;
                        bArr[i7] = (byte) ((i5 >> 18) | ReportExperiment.MASK_REPORT);
                        int i12 = i11 + 1;
                        bArr[i11] = (byte) (((i5 >> 12) & 63) | 128);
                        int i13 = i12 + 1;
                        bArr[i12] = (byte) ((63 & (i5 >> 6)) | 128);
                        i4 = i13 + 1;
                        bArr[i13] = (byte) ((i5 & 63) | 128);
                        i8++;
                    } else {
                        i4 = i7 + 1;
                        bArr[i7] = 63;
                    }
                    i7 = i4;
                } else {
                    int i14 = i7 + 1;
                    bArr[i7] = (byte) ((c3 >> '\f') | 224);
                    int i15 = i14 + 1;
                    bArr[i14] = (byte) ((63 & (c3 >> 6)) | 128);
                    i3 = i15 + 1;
                    bArr[i15] = (byte) ((c3 & '?') | 128);
                }
                i = i8;
            }
            i = i8;
            i7 = i3;
        }
        return i7;
    }
}
