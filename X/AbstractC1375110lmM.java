package X;

import Y.AUListenerS213S0100000_29;
import android.animation.Animator;
import android.animation.ObjectAnimator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.Resources;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.TextView;
import androidx.core.view.animation.PathInterpolatorCompat;
import com.GlobalProxyLancet;
import com.airbnb.lottie.LottieAnimationView;
import com.airbnb.lottie.LottieComposition;
import com.airbnb.lottie.LottieCompositionFactory;
import com.airbnb.lottie.LottieListener;
import com.airbnb.lottie.LottieTask;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.facebook.drawee.drawable.ScalingUtils;
import com.facebook.drawee.generic.GenericDraweeHierarchy;
import com.facebook.drawee.view.SimpleDraweeView;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QLiveData;
import com.ss.android.ugc.aweme.lego.Lego;
import com.ss.android.ugc.aweme.legoImp.inflate.X2CBaseInflate;
import com.ss.android.ugc.aweme.legoImp.inflate.X2CItemFeed;
import com.ss.android.ugc.tools.utils.UIUtils;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStream;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.zip.ZipInputStream;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0lmM, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes24.dex */
public abstract class AbstractC1375110lmM {
    public final ViewGroup LIZ;
    public QLiveData<Boolean> LIZIZ;
    public final AtomicBoolean LIZJ;
    public final AtomicBoolean LIZLLL;
    public String LJ;
    public C1375090lmK LJFF;
    public final String LJI;
    public boolean LJII;
    public boolean LJIIIIZZ;
    public final C1362740lSP LJIIIZ;
    public final View LJIIJ;
    public final SimpleDraweeView LJIIJJI;
    public final LottieAnimationView LJIIL;
    public final TextView LJIILIIL;
    public final FrameLayout LJIILJJIL;
    public final SimpleDraweeView LJIILL;
    public final ViewGroup LJIILLIIL;
    public final View LJIIZILJ;
    public final View LJIJ;

    public final void LIZJ() {
        float fMeasureText = this.LJIILIIL.getPaint().measureText(this.LJIIIZ.LJIIIZ) + r2.getPaddingLeft() + r2.getPaddingRight();
        ViewGroup.LayoutParams layoutParams = this.LJIILL.getLayoutParams();
        C1362740lSP c1362740lSP = this.LJIIIZ;
        layoutParams.width = (int) (fMeasureText + c1362740lSP.LJII + c1362740lSP.LJIIIIZZ);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(this.LJIILL, layoutParams);
    }

    public final Animator LIZIZ(float f) {
        ValueAnimator valueAnimatorOfFloat = ObjectAnimator.ofFloat(f, this.LJIIIZ.LJFF);
        valueAnimatorOfFloat.setDuration(240L);
        valueAnimatorOfFloat.setInterpolator(PathInterpolatorCompat.create(0.4f, 0.0f, 1.0f, 1.0f));
        valueAnimatorOfFloat.addUpdateListener(new AUListenerS213S0100000_29(this, 64));
        return valueAnimatorOfFloat;
    }

    public final void LIZ(Context context) throws IOException {
        C1362740lSP c1362740lSP = this.LJIIIZ;
        String str = this.LJI;
        c1362740lSP.getClass();
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        c1362740lSP.LJIIIZ = str;
        LIZJ();
        this.LJIIJJI.setActualImageResource(R.drawable.__res_0x7f081587);
        this.LJIILL.setActualImageResource(R.drawable.__res_0x7f081588);
        try {
            InputStream inputStreamOpen = context.getAssets().open("remind_not_slide_up_lottie_default.zip");
            Intrinsics.checkNotNullExpressionValue(inputStreamOpen, "open(...)");
            ZipInputStream zipInputStream = new ZipInputStream(inputStreamOpen);
            LottieTask<LottieComposition> lottieTaskFromZipStream = LottieCompositionFactory.fromZipStream(zipInputStream, String.valueOf(zipInputStream.hashCode()));
            lottieTaskFromZipStream.addListener(new LottieListener() { // from class: X.0lmO
                @Override // com.airbnb.lottie.LottieListener
                public final void onResult(Object obj) {
                    LottieComposition lottieComposition = (LottieComposition) obj;
                    Intrinsics.checkNotNull(lottieComposition);
                    this.LIZ.LJIIL.setImageAssetDelegate(null);
                    this.LIZ.LJIIL.setComposition(lottieComposition);
                    this.LIZ.LJII = true;
                }
            });
            lottieTaskFromZipStream.addFailureListener(new LottieListener() { // from class: X.0lmN
                @Override // com.airbnb.lottie.LottieListener
                public final void onResult(Object obj) {
                    String message;
                    Throwable th = (Throwable) obj;
                    this.LIZ.LJII = false;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("Load default lottie failed. message: ");
                    if (th != null) {
                        message = th.getMessage();
                    } else {
                        message = null;
                    }
                    sb.append(message);
                    StringBuilderCache.release(sb);
                }
            });
        } catch (FileNotFoundException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.f.pla1.bu.mai1.uns.h.abs59", "fetdefres8", "java/io/FileNotFoundException", ProfileManager.VERSION);
            this.LJII = false;
        }
    }

    public AbstractC1375110lmM(ViewGroup root, Context context, QLiveData<Boolean> qLiveData) throws Resources.NotFoundException {
        Intrinsics.checkNotNullParameter(root, "root");
        Intrinsics.checkNotNullParameter(context, "context");
        this.LIZ = root;
        this.LIZIZ = qLiveData;
        this.LIZJ = new AtomicBoolean(false);
        this.LIZLLL = new AtomicBoolean(false);
        this.LJ = "";
        this.LJIIIZ = new C1362740lSP(UIUtils.dip2Px(context, 108.0f), UIUtils.dip2Px(context, 12.0f), UIUtils.dip2Px(context, 32.0f), UIUtils.dip2Px(context, 105.0f), UIUtils.dip2Px(context, 8.0f), UIUtils.dip2Px(context, 52.0f), UIUtils.dip2Px(context, 18.0f), 522);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(root, R.id.jm);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        this.LJIILLIIL = (ViewGroup) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        this.LJIIZILJ = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(root, R.id.b_j_res_0x7f0a12b1);
        this.LJIJ = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(root, R.id.ig2);
        View view = ((X2CBaseInflate) Lego.INSTANCE.getComponent(new X2CItemFeed())).getView(context, R.layout.__res_0x7f0d07d8);
        Intrinsics.checkNotNullExpressionValue(view, "getView(...)");
        this.LJIIJ = view;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.vy3);
        SimpleDraweeView simpleDraweeView = (SimpleDraweeView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        GenericDraweeHierarchy hierarchy = simpleDraweeView.getHierarchy();
        ScalingUtils.ScaleType scaleType = ScalingUtils.ScaleType.FIT_XY;
        hierarchy.setActualImageScaleType(scaleType);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "apply(...)");
        this.LJIIJJI = simpleDraweeView;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.vy4);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, "findViewById(...)");
        this.LJIIL = (LottieAnimationView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.vy5);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4, "findViewById(...)");
        this.LJIILIIL = (TextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.vy7);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5, "findViewById(...)");
        this.LJIILJJIL = (FrameLayout) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.vy6);
        SimpleDraweeView simpleDraweeView2 = (SimpleDraweeView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6;
        simpleDraweeView2.getHierarchy().setActualImageScaleType(scaleType);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6, "apply(...)");
        this.LJIILL = simpleDraweeView2;
        String string = context.getResources().getString(R.string.__res_0x7f1119ad);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        this.LJI = string;
    }
}
