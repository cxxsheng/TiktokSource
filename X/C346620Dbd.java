package X;

import android.content.Context;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.core.view.ViewCompat;
import com.GlobalProxyLancet;
import com.bytedance.android.ec.hybrid.list.util.ECDensityUtil;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.android.ui.base.widget.round.BackgroundDrawable;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import defpackage.v2;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Dbd, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public final class C346620Dbd extends AppCompatTextView implements InterfaceC346660Dbh {
    public final int a;
    public final int b;

    @Override // X.InterfaceC346660Dbh
    public final View view() {
        return this;
    }

    @Override // androidx.appcompat.widget.AppCompatTextView, android.widget.TextView, android.view.View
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
                CatcherTrace.reportThrowable(e, "c.b.a.sh.ma.ho.car.hea1.cha1.cardview.leg8.pits31.BrandLabelView", "com_bytedance_android_shopping_mall_homepage_card_headercard_channel_cardview_legou_pits31_BrandLabelView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x0067  */
    @Override // X.InterfaceC346660Dbh
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJFF(com.bytedance.android.shopping.mall.homepage.card.headercard.model.ChannelVO r9, int r10) {
        /*
            r8 = this;
            android.text.SpannableStringBuilder r3 = new android.text.SpannableStringBuilder
            r3.<init>()
            int r5 = r8.b
            r7 = 0
            if (r9 == 0) goto L8d
            boolean r0 = r9.showItemPrice(r10)
            java.lang.Boolean r7 = java.lang.Boolean.valueOf(r0)
            boolean r0 = r9.showItemTag(r10)
            java.lang.Boolean r6 = java.lang.Boolean.valueOf(r0)
        L1a:
            java.lang.Boolean r2 = java.lang.Boolean.TRUE
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r7, r2)
            if (r0 == 0) goto L29
            java.lang.String r0 = "¥"
            r3.append(r0)
            int r5 = r8.a
        L29:
            if (r9 == 0) goto L8f
            java.lang.String r1 = r9.getItemPriceOrTag(r10)
            r4 = 0
            if (r1 == 0) goto L8f
            int r0 = r1.length()
            if (r0 == 0) goto L8f
            r3.append(r1)
            android.text.style.ForegroundColorSpan r1 = new android.text.style.ForegroundColorSpan
            r1.<init>(r5)
            int r0 = r3.length()
            r5 = 17
            r3.setSpan(r1, r4, r0, r5)
            int r1 = android.os.Build.VERSION.SDK_INT
            r0 = 28
            if (r1 < r0) goto L73
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r7, r2)
            if (r0 == 0) goto L80
            com.bytedance.android.ec.hybrid.ECHybrid r0 = com.bytedance.android.ec.hybrid.ECHybrid.INSTANCE
            com.bytedance.android.ec.hybrid.service.IECFontService r2 = r0.LIZ()
            if (r2 == 0) goto L73
            java.lang.String r1 = "DouyinNumberABC"
            r0 = 400(0x190, float:5.6E-43)
            android.graphics.Typeface r0 = r2.getFontSync(r1, r0, r4)
        L65:
            if (r0 == 0) goto L73
            android.text.style.TypefaceSpan r1 = new android.text.style.TypefaceSpan
            r1.<init>(r0)
            int r0 = r3.length()
            r3.setSpan(r1, r4, r0, r5)
        L73:
            int r0 = r3.length()
            if (r0 == 0) goto L8f
            r8.setText(r3)
            r8.setVisibility(r4)
            return
        L80:
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r6, r2)
            if (r0 == 0) goto L73
            java.lang.String r0 = "PingFang SC"
            android.graphics.Typeface r0 = android.graphics.Typeface.create(r0, r4)
            goto L65
        L8d:
            r6 = r7
            goto L1a
        L8f:
            r0 = 8
            r8.setVisibility(r0)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C346620Dbd.LJFF(com.bytedance.android.shopping.mall.homepage.card.headercard.model.ChannelVO, int):void");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C346620Dbd(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        this.a = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(context, R.color.__res_0x7f0619e9);
        this.b = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#99663A");
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(this, new ViewGroup.LayoutParams(-1, -2));
        BackgroundDrawable backgroundDrawable = new BackgroundDrawable(context, attributeSet, true);
        backgroundDrawable.setBgColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#FFFCF6"));
        ECDensityUtil eCDensityUtil = ECDensityUtil.INSTANCE;
        Double dValueOf = Double.valueOf(0.5d);
        eCDensityUtil.getClass();
        backgroundDrawable.setStrokeWidth(ECDensityUtil.LIZJ(dValueOf, context, true));
        backgroundDrawable.setCornerRadius(ECDensityUtil.LIZJ(4, context, true));
        backgroundDrawable.setStrokeColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#F1E1C1"));
        backgroundDrawable.invalidate();
        setBackground(backgroundDrawable);
        setSingleLine();
        setGravity(17);
        ViewCompat.setPaddingRelative(this, ECDensityUtil.LIZJ(1, context, true), 0, ECDensityUtil.LIZJ(1, context, true), 0);
        setTextSize(0, ECDensityUtil.LIZJ(9, context, true));
        setEllipsize(TextUtils.TruncateAt.END);
    }
}
