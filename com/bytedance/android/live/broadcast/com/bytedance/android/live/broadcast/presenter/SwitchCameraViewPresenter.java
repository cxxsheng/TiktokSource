package com.bytedance.android.live.broadcast.com.bytedance.android.live.broadcast.presenter;

import X.C04YG;
import X.C0BVM;
import X.C0BVN;
import X.C0BVO;
import X.C0BVQ;
import X.C1713006gX;
import X.C916080Zpz;
import X.InterfaceC1162204Zt;
import X.InterfaceC1162704Zy;
import Y.AConsumerS94S0100000_6;
import android.app.Dialog;
import android.content.Context;
import androidx.lifecycle.LifecycleOwner;
import com.GlobalProxyLancet;
import com.bytedance.android.live.broadcast.api.BroadcastLiveMultiCameraApi;
import com.bytedance.android.live.broadcast.com.bytedance.android.live.broadcast.api.CommonMultiCameraApi;
import com.bytedance.android.live.broadcast.com.bytedance.android.live.broadcast.model.AudioLayout;
import com.bytedance.android.live.broadcast.com.bytedance.android.live.broadcast.model.MixLayout;
import com.bytedance.android.live.broadcast.com.bytedance.android.live.broadcast.model.VideoLayout;
import com.bytedance.android.live.core.utils.ToastUtil;
import com.bytedance.android.live.network.LiveClient;
import com.bytedance.android.livesdk.chatroom.RoomContext;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.livesdkapi.util.InfraKotlinExtsKt;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.ies.ugc.aweme.network.ext.RxExtKt;
import com.ss.android.ugc.aweme.R;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import io.reactivex.schedulers.Schedulers;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.TimeUnit;
import kotlin.Lazy;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS14S2200000_6;
import kotlin.jvm.internal.ALambdaS479S0200000_6;
import kotlin.jvm.internal.ALambdaS837S0100000_6;
import kotlin.jvm.internal.ALambdaS890S0100000_6;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes52.dex */
public final class SwitchCameraViewPresenter {
    public final LifecycleOwner LIZ;
    public final Context LIZIZ;
    public final C0BVN LIZJ;
    public final DataCenter LIZLLL;
    public final C0BVO LJ;
    public final String LJFF;
    public final Lazy LJI;

    public final Dialog LIZJ() {
        return (Dialog) this.LJI.getValue();
    }

    public final void LIZIZ(Function1<? super Boolean, Unit> callBack) {
        InterfaceC1162204Zt<Room> room;
        Room value;
        Intrinsics.checkNotNullParameter(callBack, "callBack");
        if (!LIZJ().isShowing()) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show(LIZJ());
        }
        Long lLIZLLL = null;
        RoomContext roomContextLIZLLL = C04YG.LIZLLL(RoomContext.R9, null, 0L, 3);
        if (roomContextLIZLLL != null && (room = roomContextLIZLLL.getRoom()) != null && (value = room.getValue()) != null) {
            long roomId = value.getRoomId();
            C1713006gX.LIZLLL().getClass();
            CommonMultiCameraApi commonMultiCameraApi = (CommonMultiCameraApi) LiveClient.get().getService(CommonMultiCameraApi.class);
            Long lValueOf = Long.valueOf(roomId);
            C0BVO c0bvo = this.LJ;
            if (c0bvo != null) {
                lLIZLLL = c0bvo.LIZLLL();
            }
            Disposable disposableSubscribe = commonMultiCameraApi.deleteView(lValueOf, "", 3, lLIZLLL).timeout(5L, TimeUnit.SECONDS).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS94S0100000_6((Function1) new ALambdaS479S0200000_6(this, (SwitchCameraViewPresenter) callBack, (Function1<? super Boolean, Unit>) 4), 7), new AConsumerS94S0100000_6((Function1) new ALambdaS479S0200000_6(this, (SwitchCameraViewPresenter) callBack, (Function1<? super Boolean, Unit>) 5), 7));
            Intrinsics.checkNotNullExpressionValue(disposableSubscribe, "subscribe(...)");
            RxExtKt.lifecycle(disposableSubscribe, this.LIZ);
        }
    }

    public final void LIZLLL(C0BVQ c0bvq) {
        InterfaceC1162204Zt<Room> room;
        Room value;
        if (c0bvq != null) {
            this.LIZJ.LIZLLL.setValue(Integer.valueOf(c0bvq.LIZ));
            LJFF(c0bvq.LIZJ);
            return;
        }
        this.LIZJ.LIZJ.setValue(Boolean.TRUE);
        RoomContext roomContextLIZLLL = C04YG.LIZLLL(RoomContext.R9, null, 0L, 3);
        if (roomContextLIZLLL == null || (room = roomContextLIZLLL.getRoom()) == null || (value = room.getValue()) == null) {
            return;
        }
        long roomId = value.getRoomId();
        C1713006gX.LIZLLL().getClass();
        Disposable disposableSubscribe = ((BroadcastLiveMultiCameraApi) LiveClient.get().getService(BroadcastLiveMultiCameraApi.class)).getDeviceViewList(Long.valueOf(roomId), false).timeout(9L, TimeUnit.SECONDS, Observable.error(new RuntimeException("load time out"))).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS94S0100000_6((Function1) new ALambdaS890S0100000_6(this, 16), 7), new AConsumerS94S0100000_6((Function1) new ALambdaS890S0100000_6(this, 17), 7));
        Intrinsics.checkNotNullExpressionValue(disposableSubscribe, "subscribe(...)");
        RxExtKt.lifecycle(disposableSubscribe, this.LIZ);
    }

    /* JADX WARN: Removed duplicated region for block: B:35:0x0090  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJFF(java.util.List<X.C0BVP> r15) {
        /*
            Method dump skipped, instructions count: 254
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.live.broadcast.com.bytedance.android.live.broadcast.presenter.SwitchCameraViewPresenter.LJFF(java.util.List):void");
    }

    public final void LIZ(String str, Long l, Function1<? super Boolean, Unit> callBack) {
        InterfaceC1162204Zt<Room> room;
        Room value;
        Intrinsics.checkNotNullParameter(callBack, "callBack");
        if (str == null) {
            ToastUtil.centerToast(R.string.__res_0x7f11adf9);
            return;
        }
        if (!LIZJ().isShowing()) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show(LIZJ());
        }
        RoomContext roomContextLIZLLL = C04YG.LIZLLL(RoomContext.R9, null, 0L, 3);
        if (roomContextLIZLLL != null && (room = roomContextLIZLLL.getRoom()) != null && (value = room.getValue()) != null) {
            long roomId = value.getRoomId();
            C1713006gX.LIZLLL().getClass();
            Disposable disposableSubscribe = ((CommonMultiCameraApi) LiveClient.get().getService(CommonMultiCameraApi.class)).deleteView(Long.valueOf(roomId), str, 3, l).timeout(5L, TimeUnit.SECONDS).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS94S0100000_6((Function1) new ALambdaS479S0200000_6(this, (SwitchCameraViewPresenter) callBack, (Function1<? super Boolean, Unit>) 2), 7), new AConsumerS94S0100000_6((Function1) new ALambdaS479S0200000_6(this, (SwitchCameraViewPresenter) callBack, (Function1<? super Boolean, Unit>) 3), 7));
            Intrinsics.checkNotNullExpressionValue(disposableSubscribe, "subscribe(...)");
            RxExtKt.lifecycle(disposableSubscribe, this.LIZ);
        }
    }

    public final void LJ(Long l, Long l2, Function1<? super Boolean, Unit> callBack) {
        Long lLIZLLL;
        Object next;
        Long lValueOf;
        String str;
        String strLIZIZ;
        Long lLIZLLL2;
        InterfaceC1162204Zt<Room> room;
        Room value;
        Intrinsics.checkNotNullParameter(callBack, "callBack");
        if (this.LIZLLL == null) {
            callBack.invoke(Boolean.FALSE);
            return;
        }
        List<C0BVM> value2 = this.LIZJ.LIZ.getValue();
        if (value2 != null) {
            Iterator<T> it = value2.iterator();
            while (true) {
                lLIZLLL = null;
                if (it.hasNext()) {
                    next = it.next();
                    if (((C0BVM) next).LJFF) {
                        break;
                    }
                } else {
                    next = null;
                    break;
                }
            }
            C0BVM c0bvm = (C0BVM) next;
            if (c0bvm != null) {
                RoomContext roomContextLIZLLL = C04YG.LIZLLL(RoomContext.R9, null, 0L, 3);
                if (roomContextLIZLLL != null && (room = roomContextLIZLLL.getRoom()) != null && (value = room.getValue()) != null) {
                    lValueOf = Long.valueOf(value.getRoomId());
                } else {
                    lValueOf = null;
                }
                if (l != null && lValueOf != null && l2 != null) {
                    C0BVO c0bvo = this.LJ;
                    if (c0bvo != null && c0bvo.LJ(c0bvm.LIZ)) {
                        str = this.LJFF;
                    } else {
                        str = c0bvm.LIZIZ;
                    }
                    long jLongValue = l.longValue();
                    long jLongValue2 = lValueOf.longValue();
                    long jLongValue3 = l2.longValue();
                    String str2 = c0bvm.LIZ;
                    if (!LIZJ().isShowing()) {
                        GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show(LIZJ());
                    }
                    C0BVO c0bvo2 = this.LJ;
                    if (c0bvo2 != null) {
                        lLIZLLL = c0bvo2.LIZLLL();
                    }
                    if (lLIZLLL != null && ((lLIZLLL2 = this.LJ.LIZLLL()) == null || jLongValue != lLIZLLL2.longValue())) {
                        List listListOf = CollectionsKt__CollectionsJVMKt.listOf(new VideoLayout(jLongValue));
                        Long lLIZLLL3 = this.LJ.LIZLLL();
                        Intrinsics.checkNotNull(lLIZLLL3);
                        strLIZIZ = C916080Zpz.LIZIZ(new MixLayout(listListOf, CollectionsKt__CollectionsKt.listOf((Object[]) new AudioLayout[]{new AudioLayout(lLIZLLL3.longValue(), 1.0f), new AudioLayout(jLongValue, 1.0f)})));
                    } else {
                        strLIZIZ = C916080Zpz.LIZIZ(new MixLayout(CollectionsKt__CollectionsJVMKt.listOf(new VideoLayout(jLongValue)), CollectionsKt__CollectionsJVMKt.listOf(new AudioLayout(jLongValue, 1.0f))));
                    }
                    C1713006gX.LIZLLL().getClass();
                    Disposable disposableSubscribe = ((CommonMultiCameraApi) LiveClient.get().getService(CommonMultiCameraApi.class)).switchView(Long.valueOf(jLongValue2), Long.valueOf(jLongValue3), Long.valueOf(jLongValue), strLIZIZ, 3).timeout(9L, TimeUnit.SECONDS, Observable.error(new RuntimeException("load time out"))).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS94S0100000_6((Function1) new ALambdaS14S2200000_6(this, (SwitchCameraViewPresenter) str2, str, (String) callBack, (Function1<? super Boolean, Unit>) 0), 7), new AConsumerS94S0100000_6((Function1) new ALambdaS479S0200000_6(this, (SwitchCameraViewPresenter) callBack, (Function1<? super Boolean, Unit>) 6), 7));
                    Intrinsics.checkNotNullExpressionValue(disposableSubscribe, "subscribe(...)");
                    RxExtKt.lifecycle(disposableSubscribe, this.LIZ);
                    return;
                }
                callBack.invoke(Boolean.FALSE);
            }
        }
    }

    public SwitchCameraViewPresenter(LifecycleOwner lifecycleOwner, Context context, C0BVN viewModel, DataCenter dataCenter) {
        C0BVO value;
        InterfaceC1162704Zy<C0BVO> interfaceC1162704ZyPo1;
        Intrinsics.checkNotNullParameter(lifecycleOwner, "lifecycleOwner");
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        this.LIZ = lifecycleOwner;
        this.LIZIZ = context;
        this.LIZJ = viewModel;
        this.LIZLLL = dataCenter;
        RoomContext roomContextLIZLLL = C04YG.LIZLLL(RoomContext.R9, dataCenter, 0L, 2);
        if (roomContextLIZLLL != null && (interfaceC1162704ZyPo1 = roomContextLIZLLL.po1()) != null) {
            value = interfaceC1162704ZyPo1.getValue();
        } else {
            value = null;
        }
        this.LJ = value;
        this.LJFF = "本机";
        this.LJI = InfraKotlinExtsKt.mainThreadLazy(new ALambdaS837S0100000_6(this, 50));
    }
}
