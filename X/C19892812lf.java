package X;

import com.ss.android.ugc.aweme.player.PlayerHelper;

/* renamed from: X.12lf, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes36.dex */
public final class C19892812lf extends AbstractC19892712le {
    public static final C19892812lf LJI = new C19892812lf();

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C19892812lf() {
        super("scroll", ((Boolean) PlayerHelper.LJII.getValue()).booleanValue(), true, 1);
        PlayerHelper.LIZ.getClass();
    }

    @Override // X.AbstractC19892712le
    public final boolean LIZ() {
        if (C787870Uog.LJ == 0) {
            return false;
        }
        int i = C787870Uog.LJFF;
        if (i > -1) {
            if (i != 1) {
                return false;
            }
            return true;
        }
        return super.LIZ();
    }

    @Override // X.AbstractC19892712le
    public final boolean LIZIZ() {
        PlayerHelper.LIZ.getClass();
        return ((Boolean) PlayerHelper.LJIIJ.getValue()).booleanValue();
    }
}
