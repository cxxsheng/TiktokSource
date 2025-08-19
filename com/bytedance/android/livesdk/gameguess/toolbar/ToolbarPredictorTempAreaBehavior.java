package com.bytedance.android.livesdk.gameguess.toolbar;

import X.AbstractC1128204Mr;
import X.C07M8;
import X.C0XNL;
import X.C12M5;
import X.C1486070ofK;
import X.C1637570sbg;
import X.C1888507Lc;
import X.C2516809mt;
import X.C945080aal;
import X.InterfaceC1772006q3;
import Y.AConsumerS91S0100000_3;
import android.content.Context;
import android.view.View;
import com.bytedance.android.live.core.utils.ToastUtil;
import com.bytedance.android.live.core.utils.rxutils.RxUtil;
import com.bytedance.android.live.network.LiveClient;
import com.bytedance.android.live.user.IUserService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.TTLiveSDKContext;
import com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.IToolbarManager$IToolbarBehavior$CC;
import com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.ToolbarButton;
import com.bytedance.android.livesdk.gameguess.api.PredictorGuessApi;
import com.bytedance.android.livesdk.reddot.RedDot;
import com.bytedance.android.livesdk.user.MiddlewareLoginParams;
import com.bytedance.android.livesdk.user.UserCenter;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import defpackage.v2;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.CompositeDisposable;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS299S0000000_3;
import kotlin.jvm.internal.AFLambdaS355S0000000_3;
import kotlin.jvm.internal.ALambdaS476S0200000_3;
import kotlin.jvm.internal.ALambdaS887S0100000_3;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes34.dex */
public final class ToolbarPredictorTempAreaBehavior implements InterfaceC1772006q3 {
    public DataCenter a;
    public Room b;
    public final Lazy c = LazyKt__LazyJVMKt.lazy(AFLambdaS299S0000000_3.get$arr$(293));

    @Override // X.C078W
    public final /* synthetic */ void Fq(C1888507Lc c1888507Lc) {
        IToolbarManager$IToolbarBehavior$CC.$default$onShow(c1888507Lc, this);
    }

    @Override // X.C078W
    public final /* synthetic */ void KC(C1888507Lc c1888507Lc) {
        IToolbarManager$IToolbarBehavior$CC.$default$onBehaviorUpdate(c1888507Lc, this);
    }

    @Override // X.C078W
    public final /* synthetic */ void j0(View view, DataCenter dataCenter) {
        IToolbarManager$IToolbarBehavior$CC.$default$onUnload(this, view, dataCenter);
    }

    @Override // X.C078W
    public final /* synthetic */ void onDialogClose() {
        IToolbarManager$IToolbarBehavior$CC.$default$onDialogClose(this);
    }

    @Override // X.C078W
    public final /* synthetic */ void onHide(boolean z) {
        IToolbarManager$IToolbarBehavior$CC.$default$onHide(this, z);
    }

    @Override // X.InterfaceC1772006q3
    public final void onShow() {
    }

    @Override // X.C078W
    public final /* synthetic */ RedDot q() {
        return IToolbarManager$IToolbarBehavior$CC.$default$configRedDot(this);
    }

    @Override // X.C078W
    public final /* synthetic */ void qd(AbstractC1128204Mr abstractC1128204Mr) {
        IToolbarManager$IToolbarBehavior$CC.$default$onCommand(this, abstractC1128204Mr);
    }

    @Override // X.C078W
    public final /* synthetic */ void ry(ToolbarButton toolbarButton) {
        IToolbarManager$IToolbarBehavior$CC.$default$setCurToolbarButton(this, toolbarButton);
    }

    @Override // X.C078W
    public final /* synthetic */ void setAlpha(float f) {
        IToolbarManager$IToolbarBehavior$CC.$default$setAlpha(this, f);
    }

    @Override // X.C078W
    public final /* synthetic */ boolean showRedDot() {
        return IToolbarManager$IToolbarBehavior$CC.$default$showRedDot(this);
    }

    @Override // X.InterfaceC1772006q3
    public final void fA() {
        ToastUtil.centerToast("功能暂时不可用");
    }

    @Override // X.InterfaceC1772006q3
    public final boolean Mu() {
        boolean z;
        String strLIZJ = C07M8.LIZJ(this.a, false, false, false, true, false);
        if (strLIZJ != null && strLIZJ.length() != 0) {
            z = false;
        } else {
            z = true;
        }
        return !z;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ(this, view);
        } else {
            OperateMonitor.onClick(view, ToolbarPredictorTempAreaBehavior.class.getName());
            LIZ(this, view);
        }
    }

    public final void LIZIZ(Context context) {
        Room room = this.b;
        if (room != null) {
            long id = room.getId();
            if (id != 0 && this.b != null) {
                Observable<C12M5<C2516809mt>> observableRequestIsGameRoomByMergeTag = ((PredictorGuessApi) LiveClient.get().getService(PredictorGuessApi.class)).requestIsGameRoomByMergeTag(String.valueOf(id), false, PredictorGuessApi.LIZ);
                C1637570sbg c1637570sbg = RxUtil.LIZ;
                ((CompositeDisposable) this.c.getValue()).add(observableRequestIsGameRoomByMergeTag.compose(new C945080aal()).subscribe(new AConsumerS91S0100000_3((Function1) new ALambdaS476S0200000_3(context, this, 105), 501), new AConsumerS91S0100000_3((Function1) new ALambdaS887S0100000_3(context, 765), 501)));
            }
        }
    }

    @Override // X.C078W
    public final void LLLLLLIL(View view, DataCenter dataCenter) {
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(dataCenter, "dataCenter");
        IToolbarManager$IToolbarBehavior$CC.$default$onLoad(this, view, dataCenter);
        this.a = dataCenter;
        this.b = (Room) dataCenter.get("data_room", (String) null);
        Object obj = dataCenter.get("data_is_portrait", (String) Boolean.TRUE);
        Intrinsics.checkNotNullExpressionValue(obj, "get(...)");
        ((Boolean) obj).booleanValue();
    }

    public static void LIZ(ToolbarPredictorTempAreaBehavior toolbarPredictorTempAreaBehavior, View view) {
        String simpleName;
        toolbarPredictorTempAreaBehavior.getClass();
        if (view != null) {
            if (!((IUserService) ServiceManager.LJIIJ(IUserService.class)).user().isLogin()) {
                ((CompositeDisposable) toolbarPredictorTempAreaBehavior.c.getValue()).add(((UserCenter) ((C1486070ofK) TTLiveSDKContext.getHostService()).LJIIIIZZ()).login(view.getContext(), MiddlewareLoginParams.builder().build()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS91S0100000_3((Function1) new ALambdaS476S0200000_3(toolbarPredictorTempAreaBehavior, view, 104), 501), new AConsumerS91S0100000_3((Function1) AFLambdaS355S0000000_3.get$arr$(467), 501)));
            } else {
                Context context = view.getContext();
                Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                toolbarPredictorTempAreaBehavior.LIZIZ(context);
            }
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(toolbarPredictorTempAreaBehavior.toString());
                sb.append(',');
                if (view == null) {
                    simpleName = null;
                } else {
                    simpleName = view.getClass().getSimpleName();
                }
                sb.append(simpleName);
                sb.append(',');
                sb.append(strLIZ);
                C0XNL.LIZJ.LIZ(sb.toString());
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.li.gam38.to.ToolbarPredictorTempAreaBehavior", "com_bytedance_android_livesdk_gameguess_toolbar_ToolbarPredictorTempAreaBehavior_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }
}
