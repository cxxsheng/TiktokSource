package com.bytedance.android.livesdk.chatroom.replay.toolbar.behavior;

import X.AbstractC1128204Mr;
import X.AbstractC1711206gF;
import X.AnonymousClass0701;
import X.C078W;
import X.C1673506aA;
import X.C1678306aw;
import X.C1704406f9;
import X.C1704906fE;
import X.C1734806k3;
import X.C1888507Lc;
import X.InterfaceC1162204Zt;
import X.InterfaceC1679306b6;
import X.InterfaceC1702406ep;
import X.InterfaceC1734406jz;
import Y.AConsumerS91S0100000_3;
import android.content.Context;
import android.view.View;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.android.live.core.utils.rxutils.RxUtilKt;
import com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.IToolbarManager$IToolbarBehavior$CC;
import com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.ToolbarButton;
import com.bytedance.android.livesdk.chatroom.vs_base.base.ReplayDataContext;
import com.bytedance.android.livesdk.chatroom.vs_base.base.ReplayFragmentScope;
import com.bytedance.android.livesdk.chatroom.vs_base.base.util.ReplayRoomFragmentScopeUtil;
import com.bytedance.android.livesdk.reddot.RedDot;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import io.reactivex.Observable;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import java.util.List;
import java.util.Map;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS355S0000000_3;
import kotlin.jvm.internal.ALambdaS887S0100000_3;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes34.dex */
public final class ReplaySpeedUpPlayBehavior implements C078W {
    public Context a;
    public DataCenter b;
    public TextView c;
    public View d;
    public InterfaceC1162204Zt<Float> e;
    public InterfaceC1679306b6 f;
    public final List<Pair<String, Float>> g;
    public final Map<Float, String> h;
    public CompositeDisposable i;
    public Disposable j;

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

    public final void LIZIZ() {
        float fFloatValue;
        TextView textView = this.c;
        if (textView != null) {
            Map<Float, String> map = this.h;
            InterfaceC1162204Zt<Float> interfaceC1162204Zt = this.e;
            if (interfaceC1162204Zt != null) {
                fFloatValue = interfaceC1162204Zt.getValue().floatValue();
            } else {
                fFloatValue = 1.0f;
            }
            textView.setText(map.get(Float.valueOf(fFloatValue)));
        }
    }

    public ReplaySpeedUpPlayBehavior() {
        Float fValueOf = Float.valueOf(2.0f);
        Float fValueOf2 = Float.valueOf(1.5f);
        Float fValueOf3 = Float.valueOf(1.25f);
        Float fValueOf4 = Float.valueOf(1.0f);
        Float fValueOf5 = Float.valueOf(0.75f);
        Float fValueOf6 = Float.valueOf(0.5f);
        this.g = CollectionsKt__CollectionsKt.listOf((Object[]) new Pair[]{TuplesKt.to("2.0 x", fValueOf), TuplesKt.to("1.5 x", fValueOf2), TuplesKt.to("1.25 x", fValueOf3), TuplesKt.to("1 x · 正常", fValueOf4), TuplesKt.to("0.75 x", fValueOf5), TuplesKt.to("0.5 x", fValueOf6)});
        this.h = MapsKt__MapsKt.mapOf(TuplesKt.to(fValueOf, "2.0X"), TuplesKt.to(fValueOf2, "1.5X"), TuplesKt.to(fValueOf3, "1.25X"), TuplesKt.to(fValueOf4, "倍速"), TuplesKt.to(fValueOf5, "0.75X"), TuplesKt.to(fValueOf6, "0.5X"));
        this.i = new CompositeDisposable();
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ(this, view);
        } else {
            OperateMonitor.onClick(view, ReplaySpeedUpPlayBehavior.class.getName());
            LIZ(this, view);
        }
    }

    @Override // X.C078W
    public final void j0(View view, DataCenter dataCenter) {
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(dataCenter, "dataCenter");
        IToolbarManager$IToolbarBehavior$CC.$default$onUnload(this, view, dataCenter);
        InterfaceC1734406jz interfaceC1734406jzProvideVSPlayerTipService = C1704906fE.LJ().provideVSPlayerTipService(dataCenter);
        if (interfaceC1734406jzProvideVSPlayerTipService != null) {
            interfaceC1734406jzProvideVSPlayerTipService.hidePlayerTip("speed_up");
        }
        Disposable disposable = this.j;
        if (disposable != null) {
            RxUtilKt.LIZIZ(disposable, this.i);
        }
        this.i.dispose();
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "ReplaySpeedUpPlayBehavior_onUnload");
        QmiHandler.removeCallbacksAndMessages2(transmitHandler, null);
    }

    /* JADX WARN: Removed duplicated region for block: B:28:0x008c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LIZ(final com.bytedance.android.livesdk.chatroom.replay.toolbar.behavior.ReplaySpeedUpPlayBehavior r12, android.view.View r13) {
        /*
            Method dump skipped, instructions count: 416
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.chatroom.replay.toolbar.behavior.ReplaySpeedUpPlayBehavior.LIZ(com.bytedance.android.livesdk.chatroom.replay.toolbar.behavior.ReplaySpeedUpPlayBehavior, android.view.View):void");
    }

    @Override // X.C078W
    public final void LLLLLLIL(View view, DataCenter dataCenter) {
        InterfaceC1162204Zt<Float> interfaceC1162204ZtQl1;
        Observable<Boolean> observableOnValueChanged;
        Disposable disposableSubscribe;
        Observable<Boolean> observableOnValueChanged2;
        Disposable disposableSubscribe2;
        InterfaceC1702406ep<C1678306aw> interfaceC1702406epBl1;
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(dataCenter, "dataCenter");
        IToolbarManager$IToolbarBehavior$CC.$default$onLoad(this, view, dataCenter);
        this.i = new CompositeDisposable();
        Disposable disposable = this.j;
        if (disposable != null) {
            disposable.dispose();
        }
        Context context = view.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        this.a = context;
        this.b = dataCenter;
        DataCenter dataCenter2 = null;
        this.f = (InterfaceC1679306b6) dataCenter.get("video_watch_record_logger_key", (String) null);
        ReplayFragmentScope replayFragmentScope = ReplayRoomFragmentScopeUtil.LIZ;
        AbstractC1711206gF abstractC1711206gFLIZ = ReplayRoomFragmentScopeUtil.LIZ(C1734806k3.class);
        if (!abstractC1711206gFLIZ.LJIIIZ() && !abstractC1711206gFLIZ.LJII()) {
            this.c = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.tv_content);
        } else {
            this.c = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.ob2);
            this.d = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.icon);
        }
        ReplayDataContext.Q.getClass();
        ReplayDataContext replayDataContextLIZIZ = C1704406f9.LIZIZ(dataCenter);
        if (replayDataContextLIZIZ != null) {
            interfaceC1162204ZtQl1 = replayDataContextLIZIZ.ql1();
        } else {
            interfaceC1162204ZtQl1 = null;
        }
        this.e = interfaceC1162204ZtQl1;
        DataCenter dataCenter3 = this.b;
        if (dataCenter3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("dataCenter");
        } else {
            dataCenter2 = dataCenter3;
        }
        ReplayDataContext replayDataContextLIZIZ2 = C1704406f9.LIZIZ(dataCenter2);
        if (replayDataContextLIZIZ2 != null && (interfaceC1702406epBl1 = replayDataContextLIZIZ2.bl1()) != null) {
            interfaceC1702406epBl1.LIZ(new ALambdaS887S0100000_3(this, 362));
        }
        AbstractC1711206gF abstractC1711206gFLIZ2 = ReplayRoomFragmentScopeUtil.LIZ(C1734806k3.class);
        if (!abstractC1711206gFLIZ2.LJIIIZ() && !abstractC1711206gFLIZ2.LJII()) {
            InterfaceC1162204Zt<Boolean> interfaceC1162204ZtCastScreenMode = AnonymousClass0701.LIZIZ().castScreenMode(dataCenter);
            if (interfaceC1162204ZtCastScreenMode != null && interfaceC1162204ZtCastScreenMode.getValue().booleanValue()) {
                C1673506aA.LJFF().LJ(ToolbarButton.VS_FAST_PLAY.extended());
            }
            InterfaceC1162204Zt<Boolean> interfaceC1162204ZtCastScreenMode2 = AnonymousClass0701.LIZIZ().castScreenMode(dataCenter);
            if (interfaceC1162204ZtCastScreenMode2 != null && (observableOnValueChanged2 = interfaceC1162204ZtCastScreenMode2.onValueChanged()) != null && (disposableSubscribe2 = observableOnValueChanged2.subscribe(new AConsumerS91S0100000_3((Function1) AFLambdaS355S0000000_3.get$arr$(211), 194))) != null) {
                RxUtilKt.LIZIZ(disposableSubscribe2, this.i);
            }
        } else {
            InterfaceC1162204Zt<Boolean> interfaceC1162204ZtCastScreenMode3 = AnonymousClass0701.LIZIZ().castScreenMode(dataCenter);
            if (interfaceC1162204ZtCastScreenMode3 != null && interfaceC1162204ZtCastScreenMode3.getValue().booleanValue()) {
                TextView textView = this.c;
                if (textView != null) {
                    textView.setAlpha(0.3f);
                }
                View view2 = this.d;
                if (view2 != null) {
                    view2.setAlpha(0.3f);
                }
            }
            InterfaceC1162204Zt<Boolean> interfaceC1162204ZtCastScreenMode4 = AnonymousClass0701.LIZIZ().castScreenMode(dataCenter);
            if (interfaceC1162204ZtCastScreenMode4 != null && (observableOnValueChanged = interfaceC1162204ZtCastScreenMode4.onValueChanged()) != null && (disposableSubscribe = observableOnValueChanged.subscribe(new AConsumerS91S0100000_3((Function1) new ALambdaS887S0100000_3(this, 363), 194))) != null) {
                RxUtilKt.LIZIZ(disposableSubscribe, this.i);
            }
        }
        LIZIZ();
    }
}
