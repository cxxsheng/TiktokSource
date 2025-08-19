package X;

/* renamed from: X.1FyU, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes47.dex */
public class C2328471FyU {
    public final void LIZ(String str, StringBuilder sb) {
        if (str.charAt(0) == '\\') {
            sb.append((CharSequence) str, 1, str.length());
        } else {
            sb.append(C0HR0.LIZ(str));
        }
    }
}
