package X;

import android.content.Context;
import android.graphics.Typeface;
import android.view.MotionEvent;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.view.ViewCompat;
import com.GlobalProxyLancet;
import com.bytedance.android.live.ktv.common.ordersong.theme.KtvOrderSongThemeManager;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.timon.scenecontext.util.SceneContextHookUtil;
import defpackage.v2;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.043y, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes12.dex */
public final class C10795043y extends TextView {
    public final void LIZ(boolean z) {
        if (z) {
            KtvOrderSongThemeManager.LIZLLL(10, this);
            setTypeface(Typeface.defaultFromStyle(1));
        } else {
            KtvOrderSongThemeManager.LIZLLL(KtvOrderSongThemeManager.LIZ, this);
            setTypeface(Typeface.defaultFromStyle(0));
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C10795043y(Context context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        setId(ViewCompat.generateViewId());
        SceneContextHookUtil.setViewInvokePoint(this, "com.bytedance.android.live.ktv.common.commonui.TabTextView.<init>()");
        ConstraintLayout.LayoutParams layoutParams = new ConstraintLayout.LayoutParams(-2, -2);
        layoutParams.topToTop = 0;
        layoutParams.startToStart = 0;
        layoutParams.endToEnd = 0;
        layoutParams.bottomToBottom = 0;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(this, layoutParams);
        setVisibility(0);
        setIncludeFontPadding(false);
        setMaxLines(1);
        setGravity(17);
        setTextSize(1, 15.0f);
        LIZ(false);
    }

    @Override // android.widget.TextView, android.view.View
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
                CatcherTrace.reportThrowable(e, "c.b.a.l.kt.com.com175.TabTextView", "com_bytedance_android_live_ktv_common_commonui_TabTextView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }
}
