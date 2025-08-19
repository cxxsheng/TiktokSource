package X;

import android.text.TextUtils;
import com.bytedance.crash.Ensure;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.ability.EzHomePage;
import com.ss.android.ugc.aweme.api.tab.ability.IHomeTabAbilityCommon;
import com.ss.android.ugc.aweme.homepage.api.constant.TabConstant$ShowBadgeResult;
import com.ss.android.ugc.aweme.homepage.experiment.HomeGuideDefaultCidReport;
import com.ss.android.ugc.aweme.homepage.tab.ab.MsgReachForbidDuplicateShowMobOpt;
import com.ss.android.ugc.aweme.homepage.tab.mob.HomepageGuideComponentMobHelper;
import com.ss.android.ugc.aweme.homepage.tab.pztask.BadgeTask;
import com.ss.android.ugc.aweme.homepage.touch.ab.BadgeTabInvisibleFix;
import com.ss.android.ugc.aweme.homepage.touch.ab.MsgReachGrouponOptAB;
import com.ss.android.ugc.aweme.homepage.touch.utils.BadgeVerificationKt$verifyBadgeForShow$1$4;
import com.ss.android.ugc.aweme.main.experiment.HomeRejectDefaultDotComponentAB;
import java.util.List;
import java.util.Map;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.ALambdaS1029S0100000_46;
import kotlin.jvm.internal.ALambdaS5S3300000_46;
import kotlin.jvm.internal.ALambdaS930S0100000_46;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1BVM, reason: invalid class name */
/* loaded from: classes42.dex */
public final class C1BVM {
    public static final void LIZJ(String homeTabLoc, C1BVN c1bvn, C1BVS params) {
        Map<String, Object> map;
        String str;
        C1BXY homeTabPzAbility;
        Integer numValueOf;
        Intrinsics.checkNotNullParameter(homeTabLoc, "homeTabLoc");
        Intrinsics.checkNotNullParameter(params, "params");
        String str2 = params.LIZ;
        String str3 = params.LIZIZ;
        AbstractC1790870waw abstractC1790870waw = params.LIZJ;
        String str4 = params.LIZLLL;
        String strHo0 = params.LJ;
        List<C1790480waJ> list = params.LJFF;
        C853280XSp c853280XSp = params.LJI;
        C1BUJ c1buj = C1BUJ.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("verifyBadge(");
        sb.append(abstractC1790870waw);
        sb.append("), \ttabId:");
        sb.append(str2);
        sb.append(" \tbizId:");
        sb.append(str3);
        sb.append("\tcomponentId:");
        sb.append(strHo0);
        sb.append(" \textraMobParams:");
        if (c853280XSp != null) {
            map = c853280XSp.LIZ;
        } else {
            map = null;
        }
        sb.append(map);
        c1buj.LIZLLL("BadgeVerification", StringBuilderCache.release(sb));
        if (str2 == null) {
            InterfaceC2210491BWq interfaceC2210491BWq = params.LJII;
            if (interfaceC2210491BWq != null) {
                LIZIZ(interfaceC2210491BWq, 8, null, "tabId null", 22);
                return;
            }
            return;
        }
        if (Intrinsics.areEqual(homeTabLoc, "top_bar") && c1bvn != null && (numValueOf = Integer.valueOf(c1bvn.LJIIJJI(str2, strHo0))) != null) {
            TabConstant$ShowBadgeResult.Companion.getClass();
            if (!C1005530cAG.LIZ(numValueOf)) {
                if (numValueOf.intValue() == 3) {
                    if (!((Boolean) BadgeTabInvisibleFix.LIZ.getValue()).booleanValue() && !((Boolean) MsgReachGrouponOptAB.LIZ.getValue()).booleanValue()) {
                        InterfaceC2210491BWq interfaceC2210491BWq2 = params.LJII;
                        if (interfaceC2210491BWq2 != null) {
                            LIZIZ(interfaceC2210491BWq2, 7, null, "TabNotVisibleEnoughToShowBadge", 22);
                            return;
                        }
                        return;
                    }
                    InterfaceC2210491BWq interfaceC2210491BWq3 = params.LJII;
                    if (interfaceC2210491BWq3 == null) {
                        return;
                    }
                    interfaceC2210491BWq3.LIZ(3, null, new C972920bJf(7, null, "TabNotVisibleEnoughToShowBadge", null, null));
                    return;
                }
                InterfaceC2210491BWq interfaceC2210491BWq4 = params.LJII;
                if (interfaceC2210491BWq4 == null) {
                    return;
                }
                LIZIZ(interfaceC2210491BWq4, 999, null, null, 28);
                return;
            }
        }
        if (TextUtils.isEmpty(strHo0)) {
            if (HomeGuideDefaultCidReport.LIZ()) {
                Ensure.ensureNotReachHereWithLogType("PizzaException", new RuntimeException("MFTopTabComponent-" + abstractC1790870waw + '-' + str3 + '-' + strHo0), "TabBadgeTextGuide#DefaultCid");
            }
            if (HomeRejectDefaultDotComponentAB.LIZ(str2)) {
                c1buj.LIZLLL("MFTopTabComponent", "reject empty id dot, \ttabId:" + str2 + " \tbizId:" + str3 + '\t');
                HomepageGuideComponentMobHelper.LJIIIIZZ(1, str2, str3, "");
                InterfaceC2210491BWq interfaceC2210491BWq5 = params.LJII;
                if (interfaceC2210491BWq5 != null) {
                    LIZIZ(interfaceC2210491BWq5, 8, null, "componentId null", 22);
                    return;
                }
                return;
            }
        }
        if (str3 != null && (!TextUtils.isEmpty(str3))) {
            str = str3;
        } else {
            str = str2;
        }
        List listListOf = CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{str, homeTabLoc});
        if ((!(!TextUtils.isEmpty(strHo0)) || strHo0 == null) && ((homeTabPzAbility = EzHomePage.INSTANCE.getHomeTabPzAbility()) == null || (strHo0 = homeTabPzAbility.Ho0(1, str)) == null)) {
            strHo0 = "";
        }
        BadgeTask badgeTask = new BadgeTask(str2, strHo0, str3, str4, listListOf, c853280XSp, list);
        Function1<? super BadgeTask, Unit> function1 = params.LJIIIIZZ;
        if (function1 != null) {
            function1.invoke(badgeTask);
        }
        badgeTask.LJ(abstractC1790870waw, new ALambdaS5S3300000_46(params, badgeTask, c1bvn, str2, str3, str4, 1));
    }

    public static void LIZIZ(InterfaceC2210491BWq interfaceC2210491BWq, int i, InterfaceC1790950wb4 interfaceC1790950wb4, String str, int i2) {
        String str2 = str;
        InterfaceC1790950wb4 interfaceC1790950wb42 = interfaceC1790950wb4;
        if ((i2 & 2) != 0) {
            interfaceC1790950wb42 = null;
        }
        if ((i2 & 8) != 0) {
            str2 = null;
        }
        Intrinsics.checkNotNullParameter(interfaceC2210491BWq, "<this>");
        interfaceC2210491BWq.LIZ(2, null, new C972920bJf(i, interfaceC1790950wb42, str2, null, null));
    }

    public static final boolean LIZ(IHomeTabAbilityCommon iHomeTabAbilityCommon, String str, String componentId, String badgeType, String str2, Integer num) {
        String componentId2;
        Intrinsics.checkNotNullParameter(iHomeTabAbilityCommon, "<this>");
        Intrinsics.checkNotNullParameter(componentId, "componentId");
        Intrinsics.checkNotNullParameter(badgeType, "badgeType");
        if (!((Boolean) MsgReachForbidDuplicateShowMobOpt.LIZ.getValue()).booleanValue() || str == null || (componentId2 = iHomeTabAbilityCommon.getComponentId(str, 1)) == null) {
            return false;
        }
        int badgeStyle = iHomeTabAbilityCommon.getBadgeStyle(str);
        String badgeText = iHomeTabAbilityCommon.getBadgeText(str);
        int badgeCount = iHomeTabAbilityCommon.getBadgeCount(str);
        if (badgeStyle == 0 || !Intrinsics.areEqual(componentId2, componentId)) {
            return false;
        }
        int iHashCode = badgeType.hashCode();
        if (iHashCode != -1851053288) {
            if (iHashCode != -641097440) {
                if (iHashCode != -178263216 || !badgeType.equals("BadgeText") || badgeStyle != 3 || !Intrinsics.areEqual(badgeText, str2)) {
                    return false;
                }
            } else if (!badgeType.equals("NumberDot") || badgeStyle != 2 || num == null || badgeCount != num.intValue()) {
                return false;
            }
        } else if (!badgeType.equals("RedDot") || badgeStyle != 1) {
            return false;
        }
        return true;
    }

    public static final void LIZLLL(final String callFrom, String homeTabLoc, String badgeType, String str, String str2, String componentId, C1BVN c1bvn, final C1BXW c1bxw, final Function1 function1, C853280XSp c853280XSp, List list, final Function1 realShowDelegate) {
        Intrinsics.checkNotNullParameter(callFrom, "callFrom");
        Intrinsics.checkNotNullParameter(homeTabLoc, "homeTabLoc");
        Intrinsics.checkNotNullParameter(badgeType, "badgeType");
        Intrinsics.checkNotNullParameter(componentId, "componentId");
        Intrinsics.checkNotNullParameter(realShowDelegate, "realShowDelegate");
        C1BVS c1bvs = new C1BVS(str, str2, new AbstractC1790870waw(callFrom) { // from class: X.0way
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(callFrom);
                Intrinsics.checkNotNullParameter(callFrom, "from");
            }
        }, badgeType, componentId, list, c853280XSp);
        c1bvs.LJII = new InterfaceC2210491BWq() { // from class: X.1BVL
            @Override // X.InterfaceC2210491BWq
            public final void LIZ(int i, C2210191BVm c2210191BVm, C972920bJf c972920bJf) {
                C1BXW c1bxw2;
                Intrinsics.checkNotNullParameter(c972920bJf, "<unused var>");
                if (c2210191BVm != null) {
                    C1005530cAG c1005530cAG = TabConstant$ShowBadgeResult.Companion;
                    Integer numValueOf = Integer.valueOf(i);
                    c1005530cAG.getClass();
                    if (C1005530cAG.LIZ(numValueOf)) {
                        C1BXW c1bxw3 = c1bxw;
                        if (c1bxw3 != null) {
                            c1bxw3.LJIIIZ(4, c2210191BVm.LIZ.LIZ, "");
                        }
                        int iIntValue = realShowDelegate.invoke(c2210191BVm).intValue();
                        if (iIntValue != 2 && (c1bxw2 = c1bxw) != null) {
                            BadgeTask badgeTask = c2210191BVm.LIZ;
                            c1bxw2.LJIILJJIL(badgeTask.LIZ, badgeTask);
                        }
                        Function1<Integer, Unit> function12 = function1;
                        if (function12 != null) {
                            function12.invoke(Integer.valueOf(iIntValue));
                            return;
                        }
                        return;
                    }
                }
                Function1<Integer, Unit> function13 = function1;
                if (function13 == null) {
                    return;
                }
                function13.invoke(Integer.valueOf(i));
            }
        };
        c1bvs.LJIIIIZZ = new ALambdaS930S0100000_46(c1bxw, 492);
        c1bvs.LJIIIZ = new ALambdaS1029S0100000_46(c1bxw, 8);
        c1bvs.LJIIJ = (BadgeVerificationKt$verifyBadgeForShow$1$4) new Function2<Integer, Runnable, Unit>() { // from class: com.ss.android.ugc.aweme.homepage.touch.utils.BadgeVerificationKt$verifyBadgeForShow$1$4
            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ Unit invoke(Integer num, Runnable runnable) {
                Runnable runnable2 = runnable;
                if (num.intValue() == 0 && runnable2 != null) {
                    runnable2.run();
                }
                return Unit.INSTANCE;
            }
        };
        LIZJ(homeTabLoc, c1bvn, c1bvs);
    }
}
