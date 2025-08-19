package com.bytedance.android.live.broadcast.preview.ui.chooseuser;

import X.C0XNL;
import X.C1621630sBy;
import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.android.live.core.utils.UtilityKotlinExtentionsKt;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import defpackage.v2;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes23.dex */
public final class UserTypeFilterView extends LinearLayout implements View.OnClickListener {
    public static final /* synthetic */ int c = 0;
    public Map<Integer, View> a;
    public Function1<? super Integer, Unit> b;

    public final Function1<Integer, Unit> getOnFilterSelectedListener() {
        return this.b;
    }

    public final void setOnFilterSelectedListener(Function1<? super Integer, Unit> function1) {
        this.b = function1;
    }

    private final void setTextViewSelectedStyle(TextView textView) {
        if (textView != null) {
            textView.setTextColor(C1621630sBy.LJ(R.color.__res_0x7f062304));
        }
    }

    private final void setTextViewUnSelectedStyle(TextView textView) {
        if (textView != null) {
            textView.setTextColor(C1621630sBy.LJ(R.color.__res_0x7f06230b));
        }
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZIZ(this, view);
        } else {
            OperateMonitor.onClick(view, UserTypeFilterView.class.getName());
            LIZIZ(this, view);
        }
    }

    public final View LIZ(int i) {
        if (this.a == null) {
            this.a = new LinkedHashMap();
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = this.a.get(Integer.valueOf(i));
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById == null) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, i);
            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
                this.a.put(Integer.valueOf(i), viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById);
            } else {
                return null;
            }
        }
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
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
                CatcherTrace.reportThrowable(e, "c.b.a.l.bro.pre2.ui.chooseuser.UserTypeFilterView", "com_bytedance_android_live_broadcast_preview_ui_chooseuser_UserTypeFilterView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    private final void setSelectedFilter(int i) {
        TextView textView;
        setTextViewUnSelectedStyle((TextView) LIZ(R.id._1_2_res_0x7f0ab7e2));
        View viewLIZ = LIZ(R.id._1___res_0x7f0ab7ea);
        TextView textView2 = null;
        if (viewLIZ instanceof TextView) {
            textView = (TextView) viewLIZ;
        } else {
            textView = null;
        }
        setTextViewUnSelectedStyle(textView);
        setTextViewUnSelectedStyle((TextView) LIZ(R.id._1_9_res_0x7f0ab7e9));
        setTextViewUnSelectedStyle((TextView) LIZ(R.id._1_6_res_0x7f0ab7e6));
        setTextViewUnSelectedStyle((TextView) LIZ(R.id._1_8_res_0x7f0ab7e8));
        if (i != 0) {
            if (i != 1) {
                if (i != 2) {
                    if (i != 3) {
                        if (i == 4) {
                            View viewLIZ2 = LIZ(R.id._1___res_0x7f0ab7ea);
                            if (viewLIZ2 instanceof TextView) {
                                textView2 = (TextView) viewLIZ2;
                            }
                            setTextViewSelectedStyle(textView2);
                            return;
                        }
                        return;
                    }
                    setTextViewSelectedStyle((TextView) LIZ(R.id._1_8_res_0x7f0ab7e8));
                    return;
                }
                setTextViewSelectedStyle((TextView) LIZ(R.id._1_6_res_0x7f0ab7e6));
                return;
            }
            setTextViewSelectedStyle((TextView) LIZ(R.id._1_9_res_0x7f0ab7e9));
            return;
        }
        setTextViewSelectedStyle((TextView) LIZ(R.id._1_2_res_0x7f0ab7e2));
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public UserTypeFilterView(Context context, AttributeSet attributeSet) throws Throwable {
        super(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        this.a = new LinkedHashMap();
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(context), R.layout.__res_0x7f0d3ec7, this, true);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(LIZ(R.id._1_2_res_0x7f0ab7e2), this);
        View viewLIZ = LIZ(R.id._1___res_0x7f0ab7ea);
        if (viewLIZ != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewLIZ, this);
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(LIZ(R.id._1_9_res_0x7f0ab7e9), this);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(LIZ(R.id._1_6_res_0x7f0ab7e6), this);
        View viewLIZ2 = LIZ(R.id._1_8_res_0x7f0ab7e8);
        if (viewLIZ2 != null) {
            UtilityKotlinExtentionsKt.LJIJI(viewLIZ2);
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(LIZ(R.id._1_8_res_0x7f0ab7e8), this);
        setSelectedFilter(0);
    }

    public static void LIZIZ(UserTypeFilterView userTypeFilterView, View view) {
        Integer numValueOf;
        userTypeFilterView.getClass();
        String simpleName = null;
        if (view != null) {
            numValueOf = Integer.valueOf(view.getId());
        } else {
            numValueOf = null;
        }
        int i = 0;
        if (numValueOf != null) {
            if (numValueOf.intValue() == R.id._1_2_res_0x7f0ab7e2) {
                userTypeFilterView.setSelectedFilter(0);
            } else if (numValueOf.intValue() == R.id._1___res_0x7f0ab7ea) {
                i = 4;
                userTypeFilterView.setSelectedFilter(4);
            } else if (numValueOf.intValue() == R.id._1_9_res_0x7f0ab7e9) {
                i = 1;
                userTypeFilterView.setSelectedFilter(1);
            } else if (numValueOf.intValue() == R.id._1_6_res_0x7f0ab7e6) {
                i = 2;
                userTypeFilterView.setSelectedFilter(2);
            } else if (numValueOf.intValue() == R.id._1_8_res_0x7f0ab7e8) {
                i = 3;
                userTypeFilterView.setSelectedFilter(3);
            }
        }
        Function1<? super Integer, Unit> function1 = userTypeFilterView.b;
        if (function1 != null) {
            function1.invoke(Integer.valueOf(i));
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(userTypeFilterView.toString());
                sb.append(',');
                if (view != null) {
                    simpleName = view.getClass().getSimpleName();
                }
                sb.append(simpleName);
                sb.append(',');
                sb.append(strLIZ);
                C0XNL.LIZJ.LIZ(sb.toString());
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.l.bro.pre2.ui.chooseuser.UserTypeFilterView", "com_bytedance_android_live_broadcast_preview_ui_chooseuser_UserTypeFilterView_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }
}
