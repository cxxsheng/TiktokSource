package X;

import android.content.Context;
import android.text.TextUtils;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.android.live.core.utils.UtilityKotlinExtentionsKt;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import defpackage.v2;

/* renamed from: X.04AE, reason: invalid class name */
/* loaded from: classes12.dex */
public final class C04AE extends LinearLayout {
    public final TextView a;
    public final TextView b;
    public final TextView c;
    public ViewGroup d;

    public final ViewGroup getMAuditionContainer() {
        return this.d;
    }

    public final TextView getMTvAuthorName() {
        return this.b;
    }

    public final TextView getMTvDuration() {
        return this.c;
    }

    public final TextView getMTvMusicName() {
        return this.a;
    }

    public final void setMAuditionContainer(ViewGroup viewGroup) {
        this.d = viewGroup;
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
                CatcherTrace.reportThrowable(e, "c.b.a.l.sol.v.SoloKtvMusicAudition", "com_bytedance_android_live_soloktv_view_SoloKtvMusicAudition_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public C04AE(Context context) {
        super(context, null);
        TextView textView = new TextView(context);
        textView.setTextSize(1, 20.0f);
        textView.setLines(1);
        textView.setMaxEms(10);
        textView.setEllipsize(TextUtils.TruncateAt.END);
        textView.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#ffffff"));
        this.a = textView;
        TextView textView2 = new TextView(context);
        textView2.setTextSize(1, 14.0f);
        textView2.setLines(1);
        textView2.setMaxEms(10);
        textView2.setEllipsize(TextUtils.TruncateAt.END);
        textView2.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#E6ffffff"));
        this.b = textView2;
        TextView textView3 = new TextView(context);
        textView3.setTextSize(1, 14.0f);
        textView3.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#E6ffffff"));
        this.c = textView3;
        setOrientation(1);
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-2, -2);
        layoutParams.gravity = 1;
        addView(textView, layoutParams);
        View view = new View(context);
        LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(-1, UtilityKotlinExtentionsKt.LJIIJ(1));
        layoutParams2.topMargin = UtilityKotlinExtentionsKt.LJIIJ(3);
        layoutParams2.bottomMargin = UtilityKotlinExtentionsKt.LJIIJ(3);
        addView(view, layoutParams2);
        LinearLayout linearLayout = new LinearLayout(context);
        this.d = linearLayout;
        linearLayout.addView(textView2);
        View view2 = new View(linearLayout.getContext());
        view2.setBackgroundColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#ffffff"));
        LinearLayout.LayoutParams layoutParams3 = new LinearLayout.LayoutParams(UtilityKotlinExtentionsKt.LJIIJ(1), -1);
        layoutParams3.leftMargin = UtilityKotlinExtentionsKt.LJIIJ(3);
        layoutParams3.rightMargin = UtilityKotlinExtentionsKt.LJIIJ(3);
        layoutParams3.topMargin = UtilityKotlinExtentionsKt.LJIIJ(3);
        layoutParams3.bottomMargin = UtilityKotlinExtentionsKt.LJIIJ(3);
        linearLayout.addView(view2, layoutParams3);
        linearLayout.addView(textView3);
        LinearLayout.LayoutParams layoutParams4 = new LinearLayout.LayoutParams(-2, -2);
        layoutParams4.gravity = 1;
        addView(linearLayout, layoutParams4);
    }
}
