package X;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import defpackage.v2;

/* renamed from: X.08Vw, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes45.dex */
public final class C2171308Vw extends LinearLayout {
    public static int d = 12;
    public TextView a;
    public TextView b;
    public ImageView c;

    public final void LIZIZ() {
        this.c.setVisibility(8);
    }

    public final void LIZJ() {
        this.a.setVisibility(8);
    }

    public CharSequence getRightText() {
        return this.b.getText();
    }

    public void setIconClickListener(View.OnClickListener onClickListener) {
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this.c, onClickListener);
    }

    public void setRightColor(int i) {
        this.b.setTextColor(i);
    }

    public final void LJ(CharSequence charSequence) {
        this.a.setVisibility(0);
        this.a.setText(charSequence);
    }

    public final void LJFF(CharSequence charSequence) {
        this.b.setVisibility(0);
        if (charSequence != null) {
            this.b.setText(charSequence);
        }
    }

    public final void LIZ(C2171308Vw c2171308Vw) {
        ViewGroup.LayoutParams layoutParams = c2171308Vw.getLayoutParams();
        if (layoutParams == null && (layoutParams = generateDefaultLayoutParams()) == null) {
            throw new IllegalArgumentException("generateDefaultLayoutParams() cannot return null");
        }
        addViewInLayout(c2171308Vw, -1, layoutParams);
    }

    public final void LIZLLL(boolean z) {
        int i;
        this.c.setVisibility(0);
        ImageView imageView = this.c;
        if (z) {
            i = R.drawable.__res_0x7f0825ac;
        } else {
            i = R.drawable.__res_0x7f08521b;
        }
        imageView.setImageResource(i);
    }

    public C2171308Vw(Context context) throws Throwable {
        super(context, null, 0);
        setOrientation(1);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(context), R.layout.__res_0x7f0d1eaf, this, true);
        this.a = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.tv_left);
        this.b = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.tv_right);
        this.c = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.iv_icon);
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.v.JsonItemView", "com_ss_android_ugc_aweme_view_JsonItemView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: Removed duplicated region for block: B:6:0x000c A[PHI: r1
      0x000c: PHI (r1v1 float) = (r1v0 float), (r1v8 float) binds: [B:3:0x0004, B:5:0x000a] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void setTextSize(float r4) {
        /*
            r3 = this;
            r1 = 1094713344(0x41400000, float:12.0)
            int r0 = (r4 > r1 ? 1 : (r4 == r1 ? 0 : -1))
            if (r0 < 0) goto Lc
            r1 = 1106247680(0x41f00000, float:30.0)
            int r0 = (r4 > r1 ? 1 : (r4 == r1 ? 0 : -1))
            if (r0 <= 0) goto Ld
        Lc:
            r4 = r1
        Ld:
            int r0 = (int) r4
            X.C2171308Vw.d = r0
            android.widget.TextView r1 = r3.a
            float r0 = (float) r0
            r1.setTextSize(r0)
            android.widget.TextView r1 = r3.b
            int r0 = X.C2171308Vw.d
            float r0 = (float) r0
            r1.setTextSize(r0)
            android.widget.TextView r1 = r3.b
            r0 = -11905697(0xffffffffff4a555f, float:-2.6894733E38)
            r1.setTextColor(r0)
            int r0 = X.C2171308Vw.d
            float r2 = (float) r0
            android.content.res.Resources r0 = r3.getResources()
            android.util.DisplayMetrics r1 = r0.getDisplayMetrics()
            r0 = 1
            float r0 = android.util.TypedValue.applyDimension(r0, r2, r1)
            int r2 = (int) r0
            android.widget.ImageView r0 = r3.c
            android.view.ViewGroup$LayoutParams r1 = r0.getLayoutParams()
            android.widget.LinearLayout$LayoutParams r1 = (android.widget.LinearLayout.LayoutParams) r1
            r1.height = r2
            r1.width = r2
            int r0 = r2 / 5
            r1.topMargin = r0
            android.widget.ImageView r0 = r3.c
            com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(r0, r1)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C2171308Vw.setTextSize(float):void");
    }
}
