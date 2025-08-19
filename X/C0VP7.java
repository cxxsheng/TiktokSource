package X;

import com.ss.android.TTAccountConfig;
import com.ss.android.account.TTAccountInit;

/* renamed from: X.0VP7, reason: invalid class name */
/* loaded from: classes13.dex */
public final class C0VP7 extends C0VP8 {
    public static final C0VP7 LIZ = new C0VP7();

    @Override // X.C0VP8
    public final boolean LIZ(int i) {
        C0VP8 c0vp8LJFF;
        TTAccountConfig tTAccountConfig = TTAccountInit.LIZIZ;
        if (tTAccountConfig != null && (c0vp8LJFF = tTAccountConfig.LJFF()) != null) {
            return c0vp8LJFF.LIZ(i);
        }
        return true;
    }

    @Override // X.C0VP8
    public final boolean LIZLLL(C07LF c07lf) {
        C0VP8 c0vp8LJFF;
        TTAccountConfig tTAccountConfig = TTAccountInit.LIZIZ;
        if (tTAccountConfig != null && (c0vp8LJFF = tTAccountConfig.LJFF()) != null) {
            return c0vp8LJFF.LIZLLL(c07lf);
        }
        return super.LIZLLL(c07lf);
    }

    @Override // X.C0VP8
    public final boolean LIZJ(String str, String str2) {
        C0VP8 c0vp8LJFF;
        TTAccountConfig tTAccountConfig = TTAccountInit.LIZIZ;
        if (tTAccountConfig != null && (c0vp8LJFF = tTAccountConfig.LJFF()) != null) {
            return c0vp8LJFF.LIZJ(str, str2);
        }
        return false;
    }
}
