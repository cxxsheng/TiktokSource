package X;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.drawable.Animatable;
import android.net.Uri;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import androidx.core.content.ContextCompat;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.bytedance.lighten.core.ImageInfo;
import com.bytedance.lighten.core.Lighten;
import com.bytedance.lighten.core.LightenImageRequestBuilder;
import com.bytedance.lighten.core.listener.DummyImageDisplayListener;
import com.bytedance.lighten.core.listener.ImageDownloadListener;
import com.bytedance.lighten.loader.SmartImageView;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.facebook.fresco.animation.drawable.AnimatedDrawable2;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.feed.model.LongClickInfo;
import defpackage.v2;
import java.io.File;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS854S0100000_23;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* renamed from: X.0cNq, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C1013950cNq extends FrameLayout {
    public static final /* synthetic */ int k = 0;
    public final String a;
    public final String b;
    public final SmartImageView c;
    public final DmtTextView d;
    public String e;
    public final Lazy f;
    public File g;
    public int h;
    public final Lazy i;
    public Animatable j;

    private final File getGuideFile() {
        return (File) this.f.getValue();
    }

    private final Runnable getTipsRunnable() {
        return (Runnable) this.i.getValue();
    }

    public final void LIZ() {
        setVisibility(8);
        this.d.setVisibility(8);
        Animatable animatable = this.j;
        if (animatable != null) {
            animatable.stop();
        }
        TimonTransmit.android_view_View_removeCallbacks(this, getTipsRunnable());
    }

    public final void LIZLLL() {
        DmtTextView dmtTextView = this.d;
        StringBuilder sb = new StringBuilder();
        sb.append(this.e);
        sb.append("（");
        sb.append(this.h);
        sb.append("s）");
        dmtTextView.setText(sb);
        int i = this.h - 1;
        this.h = i;
        if (i >= -1) {
            TimonTransmit.android_view_View_postDelayed(this, getTipsRunnable(), 1000L);
        } else {
            LIZ();
        }
    }

    private final void setWebP(UrlModel urlModel) {
        Object objLIZ;
        setVisibility(0);
        File file = this.g;
        if (file != null && file.exists()) {
            objLIZ = this.g;
        } else {
            objLIZ = C2227308hI.LIZ(urlModel);
        }
        LightenImageRequestBuilder lightenImageRequestBuilderLoad = Lighten.load(objLIZ);
        lightenImageRequestBuilderLoad.autoPlayAnimations(false);
        lightenImageRequestBuilderLoad.into(this.c);
        lightenImageRequestBuilderLoad.bitmapConfig(Bitmap.Config.ARGB_8888);
        lightenImageRequestBuilderLoad.callerId("AdSummerChargeGuideView");
        lightenImageRequestBuilderLoad.display(new DummyImageDisplayListener() { // from class: X.0cNp
            @Override // com.bytedance.lighten.core.listener.ImageDisplayListener
            public final void onFailed(Uri uri, View view, Throwable th) {
                Intrinsics.checkNotNullParameter(uri, "uri");
            }

            @Override // com.bytedance.lighten.core.listener.ImageDisplayListener
            public final void onComplete(Uri uri, View view, ImageInfo imageInfo, Animatable animatable) {
                AnimatedDrawable2 animatedDrawable2;
                Intrinsics.checkNotNullParameter(uri, "uri");
                if ((animatable instanceof AnimatedDrawable2) && (animatedDrawable2 = (AnimatedDrawable2) animatable) != null) {
                    animatedDrawable2.setAnimationBackend(new C1892900zFV(animatedDrawable2.getAnimationBackend(), 3));
                }
                this.LIZIZ.j = animatable;
                if (animatable != null) {
                    animatable.start();
                }
            }
        });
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ad.f.summercharge.click.AdSummerChargeGuideView", "com_ss_android_ugc_aweme_ad_feed_summercharge_click_AdSummerChargeGuideView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public final void LIZJ(UrlModel urlModel, LongClickInfo longClickInfo) {
        String tipsText;
        if (longClickInfo != null) {
            tipsText = longClickInfo.getTipsText();
        } else {
            tipsText = null;
        }
        this.e = tipsText;
        setVisibility(0);
        this.h = 5;
        this.d.setVisibility(0);
        this.d.setAlpha(0.0f);
        this.d.animate().alpha(1.0f).start();
        TimonTransmit.android_view_View_removeCallbacks(this, getTipsRunnable());
        LIZLLL();
        LIZIZ(urlModel, true);
    }

    public final void LIZIZ(UrlModel urlModel, boolean z) {
        if (this.j != null) {
            if (z) {
                setVisibility(0);
                Animatable animatable = this.j;
                if (animatable != null) {
                    animatable.start();
                    return;
                }
                return;
            }
            return;
        }
        File guideFile = getGuideFile();
        this.g = guideFile;
        if (!z) {
            if (guideFile != null && guideFile.exists()) {
                return;
            }
            LightenImageRequestBuilder lightenImageRequestBuilderLoad = Lighten.load(C2227308hI.LIZ(urlModel));
            lightenImageRequestBuilderLoad.with(getContext());
            lightenImageRequestBuilderLoad.bitmapConfig(Bitmap.Config.ARGB_8888);
            lightenImageRequestBuilderLoad.download(new ImageDownloadListener() { // from class: X.0cNr
                @Override // com.bytedance.lighten.core.listener.ImageDownloadListener
                public final void onCanceled() {
                }

                @Override // com.bytedance.lighten.core.listener.ImageDownloadListener
                public final void onFailed(Throwable th) {
                }

                @Override // com.bytedance.lighten.core.listener.ImageDownloadListener
                public final void onProgress(float f) {
                }

                @Override // com.bytedance.lighten.core.listener.ImageDownloadListener
                public final void onCompleted(File file) {
                    this.LIZ.g = file;
                }
            });
            return;
        }
        setWebP(urlModel);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1013950cNq(int i, Context context, String str, String str2) {
        super(context, null);
        Intrinsics.checkNotNullParameter(context, "context");
        this.a = str;
        this.b = str2;
        SmartImageView smartImageView = new SmartImageView(context);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(smartImageView, new FrameLayout.LayoutParams(-1, -1));
        this.c = smartImageView;
        DmtTextView dmtTextView = new DmtTextView(context);
        dmtTextView.setBackground(ContextCompat.getDrawable(context, R.drawable.__res_0x7f080b55));
        dmtTextView.setTextSize(12.0f);
        dmtTextView.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(context, R.color.white));
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-2, -2);
        layoutParams.topMargin = (int) (i * 0.37d);
        layoutParams.gravity = 1;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(dmtTextView, layoutParams);
        dmtTextView.setPadding((int) C085A.LIZIZ(12), (int) C085A.LIZIZ(8), (int) C085A.LIZIZ(12), (int) C085A.LIZIZ(8));
        this.d = dmtTextView;
        addView(dmtTextView);
        addView(smartImageView);
        dmtTextView.setVisibility(8);
        this.f = LazyKt__LazyJVMKt.lazy(new ALambdaS854S0100000_23(this, 171));
        this.h = 5;
        this.i = LazyKt__LazyJVMKt.lazy(new ALambdaS854S0100000_23(this, 172));
    }
}
