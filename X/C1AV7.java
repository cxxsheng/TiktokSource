package X;

import Y.ACListenerS40S0100000_2;
import android.graphics.Bitmap;
import android.graphics.drawable.GradientDrawable;
import android.util.TypedValue;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.airbnb.lottie.ImageAssetDelegateOpt;
import com.airbnb.lottie.LottieAnimationView;
import com.airbnb.lottie.LottieComposition;
import com.airbnb.lottie.LottieCompositionFactory;
import com.airbnb.lottie.LottieImageAsset;
import com.airbnb.lottie.LottieListener;
import com.bytedance.dux.image.DuxImageView;
import com.bytedance.dux.text.DuxTextView;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.ui.AvatarImageView;
import com.ss.android.ugc.aweme.fund.redpacket.RedPacketReceiveActivity;
import com.ss.android.ugc.aweme.fund.redpacket.model.ButtonInfo;
import com.ss.android.ugc.aweme.fund.redpacket.model.CommonInfo;
import com.ss.android.ugc.aweme.fund.redpacket.model.ContentInfo;
import com.ss.android.ugc.aweme.fund.redpacket.model.RedPacketSpecialCoverConfig;
import com.ss.android.ugc.aweme.fund.redpacket.widget.PrinterTextView;
import com.ss.android.ugc.bytex.pthread.base.proxy.PthreadTimer;
import java.io.FileInputStream;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS509S0200000_36;
import kotlin.jvm.internal.ALambdaS877S0100000_46;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;
import kotlin.text.StringsKt__StringsKt;

/* renamed from: X.1AV7, reason: invalid class name */
/* loaded from: classes42.dex */
public abstract class C1AV7 extends AbstractC2184481AUp implements C14VC {
    public final View c;
    public final View d;
    public final LottieAnimationView e;
    public final RelativeLayout f;
    public final AvatarImageView g;
    public final DuxTextView h;
    public final PrinterTextView i;
    public final LinearLayout j;
    public final DuxTextView k;
    public final DuxImageView l;

    /* renamed from: m, reason: collision with root package name */
    public final RedPacketReceiveActivity.PanelType f4578m;
    public int n;
    public final Lazy o;
    public String p;

    @Override // X.C14VC
    public void LJFF(String str, boolean z, boolean z2, boolean z3) {
    }

    @Override // X.C14VC
    public void LJI() {
    }

    public abstract void LJIJJLI();

    public abstract void LJIL(ContentInfo contentInfo);

    public abstract void LJJ(CommonInfo commonInfo);

    public abstract void LJJI();

    @Override // X.AbstractC2184481AUp
    public final View LJIIIZ() {
        return this.l;
    }

    @Override // X.AbstractC2184481AUp
    public final View LJIIJ() {
        return this.d;
    }

    @Override // X.AbstractC2184481AUp
    public RedPacketReceiveActivity.PanelType LJIIJJI() {
        return this.f4578m;
    }

    @Override // X.AbstractC2184481AUp
    public final void LJIIIIZZ() {
        PthreadTimer pthreadTimer;
        super.LJIIIIZZ();
        this.e.cancelAnimation();
        PrinterTextView printerTextView = this.i;
        if (printerTextView != null && (pthreadTimer = printerTextView.a) != null) {
            Intrinsics.checkNotNull(pthreadTimer);
            pthreadTimer.cancel();
            printerTextView.a = null;
        }
    }

    public final <T extends View> T LJIJJ(int i) {
        T t2 = (T) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.b, i);
        Intrinsics.checkNotNullExpressionValue(t2, "findViewById(...)");
        return t2;
    }

    @Override // X.AbstractC2184481AUp
    public void LJIIL(C2185381AYb params) {
        Intrinsics.checkNotNullParameter(params, "params");
        if (this.b == null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("open fail: ");
            sb.append(params);
            C0MRZ.LIZIZ("BaseSpecialCoverOpenPanel", StringBuilderCache.release(sb));
            this.a.finish();
            return;
        }
        View view = this.c;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view, new ACListenerS40S0100000_2(view, 2269));
        LJIJJLI();
        RedPacketSpecialCoverConfig redPacketSpecialCoverConfig = (RedPacketSpecialCoverConfig) this.o.getValue();
        if (redPacketSpecialCoverConfig != null) {
            ViewGroup.LayoutParams layoutParams = this.d.getLayoutParams();
            layoutParams.width = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, redPacketSpecialCoverConfig.getWidth(), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
            layoutParams.height = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, redPacketSpecialCoverConfig.getHeight(), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
            CommonInfo userInfo = redPacketSpecialCoverConfig.getUserInfo();
            if (userInfo != null) {
                ViewGroup.LayoutParams layoutParams2 = this.f.getLayoutParams();
                Intrinsics.checkNotNull(layoutParams2, "null cannot be cast to non-null type android.widget.RelativeLayout.LayoutParams");
                ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams2;
                marginLayoutParams.setMargins(userInfo.getLeftMargin(), userInfo.getTopMargin(), userInfo.getRightMargin(), 0);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(this.f, marginLayoutParams);
                ViewGroup.LayoutParams layoutParams3 = this.g.getLayoutParams();
                layoutParams3.width = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, userInfo.getWidth(), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
                layoutParams3.height = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, userInfo.getHeight(), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
                userInfo.setFontWeight(this.h);
                LJJ(userInfo);
            }
            ContentInfo contentInfo = redPacketSpecialCoverConfig.getContentInfo();
            if (contentInfo != null) {
                ViewGroup.LayoutParams layoutParams4 = this.i.getLayoutParams();
                Intrinsics.checkNotNull(layoutParams4, "null cannot be cast to non-null type android.widget.RelativeLayout.LayoutParams");
                RelativeLayout.LayoutParams layoutParams5 = (RelativeLayout.LayoutParams) layoutParams4;
                layoutParams5.setMargins(contentInfo.getLeftMargin(), contentInfo.getTopMargin(), contentInfo.getRightMargin(), 0);
                layoutParams5.width = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, contentInfo.getWidth(), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
                layoutParams5.height = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, contentInfo.getHeight(), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
                PrinterTextView printerTextView = this.i;
                contentInfo.setFont(this.a, printerTextView);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(printerTextView, layoutParams5);
                C05I2.LIZ(printerTextView, contentInfo.getFontSize());
                printerTextView.setTextColor(contentInfo.getFontColor());
                contentInfo.setFontWeight(printerTextView);
                LJIL(contentInfo);
                this.n = contentInfo.getAnimationTime();
            }
            ButtonInfo buttonInfo = redPacketSpecialCoverConfig.getButtonInfo();
            if (buttonInfo != null) {
                ViewGroup.LayoutParams layoutParams6 = this.j.getLayoutParams();
                Intrinsics.checkNotNull(layoutParams6, "null cannot be cast to non-null type android.widget.RelativeLayout.LayoutParams");
                RelativeLayout.LayoutParams layoutParams7 = (RelativeLayout.LayoutParams) layoutParams6;
                layoutParams7.setMargins(buttonInfo.getLeftMargin(), buttonInfo.getTopMargin(), buttonInfo.getRightMargin(), 0);
                layoutParams7.width = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, buttonInfo.getWidth(), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
                layoutParams7.height = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, buttonInfo.getHeight(), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
                LinearLayout linearLayout = this.j;
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(linearLayout, layoutParams7);
                GradientDrawable gradientDrawable = new GradientDrawable();
                gradientDrawable.setColor(buttonInfo.getBgColor());
                gradientDrawable.setCornerRadius(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, buttonInfo.getRadius(), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
                linearLayout.setBackground(gradientDrawable);
                DuxTextView duxTextView = this.k;
                buttonInfo.setFont(this.a, duxTextView);
                buttonInfo.setFontWeight(duxTextView);
                C05I2.LIZ(duxTextView, buttonInfo.getFontSize());
                duxTextView.setTextColor(buttonInfo.getFontColor());
                String buttonText = buttonInfo.getButtonText();
                if (StringsKt__StringsKt.isBlank(buttonText)) {
                    buttonText = C23435090c.LIZJ(R.string.__res_0x7f114734);
                }
                duxTextView.setText(buttonText);
            }
        }
        RedPacketSpecialCoverConfig redPacketSpecialCoverConfig2 = (RedPacketSpecialCoverConfig) this.o.getValue();
        if (redPacketSpecialCoverConfig2 != null) {
            final LottieAnimationView lottieAnimationView = this.e;
            final String resourceId = redPacketSpecialCoverConfig2.getResourceId();
            if (resourceId == null) {
                resourceId = "";
            }
            final ALambdaS509S0200000_36 aLambdaS509S0200000_36 = new ALambdaS509S0200000_36(this, redPacketSpecialCoverConfig2, 12);
            final String strLIZIZ = C2185541AYr.LIZIZ();
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append(strLIZIZ);
            sb2.append('/');
            sb2.append(resourceId);
            sb2.append("/data.json");
            String strRelease = StringBuilderCache.release(sb2);
            if (lottieAnimationView != null && C0HQ8.LJIILL(strRelease)) {
                LottieCompositionFactory.fromJsonInputStream(new FileInputStream(strRelease), String.valueOf(strRelease.hashCode())).addListener(new LottieListener() { // from class: X.03vA
                    @Override // com.airbnb.lottie.LottieListener
                    public final void onResult(Object obj) {
                        lottieAnimationView.setComposition((LottieComposition) obj);
                        LottieAnimationView lottieAnimationView2 = lottieAnimationView;
                        final String str = strLIZIZ;
                        final String str2 = resourceId;
                        lottieAnimationView2.setImageAssetDelegate(new ImageAssetDelegateOpt() { // from class: X.0MlS
                            @Override // com.airbnb.lottie.ImageAssetDelegateOpt
                            public final boolean forbidBitmapCopy() {
                                return true;
                            }

                            @Override // com.airbnb.lottie.ImageAssetDelegate
                            public final Bitmap fetchBitmap(LottieImageAsset asset) {
                                Intrinsics.checkNotNullParameter(asset, "asset");
                                StringBuilder sb3 = StringBuilderCache.get();
                                sb3.append(str);
                                sb3.append('/');
                                sb3.append(str2);
                                sb3.append('/');
                                sb3.append(asset.getDirName());
                                sb3.append(asset.getFileName());
                                return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_decodeFile(StringBuilderCache.release(sb3));
                            }
                        });
                        Function1<Boolean, Unit> function1 = aLambdaS509S0200000_36;
                        if (function1 != null) {
                            function1.invoke(Boolean.TRUE);
                        }
                    }
                });
            } else {
                aLambdaS509S0200000_36.invoke(Boolean.FALSE);
            }
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1AV7(ViewGroup container, FragmentActivity ctx) throws Throwable {
        super(container, ctx);
        Intrinsics.checkNotNullParameter(ctx, "ctx");
        Intrinsics.checkNotNullParameter(container, "container");
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(container);
        container.setVisibility(0);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(ctx), R.layout.__res_0x7f0d1b27, container, true);
        this.c = LJIJJ(R.id.r5__res_0x7f0a77b2);
        this.d = LJIJJ(R.id.oep);
        this.e = (LottieAnimationView) LJIJJ(R.id.lottie_view);
        this.f = (RelativeLayout) LJIJJ(R.id.zub);
        this.g = (AvatarImageView) LJIJJ(R.id.iv_avatar);
        this.h = (DuxTextView) LJIJJ(R.id.tv_title);
        this.i = (PrinterTextView) LJIJJ(R.id.unc);
        this.j = (LinearLayout) LJIJJ(R.id.sj5);
        this.k = (DuxTextView) LJIJJ(R.id.cg9);
        this.l = (DuxImageView) LJIJJ(R.id.btn_cancel);
        this.f4578m = RedPacketReceiveActivity.PanelType.OPEN;
        this.n = 100;
        this.o = LazyKt__LazyJVMKt.lazy(new ALambdaS877S0100000_46(this, 498));
        this.p = "";
    }
}
