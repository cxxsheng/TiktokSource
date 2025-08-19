package X;

import android.content.Context;
import android.view.MotionEvent;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.android.ec.sdk.helper.ECHostUIService;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.commerce.base.dimens.DimensUtilKt;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import defpackage.v2;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS835S0100000_4;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.08gW, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes45.dex */
public final class C2222508gW extends LinearLayout {
    public final Lazy a;
    public final Lazy b;

    public final TextView getTheKeyView() {
        return (TextView) this.a.getValue();
    }

    public final TextView getTheValueView() {
        return (TextView) this.b.getValue();
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        Boolean boolValueOf = Boolean.valueOf(super.onTouchEvent(motionEvent));
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, motionEvent, this);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.e.com.im.deb1.JsonDisplayItemView", "com_bytedance_android_ec_common_impl_debugtool_JsonDisplayItemView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2222508gW(final Context context) {
        super(context, null, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        this.a = LazyKt__LazyJVMKt.lazy(new ALambdaS835S0100000_4(context, 16));
        this.b = LazyKt__LazyJVMKt.lazy(new ALambdaS835S0100000_4(context, 17));
        setOrientation(0);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(this, new LinearLayout.LayoutParams(-1, -2));
        TextView theKeyView = getTheKeyView();
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(0, -2);
        layoutParams.weight = 1.0f;
        layoutParams.rightMargin = DimensUtilKt.getDp(10);
        addView(theKeyView, layoutParams);
        TextView theValueView = getTheValueView();
        LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(0, -2);
        layoutParams2.weight = 2.0f;
        addView(theValueView, layoutParams2);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnLongClickListener(getTheKeyView(), new View.OnLongClickListener() { // from class: X.08gX
            @Override // android.view.View.OnLongClickListener
            public final boolean onLongClick(View view) {
                if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                    return LIZ(this, view);
                }
                OperateMonitor.onLongClick(view, ViewOnLongClickListenerC2222608gX.class.getName());
                return LIZ(this, view);
            }

            public static boolean LIZ(ViewOnLongClickListenerC2222608gX viewOnLongClickListenerC2222608gX, View view) {
                String simpleName;
                try {
                    if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                        String strLIZ = v2.LIZ();
                        StringBuilder sb = new StringBuilder();
                        sb.append(System.currentTimeMillis());
                        sb.append(",3,");
                        sb.append(viewOnLongClickListenerC2222608gX.toString());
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
                    CatcherTrace.reportThrowable(e, "c.b.a.e.com.im.deb1.JsonDisplayItemView$3", "com_bytedance_android_ec_common_impl_debugtool_JsonDisplayItemView$3_com_bytedance_android_replay_business_touch_TouchEventLancet_onLongClick", "java/lang/Exception", ProfileManager.VERSION);
                }
                C300050Bii.LIZ(context, this.getTheKeyView().getText().toString());
                ECHostUIService.INSTANCE.showToast(context, this.getTheKeyView().getText().toString(), true, false);
                if (Boolean.TRUE != null) {
                    return true;
                }
                throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
            }
        });
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnLongClickListener(getTheValueView(), new View.OnLongClickListener() { // from class: X.08gY
            @Override // android.view.View.OnLongClickListener
            public final boolean onLongClick(View view) {
                if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                    return LIZ(this, view);
                }
                OperateMonitor.onLongClick(view, ViewOnLongClickListenerC2222708gY.class.getName());
                return LIZ(this, view);
            }

            public static boolean LIZ(ViewOnLongClickListenerC2222708gY viewOnLongClickListenerC2222708gY, View view) {
                String simpleName;
                try {
                    if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                        String strLIZ = v2.LIZ();
                        StringBuilder sb = new StringBuilder();
                        sb.append(System.currentTimeMillis());
                        sb.append(",3,");
                        sb.append(viewOnLongClickListenerC2222708gY.toString());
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
                    CatcherTrace.reportThrowable(e, "c.b.a.e.com.im.deb1.JsonDisplayItemView$4", "com_bytedance_android_ec_common_impl_debugtool_JsonDisplayItemView$4_com_bytedance_android_replay_business_touch_TouchEventLancet_onLongClick", "java/lang/Exception", ProfileManager.VERSION);
                }
                C300050Bii.LIZ(context, this.getTheValueView().getText().toString());
                ECHostUIService.INSTANCE.showToast(context, this.getTheValueView().getText().toString(), true, false);
                if (Boolean.TRUE != null) {
                    return true;
                }
                throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
            }
        });
    }
}
