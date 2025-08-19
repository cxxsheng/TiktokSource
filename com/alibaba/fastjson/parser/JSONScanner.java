package com.alibaba.fastjson.parser;

import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONException;
import com.alibaba.fastjson.util.ASMUtils;
import com.alibaba.fastjson.util.IOUtils;
import com.bytedance.memoryx.StringBuilderCache;
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Collection;
import java.util.Date;
import java.util.HashSet;
import java.util.TimeZone;

/* loaded from: classes49.dex */
public final class JSONScanner extends JSONLexerBase {
    public final int len;
    public final String text;

    public static boolean checkDate(char c, char c2, char c3, char c4, char c5, char c6, int i, int i2) {
        if (c >= '0' && c <= '9' && c2 >= '0' && c2 <= '9' && c3 >= '0' && c3 <= '9' && c4 >= '0' && c4 <= '9') {
            if (c5 == '0') {
                if (c6 < '1' || c6 > '9') {
                    return false;
                }
            } else if (c5 != '1' || (c6 != '0' && c6 != '1' && c6 != '2')) {
                return false;
            }
            return i == 48 ? i2 >= 49 && i2 <= 57 : (i == 49 || i == 50) ? i2 >= 48 && i2 <= 57 : i == 51 && (i2 == 48 || i2 == 49);
        }
        return false;
    }

    private boolean checkTime(char c, char c2, char c3, char c4, char c5, char c6) {
        if (c == '0') {
            if (c2 < '0' || c2 > '9') {
                return false;
            }
        } else {
            if (c != '1') {
                if (c == '2' && c2 >= '0' && c2 <= '4') {
                }
                return false;
            }
            if (c2 < '0' || c2 > '9') {
                return false;
            }
        }
        if (c3 >= '0') {
            if (c3 <= '5') {
                if (c4 < '0' || c4 > '9') {
                    return false;
                }
            } else if (c3 != '6' || c4 != '0') {
                return false;
            }
            if (c5 >= '0') {
                return c5 <= '5' ? c6 >= '0' && c6 <= '9' : c5 == '6' && c6 == '0';
            }
        }
        return false;
    }

    public boolean scanISO8601DateIfMatch() {
        return scanISO8601DateIfMatch(true);
    }

    @Override // com.alibaba.fastjson.parser.JSONLexerBase
    public final void skipArray() {
        skipArray(false);
    }

    @Override // com.alibaba.fastjson.parser.JSONLexerBase
    public final void skipObject() {
        skipObject(false);
    }

    @Override // com.alibaba.fastjson.parser.JSONLexerBase
    public boolean isEOF() {
        int i = this.bp;
        int i2 = this.len;
        if (i == i2 || (this.ch == 26 && i + 1 >= i2)) {
            return true;
        }
        return false;
    }

    @Override // com.alibaba.fastjson.parser.JSONLexerBase, com.alibaba.fastjson.parser.JSONLexer
    public final char next() {
        char cCharAt;
        int i = this.bp + 1;
        this.bp = i;
        if (i >= this.len) {
            cCharAt = 26;
        } else {
            cCharAt = this.text.charAt(i);
        }
        this.ch = cCharAt;
        return cCharAt;
    }

    @Override // com.alibaba.fastjson.parser.JSONLexerBase, com.alibaba.fastjson.parser.JSONLexer
    public final String stringVal() {
        if (!this.hasSpecial) {
            return subString(this.np + 1, this.sp);
        }
        return new String(this.sbuf, 0, this.sp);
    }

    @Override // com.alibaba.fastjson.parser.JSONLexerBase, com.alibaba.fastjson.parser.JSONLexer
    public final String numberString() {
        char cCharAt = charAt((this.np + this.sp) - 1);
        int i = this.sp;
        if (cCharAt == 'L' || cCharAt == 'S' || cCharAt == 'B' || cCharAt == 'F' || cCharAt == 'D') {
            i--;
        }
        return subString(this.np, i);
    }

    @Override // com.alibaba.fastjson.parser.JSONLexerBase, com.alibaba.fastjson.parser.JSONLexer
    public byte[] bytesValue() {
        char c;
        if (this.token == 26) {
            int i = this.np + 1;
            int i2 = this.sp;
            if (i2 % 2 == 0) {
                int i3 = i2 / 2;
                byte[] bArr = new byte[i3];
                for (int i4 = 0; i4 < i3; i4++) {
                    int i5 = (i4 * 2) + i;
                    char cCharAt = this.text.charAt(i5);
                    char cCharAt2 = this.text.charAt(i5 + 1);
                    char c2 = '0';
                    if (cCharAt <= '9') {
                        c = '0';
                    } else {
                        c = '7';
                    }
                    int i6 = cCharAt - c;
                    if (cCharAt2 > '9') {
                        c2 = '7';
                    }
                    bArr[i4] = (byte) ((i6 << 4) | (cCharAt2 - c2));
                }
                return bArr;
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append("illegal state. ");
            sb.append(i2);
            throw new JSONException(StringBuilderCache.release(sb));
        }
        if (!this.hasSpecial) {
            return IOUtils.decodeBase64(this.text, this.np + 1, this.sp);
        }
        return IOUtils.decodeBase64(new String(this.sbuf, 0, this.sp));
    }

    @Override // com.alibaba.fastjson.parser.JSONLexerBase, com.alibaba.fastjson.parser.JSONLexer
    public final BigDecimal decimalValue() {
        char cCharAt = charAt((this.np + this.sp) - 1);
        int i = this.sp;
        if (cCharAt == 'L' || cCharAt == 'S' || cCharAt == 'B' || cCharAt == 'F' || cCharAt == 'D') {
            i--;
        }
        int i2 = this.np;
        char[] cArr = this.sbuf;
        if (i < cArr.length) {
            this.text.getChars(i2, i2 + i, cArr, 0);
            return new BigDecimal(this.sbuf, 0, i);
        }
        char[] cArr2 = new char[i];
        this.text.getChars(i2, i + i2, cArr2, 0);
        return new BigDecimal(cArr2);
    }

    @Override // com.alibaba.fastjson.parser.JSONLexerBase, com.alibaba.fastjson.parser.JSONLexer
    public String info() {
        StringBuilder sb = new StringBuilder();
        int i = 1;
        int i2 = 1;
        int i3 = 0;
        while (i3 < this.bp) {
            if (this.text.charAt(i3) == '\n') {
                i++;
                i2 = 1;
            }
            i3++;
            i2++;
        }
        sb.append("pos ");
        sb.append(this.bp);
        sb.append(", line ");
        sb.append(i);
        sb.append(", column ");
        sb.append(i2);
        if (this.text.length() < 65535) {
            sb.append(this.text);
        } else {
            sb.append(this.text.substring(0, 65535));
        }
        return sb.toString();
    }

    public final void skipString() {
        if (this.ch == '\"') {
            int i = this.bp;
            while (true) {
                i++;
                if (i < this.text.length()) {
                    char cCharAt = this.text.charAt(i);
                    if (cCharAt == '\\') {
                        if (i < this.len - 1) {
                            i++;
                        }
                    } else if (cCharAt == '\"') {
                        String str = this.text;
                        int i2 = i + 1;
                        this.bp = i2;
                        this.ch = str.charAt(i2);
                        return;
                    }
                } else {
                    throw new JSONException("unclosed str");
                }
            }
        } else {
            throw new UnsupportedOperationException();
        }
    }

    public JSONScanner(String str) {
        this(str, JSON.DEFAULT_PARSER_FEATURE);
    }

    @Override // com.alibaba.fastjson.parser.JSONLexerBase
    public final boolean charArrayCompare(char[] cArr) {
        return charArrayCompare(this.text, this.bp, cArr);
    }

    @Override // com.alibaba.fastjson.parser.JSONLexerBase
    public final char charAt(int i) {
        if (i >= this.len) {
            return (char) 26;
        }
        return this.text.charAt(i);
    }

    public boolean scanISO8601DateIfMatch(boolean z) {
        return scanISO8601DateIfMatch(z, this.len - this.bp);
    }

    @Override // com.alibaba.fastjson.parser.JSONLexerBase
    public Collection<String> newCollectionByType(Class<?> cls) {
        if (cls.isAssignableFrom(HashSet.class)) {
            return new HashSet();
        }
        if (cls.isAssignableFrom(ArrayList.class)) {
            return new ArrayList();
        }
        try {
            return (Collection) cls.newInstance();
        } catch (Exception e) {
            throw new JSONException(e.getMessage(), e);
        }
    }

    @Override // com.alibaba.fastjson.parser.JSONLexerBase
    public boolean matchField2(char[] cArr) {
        while (JSONLexerBase.isWhitespace(this.ch)) {
            next();
        }
        if (!charArrayCompare(cArr)) {
            this.matchStat = -2;
            return false;
        }
        int length = this.bp + cArr.length;
        int i = length + 1;
        char cCharAt = this.text.charAt(length);
        while (JSONLexerBase.isWhitespace(cCharAt)) {
            cCharAt = this.text.charAt(i);
            i++;
        }
        if (cCharAt == ':') {
            this.bp = i;
            this.ch = charAt(i);
            return true;
        }
        this.matchStat = -2;
        return false;
    }

    @Override // com.alibaba.fastjson.parser.JSONLexerBase
    public long scanFieldSymbol(char[] cArr) {
        this.matchStat = 0;
        if (!charArrayCompare(this.text, this.bp, cArr)) {
            this.matchStat = -2;
            return 0L;
        }
        int length = this.bp + cArr.length;
        int i = length + 1;
        if (charAt(length) != '\"') {
            this.matchStat = -1;
            return 0L;
        }
        long j = -3750763034362895579L;
        while (true) {
            int i2 = i + 1;
            char cCharAt = charAt(i);
            if (cCharAt == '\"') {
                this.bp = i2;
                char cCharAt2 = charAt(i2);
                this.ch = cCharAt2;
                while (cCharAt2 != ',') {
                    if (cCharAt2 == '}') {
                        next();
                        skipWhitespace();
                        char current = getCurrent();
                        if (current == ',') {
                            this.token = 16;
                            int i3 = this.bp + 1;
                            this.bp = i3;
                            this.ch = charAt(i3);
                        } else if (current == ']') {
                            this.token = 15;
                            int i4 = this.bp + 1;
                            this.bp = i4;
                            this.ch = charAt(i4);
                        } else if (current == '}') {
                            this.token = 13;
                            int i5 = this.bp + 1;
                            this.bp = i5;
                            this.ch = charAt(i5);
                        } else if (current == 26) {
                            this.token = 20;
                        } else {
                            this.matchStat = -1;
                            return 0L;
                        }
                        this.matchStat = 4;
                        return j;
                    }
                    if (JSONLexerBase.isWhitespace(cCharAt2)) {
                        int i6 = this.bp + 1;
                        this.bp = i6;
                        cCharAt2 = charAt(i6);
                    } else {
                        this.matchStat = -1;
                        return 0L;
                    }
                }
                int i7 = this.bp + 1;
                this.bp = i7;
                this.ch = charAt(i7);
                this.matchStat = 3;
                return j;
            }
            if (i2 > this.len) {
                this.matchStat = -1;
                return 0L;
            }
            j = (j ^ cCharAt) * 1099511628211L;
            i = i2;
        }
    }

    @Override // com.alibaba.fastjson.parser.JSONLexerBase, com.alibaba.fastjson.parser.JSONLexer
    public long scanLong(char c) {
        boolean z;
        boolean z2;
        int i;
        char cCharAt;
        this.matchStat = 0;
        int i2 = this.bp;
        int i3 = i2 + 1;
        char cCharAt2 = charAt(i2);
        if (cCharAt2 == '\"') {
            z = true;
            cCharAt2 = charAt(i3);
            i3++;
        } else {
            z = false;
        }
        if (cCharAt2 == '-') {
            z2 = true;
            cCharAt2 = charAt(i3);
            i3++;
        } else {
            z2 = false;
        }
        char c2 = '0';
        if (cCharAt2 >= '0') {
            if (cCharAt2 <= '9') {
                long j = cCharAt2 - '0';
                while (true) {
                    i = i3 + 1;
                    cCharAt = charAt(i3);
                    if (cCharAt >= c2) {
                        if (cCharAt > '9') {
                            break;
                        }
                        j = (j * 10) + (cCharAt - '0');
                        i3 = i;
                        c2 = '0';
                    } else if (cCharAt == '.') {
                        this.matchStat = -1;
                        return 0L;
                    }
                }
                if (z) {
                    if (cCharAt != '\"') {
                        this.matchStat = -1;
                        return 0L;
                    }
                    cCharAt = charAt(i);
                    i++;
                }
                if (j >= 0 || (j == Long.MIN_VALUE && z2)) {
                    while (cCharAt != c) {
                        if (JSONLexerBase.isWhitespace(cCharAt)) {
                            cCharAt = charAt(i);
                            i++;
                        } else {
                            this.matchStat = -1;
                            return j;
                        }
                    }
                    this.bp = i;
                    this.ch = charAt(i);
                    this.matchStat = 3;
                    this.token = 16;
                    if (z2) {
                        return -j;
                    }
                    return j;
                }
                this.matchStat = -1;
                return 0L;
            }
            if (cCharAt2 == 'n') {
                int i4 = i3 + 1;
                if (charAt(i3) == 'u') {
                    int i5 = i4 + 1;
                    if (charAt(i4) == 'l') {
                        int i6 = i5 + 1;
                        if (charAt(i5) == 'l') {
                            this.matchStat = 5;
                            int i7 = i6 + 1;
                            char cCharAt3 = charAt(i6);
                            if (z && cCharAt3 == '\"') {
                                int i8 = i7 + 1;
                                cCharAt3 = charAt(i7);
                                i7 = i8;
                            }
                            while (cCharAt3 != ',') {
                                if (cCharAt3 == ']') {
                                    this.bp = i7;
                                    this.ch = charAt(i7);
                                    this.matchStat = 5;
                                    this.token = 15;
                                    return 0L;
                                }
                                if (JSONLexerBase.isWhitespace(cCharAt3)) {
                                    int i9 = i7 + 1;
                                    cCharAt3 = charAt(i7);
                                    i7 = i9;
                                } else {
                                    this.matchStat = -1;
                                    return 0L;
                                }
                            }
                            this.bp = i7;
                            this.ch = charAt(i7);
                            this.matchStat = 5;
                            this.token = 16;
                            return 0L;
                        }
                    }
                }
            }
        }
        this.matchStat = -1;
        return 0L;
    }

    @Override // com.alibaba.fastjson.parser.JSONLexerBase
    public boolean seekArrayToItem(int i) {
        if (i >= 0) {
            int i2 = this.token;
            if (i2 == 20) {
                return false;
            }
            if (i2 == 14) {
                for (int i3 = 0; i3 < i; i3++) {
                    skipWhitespace();
                    char c = this.ch;
                    if (c != '\"' && c != '\'') {
                        if (c == '{') {
                            next();
                            this.token = 12;
                            skipObject(false);
                        } else if (c == '[') {
                            next();
                            this.token = 14;
                            skipArray(false);
                        } else {
                            for (int i4 = this.bp + 1; i4 < this.text.length(); i4++) {
                                char cCharAt = this.text.charAt(i4);
                                if (cCharAt == ',') {
                                    int i5 = i4 + 1;
                                    this.bp = i5;
                                    this.ch = charAt(i5);
                                } else {
                                    if (cCharAt == ']') {
                                        int i6 = i4 + 1;
                                        this.bp = i6;
                                        this.ch = charAt(i6);
                                        nextToken();
                                        return false;
                                    }
                                }
                            }
                            throw new JSONException("illegal json.");
                        }
                        int i7 = this.token;
                        if (i7 != 16) {
                            if (i7 == 15) {
                                return false;
                            }
                            throw new UnsupportedOperationException();
                        }
                    } else {
                        skipString();
                        char c2 = this.ch;
                        if (c2 == ',') {
                            next();
                        } else {
                            if (c2 == ']') {
                                next();
                                nextToken(16);
                                return false;
                            }
                            throw new JSONException("illegal json.");
                        }
                    }
                }
                nextToken();
                return true;
            }
            throw new UnsupportedOperationException();
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("index must > 0, but ");
        sb.append(i);
        throw new IllegalArgumentException(StringBuilderCache.release(sb));
    }

    public final void skipArray(boolean z) {
        int i = this.bp;
        boolean z2 = false;
        int i2 = 0;
        while (i < this.text.length()) {
            char cCharAt = this.text.charAt(i);
            if (cCharAt == '\\') {
                if (i < this.len - 1) {
                    i++;
                } else {
                    this.ch = cCharAt;
                    this.bp = i;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("illegal str, ");
                    sb.append(info());
                    throw new JSONException(StringBuilderCache.release(sb));
                }
            } else if (cCharAt == '\"') {
                z2 = !z2;
            } else if (cCharAt == '[') {
                if (!z2) {
                    i2++;
                }
            } else {
                char cCharAt2 = 26;
                if (cCharAt == '{') {
                    if (z) {
                        int i3 = this.bp + 1;
                        this.bp = i3;
                        if (i3 < this.text.length()) {
                            cCharAt2 = this.text.charAt(i3);
                        }
                        this.ch = cCharAt2;
                        skipObject(z);
                    }
                } else if (cCharAt == ']' && !z2 && i2 - 1 == -1) {
                    int i4 = i + 1;
                    this.bp = i4;
                    if (i4 == this.text.length()) {
                        this.ch = (char) 26;
                        this.token = 20;
                        return;
                    } else {
                        this.ch = this.text.charAt(this.bp);
                        nextToken(16);
                        return;
                    }
                }
            }
            i++;
        }
        if (i != this.text.length()) {
            return;
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("illegal str, ");
        sb2.append(info());
        throw new JSONException(StringBuilderCache.release(sb2));
    }

    @Override // com.alibaba.fastjson.parser.JSONLexerBase
    public final void skipObject(boolean z) {
        int i = this.bp;
        boolean z2 = false;
        int i2 = 0;
        while (i < this.text.length()) {
            char cCharAt = this.text.charAt(i);
            if (cCharAt == '\\') {
                if (i < this.len - 1) {
                    i++;
                } else {
                    this.ch = cCharAt;
                    this.bp = i;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("illegal str, ");
                    sb.append(info());
                    throw new JSONException(StringBuilderCache.release(sb));
                }
            } else if (cCharAt == '\"') {
                z2 = !z2;
            } else if (cCharAt == '{') {
                if (!z2) {
                    i2++;
                }
            } else if (cCharAt == '}' && !z2 && i2 - 1 == -1) {
                int i3 = i + 1;
                this.bp = i3;
                char cCharAt2 = 26;
                if (i3 == this.text.length()) {
                    this.ch = (char) 26;
                    this.token = 20;
                    return;
                }
                char cCharAt3 = this.text.charAt(this.bp);
                this.ch = cCharAt3;
                if (cCharAt3 == ',') {
                    this.token = 16;
                    int i4 = this.bp + 1;
                    this.bp = i4;
                    if (i4 < this.text.length()) {
                        cCharAt2 = this.text.charAt(i4);
                    }
                    this.ch = cCharAt2;
                    return;
                }
                if (cCharAt3 == '}') {
                    this.token = 13;
                    next();
                    return;
                } else if (cCharAt3 == ']') {
                    this.token = 15;
                    next();
                    return;
                } else {
                    nextToken(16);
                    return;
                }
            }
            i++;
        }
        if (i != this.text.length()) {
            return;
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("illegal str, ");
        sb2.append(info());
        throw new JSONException(StringBuilderCache.release(sb2));
    }

    @Override // com.alibaba.fastjson.parser.JSONLexerBase
    public Date scanDate(char c) {
        long j;
        Date date;
        int i;
        boolean z = false;
        this.matchStat = 0;
        int i2 = this.bp;
        char c2 = this.ch;
        int i3 = i2 + 1;
        char cCharAt = charAt(i2);
        if (cCharAt == '\"') {
            int iIndexOf = indexOf('\"', i3);
            if (iIndexOf != -1) {
                this.bp = i3;
                if (scanISO8601DateIfMatch(false, iIndexOf - i3)) {
                    date = this.calendar.getTime();
                    cCharAt = charAt(iIndexOf + 1);
                    this.bp = i2;
                    while (cCharAt != ',' && cCharAt != ']') {
                        if (JSONLexerBase.isWhitespace(cCharAt)) {
                            iIndexOf++;
                            cCharAt = charAt(iIndexOf + 1);
                        } else {
                            this.bp = i2;
                            this.ch = c2;
                            this.matchStat = -1;
                            return null;
                        }
                    }
                    this.bp = iIndexOf + 1;
                    this.ch = cCharAt;
                } else {
                    this.bp = i2;
                    this.ch = c2;
                    this.matchStat = -1;
                    return null;
                }
            } else {
                throw new JSONException("unclosed str");
            }
        } else {
            char c3 = '9';
            if (cCharAt != '-') {
                if (cCharAt >= '0') {
                    if (cCharAt > '9') {
                        if (cCharAt == 'n') {
                            int i4 = i3 + 1;
                            if (charAt(i3) == 'u') {
                                int i5 = i4 + 1;
                                if (charAt(i4) == 'l') {
                                    int i6 = i5 + 1;
                                    if (charAt(i5) == 'l') {
                                        cCharAt = charAt(i6);
                                        this.bp = i6;
                                        date = null;
                                    }
                                }
                            }
                        }
                    }
                }
                this.bp = i2;
                this.ch = c2;
                this.matchStat = -1;
                return null;
            }
            cCharAt = charAt(i3);
            i3++;
            z = true;
            if (cCharAt >= '0' && cCharAt <= '9') {
                j = cCharAt - '0';
                while (true) {
                    i = i3 + 1;
                    cCharAt = charAt(i3);
                    if (cCharAt >= '0') {
                        if (cCharAt > c3) {
                            break;
                        }
                        j = (j * 10) + (cCharAt - '0');
                        i3 = i;
                        c3 = '9';
                    } else if (cCharAt != ',') {
                        break;
                    }
                }
                if (cCharAt == ']') {
                    this.bp = i - 1;
                }
                if (j < 0) {
                    this.bp = i2;
                    this.ch = c2;
                    this.matchStat = -1;
                    return null;
                }
            } else {
                j = 0;
            }
            if (z) {
                j = -j;
            }
            date = new Date(j);
        }
        if (cCharAt == ',') {
            int i7 = this.bp + 1;
            this.bp = i7;
            this.ch = charAt(i7);
            this.matchStat = 3;
            return date;
        }
        int i8 = this.bp + 1;
        this.bp = i8;
        char cCharAt2 = charAt(i8);
        if (cCharAt2 == ',') {
            this.token = 16;
            int i9 = this.bp + 1;
            this.bp = i9;
            this.ch = charAt(i9);
        } else if (cCharAt2 == ']') {
            this.token = 15;
            int i10 = this.bp + 1;
            this.bp = i10;
            this.ch = charAt(i10);
        } else if (cCharAt2 == '}') {
            this.token = 13;
            int i11 = this.bp + 1;
            this.bp = i11;
            this.ch = charAt(i11);
        } else if (cCharAt2 == 26) {
            this.ch = (char) 26;
            this.token = 20;
        } else {
            this.bp = i2;
            this.ch = c2;
            this.matchStat = -1;
            return null;
        }
        this.matchStat = 4;
        return date;
    }

    /* JADX WARN: Code restructure failed: missing block: B:94:0x0097, code lost:
    
        r9 = r3;
     */
    @Override // com.alibaba.fastjson.parser.JSONLexerBase, com.alibaba.fastjson.parser.JSONLexer
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public double scanDouble(char r21) throws java.lang.NumberFormatException {
        /*
            Method dump skipped, instructions count: 346
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.alibaba.fastjson.parser.JSONScanner.scanDouble(char):double");
    }

    /* JADX WARN: Removed duplicated region for block: B:80:0x0100  */
    @Override // com.alibaba.fastjson.parser.JSONLexerBase
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public boolean scanFieldBoolean(char[] r12) {
        /*
            Method dump skipped, instructions count: 388
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.alibaba.fastjson.parser.JSONScanner.scanFieldBoolean(char[]):boolean");
    }

    @Override // com.alibaba.fastjson.parser.JSONLexerBase
    public Date scanFieldDate(char[] cArr) {
        long j;
        Date date;
        int i;
        boolean z = false;
        this.matchStat = 0;
        int i2 = this.bp;
        char c = this.ch;
        if (!charArrayCompare(this.text, i2, cArr)) {
            this.matchStat = -2;
            return null;
        }
        int length = this.bp + cArr.length;
        int i3 = length + 1;
        char cCharAt = charAt(length);
        if (cCharAt == '\"') {
            int iIndexOf = indexOf('\"', i3);
            if (iIndexOf != -1) {
                this.bp = i3;
                if (scanISO8601DateIfMatch(false, iIndexOf - i3)) {
                    date = this.calendar.getTime();
                    cCharAt = charAt(iIndexOf + 1);
                    this.bp = i2;
                    while (cCharAt != ',' && cCharAt != '}') {
                        if (JSONLexerBase.isWhitespace(cCharAt)) {
                            iIndexOf++;
                            cCharAt = charAt(iIndexOf + 1);
                        } else {
                            this.matchStat = -1;
                            return null;
                        }
                    }
                    this.bp = iIndexOf + 1;
                    this.ch = cCharAt;
                } else {
                    this.bp = i2;
                    this.matchStat = -1;
                    return null;
                }
            } else {
                throw new JSONException("unclosed str");
            }
        } else {
            char c2 = '9';
            char c3 = '0';
            if (cCharAt != '-') {
                if (cCharAt < '0' || cCharAt > '9') {
                    this.matchStat = -1;
                    return null;
                }
            } else {
                cCharAt = charAt(i3);
                i3++;
                z = true;
            }
            if (cCharAt >= '0' && cCharAt <= '9') {
                j = cCharAt - '0';
                while (true) {
                    i = i3 + 1;
                    cCharAt = charAt(i3);
                    if (cCharAt >= c3) {
                        if (cCharAt > c2) {
                            break;
                        }
                        j = (j * 10) + (cCharAt - '0');
                        i3 = i;
                        c2 = '9';
                        c3 = '0';
                    } else if (cCharAt != ',') {
                        break;
                    }
                }
                if (cCharAt == '}') {
                    this.bp = i - 1;
                }
                if (j < 0) {
                    this.matchStat = -1;
                    return null;
                }
            } else {
                j = 0;
            }
            if (z) {
                j = -j;
            }
            date = new Date(j);
        }
        if (cCharAt == ',') {
            int i4 = this.bp + 1;
            this.bp = i4;
            this.ch = charAt(i4);
            this.matchStat = 3;
            this.token = 16;
            return date;
        }
        int i5 = this.bp + 1;
        this.bp = i5;
        char cCharAt2 = charAt(i5);
        if (cCharAt2 == ',') {
            this.token = 16;
            int i6 = this.bp + 1;
            this.bp = i6;
            this.ch = charAt(i6);
        } else if (cCharAt2 == ']') {
            this.token = 15;
            int i7 = this.bp + 1;
            this.bp = i7;
            this.ch = charAt(i7);
        } else if (cCharAt2 == '}') {
            this.token = 13;
            int i8 = this.bp + 1;
            this.bp = i8;
            this.ch = charAt(i8);
        } else if (cCharAt2 == 26) {
            this.token = 20;
        } else {
            this.bp = i2;
            this.ch = c;
            this.matchStat = -1;
            return null;
        }
        this.matchStat = 4;
        return date;
    }

    /* JADX WARN: Code restructure failed: missing block: B:31:0x0062, code lost:
    
        if (r1 >= 0) goto L34;
     */
    /* JADX WARN: Code restructure failed: missing block: B:32:0x0064, code lost:
    
        r14.matchStat = -1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:33:0x0066, code lost:
    
        return 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:34:0x0067, code lost:
    
        if (r12 == false) goto L84;
     */
    /* JADX WARN: Code restructure failed: missing block: B:35:0x0069, code lost:
    
        if (r0 == '\"') goto L38;
     */
    /* JADX WARN: Code restructure failed: missing block: B:36:0x006b, code lost:
    
        r14.matchStat = -1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:37:0x006d, code lost:
    
        return 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:38:0x006e, code lost:
    
        r2 = r10 + 1;
        r0 = charAt(r10);
     */
    /* JADX WARN: Code restructure failed: missing block: B:39:0x0074, code lost:
    
        r10 = r2;
     */
    /* JADX WARN: Code restructure failed: missing block: B:41:0x0079, code lost:
    
        if (r0 == ',') goto L81;
     */
    /* JADX WARN: Code restructure failed: missing block: B:42:0x007b, code lost:
    
        if (r0 == '}') goto L82;
     */
    /* JADX WARN: Code restructure failed: missing block: B:44:0x0081, code lost:
    
        if (com.alibaba.fastjson.parser.JSONLexerBase.isWhitespace(r0) == false) goto L83;
     */
    /* JADX WARN: Code restructure failed: missing block: B:45:0x0083, code lost:
    
        r2 = r10 + 1;
        r0 = charAt(r10);
     */
    /* JADX WARN: Code restructure failed: missing block: B:46:0x008a, code lost:
    
        r14.matchStat = -1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:47:0x008c, code lost:
    
        return 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:48:0x008d, code lost:
    
        r10 = r10 - 1;
        r14.bp = r10;
     */
    /* JADX WARN: Code restructure failed: missing block: B:49:0x0092, code lost:
    
        if (r0 != ',') goto L54;
     */
    /* JADX WARN: Code restructure failed: missing block: B:50:0x0094, code lost:
    
        r0 = r10 + 1;
        r14.bp = r0;
        r14.ch = charAt(r0);
        r14.matchStat = 3;
        r14.token = 16;
     */
    /* JADX WARN: Code restructure failed: missing block: B:51:0x00a3, code lost:
    
        if (r11 == false) goto L90;
     */
    /* JADX WARN: Code restructure failed: missing block: B:53:0x00a6, code lost:
    
        return -r1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:54:0x00a7, code lost:
    
        if (r0 != '}') goto L59;
     */
    /* JADX WARN: Code restructure failed: missing block: B:55:0x00a9, code lost:
    
        r0 = r10 + 1;
        r14.bp = r0;
        r2 = charAt(r0);
     */
    /* JADX WARN: Code restructure failed: missing block: B:56:0x00b1, code lost:
    
        if (r2 != ',') goto L62;
     */
    /* JADX WARN: Code restructure failed: missing block: B:57:0x00b3, code lost:
    
        r14.token = 16;
        r0 = r14.bp + 1;
        r14.bp = r0;
        r14.ch = charAt(r0);
     */
    /* JADX WARN: Code restructure failed: missing block: B:58:0x00c1, code lost:
    
        r14.matchStat = 4;
     */
    /* JADX WARN: Code restructure failed: missing block: B:59:0x00c4, code lost:
    
        if (r11 == false) goto L91;
     */
    /* JADX WARN: Code restructure failed: missing block: B:61:0x00c7, code lost:
    
        return -r1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:63:0x00ca, code lost:
    
        if (r2 != ']') goto L65;
     */
    /* JADX WARN: Code restructure failed: missing block: B:64:0x00cc, code lost:
    
        r14.token = 15;
        r0 = r14.bp + 1;
        r14.bp = r0;
        r14.ch = charAt(r0);
     */
    /* JADX WARN: Code restructure failed: missing block: B:65:0x00dd, code lost:
    
        if (r2 != '}') goto L67;
     */
    /* JADX WARN: Code restructure failed: missing block: B:66:0x00df, code lost:
    
        r14.token = 13;
        r0 = r14.bp + 1;
        r14.bp = r0;
        r14.ch = charAt(r0);
     */
    /* JADX WARN: Code restructure failed: missing block: B:68:0x00f2, code lost:
    
        if (r2 != 26) goto L70;
     */
    /* JADX WARN: Code restructure failed: missing block: B:69:0x00f4, code lost:
    
        r14.token = 20;
     */
    /* JADX WARN: Code restructure failed: missing block: B:71:0x00fd, code lost:
    
        if (com.alibaba.fastjson.parser.JSONLexerBase.isWhitespace(r2) == false) goto L87;
     */
    /* JADX WARN: Code restructure failed: missing block: B:72:0x00ff, code lost:
    
        r0 = r14.bp + 1;
        r14.bp = r0;
        r2 = charAt(r0);
     */
    /* JADX WARN: Code restructure failed: missing block: B:73:0x010a, code lost:
    
        r14.bp = r6;
        r14.ch = r5;
        r14.matchStat = -1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:74:0x0110, code lost:
    
        return 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:77:0x0074, code lost:
    
        r10 = r2;
     */
    /* JADX WARN: Code restructure failed: missing block: B:90:?, code lost:
    
        return r1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:91:?, code lost:
    
        return r1;
     */
    @Override // com.alibaba.fastjson.parser.JSONLexerBase
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public int scanFieldInt(char[] r15) {
        /*
            Method dump skipped, instructions count: 276
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.alibaba.fastjson.parser.JSONScanner.scanFieldInt(char[]):int");
    }

    @Override // com.alibaba.fastjson.parser.JSONLexerBase
    public long scanFieldLong(char[] cArr) {
        boolean z;
        boolean z2;
        int i;
        char cCharAt;
        this.matchStat = 0;
        int i2 = this.bp;
        char c = this.ch;
        if (!charArrayCompare(this.text, i2, cArr)) {
            this.matchStat = -2;
            return 0L;
        }
        int length = this.bp + cArr.length;
        int i3 = length + 1;
        char cCharAt2 = charAt(length);
        if (cCharAt2 == '\"') {
            z = true;
            cCharAt2 = charAt(i3);
            i3++;
        } else {
            z = false;
        }
        if (cCharAt2 == '-') {
            cCharAt2 = charAt(i3);
            z2 = true;
            i3++;
        } else {
            z2 = false;
        }
        if (cCharAt2 >= '0') {
            char c2 = '9';
            if (cCharAt2 <= '9') {
                long j = cCharAt2 - '0';
                while (true) {
                    i = i3 + 1;
                    cCharAt = charAt(i3);
                    if (cCharAt >= '0') {
                        if (cCharAt > c2) {
                            break;
                        }
                        j = (j * 10) + (cCharAt - '0');
                        i3 = i;
                        c2 = '9';
                    } else if (cCharAt == '.') {
                        this.matchStat = -1;
                        return 0L;
                    }
                }
                if (z) {
                    if (cCharAt != '\"') {
                        this.matchStat = -1;
                        return 0L;
                    }
                    cCharAt = charAt(i);
                    i++;
                }
                if (cCharAt == ',' || cCharAt == '}') {
                    this.bp = i - 1;
                }
                if (j >= 0 || (j == Long.MIN_VALUE && z2)) {
                    while (cCharAt != ',') {
                        if (cCharAt == '}') {
                            int i4 = this.bp + 1;
                            this.bp = i4;
                            char cCharAt3 = charAt(i4);
                            while (true) {
                                if (cCharAt3 == ',') {
                                    this.token = 16;
                                    int i5 = this.bp + 1;
                                    this.bp = i5;
                                    this.ch = charAt(i5);
                                    break;
                                }
                                if (cCharAt3 == ']') {
                                    this.token = 15;
                                    int i6 = this.bp + 1;
                                    this.bp = i6;
                                    this.ch = charAt(i6);
                                    break;
                                }
                                if (cCharAt3 == '}') {
                                    this.token = 13;
                                    int i7 = this.bp + 1;
                                    this.bp = i7;
                                    this.ch = charAt(i7);
                                    break;
                                }
                                if (cCharAt3 == 26) {
                                    this.token = 20;
                                    break;
                                }
                                if (JSONLexerBase.isWhitespace(cCharAt3)) {
                                    int i8 = this.bp + 1;
                                    this.bp = i8;
                                    cCharAt3 = charAt(i8);
                                } else {
                                    this.bp = i2;
                                    this.ch = c;
                                    this.matchStat = -1;
                                    return 0L;
                                }
                            }
                            this.matchStat = 4;
                            if (z2) {
                                return -j;
                            }
                            return j;
                        }
                        if (JSONLexerBase.isWhitespace(cCharAt)) {
                            this.bp = i;
                            cCharAt = charAt(i);
                            i++;
                        } else {
                            this.matchStat = -1;
                            return 0L;
                        }
                    }
                    int i9 = this.bp + 1;
                    this.bp = i9;
                    this.ch = charAt(i9);
                    this.matchStat = 3;
                    this.token = 16;
                    if (z2) {
                        return -j;
                    }
                    return j;
                }
                this.bp = i2;
                this.ch = c;
                this.matchStat = -1;
                return 0L;
            }
        }
        this.bp = i2;
        this.ch = c;
        this.matchStat = -1;
        return 0L;
    }

    @Override // com.alibaba.fastjson.parser.JSONLexerBase
    public String scanFieldString(char[] cArr) {
        this.matchStat = 0;
        int i = this.bp;
        char c = this.ch;
        while (!charArrayCompare(this.text, this.bp, cArr)) {
            if (JSONLexerBase.isWhitespace(this.ch)) {
                next();
            } else {
                this.matchStat = -2;
                return stringDefaultValue();
            }
        }
        int length = this.bp + cArr.length;
        int i2 = length + 1;
        if (charAt(length) != '\"') {
            this.matchStat = -1;
            return stringDefaultValue();
        }
        int iIndexOf = indexOf('\"', i2);
        if (iIndexOf != -1) {
            String strSubString = subString(i2, iIndexOf - i2);
            if (strSubString.indexOf(92) != -1) {
                while (true) {
                    int i3 = 0;
                    for (int i4 = iIndexOf - 1; i4 >= 0 && charAt(i4) == '\\'; i4--) {
                        i3++;
                    }
                    if (i3 % 2 == 0) {
                        break;
                    }
                    iIndexOf = indexOf('\"', iIndexOf + 1);
                }
                int i5 = this.bp;
                int length2 = iIndexOf - ((cArr.length + i5) + 1);
                strSubString = JSONLexerBase.readString(sub_chars(i5 + cArr.length + 1, length2), length2);
            }
            char cCharAt = charAt(iIndexOf + 1);
            while (cCharAt != ',' && cCharAt != '}') {
                if (JSONLexerBase.isWhitespace(cCharAt)) {
                    iIndexOf++;
                    cCharAt = charAt(iIndexOf + 1);
                } else {
                    this.matchStat = -1;
                    return stringDefaultValue();
                }
            }
            int i6 = iIndexOf + 1;
            this.bp = i6;
            this.ch = cCharAt;
            if (cCharAt == ',') {
                int i7 = i6 + 1;
                this.bp = i7;
                this.ch = charAt(i7);
                this.matchStat = 3;
                return strSubString;
            }
            int i8 = i6 + 1;
            this.bp = i8;
            char cCharAt2 = charAt(i8);
            if (cCharAt2 == ',') {
                this.token = 16;
                int i9 = this.bp + 1;
                this.bp = i9;
                this.ch = charAt(i9);
            } else if (cCharAt2 == ']') {
                this.token = 15;
                int i10 = this.bp + 1;
                this.bp = i10;
                this.ch = charAt(i10);
            } else if (cCharAt2 == '}') {
                this.token = 13;
                int i11 = this.bp + 1;
                this.bp = i11;
                this.ch = charAt(i11);
            } else if (cCharAt2 == 26) {
                this.token = 20;
            } else {
                this.bp = i;
                this.ch = c;
                this.matchStat = -1;
                return stringDefaultValue();
            }
            this.matchStat = 4;
            return strSubString;
        }
        throw new JSONException("unclosed str");
    }

    /* JADX WARN: Code restructure failed: missing block: B:31:0x0078, code lost:
    
        if (r13 == false) goto L36;
     */
    /* JADX WARN: Code restructure failed: missing block: B:32:0x007a, code lost:
    
        if (r2 == '\"') goto L35;
     */
    /* JADX WARN: Code restructure failed: missing block: B:33:0x007c, code lost:
    
        r15.matchStat = -1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:34:0x007e, code lost:
    
        return 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:35:0x007f, code lost:
    
        r2 = charAt(r3);
        r3 = r3 + 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:36:0x0086, code lost:
    
        if (r8 >= 0) goto L39;
     */
    /* JADX WARN: Code restructure failed: missing block: B:37:0x0088, code lost:
    
        r15.matchStat = -1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:38:0x008a, code lost:
    
        return 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:40:0x008d, code lost:
    
        if (r2 != r16) goto L45;
     */
    /* JADX WARN: Code restructure failed: missing block: B:41:0x008f, code lost:
    
        r15.bp = r3;
        r15.ch = charAt(r3);
        r15.matchStat = 3;
        r15.token = 16;
     */
    /* JADX WARN: Code restructure failed: missing block: B:42:0x009c, code lost:
    
        if (r12 == false) goto L91;
     */
    /* JADX WARN: Code restructure failed: missing block: B:44:0x009f, code lost:
    
        return -r8;
     */
    /* JADX WARN: Code restructure failed: missing block: B:46:0x00a4, code lost:
    
        if (com.alibaba.fastjson.parser.JSONLexerBase.isWhitespace(r2) == false) goto L86;
     */
    /* JADX WARN: Code restructure failed: missing block: B:47:0x00a6, code lost:
    
        r2 = charAt(r3);
        r3 = r3 + 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:48:0x00ae, code lost:
    
        r15.matchStat = -1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:49:0x00b0, code lost:
    
        if (r12 == false) goto L92;
     */
    /* JADX WARN: Code restructure failed: missing block: B:51:0x00b3, code lost:
    
        return -r8;
     */
    /* JADX WARN: Code restructure failed: missing block: B:91:?, code lost:
    
        return r8;
     */
    /* JADX WARN: Code restructure failed: missing block: B:92:?, code lost:
    
        return r8;
     */
    @Override // com.alibaba.fastjson.parser.JSONLexerBase, com.alibaba.fastjson.parser.JSONLexer
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final int scanInt(char r16) {
        /*
            Method dump skipped, instructions count: 287
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.alibaba.fastjson.parser.JSONScanner.scanInt(char):int");
    }

    @Override // com.alibaba.fastjson.parser.JSONLexerBase
    public int seekObjectToField(long[] jArr) {
        char cCharAt;
        char cCharAt2;
        char cCharAt3;
        int i = this.token;
        if (i != 12 && i != 16) {
            throw new UnsupportedOperationException();
        }
        while (true) {
            char c = this.ch;
            if (c == '}') {
                next();
                nextToken();
                this.matchStat = -1;
                return -1;
            }
            char cCharAt4 = 26;
            if (c == 26) {
                this.matchStat = -1;
                return -1;
            }
            if (c != '\"') {
                skipWhitespace();
            }
            if (this.ch == '\"') {
                int i2 = this.bp + 1;
                long j = -3750763034362895579L;
                while (true) {
                    if (i2 >= this.text.length()) {
                        break;
                    }
                    char cCharAt5 = this.text.charAt(i2);
                    if (cCharAt5 == '\\') {
                        i2++;
                        if (i2 != this.text.length()) {
                            cCharAt5 = this.text.charAt(i2);
                        } else {
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append("unclosed str, ");
                            sb.append(info());
                            throw new JSONException(StringBuilderCache.release(sb));
                        }
                    }
                    if (cCharAt5 == '\"') {
                        int i3 = i2 + 1;
                        this.bp = i3;
                        if (i3 >= this.text.length()) {
                            cCharAt3 = 26;
                        } else {
                            cCharAt3 = this.text.charAt(this.bp);
                        }
                        this.ch = cCharAt3;
                    } else {
                        j = (j ^ cCharAt5) * 1099511628211L;
                        i2++;
                    }
                }
                int i4 = 0;
                while (true) {
                    if (i4 < jArr.length) {
                        if (j == jArr[i4]) {
                            break;
                        }
                        i4++;
                    } else {
                        i4 = -1;
                        break;
                    }
                }
                if (i4 != -1) {
                    if (this.ch != ':') {
                        skipWhitespace();
                    }
                    if (this.ch == ':') {
                        int i5 = this.bp + 1;
                        this.bp = i5;
                        if (i5 >= this.text.length()) {
                            cCharAt = 26;
                        } else {
                            cCharAt = this.text.charAt(i5);
                        }
                        this.ch = cCharAt;
                        if (cCharAt == ',') {
                            int i6 = this.bp + 1;
                            this.bp = i6;
                            if (i6 < this.text.length()) {
                                cCharAt4 = this.text.charAt(i6);
                            }
                            this.ch = cCharAt4;
                            this.token = 16;
                        } else if (cCharAt == ']') {
                            int i7 = this.bp + 1;
                            this.bp = i7;
                            if (i7 < this.text.length()) {
                                cCharAt4 = this.text.charAt(i7);
                            }
                            this.ch = cCharAt4;
                            this.token = 15;
                        } else if (cCharAt == '}') {
                            int i8 = this.bp + 1;
                            this.bp = i8;
                            if (i8 < this.text.length()) {
                                cCharAt4 = this.text.charAt(i8);
                            }
                            this.ch = cCharAt4;
                            this.token = 13;
                        } else if (cCharAt >= '0' && cCharAt <= '9') {
                            this.sp = 0;
                            this.pos = this.bp;
                            scanNumber();
                        } else {
                            nextToken(2);
                        }
                    }
                    this.matchStat = 3;
                    return i4;
                }
                if (this.ch != ':') {
                    skipWhitespace();
                }
                if (this.ch == ':') {
                    int i9 = this.bp + 1;
                    this.bp = i9;
                    if (i9 >= this.text.length()) {
                        cCharAt2 = 26;
                    } else {
                        cCharAt2 = this.text.charAt(i9);
                    }
                    this.ch = cCharAt2;
                    if (cCharAt2 != '\"' && cCharAt2 != '\'' && cCharAt2 != '{' && cCharAt2 != '[' && cCharAt2 != '0' && cCharAt2 != '1' && cCharAt2 != '2' && cCharAt2 != '3' && cCharAt2 != '4' && cCharAt2 != '5' && cCharAt2 != '6' && cCharAt2 != '7' && cCharAt2 != '8' && cCharAt2 != '9' && cCharAt2 != '+' && cCharAt2 != '-') {
                        skipWhitespace();
                    }
                    char c2 = this.ch;
                    if (c2 != '-' && c2 != '+') {
                        if (c2 >= '0') {
                            if (c2 <= '9') {
                            }
                        } else if (c2 == '\"') {
                            skipString();
                            char c3 = this.ch;
                            if (c3 != ',' && c3 != '}') {
                                skipWhitespace();
                            }
                            if (this.ch == ',') {
                                next();
                            }
                        }
                        if (c2 == '{') {
                            int i10 = this.bp + 1;
                            this.bp = i10;
                            if (i10 < this.text.length()) {
                                cCharAt4 = this.text.charAt(i10);
                            }
                            this.ch = cCharAt4;
                            skipObject(false);
                        } else if (c2 == '[') {
                            next();
                            skipArray(false);
                        } else {
                            throw new UnsupportedOperationException();
                        }
                    }
                    next();
                    while (true) {
                        char c4 = this.ch;
                        if (c4 >= '0') {
                            if (c4 > '9') {
                                break;
                            }
                            next();
                        } else if (c4 == '.') {
                            next();
                            while (true) {
                                char c5 = this.ch;
                                if (c5 < '0' || c5 > '9') {
                                    break;
                                }
                                next();
                            }
                        }
                    }
                    char c6 = this.ch;
                    if (c6 == 'E' || c6 == 'e') {
                        next();
                        char c7 = this.ch;
                        if (c7 == '-' || c7 == '+') {
                            next();
                        }
                        while (true) {
                            char c8 = this.ch;
                            if (c8 < '0' || c8 > '9') {
                                break;
                            }
                            next();
                        }
                    }
                    if (this.ch != ',') {
                        skipWhitespace();
                    }
                    if (this.ch == ',') {
                        next();
                    }
                } else {
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("illegal json, ");
                    sb2.append(info());
                    throw new JSONException(StringBuilderCache.release(sb2));
                }
            } else {
                throw new UnsupportedOperationException();
            }
        }
    }

    @Override // com.alibaba.fastjson.parser.JSONLexerBase
    public final int indexOf(char c, int i) {
        return this.text.indexOf(c, i);
    }

    public JSONScanner(char[] cArr, int i) {
        this(cArr, i, JSON.DEFAULT_PARSER_FEATURE);
    }

    @Override // com.alibaba.fastjson.parser.JSONLexerBase
    public final char[] sub_chars(int i, int i2) {
        if (ASMUtils.IS_ANDROID) {
            char[] cArr = this.sbuf;
            if (i2 < cArr.length) {
                this.text.getChars(i, i2 + i, cArr, 0);
                return this.sbuf;
            }
        }
        char[] cArr2 = new char[i2];
        this.text.getChars(i, i2 + i, cArr2, 0);
        return cArr2;
    }

    public JSONScanner(String str, int i) {
        super(i);
        this.text = str;
        this.len = str.length();
        this.bp = -1;
        next();
        if (this.ch == 65279) {
            next();
        }
    }

    @Override // com.alibaba.fastjson.parser.JSONLexerBase
    public final String subString(int i, int i2) {
        if (ASMUtils.IS_ANDROID) {
            char[] cArr = this.sbuf;
            if (i2 < cArr.length) {
                this.text.getChars(i, i + i2, cArr, 0);
                return new String(this.sbuf, 0, i2);
            }
            char[] cArr2 = new char[i2];
            this.text.getChars(i, i2 + i, cArr2, 0);
            return new String(cArr2);
        }
        return this.text.substring(i, i2 + i);
    }

    /* JADX WARN: Code restructure failed: missing block: B:56:0x00f1, code lost:
    
        r14.matchStat = r4;
     */
    /* JADX WARN: Code restructure failed: missing block: B:57:0x00f3, code lost:
    
        return null;
     */
    @Override // com.alibaba.fastjson.parser.JSONLexerBase
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.util.Collection<java.lang.String> scanFieldStringArray(char[] r15, java.lang.Class<?> r16) {
        /*
            Method dump skipped, instructions count: 389
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.alibaba.fastjson.parser.JSONScanner.scanFieldStringArray(char[], java.lang.Class):java.util.Collection");
    }

    /* JADX WARN: Code restructure failed: missing block: B:112:0x01db, code lost:
    
        if (charAt(r29.bp + 6) != '-') goto L113;
     */
    /* JADX WARN: Code restructure failed: missing block: B:113:0x01dd, code lost:
    
        r11 = false;
        r1 = 13;
        r12 = 16;
     */
    /* JADX WARN: Code restructure failed: missing block: B:44:0x00dd, code lost:
    
        if (r11 != ' ') goto L45;
     */
    /* JADX WARN: Code restructure failed: missing block: B:47:0x00f3, code lost:
    
        if (r4 != '-') goto L48;
     */
    /* JADX WARN: Removed duplicated region for block: B:274:0x0501  */
    /* JADX WARN: Removed duplicated region for block: B:280:0x0520 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:289:0x0538  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private boolean scanISO8601DateIfMatch(boolean r30, int r31) throws java.lang.NumberFormatException {
        /*
            Method dump skipped, instructions count: 1647
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.alibaba.fastjson.parser.JSONScanner.scanISO8601DateIfMatch(boolean, int):boolean");
    }

    /* JADX WARN: Removed duplicated region for block: B:118:0x019c  */
    @Override // com.alibaba.fastjson.parser.JSONLexerBase
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public int seekObjectToField(long r16, boolean r18) {
        /*
            Method dump skipped, instructions count: 808
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.alibaba.fastjson.parser.JSONScanner.seekObjectToField(long, boolean):int");
    }

    @Override // com.alibaba.fastjson.parser.JSONLexerBase
    public final void copyTo(int i, int i2, char[] cArr) {
        this.text.getChars(i, i2 + i, cArr, 0);
    }

    public JSONScanner(char[] cArr, int i, int i2) {
        this(new String(cArr, 0, i), i2);
    }

    public void setTimeZone(char c, char c2, char c3) {
        setTimeZone(c, c2, c3, '0', '0');
    }

    public static boolean charArrayCompare(String str, int i, char[] cArr) {
        int length = cArr.length;
        if (length + i > str.length()) {
            return false;
        }
        for (int i2 = 0; i2 < length; i2++) {
            if (cArr[i2] != str.charAt(i + i2)) {
                return false;
            }
        }
        return true;
    }

    @Override // com.alibaba.fastjson.parser.JSONLexerBase
    public String[] scanFieldStringArray(char[] cArr, int i, SymbolTable symbolTable) throws NumberFormatException {
        int i2;
        char cCharAt;
        String[] strArr;
        int i3 = this.bp;
        char c = this.ch;
        while (JSONLexerBase.isWhitespace(this.ch)) {
            next();
        }
        if (cArr != null) {
            this.matchStat = 0;
            if (!charArrayCompare(cArr)) {
                this.matchStat = -2;
                return null;
            }
            int length = this.bp + cArr.length;
            int i4 = length + 1;
            char cCharAt2 = this.text.charAt(length);
            while (JSONLexerBase.isWhitespace(cCharAt2)) {
                cCharAt2 = this.text.charAt(i4);
                i4++;
            }
            if (cCharAt2 == ':') {
                i2 = i4 + 1;
                cCharAt = this.text.charAt(i4);
                while (JSONLexerBase.isWhitespace(cCharAt)) {
                    cCharAt = this.text.charAt(i2);
                    i2++;
                }
            } else {
                this.matchStat = -1;
                return null;
            }
        } else {
            i2 = this.bp + 1;
            cCharAt = this.ch;
        }
        if (cCharAt == '[') {
            this.bp = i2;
            this.ch = this.text.charAt(i2);
            if (i >= 0) {
                strArr = new String[i];
            } else {
                strArr = new String[4];
            }
            int i5 = 0;
            while (true) {
                if (JSONLexerBase.isWhitespace(this.ch)) {
                    next();
                } else {
                    if (this.ch != '\"') {
                        this.bp = i3;
                        this.ch = c;
                        this.matchStat = -1;
                        return null;
                    }
                    String strScanSymbol = scanSymbol(symbolTable, '\"');
                    if (i5 == strArr.length) {
                        String[] strArr2 = new String[strArr.length + (strArr.length >> 1) + 1];
                        System.arraycopy(strArr, 0, strArr2, 0, strArr.length);
                        strArr = strArr2;
                    }
                    int i6 = i5 + 1;
                    strArr[i5] = strScanSymbol;
                    while (JSONLexerBase.isWhitespace(this.ch)) {
                        next();
                    }
                    if (this.ch == ',') {
                        next();
                        i5 = i6;
                    } else {
                        if (strArr.length != i6) {
                            String[] strArr3 = new String[i6];
                            System.arraycopy(strArr, 0, strArr3, 0, i6);
                            strArr = strArr3;
                        }
                        while (JSONLexerBase.isWhitespace(this.ch)) {
                            next();
                        }
                        if (this.ch == ']') {
                            next();
                            return strArr;
                        }
                        this.bp = i3;
                        this.ch = c;
                        this.matchStat = -1;
                        return null;
                    }
                }
            }
        } else {
            if (cCharAt == 'n' && this.text.startsWith("ull", this.bp + 1)) {
                int i7 = this.bp + 4;
                this.bp = i7;
                this.ch = this.text.charAt(i7);
                return null;
            }
            this.matchStat = -1;
            return null;
        }
    }

    @Override // com.alibaba.fastjson.parser.JSONLexerBase
    public final String addSymbol(int i, int i2, int i3, SymbolTable symbolTable) {
        return symbolTable.addSymbol(this.text, i, i2, i3);
    }

    @Override // com.alibaba.fastjson.parser.JSONLexerBase
    public final void arrayCopy(int i, char[] cArr, int i2, int i3) {
        this.text.getChars(i, i3 + i, cArr, i2);
    }

    public void setTimeZone(char c, char c2, char c3, char c4, char c5) {
        int i = ((((c2 - '0') * 10) + (c3 - '0')) * 3600 * 1000) + ((((c4 - '0') * 10) + (c5 - '0')) * 60 * 1000);
        if (c == '-') {
            i = -i;
        }
        if (this.calendar.getTimeZone().getRawOffset() != i) {
            String[] availableIDs = TimeZone.getAvailableIDs(i);
            if (availableIDs.length > 0) {
                this.calendar.setTimeZone(TimeZone.getTimeZone(availableIDs[0]));
            }
        }
    }

    public void setTime(char c, char c2, char c3, char c4, char c5, char c6) {
        this.calendar.set(11, ((c - '0') * 10) + (c2 - '0'));
        this.calendar.set(12, ((c3 - '0') * 10) + (c4 - '0'));
        this.calendar.set(13, ((c5 - '0') * 10) + (c6 - '0'));
    }

    private void setCalendar(char c, char c2, char c3, char c4, char c5, char c6, char c7, char c8) {
        Calendar calendar = Calendar.getInstance(this.timeZone, this.locale);
        this.calendar = calendar;
        calendar.set(1, ((c - '0') * 1000) + ((c2 - '0') * 100) + ((c3 - '0') * 10) + (c4 - '0'));
        this.calendar.set(2, (((c5 - '0') * 10) + (c6 - '0')) - 1);
        this.calendar.set(5, ((c7 - '0') * 10) + (c8 - '0'));
    }
}
