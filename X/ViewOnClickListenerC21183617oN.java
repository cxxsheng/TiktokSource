package X;

import android.app.Activity;
import android.content.Context;
import android.view.View;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.android.ttcjpaysdk.base.service.IErrorInfo;
import com.android.ttcjpaysdk.base.service.IHostApi;
import com.android.ttcjpaysdk.base.service.IPayLifecycle;
import com.android.ttcjpaysdk.base.service.ITTCJPayComponent;
import com.android.ttcjpaysdk.base.service.PayMsg;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import defpackage.v2;
import java.util.HashMap;
import java.util.Map;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.17oN, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public final class ViewOnClickListenerC21183617oN extends LiveRecyclableWidget implements View.OnClickListener {
    public final C21157217k7 a;
    public boolean b;
    public View c;

    @Override // com.bytedance.ies.sdk.widgets.Widget
    public final int getLayoutId() {
        return R.layout.__res_0x7f0d40a0;
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget
    public final void onInit(Object[] objArr) {
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget, com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.livesdk.preview.merge.AbsMergeWidget, X.AbstractC925760a5b, com.bytedance.ies.sdk.widgets.Widget, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget
    public final void onUnload() {
        if (this.b) {
            C21160317kc.LJI(C21163017l3.LIZIZ()).release("recharge_panel");
        }
    }

    public ViewOnClickListenerC21183617oN(C21157217k7 dialogContext) {
        Intrinsics.checkNotNullParameter(dialogContext, "dialogContext");
        this.a = dialogContext;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            Ig(this, view);
        } else {
            OperateMonitor.onClick(view, ViewOnClickListenerC21183617oN.class.getName());
            Ig(this, view);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget
    public final void onLoad(Object[] objArr) {
        Object objCreateFailure;
        View payView;
        if (!C14H2.LIZIZ(((C21165117lO) this.a.f.LJJJIL.c).LIZJ()) && this.c == null) {
            try {
                InterfaceC21184017oR interfaceC21184017oRLJI = C21160317kc.LJI(C21163017l3.LIZIZ());
                final C21157217k7 c21157217k7 = this.a;
                IPayLifecycle iPayLifecycle = new IPayLifecycle(c21157217k7) { // from class: X.17oK
                    public final C21157217k7 LIZ;

                    @Override // com.android.ttcjpaysdk.base.service.IPayLifecycle
                    public final void onConfirm(IErrorInfo iErrorInfo) {
                    }

                    @Override // com.android.ttcjpaysdk.base.service.IPayLifecycle
                    public final void onInitEnd(IErrorInfo iErrorInfo) {
                    }

                    @Override // com.android.ttcjpaysdk.base.service.IPayLifecycle
                    public final void onInitStart() {
                    }

                    @Override // com.android.ttcjpaysdk.base.service.IPayLifecycle
                    public final void onPayMethodChange() {
                    }

                    @Override // com.android.ttcjpaysdk.base.service.IPayLifecycle
                    public final void onRefreshEnd(IErrorInfo iErrorInfo) {
                    }

                    @Override // com.android.ttcjpaysdk.base.service.IPayLifecycle
                    public final void onRefreshStart() {
                    }

                    {
                        Intrinsics.checkNotNullParameter(c21157217k7, "dialogContext");
                        this.LIZ = c21157217k7;
                    }

                    @Override // com.android.ttcjpaysdk.base.service.IPayLifecycle
                    public final void onPayMsgUpdate(Map<PayMsg, ? extends Object> map) {
                        Object obj;
                        HashMap map2 = new HashMap();
                        PayMsg payMsg = PayMsg.BTN_DESC;
                        Object obj2 = null;
                        if (map != null) {
                            obj = map.get(payMsg);
                        } else {
                            obj = null;
                        }
                        if (!(obj instanceof String)) {
                            obj = null;
                        }
                        Object obj3 = "";
                        if (obj == null) {
                            obj = "";
                        }
                        map2.put(payMsg, obj);
                        PayMsg payMsg2 = PayMsg.PAY_AMOUNT;
                        if (map != null) {
                            obj2 = map.get(payMsg2);
                        }
                        if ((obj2 instanceof String) && obj2 != null) {
                            obj3 = obj2;
                        }
                        map2.put(payMsg2, obj3);
                        this.LIZ.q.LIZJ(map2);
                    }
                };
                final C21157217k7 c21157217k72 = this.a;
                final Context context = this.context;
                Intrinsics.checkNotNullExpressionValue(context, "context");
                ITTCJPayComponent iTTCJPayComponentLJJJJ = interfaceC21184017oRLJI.LJJJJ(iPayLifecycle, new IHostApi(context, c21157217k72) { // from class: X.17oQ
                    public final C21157217k7 LIZ;
                    public final Context LIZIZ;

                    @Override // com.android.ttcjpaysdk.base.service.IHostApi
                    public final void fetchRenderData() {
                    }

                    @Override // com.android.ttcjpaysdk.base.service.IHostApi
                    public final Activity getContext() {
                        Context context2 = this.LIZIZ;
                        Intrinsics.checkNotNull(context2, "null cannot be cast to non-null type android.app.Activity");
                        return (Activity) context2;
                    }

                    @Override // com.android.ttcjpaysdk.base.service.IHostApi
                    public final int getPageHeight() {
                        return (int) C1621630sBy.LJJIJ(this.LIZ.C);
                    }

                    @Override // com.android.ttcjpaysdk.base.service.IHostApi
                    public final void clickConfirmBtn() {
                        this.LIZ.g.onNext(Boolean.FALSE);
                        this.LIZ.f4439t.onNext(Unit.INSTANCE);
                    }

                    {
                        Intrinsics.checkNotNullParameter(c21157217k72, "dialogContext");
                        Intrinsics.checkNotNullParameter(context, "context");
                        this.LIZ = c21157217k72;
                        this.LIZIZ = context;
                    }
                });
                if (iTTCJPayComponentLJJJJ != null) {
                    C21160317kc.LJI(C21163017l3.LIZIZ()).LJJLI("recharge_panel", iTTCJPayComponentLJJJJ);
                    payView = iTTCJPayComponentLJJJJ.getPayView(new JSONObject(((C21165117lO) this.a.f.LJJJIL.c).LIZJ()));
                } else {
                    payView = null;
                }
                this.c = payView;
                if (payView != null) {
                    this.b = true;
                    View view = this.contentView;
                    Intrinsics.checkNotNull(view, "null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout");
                    ((ConstraintLayout) view).addView(this.c);
                } else {
                    this.a.y.onNext(Unit.INSTANCE);
                }
                objCreateFailure = Unit.INSTANCE;
                Result.m1866constructorimpl(objCreateFailure);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.a.l.rec5.w.nop", "olo", "java/lang/Throwable", ProfileManager.VERSION);
                objCreateFailure = ResultKt.createFailure(th);
                Result.m1866constructorimpl(objCreateFailure);
            }
            Throwable thM1869exceptionOrNullimpl = Result.m1869exceptionOrNullimpl(objCreateFailure);
            if (thM1869exceptionOrNullimpl != null) {
                this.a.y.onNext(Unit.INSTANCE);
                StringBuilder sb = StringBuilderCache.get();
                sb.append("财经组件初始化异常");
                sb.append(thM1869exceptionOrNullimpl.getMessage());
                ALogger.e("cjComponent", StringBuilderCache.release(sb));
            }
        }
    }

    public static void Ig(ViewOnClickListenerC21183617oN viewOnClickListenerC21183617oN, View view) {
        String simpleName;
        viewOnClickListenerC21183617oN.getClass();
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(viewOnClickListenerC21183617oN.toString());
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
            CatcherTrace.reportThrowable(e, "c.b.a.l.rec5.w.nop", "com_bytedance_android_live_recharge_widget_NoPasswordCjComponentWidget_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }
}
