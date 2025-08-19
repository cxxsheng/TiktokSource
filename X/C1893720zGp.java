package X;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.drawable.Animatable;
import android.net.Uri;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.lighten.core.ImageInfo;
import com.bytedance.lighten.core.Lighten;
import com.bytedance.lighten.core.LightenImageRequestBuilder;
import com.bytedance.lighten.core.listener.DummyImageDisplayListener;
import com.bytedance.lighten.core.listener.ImageDownloadListener;
import com.bytedance.lighten.loader.SmartImageView;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.lancet.ImageStopLossLanect;
import defpackage.v2;
import java.io.File;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS868S0100000_37;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* renamed from: X.0zGp, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes32.dex */
public final class C1893720zGp extends SmartImageView {
    public static final /* synthetic */ int i = 0;
    public final String a;
    public final String b;
    public Function0<Unit> c;
    public boolean d;
    public Animatable e;
    public final Lazy f;
    public File g;
    public final Lazy h;

    public final boolean getCanTouch() {
        return this.d;
    }

    public final Function0<Unit> getOnLongClickListener() {
        return this.c;
    }

    @Override // com.facebook.drawee.view.DraweeView, android.widget.ImageView, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        ImageStopLossLanect.clearImage(this);
    }

    private final File getProgressFile() {
        return (File) this.f.getValue();
    }

    private final Runnable getRunnable() {
        return (Runnable) this.h.getValue();
    }

    public final void LJI() {
        TimonTransmit.android_view_View_removeCallbacks(this, getRunnable());
        TimonTransmit.android_view_View_postDelayed(this, getRunnable(), 1000L);
    }

    public final void LJIIL() {
        setVisibility(8);
        Animatable animatable = this.e;
        if (animatable != null) {
            animatable.stop();
        }
        TimonTransmit.android_view_View_removeCallbacks(this, getRunnable());
    }

    public final void setCanTouch(boolean z) {
        this.d = z;
    }

    public final void setOnLongClickListener(Function0<Unit> function0) {
        this.c = function0;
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
        lightenImageRequestBuilderLoad.into(this);
        lightenImageRequestBuilderLoad.bitmapConfig(Bitmap.Config.ARGB_8888);
        lightenImageRequestBuilderLoad.callerId("AdSummerChargeClickView");
        lightenImageRequestBuilderLoad.display(new DummyImageDisplayListener() { // from class: X.0zGq
            @Override // com.bytedance.lighten.core.listener.ImageDisplayListener
            public final void onFailed(Uri uri, View view, Throwable th) {
                Intrinsics.checkNotNullParameter(uri, "uri");
            }

            @Override // com.bytedance.lighten.core.listener.ImageDisplayListener
            public final void onComplete(Uri uri, View view, ImageInfo imageInfo, Animatable animatable) {
                Intrinsics.checkNotNullParameter(uri, "uri");
                C1893720zGp c1893720zGp = this.LIZIZ;
                c1893720zGp.e = animatable;
                if (c1893720zGp.d) {
                    c1893720zGp.setVisibility(0);
                    Animatable animatable2 = c1893720zGp.e;
                    if (animatable2 != null) {
                        animatable2.start();
                        return;
                    }
                    return;
                }
                c1893720zGp.LJIIL();
            }
        });
    }

    @Override // com.bytedance.lighten.loader.SmartImageView, com.facebook.drawee.view.SimpleDraweeView, com.facebook.drawee.view.GenericDraweeView, com.facebook.drawee.view.DraweeView, android.view.View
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ad.f.summercharge.click.AdSummerChargeClickView", "com_ss_android_ugc_aweme_ad_feed_summercharge_click_AdSummerChargeClickView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public final void LJIILIIL(UrlModel urlModel, boolean z) {
        if (this.e != null) {
            if (z) {
                if (this.d) {
                    setVisibility(0);
                    Animatable animatable = this.e;
                    if (animatable != null) {
                        animatable.start();
                        return;
                    }
                    return;
                }
                LJIIL();
                return;
            }
            return;
        }
        File progressFile = getProgressFile();
        this.g = progressFile;
        if (!z) {
            if (progressFile != null && progressFile.exists()) {
                return;
            }
            LightenImageRequestBuilder lightenImageRequestBuilderLoad = Lighten.load(C2227308hI.LIZ(urlModel));
            lightenImageRequestBuilderLoad.with(getContext());
            lightenImageRequestBuilderLoad.bitmapConfig(Bitmap.Config.ARGB_8888);
            lightenImageRequestBuilderLoad.download(new ImageDownloadListener() { // from class: X.0zGr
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
    public C1893720zGp(String str, String str2, Context context) {
        super(context, (AttributeSet) null);
        Intrinsics.checkNotNullParameter(context, "context");
        this.a = str;
        this.b = str2;
        this.f = LazyKt__LazyJVMKt.lazy(new ALambdaS868S0100000_37(this, 270));
        this.h = LazyKt__LazyJVMKt.lazy(new ALambdaS868S0100000_37(this, 271));
    }
}
