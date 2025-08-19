package X;

import Y.AConsumerS117S0100000_30;
import Y.AObjectS321S0100000_30;
import Y.ARunnableS366S0100000_30;
import com.bytedance.android.live.core.utils.GlobalHandler;
import com.bytedance.android.live.core.utils.rxutils.RxUtilKt;
import com.bytedance.android.live.recharge.IRechargeService;
import com.bytedance.android.livesdk.message.model.IDiamondScoreMessage;
import com.bytedance.android.livesdkapi.depend.message.MessageType;
import com.bytedance.ies.im.core.exp.ImSdkSlowDbOpCostLimitSettings;
import io.reactivex.Flowable;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.functions.Predicate;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.properties.ReadOnlyProperty;
import kotlin.reflect.KProperty;

/* renamed from: X.0n8w, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1427550n8w implements C07VH {
    public final String a;
    public final InterfaceC21148917im b;
    public final CompositeDisposable c;
    public String d;
    public final C1427580n8z e;

    @Override // X.C07VH
    public final void onStop() {
        this.c.clear();
        ((InterfaceC1427570n8y) C658270Pl8.LIZ(InterfaceC1427570n8y.class)).DU0(this.a);
    }

    /* JADX WARN: Type inference failed for: r0v11, types: [X.0n8z] */
    public C1427550n8w() {
        String wsMethod = MessageType.LIVE_DIAMOND_SCORE_MESSAGE.getWsMethod();
        Intrinsics.checkNotNullExpressionValue(wsMethod, "<get-wsMethod>(...)");
        this.a = wsMethod;
        this.b = ((IRechargeService) C1486800ogV.LIZ(IRechargeService.class)).rechargeCenter();
        this.c = new CompositeDisposable();
        this.d = ((C17PT) C658270Pl8.LIZ(C17PT.class)).getCurrentUserId();
        this.e = new InterfaceC1427590n90() { // from class: X.0n8z
            @Override // X.InterfaceC1427590n90
            public final void LIZ(Object data, String method) {
                IDiamondScoreMessage iDiamondScoreMessage;
                Intrinsics.checkNotNullParameter(method, "method");
                Intrinsics.checkNotNullParameter(data, "data");
                String extra = null;
                if (data instanceof IDiamondScoreMessage) {
                    iDiamondScoreMessage = (IDiamondScoreMessage) data;
                } else {
                    iDiamondScoreMessage = null;
                }
                InterfaceC21148917im interfaceC21148917im = this.LIZ.b;
                if (interfaceC21148917im != null) {
                    if (iDiamondScoreMessage != null) {
                        extra = iDiamondScoreMessage.getExtra();
                    }
                    interfaceC21148917im.syncWithExtra("wallet_msg", extra);
                }
            }
        };
    }

    @Override // X.C07VH
    public final void onStart() {
        ReadOnlyProperty readOnlyProperty = C21146617iP.LJIILIIL;
        KProperty<?>[] kPropertyArr = C21146617iP.LIZ;
        if (!((Boolean) readOnlyProperty.getValue(null, kPropertyArr[12])).booleanValue()) {
            Flowable<C1485580oeX> flowableCurrentUserStateChange = ((C17PT) C658270Pl8.LIZ(C17PT.class)).currentUserStateChange();
            final AObjectS321S0100000_30 aObjectS321S0100000_30 = new AObjectS321S0100000_30(this, 5);
            RxUtilKt.LIZIZ(flowableCurrentUserStateChange.LJIILJJIL(new Predicate() { // from class: X.0n8x
                @Override // io.reactivex.functions.Predicate
                public final boolean test(Object p0) {
                    Function1 function1 = aObjectS321S0100000_30;
                    Intrinsics.checkNotNullParameter(p0, "p0");
                    return ((Boolean) function1.invoke(p0)).booleanValue();
                }
            }).LJJIJ(new AConsumerS117S0100000_30((Object) new AObjectS321S0100000_30(this, 6), 571)), this.c);
        }
        if (((C1427620n93) C21146617iP.LJIIL.getValue(null, kPropertyArr[11])).LIZIZ()) {
            GlobalHandler.LIZIZ().postDelayed(new ARunnableS366S0100000_30(this, 9), ImSdkSlowDbOpCostLimitSettings.DEFAULT);
        }
    }
}
