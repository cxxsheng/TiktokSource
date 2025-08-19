package X;

import android.content.Context;
import android.graphics.Bitmap;
import android.os.Bundle;
import android.view.MotionEvent;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.commerce.base.util.ScreenUtil;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.lighten.core.Lighten;
import com.bytedance.lighten.core.LightenImageRequestBuilder;
import com.bytedance.lighten.core.listener.DummyImageLoadListener;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.utils.UnitUtils;
import defpackage.v2;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.random.Random;
import kotlin.ranges.IntRange;
import kotlin.ranges.RangesKt___RangesKt;

/* renamed from: X.0Vun, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public final class C817140Vun extends FrameLayout {
    public final String a;
    public final Bitmap b;
    public final Function2<Boolean, String, Unit> c;
    public ConstraintLayout d;
    public ImageView e;

    public final Function2<Boolean, String, Unit> getCallback() {
        return this.c;
    }

    public final ConstraintLayout getMRootView() {
        return this.d;
    }

    public final ImageView getMScreenShotImageView() {
        return this.e;
    }

    public final String getQrUrl() {
        return this.a;
    }

    public final Bitmap getScreenshotImg() {
        return this.b;
    }

    public final int getQrBackGround() {
        int iRandom = RangesKt___RangesKt.random(new IntRange(1, 2), Random.Default);
        Intrinsics.checkNotNull(Integer.valueOf(iRandom), "null cannot be cast to non-null type kotlin.Int");
        if (iRandom == 1) {
            return R.drawable.__res_0x7f080d22;
        }
        return R.drawable.__res_0x7f080d21;
    }

    public final void getQrView() {
        LightenImageRequestBuilder lightenImageRequestBuilderLoad = Lighten.load(this.a);
        lightenImageRequestBuilderLoad.with(getContext());
        lightenImageRequestBuilderLoad.loadBitmap(new DummyImageLoadListener() { // from class: X.0eSr
            @Override // com.bytedance.lighten.core.listener.ImageLoadListener
            public final void onFailed(Throwable th) {
                this.a.getCallback().invoke(Boolean.FALSE, "");
                C20658715lu.LJFF(new Bundle(), "net_error", "screen_shot_image_download_fail");
            }

            /* JADX WARN: Removed duplicated region for block: B:13:0x0070  */
            @Override // com.bytedance.lighten.core.listener.ImageLoadListener
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final void onCompleted(android.graphics.Bitmap r6) {
                /*
                    r5 = this;
                    X.0Vun r1 = r5.a
                    r0 = 2131381942(0x7f0a4eb6, float:1.8384215E38)
                    android.view.View r0 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(r1, r0)
                    android.widget.ImageView r0 = (android.widget.ImageView) r0
                    if (r0 == 0) goto L10
                    r0.setImageBitmap(r6)
                L10:
                    X.0Vun r0 = r5.a
                    androidx.constraintlayout.widget.ConstraintLayout r4 = r0.getMRootView()
                    if (r4 == 0) goto L70
                    X.0Vun r0 = r5.a
                    r0.getClass()
                    r2 = 0
                    int r0 = android.view.View.MeasureSpec.makeMeasureSpec(r2, r2)     // Catch: java.lang.Exception -> L50
                    r4.measure(r0, r0)     // Catch: java.lang.Exception -> L50
                    int r1 = r4.getMeasuredWidth()     // Catch: java.lang.Exception -> L50
                    int r0 = r4.getMeasuredHeight()     // Catch: java.lang.Exception -> L50
                    r4.layout(r2, r2, r1, r0)     // Catch: java.lang.Exception -> L50
                    int r2 = r4.getMeasuredWidth()     // Catch: java.lang.Exception -> L50
                    int r1 = r4.getMeasuredHeight()     // Catch: java.lang.Exception -> L50
                    android.graphics.Bitmap$Config r0 = android.graphics.Bitmap.Config.ARGB_8888     // Catch: java.lang.Exception -> L50
                    android.graphics.Bitmap r3 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap(r2, r1, r0)     // Catch: java.lang.Exception -> L50
                    java.lang.String r0 = "createBitmap(...)"
                    kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r3, r0)     // Catch: java.lang.Exception -> L50
                    android.graphics.Canvas r1 = new android.graphics.Canvas     // Catch: java.lang.Exception -> L50
                    r1.<init>(r3)     // Catch: java.lang.Exception -> L50
                    r0 = -1
                    r1.drawColor(r0)     // Catch: java.lang.Exception -> L50
                    r4.draw(r1)     // Catch: java.lang.Exception -> L50
                    goto L5d
                L50:
                    r4 = move-exception
                    java.lang.String r3 = "java/lang/Exception"
                    java.lang.String r2 = "1"
                    java.lang.String r1 = "c.s.a.u.aw.com2.sd.sha.qr.scr41"
                    java.lang.String r0 = "con1vtbit"
                    com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r1, r0, r3, r2)
                    goto L70
                L5d:
                    com.ss.android.ugc.aweme.share.service.IShareUtilService r2 = com.ss.android.ugc.aweme.refactor.douyin.share.impl.ShareUtilImpl.LJJJLIIL()
                    com.bytedance.android.ug.UGPermissionsCert r0 = com.bytedance.android.ug.UGPermissionsCert.LIZ
                    r0.getClass()
                    com.bytedance.bpea.cert.token.TokenCert r1 = com.bytedance.android.ug.UGPermissionsCert.LJIL
                    java.lang.String r0 = "screen_shot"
                    java.lang.String r2 = r2.LJJIJ(r3, r0, r1)
                    if (r2 != 0) goto L72
                L70:
                    java.lang.String r2 = ""
                L72:
                    boolean r0 = com.bytedance.commerce.base.string.StringUtilKt.isNotNullOrEmpty(r2)
                    if (r0 == 0) goto L84
                    X.0Vun r0 = r5.a
                    kotlin.jvm.functions.Function2 r1 = r0.getCallback()
                    java.lang.Boolean r0 = java.lang.Boolean.TRUE
                    r1.invoke(r0, r2)
                    return
                L84:
                    X.0Vun r0 = r5.a
                    kotlin.jvm.functions.Function2 r1 = r0.getCallback()
                    java.lang.Boolean r0 = java.lang.Boolean.FALSE
                    r1.invoke(r0, r2)
                    android.os.Bundle r2 = new android.os.Bundle
                    r2.<init>()
                    java.lang.String r1 = "image_save_fail"
                    java.lang.String r0 = "screen_shot_image_save_fail"
                    X.C20658715lu.LJFF(r2, r1, r0)
                    return
                */
                throw new UnsupportedOperationException("Method not decompiled: X.C1093940eSr.onCompleted(android.graphics.Bitmap):void");
            }
        });
    }

    public final void setMRootView(ConstraintLayout constraintLayout) {
        this.d = constraintLayout;
    }

    public final void setMScreenShotImageView(ImageView imageView) {
        this.e = imageView;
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com2.sd.sha.qr.scr41", "com_ss_android_ugc_aweme_commerce_sdk_share_qrcode_ScreenShotQrView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public C817140Vun(Context context, String qrUrl, Bitmap screenshotImg, Function2<? super Boolean, ? super String, Unit> callback) {
        ViewGroup.LayoutParams layoutParams;
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(qrUrl, "qrUrl");
        Intrinsics.checkNotNullParameter(screenshotImg, "screenshotImg");
        Intrinsics.checkNotNullParameter(callback, "callback");
        this.a = qrUrl;
        this.b = screenshotImg;
        this.c = callback;
        FrameLayout.inflate(getContext(), R.layout.__res_0x7f0d07aa, this);
        this.d = (ConstraintLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.root_view);
        ImageView imageView = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.k92);
        this.e = imageView;
        if (imageView != null) {
            imageView.setImageBitmap(screenshotImg);
        }
        ConstraintLayout constraintLayout = this.d;
        if (constraintLayout != null) {
            constraintLayout.setBackgroundResource(getQrBackGround());
        }
        ScreenUtil screenUtil = ScreenUtil.INSTANCE;
        int screenHeight = screenUtil.getScreenHeight() - ScreenUtil.LIZ();
        if (screenHeight != 0) {
            int iDp2px = (UnitUtils.dp2px(812.0d) * screenUtil.getScreenWidth()) / screenHeight;
            ConstraintLayout constraintLayout2 = this.d;
            if (constraintLayout2 != null && (layoutParams = constraintLayout2.getLayoutParams()) != null) {
                layoutParams.width = iDp2px;
            }
        }
    }
}
