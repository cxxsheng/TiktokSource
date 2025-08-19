package X;

import android.content.Context;
import android.graphics.drawable.GradientDrawable;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.FrescoHelper;
import com.ss.android.ugc.aweme.base.ui.RemoteImageView;
import com.ss.android.ugc.aweme.qrcode.data.QRStyleModel;
import com.ss.android.ugc.aweme.qrcode.experiments.QRCodeTemplateConfig;
import com.ss.android.ugc.aweme.share.DefaultShareMultiAppResServiceImp;
import defpackage.v2;

/* renamed from: X.15si, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes38.dex */
public final class C20700915si extends LinearLayout {
    public Context a;
    public RemoteImageView b;
    public RemoteImageView c;
    public DmtTextView d;
    public DmtTextView e;
    public DmtTextView f;
    public RelativeLayout g;
    public View h;
    public ImageView i;
    public DmtTextView j;

    public ImageView getQRView() {
        return this.b;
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.qr.userqr.ui.QRCodeCardViewV3ForSaveImage", "com_ss_android_ugc_aweme_qrcode_userqr_ui_QRCodeCardViewV3ForSaveImage_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public C20700915si(Context context) throws Throwable {
        super(context, null, 0);
        this.a = context;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(context), R.layout.__res_0x7f0d44b9, this, true);
        this.c = (RemoteImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id._4mj_res_0x7f0ac6a2);
        this.d = (DmtTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id._2r__res_0x7f0abaea);
        this.e = (DmtTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id._16j_res_0x7f0ab6de);
        this.f = (DmtTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id._2___res_0x7f0abe12);
        this.b = (RemoteImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.nix);
        this.g = (RelativeLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.wd__res_0x7f0a92cb);
        this.h = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id._4s__res_0x7f0ac7b2);
        this.i = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.logo);
        this.j = (DmtTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id._2_7_res_0x7f0abde7);
        this.i.setImageResource(DefaultShareMultiAppResServiceImp.LIZ().getShareCardLogoDes());
        this.j.setText(DefaultShareMultiAppResServiceImp.LIZ().getShareSaveDesRes(context));
    }

    public void setConfig(QRStyleModel qRStyleModel) {
        QRCodeTemplateConfig template = qRStyleModel.getTemplate();
        if (template == null) {
            return;
        }
        if (!TextUtils.isEmpty(template.getTemplateStartColor()) && !TextUtils.isEmpty(template.getTemplateEndColor())) {
            RelativeLayout relativeLayout = this.g;
            String templateStartColor = template.getTemplateStartColor();
            String templateEndColor = template.getTemplateEndColor();
            GradientDrawable gradientDrawable = new GradientDrawable();
            gradientDrawable.setGradientType(1);
            gradientDrawable.setColors(new int[]{C019X.LIZ(0, templateStartColor), C019X.LIZ(0, templateEndColor)});
            gradientDrawable.setGradientRadius(UIUtils.getScreenHeight(this.a) / 2);
            relativeLayout.setBackgroundDrawable(gradientDrawable);
        }
        if (!TextUtils.isEmpty(template.getTemplateImageUrl())) {
            this.c.setVisibility(0);
            FrescoHelper.bindImage(this.c, template.getTemplateImageUrl());
        } else {
            this.c.setVisibility(8);
        }
        if (qRStyleModel.isAigc()) {
            this.b.setBackgroundColor(0);
            this.h.setBackgroundColor(0);
        } else if (!TextUtils.isEmpty(template.getTemplateQRCodeColor())) {
            LIZ(this.b, template.getTemplateQRCodeColor(), 120.0f);
            LIZ(this.h, template.getTemplateQRCodeColor(), 29.0f);
        }
        requestLayout();
    }

    /* JADX WARN: Removed duplicated region for block: B:35:0x0086  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x009f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void setParams(com.ss.android.ugc.aweme.qrcode.QRCodeParams r14) {
        /*
            r13 = this;
            com.bytedance.ies.dmt.ui.widget.DmtTextView r3 = r13.d
            int r4 = r14.type
            java.lang.String r12 = ""
            r11 = 71
            r10 = 23
            r9 = 17
            r8 = 7
            r7 = 4
            r6 = 3
            r2 = 2
            r1 = 1
            if (r4 == r1) goto Lbb
            if (r4 == r2) goto Lbb
            if (r4 == r6) goto Lbb
            if (r4 == r7) goto Lbb
            r0 = 5
            if (r4 == r0) goto Lbb
            if (r4 == r8) goto Lbb
            r0 = 8
            if (r4 == r0) goto Lbb
            r0 = 9
            if (r4 == r0) goto Lbb
            r0 = 11
            if (r4 == r0) goto Lbb
            if (r4 == r9) goto Lbb
            if (r4 == r10) goto Lbb
            if (r4 == r11) goto Lbb
            r0 = r12
        L31:
            r3.setText(r0)
            java.lang.StringBuilder r3 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "save, bindDouyinId"
            r3.append(r0)
            java.lang.String r0 = r14.douyinId
            r3.append(r0)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r3)
            X.C19404610p7.LIZ(r0)
            java.lang.String r0 = r14.douyinId
            boolean r0 = android.text.TextUtils.isEmpty(r0)
            if (r0 != 0) goto L68
            com.bytedance.ies.dmt.ui.widget.DmtTextView r4 = r13.e
            java.lang.StringBuilder r3 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "抖音号："
            r3.append(r0)
            java.lang.String r0 = r14.douyinId
            r3.append(r0)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r3)
            r4.setText(r0)
        L68:
            com.bytedance.ies.dmt.ui.widget.DmtTextView r5 = r13.f
            android.content.Context r4 = r13.a
            int r0 = r14.type
            r3 = 0
            if (r0 == r1) goto Lad
            if (r0 == r2) goto L9f
            r2 = 2131845338(0x7f1160da, float:1.9324094E38)
            if (r0 == r6) goto L94
            if (r0 == r7) goto L91
            if (r0 == r8) goto L91
            if (r0 == r9) goto L86
            if (r0 == r10) goto L9f
            if (r0 == r11) goto L86
        L82:
            r5.setText(r12)
            return
        L86:
            java.lang.Object[] r1 = new java.lang.Object[r1]
            java.lang.String r0 = r14.describe
            r1[r3] = r0
            java.lang.String r12 = r4.getString(r2, r1)
            goto L82
        L91:
            java.lang.String r12 = r14.describe
            goto L82
        L94:
            java.lang.Object[] r1 = new java.lang.Object[r1]
            java.lang.String r0 = r14.describe
            r1[r3] = r0
            java.lang.String r12 = r4.getString(r2, r1)
            goto L82
        L9f:
            java.lang.Object[] r1 = new java.lang.Object[r1]
            java.lang.String r0 = r14.describe
            r1[r3] = r0
            r0 = 2131840900(0x7f114f84, float:1.9315093E38)
            java.lang.String r12 = r4.getString(r0, r1)
            goto L82
        Lad:
            java.lang.Object[] r1 = new java.lang.Object[r1]
            java.lang.String r0 = r14.describe
            r1[r3] = r0
            r0 = 2131867831(0x7f11b8b7, float:1.9369715E38)
            java.lang.String r12 = r4.getString(r0, r1)
            goto L82
        Lbb:
            java.lang.String r0 = r14.title
            goto L31
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C20700915si.setParams(com.ss.android.ugc.aweme.qrcode.QRCodeParams):void");
    }

    public final void LIZ(View view, String str, float f) {
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setCornerRadius(UIUtils.dip2Px(this.a, f));
        if (TextUtils.isEmpty(str)) {
            gradientDrawable.setColor(-1);
        } else {
            gradientDrawable.setColor(C019X.LIZ(0, str));
        }
        view.setBackgroundDrawable(gradientDrawable);
    }
}
