package X;

import Y.ACListenerS29S0200000_16;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.keva.Keva;
import com.ss.android.ugc.aweme.R;
import java.util.List;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.ALambdaS847S0100000_16;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Qf7, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C680020Qf7 implements InterfaceC1826530xWS {
    public final ViewGroup LIZ;
    public final C680010Qf6 LIZIZ;
    public final boolean LIZJ;
    public FrameLayout LIZLLL;
    public LinearLayout LJ;
    public final Keva LJFF;
    public final View LJI;
    public final ImageView LJII;
    public final FrameLayout LJIIIIZZ;
    public TextView LJIIIZ;
    public final View LJIIJ;
    public boolean LJIIJJI;
    public boolean LJIIL;

    @Override // X.InterfaceC1826530xWS
    public final void show() {
        LIZLLL();
    }

    public final void LIZLLL() {
        if (this.LIZJ && !this.LJFF.getBoolean("has_shown_dialog", false)) {
            FrameLayout frameLayout = this.LIZLLL;
            if (frameLayout != null) {
                frameLayout.setVisibility(0);
            }
            LinearLayout linearLayout = this.LJ;
            if (linearLayout != null) {
                linearLayout.setVisibility(0);
            }
        }
    }

    @Override // X.InterfaceC1826530xWS
    public final void LIZ(boolean z) {
        this.LJIIL = z;
    }

    @Override // X.InterfaceC1826530xWS
    public final void LIZIZ(boolean z) {
        LIZJ(z);
    }

    @Override // X.InterfaceC1826530xWS
    public final void I3(Function1<? super List<View>, Unit> provider) {
        Intrinsics.checkNotNullParameter(provider, "provider");
        provider.invoke(CollectionsKt__CollectionsKt.mutableListOf(this.LJI));
    }

    public final void LIZJ(boolean z) {
        float f;
        this.LJIIJJI = z;
        this.LJIIJ.setEnabled(z);
        ImageView imageView = this.LJII;
        float f2 = 1.0f;
        if (z) {
            f = 1.0f;
        } else {
            f = 0.5f;
        }
        imageView.setAlpha(f);
        TextView textView = this.LJIIIZ;
        if (textView != null) {
            if (!z) {
                f2 = 0.5f;
            }
            textView.setAlpha(f2);
        }
    }

    public C680020Qf7(ViewGroup cameraReverseRoot, C680010Qf6 reverseCameraConfigure, boolean z, boolean z2) throws Throwable {
        int i;
        LinearLayout linearLayout;
        Intrinsics.checkNotNullParameter(cameraReverseRoot, "cameraReverseRoot");
        Intrinsics.checkNotNullParameter(reverseCameraConfigure, "reverseCameraConfigure");
        this.LIZ = cameraReverseRoot;
        this.LIZIZ = reverseCameraConfigure;
        this.LIZJ = z2;
        Keva repo = Keva.getRepo("compliance_dialog_confirmed");
        Intrinsics.checkNotNullExpressionValue(repo, "getRepo(...)");
        this.LJFF = repo;
        this.LJIIJJI = true;
        final int i2 = 0;
        Object obj = new Object(i2) { // from class: X.0QfA
            public final Function1<? super TextView, Unit> LIZ = null;
        };
        Function1<? super C680050QfA, Unit> function1 = reverseCameraConfigure.LJIIJJI;
        if (function1 != null) {
            function1.invoke(obj);
        }
        Context context = cameraReverseRoot.getContext();
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(context), R.layout.__res_0x7f0d1e7b, cameraReverseRoot, true);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "inflate(...)");
        this.LJIIJ = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.mot);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        this.LJI = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(cameraReverseRoot, R.id.iv_icon);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(...)");
        ImageView imageView = (ImageView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        this.LJII = imageView;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(cameraReverseRoot, R.id.i0j);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, "findViewById(...)");
        FrameLayout frameLayout = (FrameLayout) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3;
        this.LJIIIIZZ = frameLayout;
        if (z2) {
            FrameLayout frameLayout2 = (FrameLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.ohw);
            this.LIZLLL = frameLayout2;
            if (frameLayout2 != null) {
                linearLayout = (LinearLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(frameLayout2, R.id.ps0);
            } else {
                linearLayout = null;
            }
            this.LJ = linearLayout;
            FrameLayout frameLayout3 = this.LIZLLL;
            if (frameLayout3 != null) {
                frameLayout3.setPadding(2, 5, 2, 5);
            }
            LinearLayout linearLayout2 = this.LJ;
            if (linearLayout2 != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(linearLayout2, new AbstractViewOnClickListenerC693200R0x() { // from class: com.ss.android.ugc.aweme.sticker.view.internal.main.StickerCameraReverseView$setStickerComplianceTips$1
                    @Override // X.AbstractViewOnClickListenerC693200R0x
                    public final void LIZ(View view) {
                        Context context2;
                        Function2<? super Context, ? super Function0<Unit>, Unit> function2 = this.d.LIZIZ.LJII;
                        if (function2 != null) {
                            if (view != null) {
                                context2 = view.getContext();
                            } else {
                                context2 = null;
                            }
                            function2.invoke(context2, new ALambdaS847S0100000_16(this.d, 896));
                        }
                    }
                });
            }
            LIZLLL();
        }
        Intrinsics.checkNotNull(context);
        Intrinsics.checkNotNullParameter(context, "context");
        TextView textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(cameraReverseRoot, R.id._2f7_res_0x7f0ab900);
        TextView textView2 = textView != null ? textView : null;
        this.LJIIIZ = textView2;
        boolean z3 = reverseCameraConfigure.LJFF;
        if (textView2 != null) {
            if (z3) {
                i = 0;
            } else {
                i = 8;
            }
            textView2.setVisibility(i);
        }
        viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setFocusable(true);
        viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setContentDescription(context.getString(R.string.__res_0x7f117696));
        viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setVisibility(0);
        viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.getLayoutParams().width = reverseCameraConfigure.LIZJ;
        frameLayout.setBackgroundResource(reverseCameraConfigure.LJIIJ);
        Pair<Integer, Integer> pair = reverseCameraConfigure.LIZLLL;
        if (pair != null) {
            imageView.getLayoutParams().width = pair.getFirst().intValue();
            imageView.getLayoutParams().height = pair.getSecond().intValue();
        }
        Pair<Integer, Integer> pair2 = reverseCameraConfigure.LJ;
        if (pair2 != null) {
            frameLayout.getLayoutParams().width = pair2.getFirst().intValue();
            frameLayout.getLayoutParams().height = pair2.getSecond().intValue();
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(frameLayout, new ACListenerS29S0200000_16(this, context, 63));
        imageView.setImageResource(reverseCameraConfigure.LJIIIZ);
        ViewGroup.LayoutParams layoutParams = cameraReverseRoot.getLayoutParams();
        Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
        int i3 = reverseCameraConfigure.LIZ;
        if (i3 > 0) {
            marginLayoutParams.topMargin = i3;
        }
        int i4 = reverseCameraConfigure.LIZIZ;
        if (i4 > 0) {
            marginLayoutParams.rightMargin = i4;
        }
        marginLayoutParams.topMargin += C706770RhA.LJIILIIL(context);
        LIZJ(z);
    }
}
