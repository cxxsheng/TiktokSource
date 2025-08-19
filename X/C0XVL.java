package X;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.view.LayoutInflater;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.bytedance.dux.badge.DuxBadgeView;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.ui.AnimationImageView;
import com.ss.android.ugc.aweme.experiment.LiveAudienceAvatarConfig;
import com.ss.android.ugc.aweme.experiment.ProfileLargeFontRefineExp;
import com.ss.android.ugc.aweme.profile.panda.utils.PandaViewUtils;
import com.ss.android.ugc.aweme.profile.util.ProfileLargeFontModeUtil;
import com.ss.android.ugc.aweme.profile.util.extensions.LayoutParamExtensionsKt;
import com.ss.android.ugc.aweme.utils.ViewExtensionFunctionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0XVL, reason: invalid class name */
/* loaded from: classes14.dex */
public final class C0XVL {
    public final FragmentActivity LIZ;
    public String LIZIZ;
    public boolean LIZJ;
    public Drawable LIZLLL;
    public String LJ;
    public Integer LJFF;
    public boolean LJI;

    public final C0XVK LIZ() {
        FragmentActivity fragmentActivity;
        LinearLayout linearLayout;
        C0XVK c0xvk = new C0XVK(this.LIZ, null);
        c0xvk.g = this.LIZIZ;
        c0xvk.i = this.LIZJ;
        c0xvk.j = this.LIZLLL;
        c0xvk.k = this.LJ;
        c0xvk.l = this.LJFF;
        c0xvk.o = this.LJI;
        Context context = c0xvk.getContext();
        if (context instanceof FragmentActivity) {
            fragmentActivity = (FragmentActivity) context;
        } else {
            fragmentActivity = null;
        }
        if (fragmentActivity != null) {
            c0xvk.addView(PandaViewUtils.LJII(fragmentActivity, R.layout.__res_0x7f0d2b55, c0xvk.o));
        } else {
            LayoutInflater.from(c0xvk.getContext()).inflate(R.layout.__res_0x7f0d2b55, c0xvk);
        }
        c0xvk.a = (LinearLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(c0xvk, R.id.pd8);
        c0xvk.b = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(c0xvk, R.id.iv_icon);
        c0xvk.c = (AnimationImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(c0xvk, R.id.m54);
        c0xvk.d = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(c0xvk, R.id.tv_desc);
        c0xvk.e = (DuxBadgeView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(c0xvk, R.id.alg);
        c0xvk.f = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(c0xvk, R.id.jne);
        if (c0xvk.i && (linearLayout = c0xvk.a) != null) {
            linearLayout.setBackground(null);
        }
        Drawable drawable = c0xvk.j;
        if (drawable instanceof C1CI9) {
            c0xvk.setIconByAnimatedDrawable((C1CI9) drawable);
        } else {
            c0xvk.setIconDrawable(drawable);
        }
        c0xvk.setText(c0xvk.k);
        c0xvk.setTextColor(c0xvk.l);
        c0xvk.setCustomView(null);
        c0xvk.setClipChildren(false);
        c0xvk.setClipToPadding(false);
        if (ProfileLargeFontRefineExp.LIZ()) {
            LinearLayout linearLayout2 = c0xvk.a;
            if (linearLayout2 != null) {
                LayoutParamExtensionsKt.LIZLLL(linearLayout2, ProfileLargeFontModeUtil.LIZ.LIZIZ(32, 2, 4));
            }
            ProfileLargeFontModeUtil profileLargeFontModeUtil = ProfileLargeFontModeUtil.LIZ;
            profileLargeFontModeUtil.LJI(20, 2, 4, c0xvk.b);
            profileLargeFontModeUtil.LJI(20, 2, 4, c0xvk.c);
            TextView textView = c0xvk.d;
            if (textView != null) {
                textView.setTextSize(0, profileLargeFontModeUtil.LIZIZ(14, 2, 3));
            }
            profileLargeFontModeUtil.LJI(32, 2, 4, c0xvk.f);
        } else {
            LinearLayout linearLayout3 = c0xvk.a;
            if (linearLayout3 != null) {
                ProfileLargeFontModeUtil.LIZ.getClass();
                LayoutParamExtensionsKt.LIZLLL(linearLayout3, ProfileLargeFontModeUtil.LJIIZILJ(32));
            }
            ProfileLargeFontModeUtil profileLargeFontModeUtil2 = ProfileLargeFontModeUtil.LIZ;
            profileLargeFontModeUtil2.LIZLLL(20, c0xvk.b);
            profileLargeFontModeUtil2.LIZLLL(20, c0xvk.c);
            TextView textView2 = c0xvk.d;
            if (textView2 != null) {
                textView2.setTextSize(0, ProfileLargeFontModeUtil.LJIIZILJ(14));
            }
            profileLargeFontModeUtil2.LIZLLL(32, c0xvk.f);
        }
        DuxBadgeView duxBadgeView = c0xvk.e;
        if (duxBadgeView != null) {
            ProfileLargeFontModeUtil.LIZ.getClass();
            ViewExtensionFunctionsKt.setMargin(duxBadgeView, ProfileLargeFontModeUtil.LJIIZILJ(22), 0, 0, ProfileLargeFontModeUtil.LJIIZILJ(22));
        }
        GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnTouchListener(c0xvk, c0xvk);
        C564520LyJ.LIZ(c0xvk);
        return c0xvk;
    }

    public C0XVL(FragmentActivity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        this.LIZ = activity;
        this.LIZIZ = LiveAudienceAvatarConfig.DEFAULT;
    }
}
