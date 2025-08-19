package X;

/* renamed from: X.0XVN, reason: invalid class name */
/* loaded from: classes14.dex */
public final class C0XVN {
    public static void LIZ(int i, float f, C0XVK c0xvk, C1CI9 c1ci9, C1CI9 c1ci92) {
        if (i >= 0) {
            if (1 - f < 0.75d) {
                if (c0xvk != null) {
                    c0xvk.setIconByAnimatedDrawable(c1ci9);
                }
            } else {
                if (c0xvk == null) {
                    return;
                }
                c0xvk.setIconByAnimatedDrawable(c1ci92);
            }
        }
    }
}
