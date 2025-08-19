package X;

import Y.ACListenerS17S0300000_16;
import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Qf5, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C680000Qf5 {
    public final ViewGroup LIZ;
    public final ImageView LIZIZ;
    public final View LIZJ;
    public final View LIZLLL;
    public final FrameLayout LJ;
    public boolean LJFF;

    public final void LIZ(boolean z) {
        float f;
        this.LJFF = z;
        this.LIZLLL.setEnabled(z);
        ImageView imageView = this.LIZIZ;
        float f2 = 1.0f;
        if (z) {
            f = 1.0f;
        } else {
            f = 0.5f;
        }
        imageView.setAlpha(f);
        View view = this.LIZJ;
        if (!z) {
            f2 = 0.5f;
        }
        view.setAlpha(f2);
    }

    public C680000Qf5(ViewGroup cameraReverseRoot, C680010Qf6 reverseCameraConfigure) {
        int i;
        Intrinsics.checkNotNullParameter(cameraReverseRoot, "cameraReverseRoot");
        Intrinsics.checkNotNullParameter(reverseCameraConfigure, "reverseCameraConfigure");
        this.LIZ = cameraReverseRoot;
        this.LJFF = true;
        Context context = cameraReverseRoot.getContext();
        this.LIZLLL = cameraReverseRoot;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(cameraReverseRoot, R.id.iv_icon);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        ImageView imageView = (ImageView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        this.LIZIZ = imageView;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(cameraReverseRoot, R.id.i0j);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(...)");
        FrameLayout frameLayout = (FrameLayout) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        this.LJ = frameLayout;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(cameraReverseRoot, R.id._2f7_res_0x7f0ab900);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, "findViewById(...)");
        this.LIZJ = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3;
        Intrinsics.checkNotNull(context);
        if (reverseCameraConfigure.LJFF) {
            i = 0;
        } else {
            i = 8;
        }
        viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3.setVisibility(i);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(cameraReverseRoot, R.id.mot).setVisibility(4);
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
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(imageView, new ACListenerS17S0300000_16(context, reverseCameraConfigure, this, 14));
        imageView.setImageResource(reverseCameraConfigure.LJIIIZ);
        ViewGroup.LayoutParams layoutParams = cameraReverseRoot.getLayoutParams();
        Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
        int i2 = reverseCameraConfigure.LIZ;
        if (i2 > 0) {
            marginLayoutParams.topMargin = i2;
        }
        int i3 = reverseCameraConfigure.LIZIZ;
        if (i3 > 0) {
            marginLayoutParams.rightMargin = i3;
        }
        marginLayoutParams.topMargin += C706770RhA.LJIILIIL(context);
        LIZ(true);
    }
}
