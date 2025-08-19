package X;

import Y.ACListenerS49S0100000_12;
import Y.ACallableS108S0200000_10;
import Y.AContinuationS300S0200000_12;
import android.app.Activity;
import android.content.Context;
import android.graphics.Bitmap;
import android.net.Uri;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import bolts.Task;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.dmt.ui.toast.DmtToast;
import com.bytedance.photodraweeview.IIndicatorView;
import com.bytedance.photodraweeview.OnPageSelectedListener;
import com.bytedance.photodraweeview.transition.TransitionPagerAdapter;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.facebook.common.executors.CallerThreadExecutor;
import com.facebook.common.references.CloseableReference;
import com.facebook.datasource.DataSource;
import com.facebook.drawee.backends.pipeline.Fresco;
import com.facebook.imagepipeline.datasource.BaseBitmapDataSubscriber;
import com.facebook.imagepipeline.image.CloseableImage;
import com.facebook.imagepipeline.request.ImageRequestBuilder;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.profile.ui.widget.StatedButton;
import defpackage.v2;
import java.util.Arrays;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0L25, reason: invalid class name */
/* loaded from: classes5.dex */
public final class C0L25 extends LinearLayout implements IIndicatorView {
    public Map<Integer, View> a;
    public List<String> b;
    public boolean c;
    public String d;
    public int e;
    public int f;
    public List<C207595165e> g;

    @Override // com.bytedance.photodraweeview.IIndicatorView
    public final void Bg(TransitionPagerAdapter<?> adapter) {
        Intrinsics.checkNotNullParameter(adapter, "adapter");
    }

    @Override // com.bytedance.photodraweeview.transition.TransitionListener
    public final void onTransitionChanged(int i, float f) {
    }

    @Override // com.bytedance.photodraweeview.OnPageSelectedListener
    public final void onPageUnselected(int i) {
        OnPageSelectedListener.DefaultImpls.onPageUnselected(this, i);
    }

    @Override // com.bytedance.photodraweeview.IIndicatorView
    public final void Ey(TransitionPagerAdapter adapter) {
        Intrinsics.checkNotNullParameter(adapter, "adapter");
        this.g = null;
    }

    @Override // com.bytedance.photodraweeview.transition.TransitionListener
    public final void onTransitionBegin(int i) {
        if (i != 0 && i != 2 && i != 3) {
            return;
        }
        setVisibility(8);
    }

    @Override // com.bytedance.photodraweeview.transition.TransitionListener
    public final void onTransitionEnd(int i) {
        if (i != 0 && i != 1) {
            return;
        }
        setVisibility(0);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0L25(Context context) {
        super(context, null, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        this.a = new LinkedHashMap();
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_PatternProtectLancet_compile("^data:image/(.+?);base64,\\s*", 2);
        LayoutInflater.from(context).inflate(R.layout.__res_0x7f0d2954, this);
    }

    public final View LIZ(int i) {
        if (this.a == null) {
            this.a = new LinkedHashMap();
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = this.a.get(Integer.valueOf(i));
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById == null) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, i);
            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
                this.a.put(Integer.valueOf(i), viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById);
            } else {
                return null;
            }
        }
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.p.pho1.ind1.com243", "com_ss_android_ugc_aweme_poi_photodraweeview_indicator_CommonDecorateView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    @Override // com.bytedance.photodraweeview.OnPageSelectedListener
    public final void onPageSelected(int i) {
        String str;
        if (this.e <= 0) {
            setVisibility(8);
            return;
        }
        TextView textView = (TextView) LIZ(R.id.wqe);
        int size = 0;
        String str2 = String.format("%d/%d", Arrays.copyOf(new Object[]{Integer.valueOf(i + 1), Integer.valueOf(this.e)}, 2));
        Intrinsics.checkNotNullExpressionValue(str2, "format(...)");
        textView.setText(str2);
        this.f = i;
        int i2 = i % this.e;
        List<String> list = this.b;
        if (list != null) {
            size = list.size();
        }
        if (i2 >= 0 && i2 < size) {
            TextView textView2 = (TextView) LIZ(R.id.tv_title);
            List<String> list2 = this.b;
            if (list2 != null) {
                str = list2.get(i2);
            } else {
                str = null;
            }
            textView2.setText(str);
            return;
        }
        ((TextView) LIZ(R.id.tv_title)).setText("");
    }

    @Override // com.bytedance.photodraweeview.OnPageSelectedListener
    public final void onPageSelected(int i, boolean z) {
        OnPageSelectedListener.DefaultImpls.onPageSelected(this, i, z);
    }

    @Override // com.bytedance.photodraweeview.IIndicatorView
    public final void Gp(int i, TransitionPagerAdapter<?> adapter) {
        C165W c165w;
        Intrinsics.checkNotNullParameter(adapter, "adapter");
        List<C207595165e> list = null;
        if ((adapter instanceof C165W) && (c165w = (C165W) adapter) != null) {
            list = c165w.k;
        }
        this.g = list;
    }

    public final void LIZJ(final Activity activity, String str) {
        StatedButton statedButton = (StatedButton) LIZ(R.id.nnd);
        statedButton.setImageResource(statedButton.b);
        statedButton.LIZJ();
        ImageRequestBuilder imageRequestBuilderNewBuilderWithSource = ImageRequestBuilder.newBuilderWithSource(Uri.parse(str));
        imageRequestBuilderNewBuilderWithSource.setProgressiveRenderingEnabled(true);
        Fresco.getImagePipeline().fetchDecodedImage(imageRequestBuilderNewBuilderWithSource.build(), activity).subscribe(new BaseBitmapDataSubscriber() { // from class: X.0L24
            @Override // com.facebook.datasource.BaseDataSubscriber
            public final void onFailureImpl(DataSource<CloseableReference<CloseableImage>> dataSource) {
                DmtToast.makeNeutralToast(activity, "保存图片失败").show();
            }

            @Override // com.facebook.imagepipeline.datasource.BaseBitmapDataSubscriber
            public final void onNewResultImpl(Bitmap bitmap) {
                if (bitmap != null) {
                    Bitmap bitmapCopy = bitmap.copy(bitmap.getConfig(), false);
                    if (bitmapCopy != null) {
                        bitmap = bitmapCopy;
                    }
                    if (!bitmap.isRecycled()) {
                        Task.callInBackground(new ACallableS108S0200000_10(activity, bitmap, 4)).continueWith(new AContinuationS300S0200000_12(activity, this, 5), Task.UI_THREAD_EXECUTOR);
                        return;
                    }
                }
                DmtToast.makeNeutralToast(activity, "保存图片失败").show();
            }
        }, CallerThreadExecutor.getInstance());
    }

    public final void LIZIZ(int i, int i2, String str, boolean z, List list) {
        List<String> list2;
        String str2;
        this.b = list;
        this.c = z;
        this.d = str;
        this.e = i;
        this.f = i2;
        if (i > 1) {
            LIZ(R.id.wqe).setVisibility(0);
            TextView textView = (TextView) LIZ(R.id.wqe);
            String str3 = String.format("%d/%d", Arrays.copyOf(new Object[]{Integer.valueOf(this.f + 1), Integer.valueOf(this.e)}, 2));
            Intrinsics.checkNotNullExpressionValue(str3, "format(...)");
            textView.setText(str3);
        } else {
            LIZ(R.id.wqe).setVisibility(8);
            if (!this.c && ((list2 = this.b) == null || list2.size() <= 0)) {
                setVisibility(8);
            }
        }
        if (this.c) {
            RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-2, -2);
            layoutParams.addRule(9);
            layoutParams.addRule(15);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(LIZ(R.id.wqe), layoutParams);
            ((ImageView) LIZ(R.id.nnd)).setVisibility(0);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(LIZ(R.id.nnd), new ACListenerS49S0100000_12(this, 45));
        } else {
            ((TextView) LIZ(R.id.wqe)).setGravity(5);
            ((ImageView) LIZ(R.id.nnd)).setVisibility(8);
        }
        List<String> list3 = this.b;
        if (list3 != null && this.f < list3.size() && (str2 = list3.get(this.f)) != null) {
            ((TextView) LIZ(R.id.tv_title)).setText(str2);
        }
    }
}
