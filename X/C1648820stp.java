package X;

import Y.AConsumerS119S0100000_32;
import android.content.Context;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.android.live.core.utils.StateMachine;
import com.bytedance.android.livesdk.gift.model.IGift;
import com.bytedance.android.livesdk.gift.model.IGiftPage;
import com.bytedance.android.livesdk.gift.model.ISendGiftResult;
import com.bytedance.android.livesdk.gift.platform.business.dialog.ui.panel.AbsPanel;
import com.bytedance.android.livesdk.gift.platform.business.dialog.v2.viewmodel.AbsGiftStateMachineViewModel;
import com.bytedance.android.livesdk.gift.platform.business.dialog.v2.viewmodel.GiftStateMachineConfig;
import com.bytedance.android.livesdk.gift.platform.core.scope.GiftScope;
import com.bytedance.android.livesdk.gift.platform.format.FormatGiftPanelScope;
import com.bytedance.android.livesdk.gift.platform.format.service.FormatGiftListService;
import com.bytedance.android.livesdk.gift.platform.format.service.FormatSendGiftService;
import com.bytedance.android.scope.ScopeManager;
import com.ss.android.ugc.aweme.lego.experiment.ReportExperiment;
import io.reactivex.Observable;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS356S0000000_4;
import kotlin.jvm.internal.AFLambdaS390S0000000_32;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0stp, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1648820stp extends AbsGiftStateMachineViewModel implements C07VH {
    public final Context e;
    public final CompositeDisposable f;

    @Override // X.C07VH
    public final void onStart() {
    }

    @Override // X.C07VH
    public final void onStop() {
        LIZ();
        this.f.dispose();
        this.f.clear();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public C1648820stp(Context context) {
        super((LifecycleOwner) context);
        Intrinsics.checkNotNullParameter(context, "context");
        this.e = context;
        this.f = new CompositeDisposable();
    }

    @Override // com.bytedance.android.livesdk.gift.platform.business.dialog.v2.viewmodel.AbsGiftStateMachineViewModel
    public final void LIZJ(final GiftStateMachineConfig.Event event) {
        Object objLJFF;
        Object objLJFF2;
        final long toUserId;
        StateMachine<AbstractC1652650t00, GiftStateMachineConfig.Event, AbstractC1648580stR> stateMachine;
        Intrinsics.checkNotNullParameter(event, "event");
        if (event instanceof C1648870stu) {
            C1648870stu c1648870stu = (C1648870stu) event;
            long jLIZJ = c1648870stu.LIZIZ.LIZJ();
            AbsPanel<?> absPanel = c1648870stu.LIZIZ;
            boolean z = absPanel.LJII instanceof IGift;
            boolean z2 = c1648870stu.LJI;
            AbsPanel.GiftPanelIconSource giftPanelIconSource = absPanel.LJFF;
            Intrinsics.checkNotNullExpressionValue(giftPanelIconSource, "getGiftPanelIconSource(...)");
            AbsPanel<?> absPanel2 = c1648870stu.LIZIZ;
            C1645650soi.LJJIIJZLJL(jLIZJ, z, z2, giftPanelIconSource, absPanel2.LIZJ, absPanel2.LIZIZ, C1648520stL.LJIIL());
            FormatGiftPanelScope formatGiftPanelScope = C1649130suK.LIZ;
            Object objLJFF3 = null;
            if (formatGiftPanelScope != null) {
                ScopeManager.LIZ.getClass();
                objLJFF = ScopeManager.LJFF(formatGiftPanelScope, C1648380st7.class);
            } else {
                objLJFF = null;
            }
            C1648380st7 c1648380st7 = (C1648380st7) objLJFF;
            if (c1648380st7 != null && (stateMachine = c1648380st7.g) != null) {
                stateMachine.transition(event, null);
            }
            GiftScope giftScopeLIZ = C1650630swk.LIZ();
            if (giftScopeLIZ != null) {
                ScopeManager.LIZ.getClass();
                objLJFF2 = ScopeManager.LJFF(giftScopeLIZ, InterfaceC1648460stF.class);
            } else {
                objLJFF2 = null;
            }
            InterfaceC1648460stF interfaceC1648460stF = (InterfaceC1648460stF) objLJFF2;
            if (interfaceC1648460stF != null) {
                toUserId = interfaceC1648460stF.getToUserId();
            } else {
                toUserId = 0;
            }
            GiftScope giftScopeLIZ2 = C1650630swk.LIZ();
            if (giftScopeLIZ2 != null) {
                ScopeManager.LIZ.getClass();
                objLJFF3 = ScopeManager.LJFF(giftScopeLIZ2, FormatGiftListService.class);
            }
            FormatGiftListService formatGiftListService = (FormatGiftListService) objLJFF3;
            if (formatGiftListService != null) {
                formatGiftListService.LIZ(new AbstractC1639400sed() { // from class: X.0sts
                    @Override // X.AbstractC1639400sed
                    public final void LIZ() {
                        Disposable disposableSubscribe;
                        C1648820stp c1648820stp = this;
                        Observable<ISendGiftResult> observableLJIILLIIL = ((InterfaceC1418210mts) C1486800ogV.LIZ(InterfaceC1418210mts.class)).LJIILLIIL(this.e, ((C1648870stu) event).LIZIZ.LIZJ(), 1, String.valueOf(toUserId), 0, "", "", 0, "", null);
                        c1648820stp.getClass();
                        if (observableLJIILLIIL != null && (disposableSubscribe = observableLJIILLIIL.subscribe(new AConsumerS119S0100000_32((Function1) AFLambdaS390S0000000_32.get$arr$(199), ReportExperiment.MASK_REPORT), new AConsumerS119S0100000_32((Function1) AFLambdaS356S0000000_4.get$arr$(88), ReportExperiment.MASK_REPORT))) != null) {
                            c1648820stp.f.add(disposableSubscribe);
                        }
                    }

                    @Override // X.AbstractC1639400sed
                    public final void LIZIZ(List<IGiftPage> list) {
                        Observable<ISendGiftResult> observableLJIIIZ;
                        Disposable disposableSubscribe;
                        if (list != null) {
                            GiftStateMachineConfig.Event event2 = event;
                            C1648820stp c1648820stp = this;
                            long j = toUserId;
                            Iterator<T> it = list.iterator();
                            while (it.hasNext()) {
                                List<IGift> gifts = ((IGiftPage) it.next()).getGifts();
                                if (gifts != null) {
                                    for (IGift iGift : gifts) {
                                        if (iGift.getId() == ((C1648870stu) event2).LIZIZ.LIZJ() && (observableLJIIIZ = ((FormatSendGiftService) C1486800ogV.LIZ(FormatSendGiftService.class)).LJIIIZ(c1648820stp.e, new C1645280so7(iGift.getId(), iGift.getDiamondCount(), 1, String.valueOf(j), "", "", 0, "", null))) != null && (disposableSubscribe = observableLJIIIZ.subscribe(new AConsumerS119S0100000_32((Function1) AFLambdaS390S0000000_32.get$arr$(199), ReportExperiment.MASK_REPORT), new AConsumerS119S0100000_32((Function1) AFLambdaS356S0000000_4.get$arr$(88), ReportExperiment.MASK_REPORT))) != null) {
                                            c1648820stp.f.add(disposableSubscribe);
                                        }
                                    }
                                }
                            }
                        }
                    }
                });
            }
        }
    }
}
