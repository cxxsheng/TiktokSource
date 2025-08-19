package X;

import com.bytedance.frameworks.baselib.network.http.parser.MimeTypeParseException;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.Enumeration;
import java.util.Hashtable;
import java.util.Locale;

/* renamed from: X.1A3d, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes41.dex */
public final class C2177341A3d {
    public final Hashtable LIZ = new Hashtable();

    public C2177341A3d() {
    }

    public final String toString() {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.ensureCapacity(this.LIZ.size() * 16);
        Enumeration enumerationKeys = this.LIZ.keys();
        while (enumerationKeys.hasMoreElements()) {
            String str = (String) enumerationKeys.nextElement();
            stringBuffer.append("; ");
            stringBuffer.append(str);
            stringBuffer.append('=');
            String string = (String) this.LIZ.get(str);
            int length = string.length();
            int i = 0;
            boolean z = false;
            while (true) {
                if (i < length) {
                    if (z) {
                        break;
                    }
                    z = !LIZ(string.charAt(i));
                    i++;
                } else if (z) {
                    break;
                }
            }
            StringBuffer stringBuffer2 = new StringBuffer();
            stringBuffer2.ensureCapacity((int) (length * 1.5d));
            stringBuffer2.append('\"');
            for (int i2 = 0; i2 < length; i2++) {
                char cCharAt = string.charAt(i2);
                if (cCharAt == '\\' || cCharAt == '\"') {
                    stringBuffer2.append('\\');
                }
                stringBuffer2.append(cCharAt);
            }
            stringBuffer2.append('\"');
            string = stringBuffer2.toString();
            stringBuffer.append(string);
        }
        return stringBuffer.toString();
    }

    public static boolean LIZ(char c) {
        if (c > ' ' && c < 127 && "()<>@,;:/[]?=\\\"".indexOf(c) < 0) {
            return true;
        }
        return false;
    }

    public C2177341A3d(String str) throws MimeTypeParseException {
        int length;
        int i;
        String strSubstring;
        if (str != null && (length = str.length()) > 0) {
            int iLIZIZ = LIZIZ(str, 0);
            while (iLIZIZ < length && str.charAt(iLIZIZ) == ';') {
                int iLIZIZ2 = LIZIZ(str, iLIZIZ + 1);
                if (iLIZIZ2 < length) {
                    int i2 = iLIZIZ2;
                    while (i2 < length && LIZ(str.charAt(i2))) {
                        i2++;
                    }
                    String lowerCase = str.substring(iLIZIZ2, i2).toLowerCase(Locale.ENGLISH);
                    int iLIZIZ3 = LIZIZ(str, i2);
                    if (iLIZIZ3 < length && str.charAt(iLIZIZ3) == '=') {
                        int iLIZIZ4 = LIZIZ(str, iLIZIZ3 + 1);
                        if (iLIZIZ4 < length) {
                            char cCharAt = str.charAt(iLIZIZ4);
                            if (cCharAt == '\"') {
                                int i3 = iLIZIZ4 + 1;
                                if (i3 < length) {
                                    int i4 = i3;
                                    while (true) {
                                        if (i4 < length) {
                                            cCharAt = str.charAt(i4);
                                            if (cCharAt == '\"') {
                                                break;
                                            }
                                            if (cCharAt == '\\') {
                                                i4++;
                                            }
                                            i4++;
                                        } else if (cCharAt != '\"') {
                                            throw new MimeTypeParseException("Encountered unterminated quoted parameter value.");
                                        }
                                    }
                                    String strSubstring2 = str.substring(i3, i4);
                                    int length2 = strSubstring2.length();
                                    StringBuffer stringBuffer = new StringBuffer();
                                    stringBuffer.ensureCapacity(length2);
                                    boolean z = false;
                                    for (int i5 = 0; i5 < length2; i5++) {
                                        char cCharAt2 = strSubstring2.charAt(i5);
                                        if (!z) {
                                            if (cCharAt2 != '\\') {
                                                stringBuffer.append(cCharAt2);
                                            } else {
                                                z = true;
                                            }
                                        } else {
                                            stringBuffer.append(cCharAt2);
                                            z = false;
                                        }
                                    }
                                    strSubstring = stringBuffer.toString();
                                    i = i4 + 1;
                                } else {
                                    throw new MimeTypeParseException("Encountered unterminated quoted parameter value.");
                                }
                            } else if (LIZ(cCharAt)) {
                                i = iLIZIZ4;
                                while (i < length && LIZ(str.charAt(i))) {
                                    i++;
                                }
                                strSubstring = str.substring(iLIZIZ4, i);
                            } else {
                                StringBuilder sb = StringBuilderCache.get();
                                sb.append("Unexpected character encountered at index ");
                                sb.append(iLIZIZ4);
                                throw new MimeTypeParseException(StringBuilderCache.release(sb));
                            }
                            this.LIZ.put(lowerCase, strSubstring);
                            iLIZIZ = LIZIZ(str, i);
                        } else {
                            StringBuilder sb2 = StringBuilderCache.get();
                            sb2.append("Couldn't find a value for parameter named ");
                            sb2.append(lowerCase);
                            throw new MimeTypeParseException(StringBuilderCache.release(sb2));
                        }
                    } else {
                        throw new MimeTypeParseException("Couldn't find the '=' that separates a parameter name from its value.");
                    }
                } else {
                    return;
                }
            }
            if (iLIZIZ < length) {
                throw new MimeTypeParseException("More characters encountered in input than expected.");
            }
        }
    }

    public static int LIZIZ(String str, int i) {
        int length = str.length();
        while (i < length && Character.isWhitespace(str.charAt(i))) {
            i++;
        }
        return i;
    }
}
