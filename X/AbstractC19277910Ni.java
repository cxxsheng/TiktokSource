package X;

import android.content.Context;
import android.graphics.drawable.GradientDrawable;
import android.os.Looper;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.text.DuxTextView;
import com.bytedance.dux.tools.DuxUnitExtensionKt;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.experiment.HomepageBubbleAdaptLargeFontExp;
import com.ss.android.ugc.aweme.homepage.bubble.expr.HomeTabBubbleStyleExpr;
import defpackage.v2;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.10Ni, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes33.dex */
public abstract class AbstractC19277910Ni extends FrameLayout {
    public final AbstractC1022410cbU a;
    public int b;

    public abstract void LJ();

    public void setChildViewClickListener(Map<String, ? extends View.OnClickListener> listeners) {
        Intrinsics.checkNotNullParameter(listeners, "listeners");
    }

    public final AbstractC1022410cbU getBaseBubble() {
        return this.a;
    }

    public final int getFontColor() {
        return this.b;
    }

    public final boolean LIZ() {
        if (this.b == GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(getContext(), R.color.ConstTextInverse)) {
            return true;
        }
        return false;
    }

    public void LJFF() {
        if (HomeTabBubbleStyleExpr.LIZJ()) {
            setPadding(DuxUnitExtensionKt.dp2px(12), DuxUnitExtensionKt.dp2px(12), DuxUnitExtensionKt.dp2px(12), DuxUnitExtensionKt.dp2px(12));
        } else {
            setPadding(DuxUnitExtensionKt.dp2px(10), DuxUnitExtensionKt.dp2px(10), DuxUnitExtensionKt.dp2px(10), DuxUnitExtensionKt.dp2px(11));
        }
    }

    public final void setFontColor(int i) {
        this.b = i;
    }

    public static int LIZJ(int i) {
        return (int) (DuxUnitExtensionKt.dp2px(LIZIZ(i)) + 0.5f);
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ho.bub.bubblelayout.BubbleContentLayout", "com_ss_android_ugc_aweme_homepage_bubble_bubblelayout_BubbleContentLayout_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x0037  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static float LIZIZ(int r2) {
        /*
            com.ss.ugc.aweme.large_font_mode_api.service.ILargeFontModeService r0 = com.ss.ugc.aweme.large_font_mode_impl.service.LargeFontModeService.LIZ()
            if (r0 == 0) goto L37
            com.ss.ugc.aweme.large_font_mode_api.enums.FontMode r0 = r0.getFontMode()
            if (r0 == 0) goto L37
            int[] r1 = X.C951470al4.LIZ
            int r0 = r0.ordinal()
            r1 = r1[r0]
            r0 = 1
            if (r1 == r0) goto L29
            r0 = 2
            if (r1 != r0) goto L37
            float r1 = (float) r2
            java.util.Map<java.lang.String, java.lang.Float> r0 = com.ss.android.ugc.aweme.experiment.HomepageBubbleAdaptLargeFontConfig.LIZ
            com.ss.ugc.aweme.large_font_mode_api.enums.FontMode r0 = com.ss.ugc.aweme.large_font_mode_api.enums.FontMode.LargeFont115
            java.lang.String r0 = r0.getModeId()
            float r0 = com.ss.android.ugc.aweme.experiment.HomepageBubbleAdaptLargeFontConfig.LIZ(r0)
        L27:
            float r1 = r1 * r0
            return r1
        L29:
            float r1 = (float) r2
            java.util.Map<java.lang.String, java.lang.Float> r0 = com.ss.android.ugc.aweme.experiment.HomepageBubbleAdaptLargeFontConfig.LIZ
            com.ss.ugc.aweme.large_font_mode_api.enums.FontMode r0 = com.ss.ugc.aweme.large_font_mode_api.enums.FontMode.LargeFont130
            java.lang.String r0 = r0.getModeId()
            float r0 = com.ss.android.ugc.aweme.experiment.HomepageBubbleAdaptLargeFontConfig.LIZ(r0)
            goto L27
        L37:
            float r1 = (float) r2
            java.util.Map<java.lang.String, java.lang.Float> r0 = com.ss.android.ugc.aweme.experiment.HomepageBubbleAdaptLargeFontConfig.LIZ
            com.ss.ugc.aweme.large_font_mode_api.enums.FontMode r0 = com.ss.ugc.aweme.large_font_mode_api.enums.FontMode.FollowSystem
            java.lang.String r0 = r0.getModeId()
            float r0 = com.ss.android.ugc.aweme.experiment.HomepageBubbleAdaptLargeFontConfig.LIZ(r0)
            goto L27
        */
        throw new UnsupportedOperationException("Method not decompiled: X.AbstractC19277910Ni.LIZIZ(int):float");
    }

    public final void LIZLLL(DuxTextView duxTextView) {
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(duxTextView, new ViewGroup.LayoutParams(-2, -2));
        if (HomeTabBubbleStyleExpr.LIZJ()) {
            duxTextView.setTextSize(2, 13.0f);
        } else {
            duxTextView.setTextSize(2, 14.0f);
        }
        if (HomepageBubbleAdaptLargeFontExp.LIZ()) {
            duxTextView.getLayoutParams().height = LIZJ(20);
            duxTextView.setGravity(16);
            duxTextView.setTextSize(1, LIZIZ(14));
        }
        duxTextView.setTypeface(HomeTabBubbleStyleExpr.LIZ().LIZ);
        duxTextView.setTextAlignment(5);
        duxTextView.setTextColor(this.b);
        duxTextView.setMaxLines(1);
        duxTextView.setText(C1345890l1E.LIZ(12, (String) duxTextView.getText(), "..."));
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AbstractC19277910Ni(Context context, AbstractC1022410cbU baseBubble) {
        int iIntValue;
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(baseBubble, "baseBubble");
        this.a = baseBubble;
        Integer num = baseBubble.LJII;
        if (num != null) {
            Intrinsics.checkNotNull(num);
            iIntValue = num.intValue();
        } else {
            C2266561Dgp c2266561Dgp = C2266561Dgp.LIZ;
            String str = baseBubble.LIZ;
            c2266561Dgp.getClass();
            if (C2266561Dgp.LIZJ(str)) {
                iIntValue = HomeTabBubbleStyleExpr.LIZ().LIZIZ;
            } else {
                iIntValue = HomeTabBubbleStyleExpr.LIZ().LIZJ;
            }
        }
        this.b = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(getContext(), iIntValue);
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-2, -2);
        layoutParams.height = DuxUnitExtensionKt.dp2px(40);
        if (Looper.getMainLooper() != Looper.myLooper()) {
            synchronized (C818160VwR.g) {
                super.setLayoutParams(layoutParams);
            }
        } else {
            super.setLayoutParams(layoutParams);
        }
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setCornerRadius(DuxUnitExtensionKt.dp2px(8));
        LJFF();
        setBackground(gradientDrawable);
        LJ();
    }
}
