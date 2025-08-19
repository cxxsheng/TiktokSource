package com.bytedance.android.livesdk.castscreen.views.bytecast;

import X.AbstractC1128204Mr;
import X.C06HH;
import X.C078W;
import X.C0XNL;
import X.C1641006Nx;
import X.C1673506aA;
import X.C1888507Lc;
import X.InterfaceC1162204Zt;
import Y.AConsumerS91S0100000_3;
import android.animation.ObjectAnimator;
import android.view.View;
import android.view.animation.LinearInterpolator;
import com.bytedance.android.live.core.utils.rxutils.RxUtilKt;
import com.bytedance.android.livesdk.castscreen.leboController.bytecast.ui.LiveByteCastUIManager;
import com.bytedance.android.livesdk.castscreen.leboController.bytecast.ui.LiveCastSourceUIDepend;
import com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.IToolbarManager$IToolbarBehavior$CC;
import com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.ToolbarButton;
import com.bytedance.android.livesdk.reddot.RedDot;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import defpackage.v2;
import io.reactivex.Observable;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS476S0200000_3;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;

/* loaded from: classes34.dex */
public final class CastRefreshBehavior implements C078W {
    public CompositeDisposable a = new CompositeDisposable();
    public ObjectAnimator b;

    @Override // X.C078W
    public final /* synthetic */ void Fq(C1888507Lc c1888507Lc) {
        IToolbarManager$IToolbarBehavior$CC.$default$onShow(c1888507Lc, this);
    }

    @Override // X.C078W
    public final /* synthetic */ void KC(C1888507Lc c1888507Lc) {
        IToolbarManager$IToolbarBehavior$CC.$default$onBehaviorUpdate(c1888507Lc, this);
    }

    @Override // X.C078W
    public final /* synthetic */ void onDialogClose() {
        IToolbarManager$IToolbarBehavior$CC.$default$onDialogClose(this);
    }

    @Override // X.C078W
    public final /* synthetic */ void onHide(boolean z) {
        IToolbarManager$IToolbarBehavior$CC.$default$onHide(this, z);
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

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) throws JSONException {
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZIZ(this, view);
        } else {
            OperateMonitor.onClick(view, CastRefreshBehavior.class.getName());
            LIZIZ(this, view);
        }
    }

    public final void LIZ(boolean z) {
        if (LiveByteCastUIManager.LJIILJJIL()) {
            if (z) {
                C1673506aA.LIZLLL().LIZ(ToolbarButton.CAST_REFRESH.extended());
                return;
            } else {
                C1673506aA.LIZLLL().LJ(ToolbarButton.CAST_REFRESH.extended());
                return;
            }
        }
        C1673506aA.LIZLLL().LJ(ToolbarButton.CAST_REFRESH.extended());
    }

    @Override // X.C078W
    public final void j0(View view, DataCenter dataCenter) {
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(dataCenter, "dataCenter");
        IToolbarManager$IToolbarBehavior$CC.$default$onUnload(this, view, dataCenter);
        this.a.dispose();
    }

    public static void LIZIZ(CastRefreshBehavior castRefreshBehavior, View view) throws JSONException {
        String simpleName;
        ObjectAnimator objectAnimator;
        ObjectAnimator objectAnimator2 = castRefreshBehavior.b;
        if (objectAnimator2 != null && !objectAnimator2.isRunning() && (objectAnimator = castRefreshBehavior.b) != null) {
            objectAnimator.start();
        }
        LiveCastSourceUIDepend liveCastSourceUIDepend = LiveByteCastUIManager.LIZLLL;
        if (liveCastSourceUIDepend != null) {
            liveCastSourceUIDepend.changeLiveFlow();
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(castRefreshBehavior.toString());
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
            CatcherTrace.reportThrowable(e, "c.b.a.li.cas1.vie3.byt1.CastRefreshBehavior", "com_bytedance_android_livesdk_castscreen_views_bytecast_CastRefreshBehavior_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    @Override // X.C078W
    public final void LLLLLLIL(View view, DataCenter dataCenter) {
        InterfaceC1162204Zt<Boolean> interfaceC1162204ZtZk1;
        Observable<Boolean> observableOnValueChanged;
        Disposable disposableSubscribe;
        InterfaceC1162204Zt<Boolean> interfaceC1162204ZtZk12;
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(dataCenter, "dataCenter");
        IToolbarManager$IToolbarBehavior$CC.$default$onLoad(this, view, dataCenter);
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(view, "rotation", 360.0f, 0.0f);
        objectAnimatorOfFloat.setDuration(1000L);
        boolean zBooleanValue = false;
        objectAnimatorOfFloat.setRepeatCount(0);
        objectAnimatorOfFloat.setInterpolator(new LinearInterpolator());
        this.b = objectAnimatorOfFloat;
        this.a = new CompositeDisposable();
        C1641006Nx.h.getClass();
        C1641006Nx c1641006NxLIZIZ = C06HH.LIZIZ(dataCenter);
        if (c1641006NxLIZIZ != null && (interfaceC1162204ZtZk12 = c1641006NxLIZIZ.Zk1()) != null) {
            zBooleanValue = interfaceC1162204ZtZk12.getValue().booleanValue();
        }
        LIZ(zBooleanValue);
        C1641006Nx c1641006NxLIZIZ2 = C06HH.LIZIZ(dataCenter);
        if (c1641006NxLIZIZ2 != null && (interfaceC1162204ZtZk1 = c1641006NxLIZIZ2.Zk1()) != null && (observableOnValueChanged = interfaceC1162204ZtZk1.onValueChanged()) != null && (disposableSubscribe = observableOnValueChanged.subscribe(new AConsumerS91S0100000_3((Function1) new ALambdaS476S0200000_3(this, dataCenter, 26), 86))) != null) {
            RxUtilKt.LIZIZ(disposableSubscribe, this.a);
        }
    }
}
