package X;

import android.app.Activity;
import androidx.fragment.app.FragmentActivity;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.bizmodule.guide.bubble.generalbubble.NearbyGeneralBubbleManager;
import com.ss.android.ugc.aweme.compliance.api.ComplianceServiceProvider;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.nearby.NearbyPageType;
import com.ss.android.ugc.aweme.feed.struct.BubbleAutoRefreshFeedInfo;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.homepage.api.data.NearbyGeneralBubbleAction;
import com.ss.android.ugc.aweme.homepage.api.data.NearbyGeneralBubbleStruct;
import com.ss.android.ugc.aweme.homepage.api.data.NearbyTabDotInfo;
import com.ss.android.ugc.aweme.main.BaseMainPageExperimentHelper;
import com.ss.android.ugc.aweme.main.IMainActivity;
import com.ss.android.ugc.aweme.utils.ActivityStack;
import com.ss.ugc.aweme.NearbyBubbleStruct;
import com.ss.ugc.aweme.NearbyTabBubbleMoment;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.TimeZone;
import kotlin.jvm.internal.ArrayIteratorKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0c7l, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C1003980c7l {
    public static final Keva LIZ;
    public static final Object LIZIZ;
    public static List<String> LIZJ;
    public static long LIZLLL;
    public static final C1003870c7a LJ;
    public static final C1003870c7a LJFF;
    public static Aweme LJI;
    public static Aweme LJII;
    public static NearbyTabBubbleMoment LJIIIIZZ;

    public static FragmentActivity LJII() {
        Iterator it = ArrayIteratorKt.iterator(ActivityStack.getActivityStack());
        while (it.hasNext()) {
            Activity activity = (Activity) it.next();
            if (activity instanceof IMainActivity) {
                return (FragmentActivity) activity;
            }
        }
        return null;
    }

    static {
        Keva repo = Keva.getRepo("nearby_bubble_guide");
        Intrinsics.checkNotNullExpressionValue(repo, "getRepo(...)");
        LIZ = repo;
        LIZIZ = new Object();
        LIZLLL = -1L;
        LJ = new C1003870c7a(NearbyPageType.TAB_NEARBY);
        LJFF = new C1003870c7a(NearbyPageType.TAB_GROUP_BUY);
    }

    public static void LJ(NearbyPageType pageType) {
        Intrinsics.checkNotNullParameter(pageType, "pageType");
        C1003870c7a c1003870c7aLJI = LJI(pageType);
        if (c1003870c7aLJI != null) {
            c1003870c7aLJI.LJ = null;
        }
    }

    public static NearbyTabDotInfo LJIIIZ(NearbyPageType pageType) {
        Intrinsics.checkNotNullParameter(pageType, "pageType");
        C1003870c7a c1003870c7aLJI = LJI(pageType);
        if (c1003870c7aLJI != null) {
            return c1003870c7aLJI.LJ;
        }
        return null;
    }

    public static void LIZLLL(NearbyPageType pageType) {
        Intrinsics.checkNotNullParameter(pageType, "pageType");
        C1003870c7a c1003870c7aLJI = LJI(pageType);
        if (c1003870c7aLJI != null) {
            CrashlyticsWrapper.log("NearbyBubbleHelper", "clearAllAutoRefresh");
            c1003870c7aLJI.LJII.clear();
        }
    }

    public static C1003870c7a LJI(NearbyPageType pageType) {
        Intrinsics.checkNotNullParameter(pageType, "pageType");
        Map<String, NearbyPageType> map = C979750bUg.LIZ;
        if (C979750bUg.LJFF(pageType) == NearbyPageType.TAB_NEARBY) {
            return LJ;
        }
        if (C979750bUg.LJFF(pageType) == NearbyPageType.TAB_GROUP_BUY) {
            return LJFF;
        }
        return null;
    }

    public static boolean LJIIL(NearbyPageType pageType) {
        Intrinsics.checkNotNullParameter(pageType, "pageType");
        C1003870c7a c1003870c7aLJI = LJI(pageType);
        if (c1003870c7aLJI == null) {
            return false;
        }
        if (c1003870c7aLJI.LJFF == -1 && c1003870c7aLJI.LJI == -1) {
            return false;
        }
        return true;
    }

    public static void LJIILJJIL(NearbyPageType pageType) {
        Intrinsics.checkNotNullParameter(pageType, "pageType");
        C1003870c7a c1003870c7aLJI = LJI(pageType);
        if (c1003870c7aLJI != null) {
            CrashlyticsWrapper.log("NearbyBubbleHelper", "resetBubble");
            c1003870c7aLJI.LJFF = -1;
            c1003870c7aLJI.LJI = -1;
            c1003870c7aLJI.LIZLLL = null;
            c1003870c7aLJI.LJ = null;
        }
    }

    public static void LJIILL(NearbyBubbleStruct nearbyBubbleStruct) {
        C1003870c7a c1003870c7a;
        NearbyGeneralBubbleStruct nearbyGeneralBubbleStruct;
        if (nearbyBubbleStruct == null || (nearbyGeneralBubbleStruct = nearbyBubbleStruct.nearbyGeneralBubbleStruct) == null || C979750bUg.LJIIIIZZ(C547560LSt.LIZIZ(0, Integer.valueOf(nearbyGeneralBubbleStruct.getPageType())))) {
            c1003870c7a = LJ;
        } else {
            c1003870c7a = LJFF;
        }
        c1003870c7a.LIZLLL = nearbyBubbleStruct;
    }

    public static boolean LIZIZ(NearbyPageType pageType) {
        Intrinsics.checkNotNullParameter(pageType, "pageType");
        C1003870c7a c1003870c7aLJI = LJI(pageType);
        boolean z = false;
        if (c1003870c7aLJI != null) {
            Set<Map.Entry<Integer, BubbleAutoRefreshFeedInfo>> setEntrySet = c1003870c7aLJI.LJII.entrySet();
            Intrinsics.checkNotNullExpressionValue(setEntrySet, "<get-entries>(...)");
            for (Map.Entry<Integer, BubbleAutoRefreshFeedInfo> entry : setEntrySet) {
                Intrinsics.checkNotNullExpressionValue(entry, "next(...)");
                Map.Entry<Integer, BubbleAutoRefreshFeedInfo> entry2 = entry;
                if (!entry2.getValue().getHasExpirationTime() || System.currentTimeMillis() < entry2.getValue().getExpirationTime()) {
                    z = true;
                }
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append("checkAutoRefresh: can = ");
            sb.append(z);
            CrashlyticsWrapper.log("NearbyBubbleHelper", StringBuilderCache.release(sb));
        }
        return z;
    }

    public static boolean LIZJ(NearbyPageType pageType) {
        Intrinsics.checkNotNullParameter(pageType, "pageType");
        C1003870c7a c1003870c7aLJI = LJI(pageType);
        boolean z = false;
        if (c1003870c7aLJI != null) {
            BubbleAutoRefreshFeedInfo bubbleAutoRefreshFeedInfo = c1003870c7aLJI.LJII.get(2);
            if (bubbleAutoRefreshFeedInfo != null && (!bubbleAutoRefreshFeedInfo.getHasExpirationTime() || System.currentTimeMillis() < bubbleAutoRefreshFeedInfo.getExpirationTime())) {
                z = true;
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append("checkAutoRefresh: type = ");
            sb.append(2);
            sb.append(",can = ");
            sb.append(z);
            CrashlyticsWrapper.log("NearbyBubbleHelper", StringBuilderCache.release(sb));
        }
        return z;
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x0028  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static java.util.HashMap LJIIIIZZ(com.ss.ugc.aweme.NearbyBubbleStruct r6) {
        /*
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "getMobParamsFromMobExtra: "
            r1.append(r0)
            r5 = 0
            if (r6 == 0) goto L2a
            java.lang.String r0 = r6.nearbyTabBubbleMobExtra
        Le:
            r1.append(r0)
            com.bytedance.memoryx.StringBuilderCache.release(r1)
            if (r6 == 0) goto L28
            java.util.HashMap<java.lang.String, java.lang.String> r0 = r6.nearbyTabBubbleMobExtraMap
            if (r0 == 0) goto L28
            boolean r0 = r0.isEmpty()
            r1 = 1
            r0 = r0 ^ 1
            if (r0 != r1) goto L28
        L23:
            if (r1 == 0) goto L2c
            java.util.HashMap<java.lang.String, java.lang.String> r0 = r6.nearbyTabBubbleMobExtraMap
            return r0
        L28:
            r1 = 0
            goto L23
        L2a:
            r0 = r5
            goto Le
        L2c:
            if (r6 == 0) goto L54
            java.lang.String r1 = r6.nearbyTabBubbleMobExtra
            if (r1 == 0) goto L54
            java.lang.System.currentTimeMillis()
            java.util.HashMap r0 = new java.util.HashMap     // Catch: com.google.gson.JsonSyntaxException -> L46
            r0.<init>()     // Catch: com.google.gson.JsonSyntaxException -> L46
            java.lang.Class r0 = r0.getClass()     // Catch: com.google.gson.JsonSyntaxException -> L46
            java.lang.Object r0 = com.ss.android.ugc.aweme.utils.GsonUtil.fromJson(r1, r0)     // Catch: com.google.gson.JsonSyntaxException -> L46
            java.util.HashMap r0 = (java.util.HashMap) r0     // Catch: com.google.gson.JsonSyntaxException -> L46
            r5 = r0
            goto L52
        L46:
            r4 = move-exception
            java.lang.String r3 = "c.s.a.u.aw.bi.gu.bub.nea24"
            java.lang.String r2 = "gmpfmex"
            java.lang.String r1 = "com/google/gson/JsonSyntaxException"
            java.lang.String r0 = "1"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r3, r2, r1, r0)
        L52:
            r6.nearbyTabBubbleMobExtraMap = r5
        L54:
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1003980c7l.LJIIIIZZ(com.ss.ugc.aweme.NearbyBubbleStruct):java.util.HashMap");
    }

    public static void LJIILIIL(NearbyPageType pageType) {
        String bubbleText;
        String bubbleTypeCategory;
        NearbyGeneralBubbleStruct nearbyGeneralBubbleStruct;
        NearbyGeneralBubbleStruct nearbyGeneralBubbleStruct2;
        Intrinsics.checkNotNullParameter(pageType, "pageType");
        C1003870c7a c1003870c7aLJI = LJI(pageType);
        if (c1003870c7aLJI != null && c1003870c7aLJI.LJIIIIZZ == null) {
            EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
            if (c1003870c7aLJI.LJFF != -1 || c1003870c7aLJI.LJI != -1) {
                NearbyBubbleStruct nearbyBubbleStruct = c1003870c7aLJI.LIZLLL;
                Integer numValueOf = null;
                if (nearbyBubbleStruct != null && (nearbyGeneralBubbleStruct2 = nearbyBubbleStruct.nearbyGeneralBubbleStruct) != null) {
                    bubbleText = nearbyGeneralBubbleStruct2.getBubbleText();
                } else {
                    bubbleText = null;
                }
                NearbyBubbleStruct nearbyBubbleStruct2 = c1003870c7aLJI.LIZLLL;
                if (nearbyBubbleStruct2 != null && (nearbyGeneralBubbleStruct = nearbyBubbleStruct2.nearbyGeneralBubbleStruct) != null) {
                    bubbleTypeCategory = nearbyGeneralBubbleStruct.getBubbleTypeCategory();
                } else {
                    bubbleTypeCategory = null;
                }
                NearbyBubbleStruct nearbyBubbleStruct3 = c1003870c7aLJI.LIZLLL;
                if (nearbyBubbleStruct3 != null) {
                    numValueOf = Integer.valueOf(nearbyBubbleStruct3.style);
                }
                InterfaceC1006670cC6 interfaceC1006670cC6LLLLLILLIL = C2401111IsM.LIZIZ.LLLLLILLIL();
                Intrinsics.checkNotNull(eventMapBuilderNewBuilder);
                interfaceC1006670cC6LLLLLILLIL.LJ(eventMapBuilderNewBuilder, bubbleText, bubbleTypeCategory, numValueOf, c1003870c7aLJI.LIZ);
            }
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            Map<String, String> mapBuilder = eventMapBuilderNewBuilder.builder();
            Intrinsics.checkNotNullExpressionValue(mapBuilder, "builder(...)");
            for (Map.Entry<String, String> entry : mapBuilder.entrySet()) {
                if (entry.getKey() != null && C1009520cGh.LIZ(entry.getValue())) {
                    String key = entry.getKey();
                    Intrinsics.checkNotNullExpressionValue(key, "<get-key>(...)");
                    String value = entry.getValue();
                    Intrinsics.checkNotNullExpressionValue(value, "<get-value>(...)");
                    linkedHashMap.put(key, value);
                }
            }
            c1003870c7aLJI.LJIIIIZZ = linkedHashMap;
        }
    }

    public static void LJIILLIIL(int i, NearbyPageType pageType) {
        Intrinsics.checkNotNullParameter(pageType, "pageType");
        C1003870c7a c1003870c7aLJI = LJI(pageType);
        if (c1003870c7aLJI != null) {
            c1003870c7aLJI.LJFF = i;
        }
    }

    public static void LJIIZILJ(int i, NearbyPageType pageType) {
        Intrinsics.checkNotNullParameter(pageType, "pageType");
        C1003870c7a c1003870c7aLJI = LJI(pageType);
        if (c1003870c7aLJI != null) {
            c1003870c7aLJI.LJI = i;
        }
    }

    public static long LJIIJ(int i, long j) {
        return (j - ((TimeZone.getDefault().getRawOffset() + j) % 86400000)) - ((i - 1) * 86400000);
    }

    public static boolean LJIIJJI(int i, NearbyPageType pageType) {
        Intrinsics.checkNotNullParameter(pageType, "pageType");
        C1003870c7a c1003870c7aLJI = LJI(pageType);
        if (c1003870c7aLJI != null) {
            if (c1003870c7aLJI.LJFF == i || c1003870c7aLJI.LJI == i) {
                return true;
            }
            return false;
        }
        return false;
    }

    public static void LIZ(EventMapBuilder eventMapBuilder, NearbyPageType pageType) {
        String bubbleText;
        String bubbleTypeCategory;
        NearbyGeneralBubbleStruct nearbyGeneralBubbleStruct;
        NearbyGeneralBubbleStruct nearbyGeneralBubbleStruct2;
        Intrinsics.checkNotNullParameter(eventMapBuilder, "eventMapBuilder");
        Intrinsics.checkNotNullParameter(pageType, "pageType");
        C1003870c7a c1003870c7aLJI = LJI(pageType);
        if (c1003870c7aLJI != null) {
            if (c1003870c7aLJI.LJFF != -1 || c1003870c7aLJI.LJI != -1) {
                NearbyBubbleStruct nearbyBubbleStruct = c1003870c7aLJI.LIZLLL;
                Integer numValueOf = null;
                if (nearbyBubbleStruct != null && (nearbyGeneralBubbleStruct2 = nearbyBubbleStruct.nearbyGeneralBubbleStruct) != null) {
                    bubbleText = nearbyGeneralBubbleStruct2.getBubbleText();
                } else {
                    bubbleText = null;
                }
                NearbyBubbleStruct nearbyBubbleStruct2 = c1003870c7aLJI.LIZLLL;
                if (nearbyBubbleStruct2 != null && (nearbyGeneralBubbleStruct = nearbyBubbleStruct2.nearbyGeneralBubbleStruct) != null) {
                    bubbleTypeCategory = nearbyGeneralBubbleStruct.getBubbleTypeCategory();
                } else {
                    bubbleTypeCategory = null;
                }
                NearbyBubbleStruct nearbyBubbleStruct3 = c1003870c7aLJI.LIZLLL;
                if (nearbyBubbleStruct3 != null) {
                    numValueOf = Integer.valueOf(nearbyBubbleStruct3.style);
                }
                C2401111IsM.LIZIZ.LLLLLILLIL().LJ(eventMapBuilder, bubbleText, bubbleTypeCategory, numValueOf, c1003870c7aLJI.LIZ);
            }
            if (c1003870c7aLJI.LIZJ) {
                eventMapBuilder.appendParam("is_nearby_cold_launch", ProfileManager.VERSION);
            } else {
                eventMapBuilder.appendParam("is_nearby_cold_launch", "0");
            }
            c1003870c7aLJI.LIZJ = false;
        }
    }

    public static String LJFF(NearbyTabDotInfo nearbyTabDotInfo, NearbyPageType pageType) {
        String bubbleTypeCategory;
        Intrinsics.checkNotNullParameter(pageType, "pageType");
        C1003870c7a c1003870c7aLJI = LJI(pageType);
        Integer bubbleAction = null;
        if (c1003870c7aLJI == null) {
            return null;
        }
        if (nearbyTabDotInfo == null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("getDotType: ");
            NearbyGeneralBubbleManager nearbyGeneralBubbleManager = NearbyGeneralBubbleManager.LIZ;
            NearbyGeneralBubbleStruct nearbyGeneralBubbleStructLJFF = NearbyGeneralBubbleManager.LJFF(c1003870c7aLJI.LIZ);
            if (nearbyGeneralBubbleStructLJFF != null) {
                bubbleAction = nearbyGeneralBubbleStructLJFF.getBubbleAction();
            }
            sb.append(bubbleAction);
            StringBuilderCache.release(sb);
            NearbyGeneralBubbleStruct nearbyGeneralBubbleStructLJFF2 = NearbyGeneralBubbleManager.LJFF(c1003870c7aLJI.LIZ);
            if (nearbyGeneralBubbleStructLJFF2 != null) {
                Integer bubbleAction2 = nearbyGeneralBubbleStructLJFF2.getBubbleAction();
                int value = NearbyGeneralBubbleAction.ACTION_SHOW_DOT.getValue();
                if (bubbleAction2 != null && bubbleAction2.intValue() == value) {
                    return NearbyGeneralBubbleManager.LJI(Integer.valueOf(c1003870c7aLJI.LJI), c1003870c7aLJI.LIZ);
                }
            }
            return NearbyGeneralBubbleManager.LJI(Integer.valueOf(c1003870c7aLJI.LJFF), c1003870c7aLJI.LIZ);
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("dotInfo: ");
        NearbyGeneralBubbleStruct nearbyGeneralBubble = nearbyTabDotInfo.getNearbyGeneralBubble();
        if (nearbyGeneralBubble != null) {
            bubbleTypeCategory = nearbyGeneralBubble.getBubbleTypeCategory();
        } else {
            bubbleTypeCategory = null;
        }
        sb2.append(bubbleTypeCategory);
        StringBuilderCache.release(sb2);
        NearbyGeneralBubbleStruct nearbyGeneralBubble2 = nearbyTabDotInfo.getNearbyGeneralBubble();
        if (nearbyGeneralBubble2 == null) {
            return null;
        }
        return nearbyGeneralBubble2.getBubbleTypeCategory();
    }

    public static boolean LJIJ(NearbyBubbleStruct nearbyBubbleStruct, NearbyPageType nearbyPageType) {
        Intrinsics.checkNotNullParameter(nearbyPageType, "nearbyPageType");
        if (Keva.getRepo("nearby").getBoolean("nearby_bubble_should_show_local_config", false)) {
            return true;
        }
        if (nearbyBubbleStruct == null) {
            return false;
        }
        FragmentActivity fragmentActivityLJII = LJII();
        if (fragmentActivityLJII != null) {
            AbstractC21647719h2.w.getClass();
            AbstractC21647719h2 abstractC21647719h2LIZ = C565630M0g.LIZ(fragmentActivityLJII);
            if (ComplianceServiceProvider.businessService().isGuestMode()) {
                C1004930c9I c1004930c9I = new C1004930c9I();
                c1004930c9I.LIZ = nearbyBubbleStruct.getTypeSafety();
                c1004930c9I.LIZIZ = false;
                c1004930c9I.LIZJ = "reason_in_guest_mode";
                c1004930c9I.LJFF = Integer.valueOf(nearbyBubbleStruct.getAttributeSafety());
                c1004930c9I.LJIIIZ = nearbyBubbleStruct.nearbyGeneralBubbleStruct;
                C1004750c90.LIZIZ(c1004930c9I.LIZ());
                CrashlyticsWrapper.log("NearbyBubbleHelper", "no bubble, guest mode");
            } else {
                if (nearbyPageType == NearbyPageType.TAB_NEARBY) {
                    if (C994500bsT.LIZ()) {
                        C1004930c9I c1004930c9I2 = new C1004930c9I();
                        c1004930c9I2.LIZ = nearbyBubbleStruct.getTypeSafety();
                        c1004930c9I2.LIZIZ = false;
                        c1004930c9I2.LIZJ = "reason_old_dual";
                        c1004930c9I2.LJFF = Integer.valueOf(nearbyBubbleStruct.getAttributeSafety());
                        c1004930c9I2.LJIIIZ = nearbyBubbleStruct.nearbyGeneralBubbleStruct;
                        C1004750c90.LIZIZ(c1004930c9I2.LIZ());
                        CrashlyticsWrapper.log("NearbyBubbleHelper", "no bubble, current is old dual");
                    } else {
                        if (!BaseMainPageExperimentHelper.LIZJ()) {
                            C1004930c9I c1004930c9I3 = new C1004930c9I();
                            c1004930c9I3.LIZ = nearbyBubbleStruct.getTypeSafety();
                            c1004930c9I3.LIZIZ = false;
                            c1004930c9I3.LIZJ = "reason_nearby_tab_is_not_in_main";
                            c1004930c9I3.LJFF = Integer.valueOf(nearbyBubbleStruct.getAttributeSafety());
                            c1004930c9I3.LJIIIZ = nearbyBubbleStruct.nearbyGeneralBubbleStruct;
                            C1004750c90.LIZIZ(c1004930c9I3.LIZ());
                            CrashlyticsWrapper.log("NearbyBubbleHelper", "no bubble,  nearby not in main tab");
                        }
                        InterfaceC1003990c7m interfaceC1003990c7m = abstractC21647719h2LIZ.p;
                        if (interfaceC1003990c7m != null) {
                            interfaceC1003990c7m.LIZ();
                        }
                    }
                }
                if (C980830bWQ.LIZJ(nearbyPageType)) {
                    C1004930c9I c1004930c9I4 = new C1004930c9I();
                    c1004930c9I4.LIZ = nearbyBubbleStruct.getTypeSafety();
                    c1004930c9I4.LIZIZ = false;
                    c1004930c9I4.LIZJ = "reason_current_is_in_nearby_tab";
                    c1004930c9I4.LJFF = Integer.valueOf(nearbyBubbleStruct.getAttributeSafety());
                    c1004930c9I4.LJIIIZ = nearbyBubbleStruct.nearbyGeneralBubbleStruct;
                    C1004750c90.LIZIZ(c1004930c9I4.LIZ());
                    CrashlyticsWrapper.log("NearbyBubbleHelper", "no bubble, current is in nearby tab");
                }
            }
            CrashlyticsWrapper.log("NearbyBubbleHelper", "no bubble, common condition");
            return false;
        }
        return true;
    }
}
