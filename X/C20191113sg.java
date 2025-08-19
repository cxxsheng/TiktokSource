package X;

import androidx.fragment.app.FragmentActivity;
import com.bytedance.commerce.base.string.StringUtilKt;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.ability.EzHomePage;
import com.ss.android.ugc.aweme.api.tab.ability.IHomeBottomTabAbility;
import com.ss.android.ugc.aweme.api.tab.ability.ITopTabAbility;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.plato.business.mainarchitecture.tablandguide.TabLandGuideDirection;
import com.ss.android.ugc.aweme.feed.plato.business.mainarchitecture.tablandguide.TabLandGuideStrategyType;
import com.ss.android.ugc.aweme.feed.plato.business.mainarchitecture.tablandguide.TabLandGuideStyleType;
import com.ss.android.ugc.aweme.main.uiApiImpl.HomePageUIFrameServiceImpl;
import com.ss.android.ugc.aweme.setting.UserPublishActiveness;
import com.ss.android.ugc.aweme.utils.Logger;
import com.ss.android.ugc.aweme.utils.StringUtilsKt;
import com.ss.ugc.aweme.JumpTabInfoStruct;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.13sg, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes36.dex */
public final class C20191113sg {
    public static final boolean LJ(Aweme aweme) {
        boolean z;
        Intrinsics.checkNotNullParameter(aweme, "<this>");
        List<JumpTabInfoStruct> list = aweme.jumpTabInfoList;
        if (list != null && !list.isEmpty()) {
            z = false;
        } else {
            z = true;
        }
        return !z;
    }

    public static final String LIZIZ(Aweme aweme) {
        Object next;
        String str;
        Intrinsics.checkNotNullParameter(aweme, "<this>");
        List<JumpTabInfoStruct> list = aweme.jumpTabInfoList;
        if (list == null) {
            return null;
        }
        Iterator<T> it = list.iterator();
        while (true) {
            if (it.hasNext()) {
                next = it.next();
                JumpTabInfoStruct jumpTabInfoStruct = (JumpTabInfoStruct) next;
                if (jumpTabInfoStruct != null && (str = jumpTabInfoStruct.id) != null && C13K4.LIZIZ(str)) {
                    break;
                }
            } else {
                next = null;
                break;
            }
        }
        JumpTabInfoStruct jumpTabInfoStruct2 = (JumpTabInfoStruct) next;
        if (jumpTabInfoStruct2 == null) {
            return null;
        }
        return jumpTabInfoStruct2.id;
    }

    public static final boolean LIZLLL(Aweme aweme) {
        String str;
        Intrinsics.checkNotNullParameter(aweme, "<this>");
        List<JumpTabInfoStruct> list = aweme.jumpTabInfoList;
        if (list != null) {
            for (Object obj : list) {
                JumpTabInfoStruct jumpTabInfoStruct = (JumpTabInfoStruct) obj;
                if (jumpTabInfoStruct != null && (str = jumpTabInfoStruct.id) != null && C13K4.LIZIZ(str)) {
                    if (obj != null) {
                        return true;
                    }
                    return false;
                }
            }
            return false;
        }
        return false;
    }

    public static final C1027820ckD LIZ(Aweme aweme, String str) {
        TabLandGuideStrategyType tabLandGuideStrategyType;
        TabLandGuideStyleType tabLandGuideStyleType;
        Intrinsics.checkNotNullParameter(aweme, "<this>");
        if (LJ(aweme) && str != null) {
            List<JumpTabInfoStruct> list = aweme.jumpTabInfoList;
            Intrinsics.checkNotNull(list);
            Iterator<T> it = list.iterator();
            boolean z = false;
            Object obj = null;
            while (true) {
                if (it.hasNext()) {
                    Object next = it.next();
                    JumpTabInfoStruct jumpTabInfoStruct = (JumpTabInfoStruct) next;
                    if (StringUtilsKt.isNonNullOrEmpty(jumpTabInfoStruct.id) && StringUtilsKt.isNonNullOrEmpty(jumpTabInfoStruct.text) && StringUtilsKt.isNonNullOrEmpty(jumpTabInfoStruct.title) && Intrinsics.areEqual(jumpTabInfoStruct.id, str)) {
                        if (z) {
                            break;
                        }
                        obj = next;
                        z = true;
                    }
                } else if (!z) {
                    break;
                }
            }
            obj = null;
            JumpTabInfoStruct jumpTabInfoStruct2 = (JumpTabInfoStruct) obj;
            if (jumpTabInfoStruct2 != null) {
                String str2 = jumpTabInfoStruct2.id;
                String str3 = "";
                if (str2 == null) {
                    str2 = "";
                }
                if (C13K4.LIZIZ(str2)) {
                    String str4 = jumpTabInfoStruct2.id;
                    if (str4 == null) {
                        str4 = "";
                    }
                    String str5 = jumpTabInfoStruct2.text;
                    if (str5 == null) {
                        str5 = "";
                    }
                    String str6 = jumpTabInfoStruct2.title;
                    if (str6 != null) {
                        str3 = str6;
                    }
                    int i = jumpTabInfoStruct2.strategyValue;
                    if (i != 1) {
                        if (i != 2) {
                            if (i != 3) {
                                tabLandGuideStrategyType = TabLandGuideStrategyType.None;
                            } else {
                                tabLandGuideStrategyType = TabLandGuideStrategyType.Refresh;
                            }
                        } else {
                            tabLandGuideStrategyType = TabLandGuideStrategyType.Insert;
                        }
                    } else {
                        tabLandGuideStrategyType = TabLandGuideStrategyType.None;
                    }
                    int i2 = jumpTabInfoStruct2.styleValue;
                    if (i2 != 1) {
                        if (i2 != 2) {
                            tabLandGuideStyleType = TabLandGuideStyleType.GuideMask;
                        } else {
                            tabLandGuideStyleType = TabLandGuideStyleType.GuideMask;
                        }
                    } else {
                        tabLandGuideStyleType = TabLandGuideStyleType.Bubble;
                    }
                    return new C1027820ckD(str4, str5, str3, tabLandGuideStrategyType, tabLandGuideStyleType, jumpTabInfoStruct2.appletSchema, jumpTabInfoStruct2.iconUrl);
                }
            }
        }
        return null;
    }

    public static final TabLandGuideDirection LIZJ(FragmentActivity activity, String tabId, String curPage) {
        C20199513u2 c20199513u2Zi0;
        String string;
        int tabPosition;
        TabLandGuideDirection tabLandGuideDirection;
        ITopTabAbility topTabAbility;
        String str;
        String str2;
        Intrinsics.checkNotNullParameter(tabId, "tabId");
        Intrinsics.checkNotNullParameter(curPage, "curPage");
        Intrinsics.checkNotNullParameter(activity, "activity");
        if (Intrinsics.areEqual(curPage, "unkonw")) {
            return TabLandGuideDirection.UnKnow;
        }
        String strLIZJ = C2208701BPt.LIZJ(C1147690frY.LIZ(curPage));
        String str3 = "";
        if (strLIZJ == null) {
            strLIZJ = "";
        }
        C20199513u2 c20199513u2Zi02 = null;
        if (StringUtilKt.isNotNullOrEmpty(strLIZJ)) {
            C788130Up6.LIZ.getClass();
            C1BSL c1bsl = (C1BSL) C788130Up6.LJFF(C1BSL.class, activity);
            C20191813sn c20191813snLIZ = C2208701BPt.LIZ(strLIZJ);
            if (c20191813snLIZ != null && c1bsl != null) {
                if (c20191813snLIZ == null || (str2 = c20191813snLIZ.LIZ) == null) {
                    str2 = "";
                }
                c20199513u2Zi0 = c1bsl.zi0(str2);
            } else {
                c20199513u2Zi0 = null;
            }
            C20191813sn c20191813snLIZ2 = C2208701BPt.LIZ(tabId);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("destRouteTabId = ");
            if (c20191813snLIZ2 != null) {
                string = c20191813snLIZ2.toString();
            } else {
                string = null;
            }
            sb.append(string);
            Logger.i("TabGuideLandExt", StringBuilderCache.release(sb));
            if (c20191813snLIZ2 != null && c1bsl != null) {
                if (c20191813snLIZ2 != null && (str = c20191813snLIZ2.LIZ) != null) {
                    str3 = str;
                }
                c20199513u2Zi02 = c1bsl.zi0(str3);
            }
            if (c20199513u2Zi0 != null && c20199513u2Zi02 != null) {
                Intrinsics.checkNotNull(c20199513u2Zi0);
                Intrinsics.checkNotNull(c20199513u2Zi02);
                if (HomePageUIFrameServiceImpl.createHomePageUIFrameServicebyMonsterPlugin(false) == null) {
                    ALog.i("TabGuideLandExt", "homePageUIFrameService == null in getTabDirection, so return unkonw");
                    tabLandGuideDirection = TabLandGuideDirection.UnKnow;
                } else {
                    int tabCount = -1;
                    if ((c20199513u2Zi0 instanceof C1BTK) && (topTabAbility = EzHomePage.getTopTabAbility()) != null) {
                        tabPosition = topTabAbility.getTabPosition(c20199513u2Zi0.LIZ);
                    } else {
                        tabPosition = -1;
                    }
                    if (c20199513u2Zi02 instanceof C1BTK) {
                        ITopTabAbility topTabAbility2 = EzHomePage.getTopTabAbility();
                        if (topTabAbility2 != null) {
                            tabCount = topTabAbility2.getTabPosition(c20199513u2Zi02.LIZ);
                        }
                    } else if (c20199513u2Zi02 instanceof C1BTI) {
                        IHomeBottomTabAbility bottomTabAbility = EzHomePage.getBottomTabAbility();
                        tabCount = bottomTabAbility != null ? bottomTabAbility.getTabCount() + 1 : UserPublishActiveness.INVALID_VALUE;
                    }
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("srcTab = ");
                    sb2.append(c20199513u2Zi0.LIZ);
                    sb2.append(",srcIndex = ");
                    sb2.append(tabPosition);
                    sb2.append(", destTab = ");
                    sb2.append(c20199513u2Zi02.LIZ);
                    sb2.append(",destIndex = ");
                    sb2.append(tabCount);
                    ALog.i("TabGuideLandExt", StringBuilderCache.release(sb2));
                    if (tabPosition >= 0 && tabCount >= 0 && tabPosition != tabCount) {
                        if (tabPosition > tabCount) {
                            tabLandGuideDirection = TabLandGuideDirection.Left;
                        } else {
                            tabLandGuideDirection = TabLandGuideDirection.Right;
                        }
                    } else {
                        tabLandGuideDirection = TabLandGuideDirection.UnKnow;
                    }
                }
                if (tabLandGuideDirection != null) {
                    return tabLandGuideDirection;
                }
            }
        }
        return TabLandGuideDirection.UnKnow;
    }
}
