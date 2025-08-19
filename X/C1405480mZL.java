package X;

import com.ss.android.ugc.aweme.setting.UserPublishActiveness;
import java.util.ArrayList;
import java.util.List;

/* renamed from: X.0mZL, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes24.dex */
public final class C1405480mZL<R, T> extends C1405470mZK<T> {
    public final int LJIIIZ;
    public final boolean LJIIJ;
    public final boolean LJIIJJI;
    public final C1405590mZW<T> LJIIL;
    public final List<InterfaceC1405560mZT<R>> LJIILIIL;
    public final List<InterfaceC1405900ma1<T>> LJIILJJIL;
    public C1405370mZA LJIILL;

    public /* synthetic */ C1405480mZL(int i, C1405590mZW c1405590mZW, int i2) {
        this((i2 & 1) != 0 ? UserPublishActiveness.INVALID_VALUE : i, false, false, (i2 & 8) != 0 ? null : c1405590mZW);
    }

    public C1405480mZL(int i, boolean z, boolean z2, C1405590mZW<T> c1405590mZW) {
        this.LJIIIZ = i;
        this.LJIIJ = z;
        this.LJIIJJI = z2;
        this.LJIIL = c1405590mZW;
        this.LJ = c1405590mZW;
        this.LJIILIIL = new ArrayList();
        this.LJIILJJIL = new ArrayList();
        this.LJIILL = new C1405370mZA(null, null, null, null, null, null, null, null, null, 16383);
    }
}
