package X;

import Y.ACListenerS29S1100000_2;
import android.content.Context;
import android.text.TextUtils;
import android.view.MotionEvent;
import android.view.View;
import android.widget.LinearLayout;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.image.DuxImageView;
import com.bytedance.dux.text.DuxTextView;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import com.ss.android.ugc.tools.utils.UIUtils;
import defpackage.v2;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.05I1, reason: invalid class name */
/* loaded from: classes23.dex */
public final class C05I1 extends LinearLayout {
    public String a;

    public final String getEnterFrom() {
        return this.a;
    }

    public final void setEnterFrom(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.a = str;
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.f.pla1.bu.mai1.vid209.tag.PreferenceTagView", "com_ss_android_ugc_aweme_feed_plato_business_mainarchitecture_videofrompreference_tag_PreferenceTagView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C05I1(Context context, C967250bAW tagConfig) {
        super(context, null, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(tagConfig, "tagConfig");
        this.a = "";
        DuxTextView duxTextView = new DuxTextView(context, null, 0);
        duxTextView.setMaxLines(1);
        duxTextView.setEllipsize(TextUtils.TruncateAt.END);
        duxTextView.setGravity(17);
        duxTextView.setText(tagConfig.LIZJ());
        duxTextView.setTextSize(1, 12.0f);
        duxTextView.setTextColor(-1);
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-2, -2);
        int iDip2Px = (int) UIUtils.dip2Px(context, 4.0f);
        int iDip2Px2 = (int) UIUtils.dip2Px(context, 1.5f);
        layoutParams.setMarginStart(iDip2Px);
        layoutParams.topMargin = iDip2Px2;
        layoutParams.bottomMargin = iDip2Px2;
        layoutParams.gravity = 16;
        addView(duxTextView, layoutParams);
        DuxImageView duxImageView = new DuxImageView(context, null, 6, 0);
        duxImageView.setImageResource(R.drawable.__res_0x7f08156f);
        int iDip2Px3 = (int) UIUtils.dip2Px(context, 12.0f);
        LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(iDip2Px3, iDip2Px3);
        layoutParams2.setMarginEnd((int) UIUtils.dip2Px(context, 2.0f));
        layoutParams2.gravity = 16;
        addView(duxImageView, layoutParams2);
        final ACListenerS29S1100000_2 aCListenerS29S1100000_2 = new ACListenerS29S1100000_2(this, tagConfig.LIZLLL(), 53);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this, new View.OnClickListener(aCListenerS29S1100000_2) { // from class: X.04kb
            public final long a;
            public final View.OnClickListener b;
            public long c;

            {
                Intrinsics.checkNotNullParameter(aCListenerS29S1100000_2, "origin");
                this.a = 1000L;
                this.b = aCListenerS29S1100000_2;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                ViewEventTracker.onViewClick(view);
                if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                    LIZ(this, view);
                } else {
                    OperateMonitor.onClick(view, ViewOnClickListenerC1228604kb.class.getName());
                    LIZ(this, view);
                }
            }

            public static void LIZ(ViewOnClickListenerC1228604kb viewOnClickListenerC1228604kb, View view) {
                String simpleName;
                viewOnClickListenerC1228604kb.getClass();
                if (System.currentTimeMillis() - viewOnClickListenerC1228604kb.c >= viewOnClickListenerC1228604kb.a) {
                    viewOnClickListenerC1228604kb.c = System.currentTimeMillis();
                    viewOnClickListenerC1228604kb.b.onClick(view);
                }
                try {
                    if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                        String strLIZ = v2.LIZ();
                        StringBuilder sb = new StringBuilder();
                        sb.append(System.currentTimeMillis());
                        sb.append(",2,");
                        sb.append(viewOnClickListenerC1228604kb.toString());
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
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.f.pla1.bu.mai1.ut.PreventJitterClickProxy", "com_ss_android_ugc_aweme_feed_plato_business_mainarchitecture_utils_PreventJitterClickProxy_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                }
            }
        });
        setBackgroundResource(R.drawable.__res_0x7f081328);
    }
}
