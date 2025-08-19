package X;

import android.content.Context;
import android.text.SpannableString;
import android.text.SpannableStringBuilder;
import android.text.TextPaint;
import android.text.method.LinkMovementMethod;
import android.text.style.AbsoluteSizeSpan;
import android.text.style.ClickableSpan;
import android.text.style.StyleSpan;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.minigame.merge.appbase.util.ResUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import defpackage.v2;

/* renamed from: X.05HW, reason: invalid class name */
/* loaded from: classes23.dex */
public final class C05HW extends FrameLayout {
    public ImageView a;
    public TextView b;
    public String c;
    public SpannableString d;
    public C05HY e;

    public void setOnRetrySpanClickListener(C05HY c05hy) {
        this.e = c05hy;
    }

    public C05HW(Context context) {
        super(context);
        FrameLayout.inflate(context, R.layout.__res_0x7f0d2584, this);
        setBackgroundColor(-1);
        setErrorCode(1);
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
                CatcherTrace.reportThrowable(e, "c.mi.me.m.fee2.ent.ErrorView", "com_minigame_merge_miniapp_feedback_entrance_ErrorView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public void setErrorCode(int i) {
        if (this.a == null) {
            this.a = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.nmf);
        }
        if (this.b == null) {
            TextView textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.nrc);
            this.b = textView;
            textView.setMovementMethod(LinkMovementMethod.getInstance());
        }
        if (i != 0) {
            this.a.setImageResource(R.drawable.__res_0x7f08483b);
            this.c = getResources().getString(R.string.__res_0x7f115a11);
        } else {
            this.a.setImageResource(R.drawable.__res_0x7f084853);
            this.c = getResources().getString(R.string.__res_0x7f115a2c);
        }
        if (this.d == null) {
            SpannableString spannableString = new SpannableString(getResources().getString(R.string.__res_0x7f11597e));
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_SetSpanLancet_setSpan(spannableString, new AbsoluteSizeSpan((int) this.b.getTextSize()), 0, spannableString.length(), 33);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_SetSpanLancet_setSpan(spannableString, new ClickableSpan() { // from class: X.05HX
                @Override // android.text.style.ClickableSpan
                public final void onClick(View view) {
                    C05HY c05hy = this.a.e;
                    if (c05hy != null) {
                        c05hy.onClick();
                    }
                }

                @Override // android.text.style.ClickableSpan, android.text.style.CharacterStyle
                public final void updateDrawState(TextPaint textPaint) {
                    super.updateDrawState(textPaint);
                    textPaint.setColor(ResUtils.getColor(R.color.__res_0x7f06133f));
                    textPaint.setUnderlineText(true);
                }
            }, 0, spannableString.length(), 17);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_SetSpanLancet_setSpan(spannableString, new StyleSpan(0), 0, spannableString.length(), 33);
            this.d = spannableString;
        }
        this.b.setText(new SpannableStringBuilder(this.c).append((CharSequence) " ").append((CharSequence) this.d));
    }
}
