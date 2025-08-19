package X;

import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.android.live.core.utils.UtilityKotlinExtentionsKt;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import defpackage.v2;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.040O, reason: invalid class name */
/* loaded from: classes12.dex */
public abstract class C040O extends LinearLayout {
    public abstract String getDescription();

    public View getRightView() {
        return null;
    }

    public int getDescriptionColor() {
        return C1621630sBy.LJ(R.color.__res_0x7f062342);
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        Boolean boolValueOf = Boolean.valueOf(super.onTouchEvent(motionEvent));
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, motionEvent, this);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.l.o.im.ba.v.settingdialog.SettingItemView", "com_bytedance_android_live_openplatform_impl_base_view_settingdialog_SettingItemView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C040O(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        TextView textView = new TextView(getContext());
        setOrientation(0);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(this, new LinearLayout.LayoutParams(-1, UtilityKotlinExtentionsKt.LJIIJ(52)));
        setGravity(17);
        setPadding(UtilityKotlinExtentionsKt.LJIIJ(16), 0, UtilityKotlinExtentionsKt.LJIIJ(16), 0);
        textView.setText(getDescription());
        textView.setTextSize(14.0f);
        textView.setTextColor(getDescriptionColor());
        addView(textView, new LinearLayout.LayoutParams(0, -2, 1.0f));
        View rightView = getRightView();
        if (rightView != null) {
            addView(rightView);
        }
    }
}
