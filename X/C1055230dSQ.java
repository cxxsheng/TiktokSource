package X;

import android.R;
import android.content.Context;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.FrameLayout;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentTransaction;
import com.GlobalProxyLancet;
import com.bytedance.ies.bullet.kit.resourceloader.loader.LoaderUtil;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.timon.scenecontext.util.SceneContextHookUtil;
import com.ss.android.ugc.aweme.comment.constants.CommentColorMode;
import com.ss.android.ugc.aweme.comment.keyboard.fragment.LandscapeKeyboardFragment;
import com.ss.android.ugc.aweme.comment.keyboard.fragment.PortraitKeyboardFragment;
import com.ss.android.ugc.aweme.comment.keyboard.refactor.PortraitInputPanel;
import com.ss.android.ugc.aweme.comment.settings.CommentKeyboardFragmentShowInDialogFixSettings;
import com.ss.android.ugc.aweme.experiment.CommentEvaluatePageBuildExp;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0dSQ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1055230dSQ {
    public static String LIZ = "input";

    public static boolean LJFF() {
        if (!CommentEvaluatePageBuildExp.LIZ() && !((Boolean) CommentKeyboardFragmentShowInDialogFixSettings.LIZ.getValue()).booleanValue()) {
            return false;
        }
        return true;
    }

    @JvmStatic
    public static final String LIZJ(String str) {
        if (!LoaderUtil.INSTANCE.isNotNullOrEmpty(str)) {
            return "input";
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("input");
        sb.append(str);
        return StringBuilderCache.release(sb);
    }

    public static void LIZLLL(Fragment fragment, C1055300dSX c1055300dSX, boolean z) {
        if (fragment != null && fragment.getArguments() != null) {
            LJ(fragment.getArguments(), c1055300dSX, z);
            return;
        }
        Bundle bundle = new Bundle();
        LJ(bundle, c1055300dSX, z);
        if (fragment == null) {
            return;
        }
        fragment.setArguments(bundle);
    }

    public static InterfaceC1052210dNY LIZ(FragmentActivity fragmentActivity, C1055300dSX param, String str) {
        InterfaceC1052210dNY interfaceC1052210dNYLIZIZ;
        Intrinsics.checkNotNullParameter(param, "param");
        C1052580dO9 c1052580dO9 = new C1052580dO9("createKeyboard", null);
        c1052580dO9.LIZ.put("isLandscape", String.valueOf(Boolean.valueOf(param.LIZIZ)));
        c1052580dO9.LJ(Integer.valueOf(param.LIZLLL), "viewType");
        c1052580dO9.LJFF("enterMethod", param.LIZ);
        c1052580dO9.LIZLLL(Boolean.valueOf(param.LJ), "showEmoji");
        c1052580dO9.LJFF("dialogFragment", "false");
        c1052580dO9.LJFF("tag", str);
        C1052230dNa.LIZIZ(c1052580dO9);
        if (param.LIZIZ) {
            LandscapeKeyboardFragment landscapeKeyboardFragment = new LandscapeKeyboardFragment();
            CommentColorMode commentColorMode = CommentColorMode.MODE_DARK;
            Intrinsics.checkNotNullParameter(commentColorMode, "<set-?>");
            param.LJIILLIIL = commentColorMode;
            LIZLLL(landscapeKeyboardFragment, param, false);
            interfaceC1052210dNYLIZIZ = landscapeKeyboardFragment.getPanel();
        } else if (fragmentActivity == null) {
            interfaceC1052210dNYLIZIZ = new PortraitKeyboardFragment().c;
            Intrinsics.checkNotNull(interfaceC1052210dNYLIZIZ);
        } else {
            interfaceC1052210dNYLIZIZ = LIZIZ(fragmentActivity, fragmentActivity.getWindow(), fragmentActivity.getSupportFragmentManager(), param, str, false);
        }
        interfaceC1052210dNYLIZIZ.bindContext(fragmentActivity);
        return interfaceC1052210dNYLIZIZ;
    }

    public static void LJ(Bundle bundle, C1055300dSX param, boolean z) {
        boolean zBooleanValue;
        boolean zBooleanValue2;
        long jLongValue;
        Intrinsics.checkNotNullParameter(param, "param");
        if (bundle != null) {
            bundle.putCharSequence("hint", param.LIZJ);
            bundle.putInt("viewType", param.LIZLLL);
            bundle.putInt("clickType", param.LJI);
            bundle.putString("enter_method", param.LIZ);
            bundle.putBoolean("showFastComment", param.LJII);
            bundle.putBoolean("showEmojiPanel", param.LJ);
            bundle.putBoolean("landingToVipEmojiTab", param.LJFF);
            bundle.putBoolean("showMultiPanel", param.LJIIL);
            bundle.putBoolean("clickImage", param.LJIIJJI);
            bundle.putSerializable("commentParameters", param.LJIIIIZZ);
            bundle.putSerializable("functionConfig", param.LJIIIZ);
            bundle.putBoolean("showMusicSearch", param.LJIIJ);
            bundle.putInt("colorMode", C846410X2e.LIZ(param.LJIILLIIL));
            boolean z2 = false;
            if (bundle != null) {
                Boolean bool = param.LJIILIIL;
                if (bool != null) {
                    zBooleanValue = bool.booleanValue();
                } else {
                    zBooleanValue = false;
                }
                bundle.putBoolean("isImageChallengeFlipIconShowing", zBooleanValue);
                Boolean bool2 = param.LJIILJJIL;
                if (bool2 != null) {
                    zBooleanValue2 = bool2.booleanValue();
                } else {
                    zBooleanValue2 = false;
                }
                bundle.putBoolean("isImageChallengeHintShowing", zBooleanValue2);
                Long l = param.LJIJ;
                if (l != null) {
                    jLongValue = l.longValue();
                } else {
                    jLongValue = 0;
                }
                bundle.putLong("showKeyBoardDelay", jLongValue);
                if (param.LJIIZILJ || z) {
                    z2 = true;
                }
                bundle.putBoolean("showInDialog", z2);
                bundle.putBoolean("hideKeyboardWhenOpen", param.LJIJI);
            }
        }
    }

    public static PortraitInputPanel LIZIZ(Context context, Window window, FragmentManager fragmentManager, C1055300dSX c1055300dSX, String str, boolean z) {
        ViewGroup viewGroup;
        int childCount;
        Fragment fragmentFindFragmentByTag;
        View viewCom_ss_android_ugc_aweme_lancet_WindowFlagLancet_findViewById;
        boolean zLIZ;
        boolean z2;
        FragmentTransaction fragmentTransactionBeginTransaction;
        FragmentTransaction fragmentTransactionBeginTransaction2;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt;
        boolean z3 = !Intrinsics.areEqual(LIZ, LIZJ(str));
        LIZ = LIZJ(str);
        if (window != null) {
            viewGroup = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_findViewById(window, R.id.content);
        } else {
            viewGroup = null;
        }
        if (viewGroup != null) {
            childCount = viewGroup.getChildCount();
        } else {
            childCount = 0;
        }
        boolean z4 = false;
        boolean z5 = false;
        boolean z6 = false;
        int i = -1;
        for (int i2 = 0; i2 < childCount; i2++) {
            if (viewGroup != null && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(viewGroup, i2)) != null) {
                if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt.getId() == com.ss.android.ugc.aweme.R.id.d_s_res_0x7f0a205e) {
                    i = i2;
                    z4 = true;
                    if (!z5) {
                        z6 = true;
                    }
                } else if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt.getId() == com.ss.android.ugc.aweme.R.id.eaf) {
                    z5 = true;
                }
            }
        }
        if (z4 && z5 && ((z3 || z6) && viewGroup != null)) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeViewAt(viewGroup, i);
        }
        if (window != null) {
            window.setSoftInputMode(48);
        }
        if (fragmentManager != null) {
            fragmentFindFragmentByTag = fragmentManager.findFragmentByTag(LIZJ(str));
        } else {
            fragmentFindFragmentByTag = null;
        }
        if (window != null) {
            viewCom_ss_android_ugc_aweme_lancet_WindowFlagLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_findViewById(window, com.ss.android.ugc.aweme.R.id.d_s_res_0x7f0a205e);
        } else {
            viewCom_ss_android_ugc_aweme_lancet_WindowFlagLancet_findViewById = null;
        }
        if ((context instanceof FragmentActivity) && (fragmentFindFragmentByTag instanceof PortraitKeyboardFragment)) {
            PortraitInputPanel portraitInputPanel = ((PortraitKeyboardFragment) fragmentFindFragmentByTag).c;
            Intrinsics.checkNotNull(portraitInputPanel);
            zLIZ = C1055090dSC.LIZ(portraitInputPanel.getColorMode());
        } else {
            zLIZ = false;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("KeyboardFragmentFactory, getFragment rebuild for forceRebuild: ");
        sb.append(zLIZ);
        sb.append(", fragment container: ");
        boolean z7 = fragmentFindFragmentByTag instanceof PortraitKeyboardFragment;
        if (z7 && viewCom_ss_android_ugc_aweme_lancet_WindowFlagLancet_findViewById != null) {
            z2 = true;
        } else {
            z2 = false;
        }
        sb.append(z2);
        C1053000dOp.LJI(StringBuilderCache.release(sb));
        if (z7 && viewCom_ss_android_ugc_aweme_lancet_WindowFlagLancet_findViewById != null && !zLIZ) {
            LIZLLL(fragmentFindFragmentByTag, c1055300dSX, z);
            PortraitKeyboardFragment portraitKeyboardFragment = (PortraitKeyboardFragment) fragmentFindFragmentByTag;
            portraitKeyboardFragment.getClass();
            portraitKeyboardFragment.s = false;
            PortraitInputPanel portraitInputPanel2 = portraitKeyboardFragment.c;
            Intrinsics.checkNotNull(portraitInputPanel2);
            return portraitInputPanel2;
        }
        if (fragmentFindFragmentByTag != null && fragmentManager != null && (fragmentTransactionBeginTransaction2 = fragmentManager.beginTransaction()) != null) {
            fragmentTransactionBeginTransaction2.remove(fragmentFindFragmentByTag);
            fragmentTransactionBeginTransaction2.commitAllowingStateLoss();
        }
        if (viewCom_ss_android_ugc_aweme_lancet_WindowFlagLancet_findViewById == null) {
            FrameLayout frameLayout = new FrameLayout(context);
            frameLayout.setId(com.ss.android.ugc.aweme.R.id.d_s_res_0x7f0a205e);
            SceneContextHookUtil.setViewInvokePoint(frameLayout, "com.ss.android.ugc.aweme.comment.keyboard.KeyboardFragmentFactory.getFragment()");
            if (viewGroup != null) {
                viewGroup.addView(frameLayout, new ViewGroup.LayoutParams(-1, -1));
            }
        }
        PortraitKeyboardFragment portraitKeyboardFragment2 = new PortraitKeyboardFragment();
        LIZLLL(portraitKeyboardFragment2, c1055300dSX, z);
        portraitKeyboardFragment2.s = c1055300dSX.LJIILL;
        if (fragmentManager != null && (fragmentTransactionBeginTransaction = fragmentManager.beginTransaction()) != null) {
            fragmentTransactionBeginTransaction.add(com.ss.android.ugc.aweme.R.id.d_s_res_0x7f0a205e, portraitKeyboardFragment2, LIZJ(str));
            fragmentTransactionBeginTransaction.commitAllowingStateLoss();
        }
        PortraitInputPanel portraitInputPanel3 = portraitKeyboardFragment2.c;
        Intrinsics.checkNotNull(portraitInputPanel3);
        return portraitInputPanel3;
    }
}
