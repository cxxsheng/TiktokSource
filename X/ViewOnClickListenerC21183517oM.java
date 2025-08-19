package X;

import Y.AConsumerS130S0100000_43;
import Y.AObjectS332S0100000_43;
import Y.AObjectS46S0000000_43;
import Y.ARunnableS379S0100000_43;
import android.content.Context;
import android.view.View;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.android.ttcjpaysdk.base.service.ITTCJPayComponent;
import com.bytedance.android.live.core.arch.mvvm.PropertyOwner;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.utils.rxutils.RxUtil;
import com.bytedance.android.live.core.utils.rxutils.RxUtilKt;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.googlecode.mp4parser.boxes.apple.TrackLoadSettingsAtom;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import defpackage.v2;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;
import t.TimonTransmit;

/* renamed from: X.17oM, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public final class ViewOnClickListenerC21183517oM extends AbstractC21160417kd implements View.OnClickListener {
    public final Lazy i;
    public View j;

    @Override // X.AbstractC21160417kd
    public final void Kg(long j) {
    }

    @Override // com.bytedance.ies.sdk.widgets.Widget
    public final int getLayoutId() {
        return R.layout.__res_0x7f0d40a0;
    }

    @Override // X.AbstractC21160417kd, com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget
    public final void onInit(Object[] objArr) {
    }

    @Override // X.AbstractC21160417kd, com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget, com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.livesdk.preview.merge.AbsMergeWidget, X.AbstractC925760a5b, com.bytedance.ies.sdk.widgets.Widget, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget
    public final void onUnload() {
        if (this.a.r) {
            C21160317kc.LJI(C21163017l3.LIZIZ()).release("recharge_panel");
        }
    }

    public final void th() {
        this.a.f.LIZ();
        this.a.i.onNext(Unit.INSTANCE);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final boolean isShow() {
        if (((Boolean) this.a.f.LJIJJ.c).booleanValue() && !((Boolean) this.a.f.LJ.c).booleanValue() && !((Boolean) this.a.f.LJIILLIIL.c).booleanValue()) {
            return true;
        }
        return false;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ViewOnClickListenerC21183517oM(C21157217k7 context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        this.i = LazyKt__LazyJVMKt.lazy(new AObjectS46S0000000_43(282));
    }

    @Override // X.AbstractC21160417kd
    public final void Jg(InterfaceC21156717k2 dealSet) {
        Intrinsics.checkNotNullParameter(dealSet, "dealSet");
        if (!isShow()) {
            this.containerView.setVisibility(8);
        } else {
            this.containerView.setVisibility(0);
        }
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            Lg(this, view);
        } else {
            OperateMonitor.onClick(view, ViewOnClickListenerC21183517oM.class.getName());
            Lg(this, view);
        }
    }

    public final JSONObject uh(long j) {
        InterfaceC405430FoI interfaceC405430FoI = (InterfaceC405430FoI) ((Map) this.a.f.LJIJ.c).get(Long.valueOf(j));
        if (interfaceC405430FoI != null) {
            return C405420FoH.LIZ(interfaceC405430FoI);
        }
        return null;
    }

    @Override // X.AbstractC21160417kd, com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget
    public final void onLoad(Object[] objArr) {
        super.onLoad(objArr);
        RxUtilKt.LIZIZ(this.a.i.subscribe(new AConsumerS130S0100000_43((Object) new AObjectS332S0100000_43(this, 296), 566)), this.a.b);
        PropertyOwner<Boolean> propertyOwner = this.a.f.LJJIJIL;
        C1637570sbg c1637570sbg = RxUtil.LIZ;
        RxUtilKt.LIZIZ(propertyOwner.compose(new C945080aal()).subscribe(new AConsumerS130S0100000_43((Object) new AObjectS332S0100000_43(this, 304), 570)), this.a.b);
        RxUtilKt.LIZIZ(this.a.s.compose(new C945080aal()).subscribe(new AConsumerS130S0100000_43((Object) new AObjectS332S0100000_43(this, 309), 574)), this.a.b);
    }

    public final void vh(JSONObject jSONObject) {
        Object objCreateFailure;
        View payView;
        int i;
        String str;
        long jCurrentTimeMillis = System.currentTimeMillis();
        try {
            InterfaceC21184017oR interfaceC21184017oRLJI = C21160317kc.LJI(C21163017l3.LIZIZ());
            C21183417oL c21183417oL = new C21183417oL(this.a);
            C21157217k7 c21157217k7 = this.a;
            Context context = this.context;
            Intrinsics.checkNotNullExpressionValue(context, "context");
            ITTCJPayComponent iTTCJPayComponentLJJJJ = interfaceC21184017oRLJI.LJJJJ(c21183417oL, new C21183717oO(context, c21157217k7));
            if (iTTCJPayComponentLJJJJ != null) {
                C21160317kc.LJI(C21163017l3.LIZIZ()).LJJLI("recharge_panel", iTTCJPayComponentLJJJJ);
                payView = iTTCJPayComponentLJJJJ.getPayView(jSONObject);
            } else {
                payView = null;
            }
            this.j = payView;
            this.a.r = true;
            if (payView == null) {
                th();
            } else if ((!((Boolean) this.i.getValue()).booleanValue() || !((Boolean) C21146617iP.LJJIIJ.getValue(null, C21146617iP.LIZ[26])).booleanValue()) && !C1641000shD.LIZIZ()) {
                View view = this.contentView;
                Intrinsics.checkNotNull(view, "null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout");
                ((ConstraintLayout) view).addView(this.j);
            } else {
                TimonTransmit.android_view_View_post(this.contentView, new ARunnableS379S0100000_43(this, 24));
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append("initCjComponentView: view(");
            sb.append(this.j);
            sb.append(')');
            ALogger.i("cjComponent", StringBuilderCache.release(sb));
            if (this.j == null) {
                i = 1;
                str = "cj view is null";
            } else {
                i = 0;
                str = "";
            }
            C21155417jp.LJ(i, System.currentTimeMillis() - jCurrentTimeMillis, TrackLoadSettingsAtom.TYPE, str);
            objCreateFailure = Unit.INSTANCE;
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.l.rec5.w.rec150", "initCjComponentView", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        Throwable thM1869exceptionOrNullimpl = Result.m1869exceptionOrNullimpl(objCreateFailure);
        if (thM1869exceptionOrNullimpl != null) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("initCjComponentView: failed. errorMsg: ");
            sb2.append(thM1869exceptionOrNullimpl.getMessage());
            ALogger.e("cjComponent", StringBuilderCache.release(sb2));
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("财经组件初始化异常");
            sb3.append(thM1869exceptionOrNullimpl.getMessage());
            C21155417jp.LJ(1, System.currentTimeMillis() - jCurrentTimeMillis, TrackLoadSettingsAtom.TYPE, StringBuilderCache.release(sb3));
        }
    }

    public static void wh(JSONObject jSONObject, Function0 function0) {
        String str;
        long jCurrentTimeMillis = System.currentTimeMillis();
        boolean zLJJIJIL = C21160317kc.LJI(C21163017l3.LIZIZ()).LJJIJIL(jSONObject);
        if (!zLJJIJIL) {
            function0.invoke();
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onDealSelected：refresh component status: ");
        sb.append(zLJJIJIL);
        ALogger.i("cjComponent", StringBuilderCache.release(sb));
        int i = !zLJJIJIL ? 1 : 0;
        if (zLJJIJIL) {
            str = "";
        } else {
            str = "refresh failed";
        }
        C21155417jp.LJ(i, System.currentTimeMillis() - jCurrentTimeMillis, "update", str);
    }

    public static void Lg(ViewOnClickListenerC21183517oM viewOnClickListenerC21183517oM, View view) {
        String simpleName;
        viewOnClickListenerC21183517oM.getClass();
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(viewOnClickListenerC21183517oM.toString());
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
            CatcherTrace.reportThrowable(e, "c.b.a.l.rec5.w.rec150", "com_bytedance_android_live_recharge_widget_RechargeCjComponentWidget_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }
}
