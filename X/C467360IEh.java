package X;

import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0IEh, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C467360IEh {
    public static final /* synthetic */ int LIZ = 0;

    public static String LIZ(String str) {
        if (str == null) {
            return "";
        }
        char[] charArray = str.toCharArray();
        Intrinsics.checkNotNullExpressionValue(charArray, "toCharArray(...)");
        StringBuffer stringBuffer = new StringBuffer();
        for (char c : charArray) {
            String hexString = Integer.toHexString(c);
            stringBuffer.append("\\u");
            if (hexString.length() < 4) {
                String strSubstring = "0000".substring(hexString.length(), 4);
                Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
                stringBuffer.append(strSubstring);
            }
            stringBuffer.append(hexString);
        }
        String string = stringBuffer.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        return string;
    }
}
