package X;

import android.content.Context;
import android.graphics.Typeface;
import android.text.SpannableStringBuilder;
import android.text.style.AbsoluteSizeSpan;
import android.view.MotionEvent;
import android.view.View;
import android.widget.LinearLayout;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.core.content.ContextCompat;
import com.GlobalProxyLancet;
import com.bytedance.android.ec.hybrid.ECHybrid;
import com.bytedance.android.ec.hybrid.list.util.ECDensityUtil;
import com.bytedance.android.ec.hybrid.service.IECFontService;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.android.ui.base.widget.round.BackgroundDrawable;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.facebook.drawee.view.SimpleDraweeView;
import com.ss.android.ugc.aweme.R;
import defpackage.v2;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0DYE, reason: invalid class name */
/* loaded from: classes53.dex */
public final class C0DYE extends LinearLayout {
    public final int a;
    public final int b;
    public final AppCompatTextView c;

    public final void LIZ(String str) {
        if (str == null) {
            return;
        }
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        spannableStringBuilder.append((CharSequence) "¥");
        spannableStringBuilder.setSpan(new AbsoluteSizeSpan(this.a), 0, spannableStringBuilder.length(), 17);
        if (str.length() == 0) {
            return;
        }
        spannableStringBuilder.append((CharSequence) str);
        spannableStringBuilder.setSpan(new AbsoluteSizeSpan(this.b), 1, spannableStringBuilder.length(), 17);
        this.c.setText(spannableStringBuilder);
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
                CatcherTrace.reportThrowable(e, "c.b.a.sh.ma.ho.car.hea1.cha1.cardview.leg8.pits31.MiaoShaPriceLabelView", "com_bytedance_android_shopping_mall_homepage_card_headercard_channel_cardview_legou_pits31_MiaoShaPriceLabelView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0DYE(Context context) {
        Typeface fontSync;
        super(context, null, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        View simpleDraweeView = new SimpleDraweeView(context);
        simpleDraweeView.setBackground(ContextCompat.getDrawable(context, R.drawable.__res_0x7f085af6));
        ECDensityUtil.INSTANCE.getClass();
        this.a = ECDensityUtil.LIZJ(10, context, true);
        this.b = ECDensityUtil.LIZJ(13, context, true);
        AppCompatTextView appCompatTextView = new AppCompatTextView(context);
        appCompatTextView.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(context, R.color.__res_0x7f0619e9));
        IECFontService iECFontServiceLIZ = ECHybrid.INSTANCE.LIZ();
        if (iECFontServiceLIZ != null && (fontSync = iECFontServiceLIZ.getFontSync("DouyinNumberABC", 400, false)) != null) {
            appCompatTextView.setTypeface(fontSync);
        }
        appCompatTextView.setPadding(ECDensityUtil.LIZJ(1, context, true), 0, ECDensityUtil.LIZJ(1, context, true), 0);
        this.c = appCompatTextView;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(this, new LinearLayout.LayoutParams(-2, -2));
        setOrientation(0);
        setGravity(16);
        setPaddingRelative(ECDensityUtil.LIZJ(4, context, true), 0, ECDensityUtil.LIZJ(10, context, true), 0);
        BackgroundDrawable backgroundDrawable = new BackgroundDrawable(context, null, true);
        backgroundDrawable.setBgColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#FFF4ED"));
        backgroundDrawable.setStrokeWidth(ECDensityUtil.LIZJ(Double.valueOf(0.5d), context, true));
        backgroundDrawable.setCornerRadius(ECDensityUtil.LIZJ(100, context, true));
        backgroundDrawable.invalidate();
        setBackground(backgroundDrawable);
        addView(simpleDraweeView, new LinearLayout.LayoutParams(-2, -2));
        addView(appCompatTextView, new LinearLayout.LayoutParams(-2, -2));
    }
}
