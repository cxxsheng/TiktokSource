package X;

import com.ss.android.ugc.aweme.feed.model.Aweme;

/* renamed from: X.0tk8, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes28.dex */
public final class C1681250tk8 extends C1681230tk6 {
    @Override // X.C1681230tk6
    public final boolean Zk1(Aweme aweme) {
        C1691500u0f c1691500u0f = C1691500u0f.LIZIZ;
        if (c1691500u0f.LJIILIIL(aweme)) {
            if (!c1691500u0f.LJIIIZ(aweme) && !C1694520u5X.LIZIZ.LJI(aweme)) {
                return false;
            }
        } else {
            C1694520u5X c1694520u5X = C1694520u5X.LIZIZ;
            if (c1694520u5X.LJIIJJI(aweme)) {
                if (!c1694520u5X.LJI(aweme)) {
                    if (aweme != null && !C1693080u3D.LIZJ(aweme)) {
                        return true;
                    }
                    return false;
                }
            } else {
                C1692490u2G c1692490u2G = C1692490u2G.LIZIZ;
                if (c1692490u2G.LJIIIZ(aweme)) {
                    return c1692490u2G.LJIIIIZZ(aweme);
                }
                return false;
            }
        }
        return true;
    }
}
