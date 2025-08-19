package X;

import android.content.Context;
import android.os.Build;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import androidx.activity.result.ActivityResultCaller;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.bytedance.services.apm.api.EnsureManager;
import com.ss.android.ugc.aweme.ability.EzHomePage;
import com.ss.android.ugc.aweme.ability.IMFPageAbility;
import com.ss.android.ugc.aweme.feed.long_press_panel.ab.MusicCardLPPSettings;
import com.ss.android.ugc.aweme.feed.long_press_panel.base.LPPConfigSpace;
import com.ss.android.ugc.aweme.feed.long_press_panel.base.LPPFeedbackAndControlSpace;
import com.ss.android.ugc.aweme.feed.long_press_panel.base.LPPShareSpace;
import com.ss.android.ugc.aweme.feed.long_press_panel.modules.LongPressPanelAbsModule;
import com.ss.android.ugc.aweme.feed.long_press_panel.modules.panelconfig.LongPressPanelConfigGroupModule;
import com.ss.android.ugc.aweme.feed.long_press_panel.panelconfig.model.LPPConfigModuleId;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.panel.BaseListFragmentPanel;
import com.ss.android.ugc.aweme.feed.panel.IBaseListFragmentPanel;
import com.ss.android.ugc.aweme.feed.utils.FeedCommonLogger;
import com.ss.android.ugc.aweme.feed.utils.MusicCardExtKt;
import com.ss.android.ugc.aweme.main.IMainActivity;
import com.ss.android.ugc.aweme.setting.OpenOptimizeTakePhotoMaxH;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import kotlin.Unit;
import kotlin.collections.SetsKt__SetsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0eO0, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1090930eO0 {
    public static final BaseListFragmentPanel LJ() {
        Fragment fragmentPc1;
        Object obj;
        IMFPageAbility iMFPageAbility = EzHomePage.INSTANCE.getIMFPageAbility();
        if (iMFPageAbility != null) {
            fragmentPc1 = iMFPageAbility.Pc1();
        } else {
            fragmentPc1 = null;
        }
        if (fragmentPc1 instanceof InterfaceC1090940eO1) {
            Object objLJJLIL = ((InterfaceC1090940eO1) fragmentPc1).LJJLIL();
            if (objLJJLIL instanceof C19WD) {
                obj = (C19WD) objLJJLIL;
            } else {
                obj = null;
            }
            if (obj instanceof C140Z) {
                return ((C140Z) obj).HV();
            }
        }
        if (!(fragmentPc1 instanceof C140Z)) {
            return null;
        }
        return ((C140Z) fragmentPc1).HV();
    }

    public static final String LJFF(LongPressPanelAbsModule longPressPanelAbsModule) {
        Intrinsics.checkNotNullParameter(longPressPanelAbsModule, "<this>");
        if (Intrinsics.areEqual(longPressPanelAbsModule.f, "tip")) {
            return "tip";
        }
        if (!Intrinsics.areEqual(longPressPanelAbsModule.f, LPPConfigModuleId.UNKNOWN.getId()) && !(longPressPanelAbsModule instanceof LongPressPanelConfigGroupModule)) {
            return longPressPanelAbsModule.f;
        }
        return C1090580eNR.LIZIZ(longPressPanelAbsModule.LJJ());
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final BaseListFragmentPanel LIZLLL(Fragment fragment) {
        BaseListFragmentPanel baseListFragmentPanel;
        Fragment fragmentLLILII;
        BaseListFragmentPanel baseListFragmentPanelLJ;
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        if (fragment instanceof C140Z) {
            return ((C140Z) fragment).HV();
        }
        if (fragment instanceof InterfaceC1339640kr9) {
            FragmentActivity activity = fragment.getActivity();
            if (activity != null) {
                AbstractC21647719h2.w.getClass();
                Fragment fragmentYk1 = C565630M0g.LIZ(activity).Yk1();
                if (fragmentYk1 != 0) {
                    boolean z = fragmentYk1 instanceof InterfaceC2209291BSa;
                    if (z) {
                        fragmentLLILII = ((InterfaceC2209291BSa) fragmentYk1).u2();
                    } else if (fragmentYk1 instanceof C1BSX) {
                        fragmentLLILII = ((C1BSX) fragmentYk1).LIZIZ();
                    } else if (fragmentYk1 instanceof C1BXO) {
                        fragmentLLILII = ((C1BXO) fragmentYk1).LLILII();
                    } else {
                        boolean z2 = fragmentYk1 instanceof C140Z;
                        fragmentLLILII = fragmentYk1;
                        if (!z2) {
                            fragmentLLILII = null;
                        }
                    }
                    if (fragmentLLILII instanceof C140Z) {
                        return LIZLLL(fragmentLLILII);
                    }
                    if (z && (baseListFragmentPanelLJ = LJ()) != null) {
                        return baseListFragmentPanelLJ;
                    }
                }
            }
        } else if (fragment instanceof InterfaceC1688750twE) {
            IBaseListFragmentPanel iBaseListFragmentPanelR2 = ((InterfaceC1688750twE) fragment).r2();
            if ((iBaseListFragmentPanelR2 instanceof BaseListFragmentPanel) && (baseListFragmentPanel = (BaseListFragmentPanel) iBaseListFragmentPanelR2) != null) {
                return baseListFragmentPanel;
            }
        }
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final BaseListFragmentPanel LIZJ(FragmentActivity activity) {
        BaseListFragmentPanel baseListFragmentPanel;
        Intrinsics.checkNotNullParameter(activity, "activity");
        Fragment fragmentLLILII = null;
        if (!(activity instanceof IMainActivity) && !(activity instanceof AnonymousClass1463)) {
            return null;
        }
        AbstractC21647719h2.w.getClass();
        AbstractC21647719h2 abstractC21647719h2LIZ = C565630M0g.LIZ(activity);
        ActivityResultCaller activityResultCallerGl1 = abstractC21647719h2LIZ.gl1();
        if (!(activityResultCallerGl1 instanceof InterfaceC1339640kr9) && !(activityResultCallerGl1 instanceof InterfaceC1688750twE)) {
            return null;
        }
        if (activityResultCallerGl1 instanceof InterfaceC1688750twE) {
            IBaseListFragmentPanel iBaseListFragmentPanelR2 = ((InterfaceC1688750twE) activityResultCallerGl1).r2();
            if (iBaseListFragmentPanelR2 instanceof BaseListFragmentPanel) {
                baseListFragmentPanel = (BaseListFragmentPanel) iBaseListFragmentPanelR2;
                if (baseListFragmentPanel != null) {
                    return baseListFragmentPanel;
                }
            } else {
                baseListFragmentPanel = null;
            }
        } else {
            baseListFragmentPanel = null;
        }
        if (activity instanceof IMainActivity) {
            Fragment fragmentYk1 = abstractC21647719h2LIZ.Yk1();
            boolean z = fragmentYk1 instanceof InterfaceC2209291BSa;
            if (z) {
                fragmentLLILII = ((InterfaceC2209291BSa) fragmentYk1).u2();
            } else if (fragmentYk1 instanceof C1BSX) {
                fragmentLLILII = ((C1BSX) fragmentYk1).LIZIZ();
            } else if (fragmentYk1 instanceof C1BXO) {
                fragmentLLILII = ((C1BXO) fragmentYk1).LLILII();
            } else if (fragmentYk1 instanceof C140Z) {
                fragmentLLILII = fragmentYk1;
            } else if (fragmentYk1 instanceof InterfaceC1090940eO1) {
                fragmentLLILII = ((InterfaceC1090940eO1) fragmentYk1).LJJLIL();
            } else if (fragmentYk1 instanceof C1BSU) {
                fragmentLLILII = ((C1BSU) fragmentYk1).LLILII();
            }
            if (fragmentLLILII instanceof C140Z) {
                return LIZLLL(fragmentLLILII);
            }
            if (!z) {
                return baseListFragmentPanel;
            }
            return LJ();
        }
        if (!(activity instanceof AnonymousClass1463)) {
            return baseListFragmentPanel;
        }
        EnsureManager.ensureNotReachHere(new Exception("getBLFPFromActivity"), "activity is IDetailActivity but getBLFPFromActivity is null");
        FeedCommonLogger.LIZ.e("LongPressPanel", "activity is IDetailActivity but getBLFPFromActivity is null", null);
        return baseListFragmentPanel;
    }

    public static final int LJIIIIZZ(int i, Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(context.getResources(), i);
    }

    public static final void LJI(View view, Function1<? super ViewGroup.MarginLayoutParams, Unit> lpFunction) {
        Intrinsics.checkNotNullParameter(view, "<this>");
        Intrinsics.checkNotNullParameter(lpFunction, "lpFunction");
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        if (!(layoutParams instanceof ViewGroup.MarginLayoutParams)) {
            return;
        }
        lpFunction.invoke(layoutParams);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view, layoutParams);
    }

    public static void LIZ(Window window, int i) {
        int i2;
        if (window != null) {
            int i3 = Build.VERSION.SDK_INT;
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_clearFlags(window, 67108864);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_addFlags(window, Integer.MIN_VALUE);
            if (i3 >= 26) {
                i2 = 1296;
            } else {
                i2 = OpenOptimizeTakePhotoMaxH.OPTION_H;
            }
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_setSystemUiVisibility(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(window), i2 | GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_getSystemUiVisibility(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(window)));
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_setNavigationBarColor(window, i);
            window.setStatusBarColor(0);
        }
    }

    public static final void LJII(float f, List list) {
        Intrinsics.checkNotNullParameter(list, "<this>");
        Iterator it = list.iterator();
        while (it.hasNext()) {
            View view = (View) it.next();
            if (view != null && view.getVisibility() == 0) {
                if (view.getScaleX() != f) {
                    view.setScaleX(f);
                }
                if (view.getScaleY() != f) {
                    view.setScaleY(f);
                }
            }
        }
    }

    public static final List LIZIZ(Aweme aweme, List list) {
        Set of;
        Intrinsics.checkNotNullParameter(list, "<this>");
        if (aweme != null && MusicCardExtKt.LIZIZ(aweme)) {
            ArrayList arrayList = new ArrayList();
            for (Object obj : list) {
                if (((Set) MusicCardLPPSettings.LIZIZ.getValue()).contains(C1090580eNR.LIZIZ(((LongPressPanelAbsModule) obj).LJJ()))) {
                    arrayList.add(obj);
                }
            }
            return arrayList;
        }
        if (C21629519e6.LJJIJL(aweme)) {
            List<String> list2 = C819830Vz8.LIZ;
            if (C21629519e6.LJJJJLL(aweme)) {
                of = SetsKt__SetsKt.setOf((Object[]) new String[]{LPPShareSpace.PRIORITY_FAMILIAR_RECOMMEND.getToken(), LPPShareSpace.PRIORITY_FORWARD_2_STORY.getToken(), LPPFeedbackAndControlSpace.PRIORITY_BG_PLAY_AUDIO.getToken(), LPPFeedbackAndControlSpace.PRIORITY_HOMEPAGE_HOT_SHORT_CUT.getToken(), LPPConfigSpace.PRIORITY_CONFIG_AUTHORITY.getToken()});
            } else {
                of = SetsKt__SetsKt.setOf((Object[]) new String[]{LPPShareSpace.PRIORITY_FAMILIAR_RECOMMEND.getToken(), LPPShareSpace.PRIORITY_FORWARD_2_STORY.getToken(), LPPFeedbackAndControlSpace.PRIORITY_DISLIKE_VIDEO.getToken(), LPPFeedbackAndControlSpace.PRIORITY_REPORT.getToken(), LPPFeedbackAndControlSpace.PRIORITY_BG_PLAY_AUDIO.getToken(), LPPFeedbackAndControlSpace.PRIORITY_HOMEPAGE_HOT_SHORT_CUT.getToken()});
            }
            ArrayList arrayList2 = new ArrayList();
            for (Object obj2 : list) {
                if (of.contains(C1090580eNR.LIZIZ(((LongPressPanelAbsModule) obj2).LJJ()))) {
                    arrayList2.add(obj2);
                }
            }
            return arrayList2;
        }
        return list;
    }
}
