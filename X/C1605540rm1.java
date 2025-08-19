package X;

import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.memoryx.StringBuilderCache;

/* renamed from: X.0rm1, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1605540rm1 implements InterfaceC1605570rm4 {
    public final /* synthetic */ InterfaceC1605390rlm LIZ;
    public final /* synthetic */ InterfaceC1605570rm4 LIZIZ;
    public final /* synthetic */ InterfaceC1605390rlm LIZJ;

    @Override // X.InterfaceC1605570rm4
    public final void LIZ() {
        C1605160rlP c1605160rlPLIZJ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onExitStart：");
        InterfaceC1605390rlm interfaceC1605390rlm = this.LIZ;
        if (interfaceC1605390rlm != null) {
            c1605160rlPLIZJ = C1605310rle.LIZJ(interfaceC1605390rlm);
        } else {
            c1605160rlPLIZJ = null;
        }
        sb.append(c1605160rlPLIZJ);
        ALogger.d("CarouselAnimController", StringBuilderCache.release(sb));
        this.LIZIZ.LIZ();
    }

    @Override // X.InterfaceC1605570rm4
    public final void LIZIZ() {
        C1605160rlP c1605160rlPLIZJ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onExitEnd：");
        InterfaceC1605390rlm interfaceC1605390rlm = this.LIZ;
        if (interfaceC1605390rlm != null) {
            c1605160rlPLIZJ = C1605310rle.LIZJ(interfaceC1605390rlm);
        } else {
            c1605160rlPLIZJ = null;
        }
        sb.append(c1605160rlPLIZJ);
        ALogger.d("CarouselAnimController", StringBuilderCache.release(sb));
        this.LIZIZ.LIZIZ();
    }

    @Override // X.InterfaceC1605570rm4
    public final void onEnterEnd() {
        C1605160rlP c1605160rlPLIZJ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onEnterEnd：");
        InterfaceC1605390rlm interfaceC1605390rlm = this.LIZJ;
        if (interfaceC1605390rlm != null) {
            c1605160rlPLIZJ = C1605310rle.LIZJ(interfaceC1605390rlm);
        } else {
            c1605160rlPLIZJ = null;
        }
        sb.append(c1605160rlPLIZJ);
        ALogger.d("CarouselAnimController", StringBuilderCache.release(sb));
        this.LIZIZ.onEnterEnd();
    }

    @Override // X.InterfaceC1605570rm4
    public final void onEnterStart() {
        C1605160rlP c1605160rlPLIZJ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onEnterStart：");
        InterfaceC1605390rlm interfaceC1605390rlm = this.LIZJ;
        if (interfaceC1605390rlm != null) {
            c1605160rlPLIZJ = C1605310rle.LIZJ(interfaceC1605390rlm);
        } else {
            c1605160rlPLIZJ = null;
        }
        sb.append(c1605160rlPLIZJ);
        ALogger.d("CarouselAnimController", StringBuilderCache.release(sb));
        this.LIZIZ.onEnterStart();
    }

    public C1605540rm1(InterfaceC1605390rlm interfaceC1605390rlm, InterfaceC1605390rlm interfaceC1605390rlm2, C1605410rlo c1605410rlo) {
        this.LIZ = interfaceC1605390rlm;
        this.LIZIZ = c1605410rlo;
        this.LIZJ = interfaceC1605390rlm2;
    }
}
