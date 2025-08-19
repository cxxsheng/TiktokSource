package X;

import Y.AConsumerS112S0100000_25;
import Y.AObjectS504S0100000_25;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.JsonObject;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.utils.ThreadUtils;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.pendant.IPendant;
import com.ss.android.ugc.pendant.IVideoPendant;
import com.ss.android.ugc.pendant.config.PendantType;
import com.ss.android.ugc.pendant.pipeline.DoneReadAwardType;
import com.ss.android.ugc.pendant_base.impl.PendantFactoryImpl;
import com.ss.android.ugc.pendant_base.presenter.BasePendantPresenter;
import com.ss.android.ugc.pendant_base.presenter.TopViewPresenter;
import com.ss.android.ugc.pendant_base.watch_video_task.WatchVideoTaskComponent$submitTask$1;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.schedulers.Schedulers;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS498S0200000_25;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0fOZ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1129720fOZ extends C1129760fOd implements InterfaceC1129480fOB, InterfaceC1129700fOX {
    public final List<InterfaceC1129700fOX> b = new ArrayList();

    @Override // X.InterfaceC1129480fOB
    public final void LJI(WatchVideoTaskComponent$submitTask$1 watchVideoTaskComponent$submitTask$1, JsonObject jsonObject) {
    }

    @Override // X.InterfaceC1129480fOB
    public final void LIZ() {
        C1138670fd0.LIZ.watchAdTaskDone("").observeOn(AndroidSchedulers.mainThread()).subscribeOn(Schedulers.io()).subscribe(new AConsumerS112S0100000_25((Function1) new ALambdaS498S0200000_25(this, (InterfaceC1129700fOX) null, 79), 162), new AConsumerS112S0100000_25((Function1) new ALambdaS498S0200000_25(this, (InterfaceC1129700fOX) null, 80), 162));
    }

    @Override // X.InterfaceC1129480fOB
    public final void LJIJJLI(InterfaceC1129700fOX listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        ((ArrayList) this.b).add(listener);
    }

    @Override // X.InterfaceC1129480fOB
    public final void LIZLLL(DoneReadAwardType awardType, JsonObject jsonObject) {
        Intrinsics.checkNotNullParameter(awardType, "awardType");
    }

    public final void LJJIFFI(Throwable t2, InterfaceC1129700fOX interfaceC1129700fOX) {
        Intrinsics.checkNotNullParameter(t2, "t");
        Iterator it = ((ArrayList) this.b).iterator();
        while (it.hasNext()) {
            ((InterfaceC1129700fOX) it.next()).LLLLJ(t2, DoneReadAwardType.NORMAL);
        }
        if (interfaceC1129700fOX != null) {
            ((ArrayList) this.b).remove(interfaceC1129700fOX);
        }
    }

    @Override // X.InterfaceC1129700fOX
    public final void LLLLJ(Throwable t2, DoneReadAwardType awardType) {
        InterfaceC1128660fMr interfaceC1128660fMr;
        TopViewPresenter topViewPresenter;
        BasePendantPresenter basePendantPresenterLJJI;
        C1129430fO6 c1129430fO6B;
        InterfaceC1128650fMq interfaceC1128650fMq;
        InterfaceC1129700fOX interfaceC1129700fOX;
        Intrinsics.checkNotNullParameter(t2, "t");
        Intrinsics.checkNotNullParameter(awardType, "awardType");
        IPendant iPendantLJJI = LJJI();
        InterfaceC1130900fQT topView = null;
        if ((iPendantLJJI instanceof InterfaceC1129700fOX) && (interfaceC1129700fOX = (InterfaceC1129700fOX) iPendantLJJI) != null) {
            interfaceC1129700fOX.LLLLJ(t2, DoneReadAwardType.NORMAL);
        }
        BasePendantPresenter basePendantPresenterLJJI2 = LJJI();
        if (basePendantPresenterLJJI2 != null) {
            topView = basePendantPresenterLJJI2.getTopView();
        }
        if ((topView instanceof InterfaceC1128660fMr) && (interfaceC1128660fMr = (InterfaceC1128660fMr) topView) != null) {
            BasePendantPresenter basePendantPresenterLJJI3 = LJJI();
            if ((basePendantPresenterLJJI3 instanceof TopViewPresenter) && (topViewPresenter = (TopViewPresenter) basePendantPresenterLJJI3) != null && (basePendantPresenterLJJI = LJJI()) != null && (c1129430fO6B = basePendantPresenterLJJI.b()) != null && (interfaceC1128650fMq = c1129430fO6B.LJ) != null) {
                String strLJFF = C817760Vvn.LJFF(R.string.__res_0x7f116b3c);
                Intrinsics.checkNotNullExpressionValue(strLJFF, "getString(...)");
                interfaceC1128650fMq.LJIJI(new C1129790fOg(true, true, null, strLJFF, new C1129690fOW(0), null, 153), interfaceC1128660fMr, new AObjectS504S0100000_25(topViewPresenter, 4));
            }
        }
    }

    @Override // X.InterfaceC1129700fOX
    public final void LLLLLL(Object response, DoneReadAwardType awardType) {
        final TopViewPresenter topViewPresenter;
        InterfaceC1128660fMr interfaceC1128660fMr;
        ViewOnClickListenerC1129930fOu viewOnClickListenerC1129930fOu;
        C1129430fO6 c1129430fO6B;
        InterfaceC1128650fMq interfaceC1128650fMq;
        Intrinsics.checkNotNullParameter(response, "response");
        Intrinsics.checkNotNullParameter(awardType, "awardType");
        BasePendantPresenter basePendantPresenterLJJI = LJJI();
        PendantType pendantType = null;
        if ((basePendantPresenterLJJI instanceof TopViewPresenter) && (topViewPresenter = (TopViewPresenter) basePendantPresenterLJJI) != null) {
            topViewPresenter.LLLLLL(response, DoneReadAwardType.NORMAL);
            C1129750fOc c1129750fOc = (C1129750fOc) response;
            if (c1129750fOc.LIZ() <= 0) {
                return;
            }
            final C1130850fQO c1130850fQO = topViewPresenter.p.LIZ;
            InterfaceC1130900fQT topView = topViewPresenter.getTopView();
            if ((topView instanceof InterfaceC1128660fMr) && (interfaceC1128660fMr = (InterfaceC1128660fMr) topView) != null) {
                if (c1130850fQO != null) {
                    pendantType = c1130850fQO.LIZ;
                }
                if (pendantType != PendantType.TOPVIEW || c1130850fQO.LJIILLIIL != 2) {
                    if ((interfaceC1128660fMr instanceof ViewOnClickListenerC1129930fOu) && (viewOnClickListenerC1129930fOu = (ViewOnClickListenerC1129930fOu) interfaceC1128660fMr) != null) {
                        C1132700fTN c1132700fTN = viewOnClickListenerC1129930fOu.G;
                        UIUtils.setViewVisibility(c1132700fTN.LLLFF(), 8);
                        UIUtils.setViewVisibility(c1132700fTN.a.a(R.id.w5s), 8);
                    } else {
                        return;
                    }
                }
                StringBuilder sb = StringBuilderCache.get();
                sb.append('+');
                sb.append(c1129750fOc.LIZ());
                String strRelease = StringBuilderCache.release(sb);
                BasePendantPresenter basePendantPresenterLJJI2 = LJJI();
                if (basePendantPresenterLJJI2 != null && (c1129430fO6B = basePendantPresenterLJJI2.b()) != null && (interfaceC1128650fMq = c1129430fO6B.LJ) != null) {
                    interfaceC1128650fMq.LJIJI(new C1129790fOg(true, false, null, strRelease, new C1129690fOW(0), null, 157), interfaceC1128660fMr, new Function0<Unit>() { // from class: X.0fOa
                        @Override // kotlin.jvm.functions.Function0
                        public final Unit invoke() {
                            PendantType pendantType2;
                            C1129720fOZ c1129720fOZ = this.a;
                            C1130850fQO c1130850fQO2 = c1130850fQO;
                            c1129720fOZ.getClass();
                            if (c1130850fQO2 != null) {
                                pendantType2 = c1130850fQO2.LIZ;
                            } else {
                                pendantType2 = null;
                            }
                            if (pendantType2 == PendantType.TOPVIEW && c1130850fQO2.LJIILLIIL == 2) {
                                final C1129720fOZ c1129720fOZ2 = this.a;
                                final TopViewPresenter topViewPresenter2 = topViewPresenter;
                                ThreadUtils.LIZJ(2000L, new Runnable() { // from class: X.0fOb
                                    public CallbackRunnable _d_p;

                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        C1129720fOZ c1129720fOZ3 = c1129720fOZ2;
                                        TopViewPresenter topViewPresenter3 = topViewPresenter2;
                                        c1129720fOZ3.getClass();
                                        if (topViewPresenter3 != null) {
                                            topViewPresenter3.hidePendant(false, false);
                                        }
                                        IVideoPendant iVideoPendantLIZIZ = PendantFactoryImpl.LJII().LIZIZ();
                                        if (iVideoPendantLIZIZ != null) {
                                            iVideoPendantLIZIZ.showPendant(false, false);
                                        }
                                        int i = C1131490fRQ.LIZ;
                                        C1131490fRQ.LJ = false;
                                    }
                                });
                            } else {
                                C1129720fOZ c1129720fOZ3 = this.a;
                                TopViewPresenter topViewPresenter3 = topViewPresenter;
                                c1129720fOZ3.getClass();
                                if (topViewPresenter3 != null) {
                                    topViewPresenter3.hidePendant(false, false);
                                }
                                IVideoPendant iVideoPendantLIZIZ = PendantFactoryImpl.LJII().LIZIZ();
                                if (iVideoPendantLIZIZ != null) {
                                    iVideoPendantLIZIZ.showPendant(false, false);
                                }
                                int i = C1131490fRQ.LIZ;
                                C1131490fRQ.LJ = false;
                            }
                            return Unit.INSTANCE;
                        }
                    });
                }
            }
        }
    }
}
