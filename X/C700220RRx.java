package X;

import androidx.lifecycle.LifecycleOwner;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.aweme.lego.experiment.PageSessionHandleDelay;
import com.ss.android.ugc.aweme.sticker.dispatcher.request.RequestSource;
import com.ss.android.ugc.aweme.sticker.presenter.handler.StickerHandlerPriority;
import com.ss.android.ugc.aweme.sticker.presenter.handler.session.StickerHandleResponse;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0RRx, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C700220RRx implements InterfaceC700170RRs {
    public final LifecycleOwner a;
    public final InterfaceC700130RRo b;
    public final InterfaceC700230RRy c;
    public final Function1<Effect, Unit> d;
    public final HandlerC285110Azi e;
    public Effect f;

    @Override // X.InterfaceC700170RRs
    public final int getPriority() {
        return StickerHandlerPriority.NOTICE_STICKER_PRIORITY.getPriority();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v27, types: [X.0RS2] */
    /* JADX WARN: Type inference failed for: r1v4, types: [X.0RRz] */
    @Override // X.InterfaceC700170RRs
    public final StickerHandleResponse LJJIJLIJ(final C0RFV chain, final C0R8K session) {
        Intrinsics.checkNotNullParameter(session, "session");
        Intrinsics.checkNotNullParameter(chain, "chain");
        this.b.LJIIZILJ();
        boolean z = session instanceof C700330RSi;
        if (z) {
            C700330RSi c700330RSi = (C700330RSi) session;
            if (c700330RSi.LIZJ != RequestSource.RECOVER) {
                Effect effect = c700330RSi.LIZ;
                if (effect != null && !Intrinsics.areEqual(effect, this.f) && !C0RQX.LJJIIJZLJL(effect)) {
                    this.f = effect;
                    QmiHandler.removeCallbacksAndMessages2(this.e, null);
                    this.c.hideNotice();
                    if (!C0RS1.LIZ(effect)) {
                        return chain.LIZ(session);
                    }
                    this.d.invoke(effect);
                    this.c.hide();
                    this.c.go(effect, new C0RS5() { // from class: X.0RRz
                        @Override // X.C0RS5
                        public final void LIZ() {
                            final C700220RRx c700220RRx = this.LIZ;
                            HandlerC285110Azi handlerC285110Azi = c700220RRx.e;
                            final C0RFV c0rfv = chain;
                            final C0R8K c0r8k = session;
                            handlerC285110Azi.postDelayed(new Runnable() { // from class: X.0RS0
                                public CallbackRunnable _d_p;

                                @Override // java.lang.Runnable
                                public final void run() {
                                    c700220RRx.c.hideNotice();
                                    c0rfv.LIZ(c0r8k);
                                }
                            }, PageSessionHandleDelay.DEFAULT);
                        }
                    }, new C0RS5() { // from class: X.0RS2
                        @Override // X.C0RS5
                        public final void LIZ() {
                            chain.LIZ(session);
                        }
                    });
                    return new StickerHandleResponse(-1);
                }
                return chain.LIZ(session);
            }
        }
        boolean z2 = session instanceof C700320RSh;
        if (z2 || (z && ((C700330RSi) session).LIZJ == RequestSource.RECOVER)) {
            QmiHandler.removeCallbacksAndMessages2(this.e, null);
            this.c.hideNotice();
            this.c.hide();
            if (!z2 ? !(!z || ((C700330RSi) session).LIZJ != RequestSource.UI_CLICK) : ((C700320RSh) session).LIZJ == RequestSource.UI_CLICK) {
                this.c.PU0();
            }
            this.f = null;
        }
        return chain.LIZ(session);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C700220RRx(LifecycleOwner owner, InterfaceC700130RRo stickerDataManager, InterfaceC700230RRy actualNotice, Function1<? super Effect, Unit> doOnShowNotice) {
        Intrinsics.checkNotNullParameter(owner, "owner");
        Intrinsics.checkNotNullParameter(stickerDataManager, "stickerDataManager");
        Intrinsics.checkNotNullParameter(actualNotice, "actualNotice");
        Intrinsics.checkNotNullParameter(doOnShowNotice, "doOnShowNotice");
        this.a = owner;
        this.b = stickerDataManager;
        this.c = actualNotice;
        this.d = doOnShowNotice;
        HandlerC285110Azi handlerC285110Azi = new HandlerC285110Azi(owner);
        QmiHandler.setName2(handlerC285110Azi, "StickerNoticeHandler_<init>_handler");
        this.e = handlerC285110Azi;
    }
}
