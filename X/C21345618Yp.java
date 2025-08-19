package X;

import android.content.Context;
import android.graphics.Color;
import android.net.Uri;
import android.view.MotionEvent;
import android.widget.FrameLayout;
import android.widget.ImageView;
import com.GlobalProxyLancet;
import com.bytedance.android.ad.sdk.model.AdImageParams;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.timon.scenecontext.util.SceneContextHookUtil;
import com.ss.android.ugc.aweme.R;
import defpackage.v2;
import java.io.File;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.18Yp, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes40.dex */
public final class C21345618Yp {
    public final C14F8 LIZ;

    public C21345618Yp(C14F8 c14f8) {
        this.LIZ = c14f8;
    }

    public final AnonymousClass0425 LIZ(final Context context, C18YA backgroundArea) {
        boolean z;
        boolean z2;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(backgroundArea, "backgroundArea");
        int i = backgroundArea.LIZ;
        if (i != 1) {
            if (i != 2) {
                return null;
            }
            AnonymousClass0425 anonymousClass0425 = new AnonymousClass0425(context) { // from class: X.0426
                {
                    Intrinsics.checkNotNullParameter(context, "context");
                    new LinkedHashMap();
                    super(context);
                }

                @Override // X.AnonymousClass0425, android.view.View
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
                            CatcherTrace.reportThrowable(e, "c.s.a.ad.spl.co.ui.bac2.SplashAdCommonBackgroundView", "com_ss_android_ad_splash_core_ui_background_SplashAdCommonBackgroundView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
                        }
                        return zBooleanValue;
                    }
                    throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
                }
            };
            anonymousClass0425.setBackgroundColor(Color.argb(178, 0, 0, 0));
            return anonymousClass0425;
        }
        C18YC c18yc = backgroundArea.LIZIZ;
        if (this.LIZ == null || c18yc == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        C21342218Xh c21342218Xh = c18yc.LIZ;
        if (c21342218Xh != null) {
            arrayList.add(c21342218Xh);
        }
        C21342218Xh c21342218Xh2 = c18yc.LIZIZ;
        if (c21342218Xh2 != null) {
            arrayList.add(c21342218Xh2);
        }
        C21342218Xh c21342218Xh3 = c18yc.LIZLLL;
        if (c21342218Xh3 != null) {
            arrayList.add(c21342218Xh3);
        }
        if (!arrayList.isEmpty()) {
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                if (!C21342318Xi.LJJ((C21342218Xh) it.next())) {
                    z = false;
                    break;
                }
            }
            z = true;
        } else {
            z = true;
        }
        if (!Intrinsics.areEqual(Boolean.valueOf(z), Boolean.TRUE)) {
            return null;
        }
        AnonymousClass0427 anonymousClass0427 = new AnonymousClass0427(context);
        C14F8 c14f8 = this.LIZ;
        float f = c14f8.LIZ;
        float f2 = c14f8.LIZIZ;
        ImageView imageView = new ImageView(anonymousClass0427.getContext());
        imageView.setScaleType(ImageView.ScaleType.CENTER_CROP);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(imageView, new FrameLayout.LayoutParams(-1, -1));
        String strLIZ = C21346118Yu.LIZ(c18yc.LIZ);
        if (strLIZ != null && strLIZ.length() != 0 && new File(strLIZ).exists()) {
            C21346118Yu.LIZLLL(imageView, strLIZ);
        }
        anonymousClass0427.addView(imageView);
        anonymousClass0427.a.put("background_image_view", imageView);
        FrameLayout frameLayout = new FrameLayout(anonymousClass0427.getContext());
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(frameLayout, new FrameLayout.LayoutParams(-1, -1));
        anonymousClass0427.addView(frameLayout);
        ImageView imageView2 = new ImageView(anonymousClass0427.getContext());
        imageView2.setScaleType(ImageView.ScaleType.CENTER_CROP);
        imageView2.setId(R.id.ys3);
        SceneContextHookUtil.setViewInvokePoint(imageView2, "com.ss.android.ad.splash.core.ui.background.SplashAdTVBackgroundView.initView()");
        String strLIZ2 = C21346118Yu.LIZ(c18yc.LIZIZ);
        if (strLIZ2 != null && strLIZ2.length() != 0) {
            z2 = false;
        } else {
            z2 = true;
        }
        if (!z2 && new File(strLIZ2).exists()) {
            C21346118Yu.LIZLLL(imageView2, strLIZ2);
            FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(C0X7D.LIZLLL(303, imageView2), C0X7D.LIZLLL(501, imageView2));
            layoutParams.setMargins((int) (f - C0X7D.LIZIZ(152.5f, imageView2)), (int) (f2 - C0X7D.LIZIZ(250.5f, imageView2)), 0, 0);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(imageView2, layoutParams);
        }
        frameLayout.addView(imageView2);
        anonymousClass0427.a.put("content_container_image_view", imageView2);
        String strLIZ3 = C21346118Yu.LIZ(c18yc.LIZJ);
        if (strLIZ3 != null && strLIZ3.length() > 0 && new File(strLIZ3).exists()) {
            Context context2 = anonymousClass0427.getContext();
            Intrinsics.checkNotNullExpressionValue(context2, "context");
            C21348218Zp c21348218Zp = new C21348218Zp(context2);
            ImageView imageViewLIZ = c21348218Zp.LIZ(ImageView.ScaleType.CENTER_CROP);
            imageViewLIZ.setScaleType(ImageView.ScaleType.CENTER_CROP);
            FrameLayout.LayoutParams layoutParams2 = new FrameLayout.LayoutParams(C0X7D.LIZLLL(375, imageViewLIZ), C0X7D.LIZLLL(601, imageViewLIZ));
            layoutParams2.setMargins((int) (f - C0X7D.LIZIZ(188.0f, imageViewLIZ)), (int) (f2 - C0X7D.LIZIZ(301.0f, imageViewLIZ)), 0, 0);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(imageViewLIZ, layoutParams2);
            AdImageParams adImageParams = new AdImageParams();
            adImageParams.LJI = 0;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("file://");
            sb.append(strLIZ3);
            adImageParams.LIZIZ = Uri.parse(StringBuilderCache.release(sb));
            c21348218Zp.LIZIZ(null, adImageParams);
            frameLayout.addView(imageViewLIZ);
            anonymousClass0427.a.put("stream_image_view", imageViewLIZ);
        }
        ImageView imageView3 = new ImageView(anonymousClass0427.getContext());
        imageView3.setScaleType(ImageView.ScaleType.CENTER_CROP);
        String strLIZ4 = C21346118Yu.LIZ(c18yc.LIZLLL);
        if (strLIZ4 != null && strLIZ4.length() != 0 && new File(strLIZ4).exists()) {
            C21346118Yu.LIZLLL(imageView3, strLIZ4);
            FrameLayout.LayoutParams layoutParams3 = new FrameLayout.LayoutParams(C0X7D.LIZLLL(303, imageView3), C0X7D.LIZLLL(32, imageView3));
            layoutParams3.gravity = 1;
            layoutParams3.setMargins(0, (int) (((f2 - C0X7D.LIZIZ(250.5f, imageView3)) - C0X7D.LIZLLL(24, imageView3)) - C0X7D.LIZLLL(32, imageView3)), 0, 0);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(imageView3, layoutParams3);
        }
        frameLayout.addView(imageView3);
        anonymousClass0427.a.put("label_image_view", imageView3);
        return anonymousClass0427;
    }
}
