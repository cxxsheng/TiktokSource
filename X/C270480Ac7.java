package X;

import X.C04YE;
import X.C12M5;
import X.C1637570sbg;
import X.C270480Ac7;
import X.C945080aal;
import Y.ACListenerS534S0100000_5;
import Y.AConsumerS93S0100000_5;
import android.content.Context;
import android.content.DialogInterface;
import com.bytedance.android.live.api.KtExtFunsKt;
import com.bytedance.android.live.base.model.user.IBaseUser;
import com.bytedance.android.live.core.utils.rxutils.RxUtil;
import com.bytedance.android.live.core.utils.rxutils.RxUtilKt;
import com.bytedance.android.live.liveinteract.api.IInteractService;
import com.bytedance.android.live.liveinteract.api.chatroom.model.LinkApplyType;
import com.bytedance.android.live.liveinteract.api.fulllink.InteractLinkFullLinkMonitor;
import com.bytedance.android.live.liveinteract.plantform.permission.model.BaseCheckException;
import com.bytedance.android.live.liveinteract.plantform.permission.model.LinkCheckResult;
import com.bytedance.android.live.liveinteract.plantform.permission.model.OperateType;
import com.bytedance.android.live.network.LiveClient;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.ktvimpl.multichorus.MultiChorusViewModel$joinMultiChorus$1$1$1;
import com.bytedance.android.livesdk.ktvimpl.multichorus.MultiChorusViewModel$joinMultiChorus$1$1$1$onSuccess$1;
import com.bytedance.android.livesdk.ktvimpl.multichorus.api.MultiChorusApi;
import com.bytedance.android.livesdk.message.model.MusicPanel;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.ss.android.ugc.aweme.R;
import io.reactivex.Observable;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import java.util.ArrayList;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS357S0000000_5;
import kotlin.jvm.internal.ALambdaS478S0200000_5;
import kotlin.jvm.internal.ALambdaS889S0100000_5;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import org.json.JSONException;

/* renamed from: X.0Ac7, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes51.dex */
public final class C270480Ac7 implements InterfaceC270590AcI {
    public final Context LIZ;
    public final DataCenter LIZIZ;
    public final CompositeDisposable LIZJ;
    public boolean LIZLLL;

    @Override // X.InterfaceC270590AcI
    public final void LIZIZ(C270100AbV c270100AbV) {
        InterfaceC1162204Zt<IRoom> room;
        IRoom value;
        if (!this.LIZLLL) {
            if (c270100AbV != null) {
                c270100AbV.accept(Boolean.TRUE);
                return;
            }
            return;
        }
        InterfaceC1591810rPs interfaceC1591810rPsLJIIJ = C309360Bxj.LJIIJ();
        if (interfaceC1591810rPsLJIIJ != null && (room = interfaceC1591810rPsLJIIJ.getRoom()) != null && (value = room.getValue()) != null) {
            long roomId = value.getRoomId();
            C0A68.LIZ("SingleBroadcastMultiChorusStrategy", "cancelMultiChorusPrepareApply -----------");
            Observable<C12M5<Object>> observableMultiChorusCancelPrepareApply = ((MultiChorusApi) LiveClient.get().getService(MultiChorusApi.class)).multiChorusCancelPrepareApply(roomId);
            C1637570sbg c1637570sbg = RxUtil.LIZ;
            RxUtilKt.LIZIZ(observableMultiChorusCancelPrepareApply.compose(new C945080aal()).subscribe(new AConsumerS93S0100000_5((Function1) AFLambdaS357S0000000_5.get$arr$(117), 49), new AConsumerS93S0100000_5((Function1) AFLambdaS357S0000000_5.get$arr$(118), 49)), this.LIZJ);
        }
    }

    public C270480Ac7(Context context, DataCenter dataCenter) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(dataCenter, "dataCenter");
        this.LIZ = context;
        this.LIZIZ = dataCenter;
        this.LIZJ = new CompositeDisposable();
    }

    @Override // X.InterfaceC270590AcI
    public final void LIZ(final IBaseUser user, final C270070AbS consumer) {
        InterfaceC1162204Zt<IRoom> room;
        IRoom value;
        Intrinsics.checkNotNullParameter(user, "user");
        Intrinsics.checkNotNullParameter(consumer, "consumer");
        final Ref.LongRef longRef = new Ref.LongRef();
        InterfaceC1591810rPs interfaceC1591810rPsLJIIJ = C309360Bxj.LJIIJ();
        if (interfaceC1591810rPsLJIIJ != null && (room = interfaceC1591810rPsLJIIJ.getRoom()) != null && (value = room.getValue()) != null) {
            longRef.element = value.getRoomId();
            C1456850nuC c1456850nuC = new C1456850nuC(this.LIZ, 2);
            c1456850nuC.LJI(R.string.__res_0x7f119dc3);
            c1456850nuC.LIZIZ(R.string.__res_0x7f119dc2);
            c1456850nuC.LJ(R.string.__res_0x7f119414, new DialogInterface.OnClickListener() { // from class: com.bytedance.android.livesdk.ktvimpl.multichorus.applystrategy.SingleBroadcastMultiChorusStrategy$permit$dialog$1
                @Override // android.content.DialogInterface.OnClickListener
                public final void onClick(DialogInterface dialogInterface, int i) {
                    Observable<C12M5<Object>> observableMultiChorusPrepareApplyPermit;
                    Disposable disposableSubscribe;
                    dialogInterface.dismiss();
                    MultiChorusApi multiChorusApi = (MultiChorusApi) LiveClient.get().getService(MultiChorusApi.class);
                    if (multiChorusApi != null && (observableMultiChorusPrepareApplyPermit = multiChorusApi.multiChorusPrepareApplyPermit(longRef.element, KtExtFunsKt.parseLong(user.getIdString()), user.getIdString())) != null) {
                        C1637570sbg c1637570sbg = RxUtil.LIZ;
                        Observable<R> observableCompose = observableMultiChorusPrepareApplyPermit.compose(new C945080aal());
                        if (observableCompose != 0 && (disposableSubscribe = observableCompose.subscribe(new AConsumerS93S0100000_5((Function1) new ALambdaS478S0200000_5((C04YE) consumer, (C04YE<Boolean>) this, (C270480Ac7) 38), 49), new AConsumerS93S0100000_5((Function1) AFLambdaS357S0000000_5.get$arr$(119), 49))) != null) {
                            RxUtilKt.LIZIZ(disposableSubscribe, this.LIZJ);
                        }
                    }
                }
            });
            c1456850nuC.LIZJ(R.string.__res_0x7f11921e, new ACListenerS534S0100000_5(consumer, 3));
            c1456850nuC.LJIIIZ();
        }
    }

    @Override // X.InterfaceC270590AcI
    public final void LIZJ(MusicPanel music, MultiChorusViewModel$joinMultiChorus$1$1$1$onSuccess$1 applyCallback) {
        InterfaceC1162204Zt<IRoom> room;
        IRoom value;
        C0C3F videoTalkService;
        Intrinsics.checkNotNullParameter(music, "music");
        Intrinsics.checkNotNullParameter(applyCallback, "applyCallback");
        InterfaceC1591810rPs interfaceC1591810rPsLJIIJ = C309360Bxj.LJIIJ();
        if (interfaceC1591810rPsLJIIJ != null && (room = interfaceC1591810rPsLJIIJ.getRoom()) != null && (value = room.getValue()) != null) {
            long roomId = value.getRoomId();
            C0A68.LIZ("SingleBroadcastMultiChorusStrategy", "multiChorusPrepareApply -----------");
            Observable<C12M5<Object>> observableMultiChorusPrepareApply = ((MultiChorusApi) LiveClient.get().getService(MultiChorusApi.class)).multiChorusPrepareApply(roomId, 0);
            C1637570sbg c1637570sbg = RxUtil.LIZ;
            RxUtilKt.LIZIZ(observableMultiChorusPrepareApply.compose(new C945080aal()).subscribe(new AConsumerS93S0100000_5((Function1) new ALambdaS478S0200000_5(applyCallback, this, 37), 49), new AConsumerS93S0100000_5((Function1) new ALambdaS889S0100000_5(applyCallback, 204), 49)), this.LIZJ);
            IInteractService iInteractService = (IInteractService) ServiceManager.getService(IInteractService.class);
            if (iInteractService != null && (videoTalkService = iInteractService.getVideoTalkService()) != null) {
                videoTalkService.LJIIJ(LinkApplyType.KTV_MULTI_CHORUS, "推荐");
            }
            C271180AdF.LJIIIIZZ("live_chorus");
        }
    }

    @Override // X.InterfaceC270590AcI
    public final void LIZLLL(Context context, IRoom room, final MultiChorusViewModel$joinMultiChorus$1$1$1 listener) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(room, "room");
        Intrinsics.checkNotNullParameter(listener, "listener");
        OperateType operateType = OperateType.PRE_APPLY;
        ArrayList arrayList = new ArrayList();
        arrayList.add(C0CP9.LIZ(operateType, 2));
        arrayList.add(new C1GK9(context, operateType, 2));
        arrayList.add(new C1I66(context, operateType, 2));
        arrayList.add(new C1GKM(context));
        arrayList.add(new C1GK3(context, operateType, 2));
        arrayList.add(new C1I65(context, operateType, 2));
        arrayList.add(new C0CP7(context, operateType));
        C0CJY.LIZ(arrayList).LIZIZ(new InterfaceC315710CJa<LinkCheckResult>() { // from class: X.0AcE
            @Override // X.InterfaceC315710CJa
            public final void LIZ(BaseCheckException exception) throws JSONException {
                Intrinsics.checkNotNullParameter(exception, "exception");
                C0A68.LIZ("SingleBroadcastMultiChorusStrategy", "checkPermission, failed");
                listener.onFailed(exception);
                InteractLinkFullLinkMonitor.LJ(OperateType.PRE_APPLY.ordinal(), 2, exception);
            }

            @Override // X.InterfaceC315710CJa
            public final void onResult(LinkCheckResult linkCheckResult) throws JSONException {
                C0A68.LIZ("SingleBroadcastMultiChorusStrategy", "checkPermission, success");
                listener.onSuccess();
                InteractLinkFullLinkMonitor.LJFF(OperateType.PRE_APPLY.ordinal(), 2);
            }
        });
    }
}
