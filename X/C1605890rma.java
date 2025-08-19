package X;

import com.bytedance.android.livesdk.message.model.PrizeNoticeMessage;
import com.bytedance.android.livesdk.revenue.player.TextRenderUtils;
import io.reactivex.disposables.CompositeDisposable;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.ALambdaS916S0100000_32;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0rma, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1605890rma implements C07VH, InterfaceC1605850rmW {
    @Override // X.C07VH
    public final void onStart() {
    }

    @Override // X.C07VH
    public final void onStop() {
    }

    @Override // X.InterfaceC1605850rmW
    public final TextRenderUtils Jf1(C1605840rmV deps) {
        Intrinsics.checkNotNullParameter(deps, "deps");
        return new TextRenderUtils(deps);
    }

    @Override // X.InterfaceC1605850rmW
    public final CompositeDisposable a30(long j, final C1605880rmZ config, InterfaceC1628180sMX messageManager) {
        Intrinsics.checkNotNullParameter(config, "config");
        Intrinsics.checkNotNullParameter(messageManager, "messageManager");
        PrizeNoticeMessage prizeNoticeMessage = new PrizeNoticeMessage();
        prizeNoticeMessage.setAssetId(j);
        prizeNoticeMessage.maskSrcList = config.LIZIZ;
        prizeNoticeMessage.isTopEffectSamePlayer = Boolean.FALSE;
        prizeNoticeMessage.elementClickListener = new ALambdaS916S0100000_32(config, 949);
        prizeNoticeMessage.setVideoCallback(new InterfaceC1626680sK7() { // from class: X.0rmb
            public int LIZ;
            public int LIZIZ;

            @Override // X.InterfaceC1626680sK7
            public final void LIZ() {
                config.LIZLLL.onStart();
            }

            @Override // X.InterfaceC1626680sK7
            public final void LIZLLL() {
                config.LIZLLL.onStop();
            }

            @Override // X.InterfaceC1626680sK7
            public final void onError(Throwable th) {
                config.LIZLLL.LIZ(th);
            }

            @Override // X.InterfaceC1626680sK7
            public final void LIZJ(C1604210rjs geometry) {
                Intrinsics.checkNotNullParameter(geometry, "geometry");
                AbstractC1605940rmf abstractC1605940rmfLIZIZ = config.LIZLLL.LIZIZ(this.LIZ, this.LIZIZ);
                if (abstractC1605940rmfLIZIZ instanceof C1605950rmg) {
                    geometry.LIZJ = 0;
                    geometry.LIZLLL = 0;
                    geometry.LIZ = C1621630sBy.LJJI();
                    geometry.LIZIZ = C1621630sBy.LJIL() - C1621630sBy.LJJII();
                    return;
                }
                if (abstractC1605940rmfLIZIZ instanceof C1605920rmd) {
                    C1605920rmd c1605920rmd = (C1605920rmd) abstractC1605940rmfLIZIZ;
                    geometry.LIZJ = c1605920rmd.LIZ;
                    geometry.LIZLLL = c1605920rmd.LIZIZ;
                    geometry.LIZ = c1605920rmd.LIZJ;
                    geometry.LIZIZ = c1605920rmd.LIZLLL;
                    return;
                }
                throw new NoWhenBranchMatchedException();
            }

            @Override // X.InterfaceC1626680sK7
            public final void LIZIZ(int i, int i2) {
                this.LIZ = i;
                this.LIZIZ = i2;
                config.LIZLLL.onLoad();
            }
        });
        CompositeDisposable compositeDisposable = new CompositeDisposable();
        prizeNoticeMessage.playDisposable = compositeDisposable;
        messageManager.insertMessage(prizeNoticeMessage, true);
        return compositeDisposable;
    }
}
