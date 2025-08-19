package X;

import com.ss.android.ugc.aweme.feed.long_press_panel.base.LPPConfigSpace;
import com.ss.android.ugc.aweme.feed.long_press_panel.base.LPPFeedbackAndControlSpace;
import com.ss.android.ugc.aweme.feed.long_press_panel.base.LPPInteractiveSpace;
import com.ss.android.ugc.aweme.feed.long_press_panel.base.LPPPanelSpace;
import com.ss.android.ugc.aweme.feed.long_press_panel.base.LPPShareSpace;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0eNR, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1090580eNR {
    public static final int LIZ(InterfaceC841560Wt5 interfaceC841560Wt5) {
        C1090600eNT c1090600eNT;
        Integer numValueOf;
        LPPConfigSpace lPPConfigSpace;
        Integer numValueOf2;
        LPPFeedbackAndControlSpace lPPFeedbackAndControlSpace;
        LPPShareSpace lPPShareSpace;
        LPPInteractiveSpace lPPInteractiveSpace;
        LPPPanelSpace lPPPanelSpace;
        Intrinsics.checkNotNullParameter(interfaceC841560Wt5, "<this>");
        if ((interfaceC841560Wt5 instanceof LPPPanelSpace) && (lPPPanelSpace = (LPPPanelSpace) interfaceC841560Wt5) != null) {
            return lPPPanelSpace.getPriority();
        }
        if ((interfaceC841560Wt5 instanceof LPPInteractiveSpace) && (lPPInteractiveSpace = (LPPInteractiveSpace) interfaceC841560Wt5) != null) {
            return lPPInteractiveSpace.getPriority();
        }
        if (((interfaceC841560Wt5 instanceof LPPShareSpace) && (lPPShareSpace = (LPPShareSpace) interfaceC841560Wt5) != null && (numValueOf2 = Integer.valueOf(lPPShareSpace.getPriority())) != null) || (((interfaceC841560Wt5 instanceof LPPFeedbackAndControlSpace) && (lPPFeedbackAndControlSpace = (LPPFeedbackAndControlSpace) interfaceC841560Wt5) != null && (numValueOf2 = Integer.valueOf(lPPFeedbackAndControlSpace.getPriority())) != null) || ((interfaceC841560Wt5 instanceof LPPConfigSpace) && (lPPConfigSpace = (LPPConfigSpace) interfaceC841560Wt5) != null && (numValueOf2 = Integer.valueOf(lPPConfigSpace.getPriority())) != null))) {
            return numValueOf2.intValue();
        }
        if ((interfaceC841560Wt5 instanceof C1090600eNT) && (c1090600eNT = (C1090600eNT) interfaceC841560Wt5) != null && (numValueOf = Integer.valueOf(c1090600eNT.a)) != null) {
            return numValueOf.intValue();
        }
        return -1;
    }

    public static final String LIZIZ(InterfaceC841560Wt5 interfaceC841560Wt5) {
        C1090600eNT c1090600eNT;
        String str;
        LPPConfigSpace lPPConfigSpace;
        String token;
        LPPFeedbackAndControlSpace lPPFeedbackAndControlSpace;
        String token2;
        LPPShareSpace lPPShareSpace;
        String token3;
        LPPInteractiveSpace lPPInteractiveSpace;
        LPPPanelSpace lPPPanelSpace;
        String token4;
        Intrinsics.checkNotNullParameter(interfaceC841560Wt5, "<this>");
        if (!(interfaceC841560Wt5 instanceof LPPPanelSpace) || (lPPPanelSpace = (LPPPanelSpace) interfaceC841560Wt5) == null || (token4 = lPPPanelSpace.getToken()) == null) {
            if ((interfaceC841560Wt5 instanceof LPPInteractiveSpace) && (lPPInteractiveSpace = (LPPInteractiveSpace) interfaceC841560Wt5) != null) {
                return lPPInteractiveSpace.getToken();
            }
            if ((interfaceC841560Wt5 instanceof LPPShareSpace) && (lPPShareSpace = (LPPShareSpace) interfaceC841560Wt5) != null && (token3 = lPPShareSpace.getToken()) != null) {
                return token3;
            }
            if ((interfaceC841560Wt5 instanceof LPPFeedbackAndControlSpace) && (lPPFeedbackAndControlSpace = (LPPFeedbackAndControlSpace) interfaceC841560Wt5) != null && (token2 = lPPFeedbackAndControlSpace.getToken()) != null) {
                return token2;
            }
            if ((interfaceC841560Wt5 instanceof LPPConfigSpace) && (lPPConfigSpace = (LPPConfigSpace) interfaceC841560Wt5) != null && (token = lPPConfigSpace.getToken()) != null) {
                return token;
            }
            if ((interfaceC841560Wt5 instanceof C1090600eNT) && (c1090600eNT = (C1090600eNT) interfaceC841560Wt5) != null && (str = c1090600eNT.b) != null) {
                return str;
            }
            return "";
        }
        return token4;
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x0095  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.util.List LIZJ(java.util.List r6, com.ss.android.ugc.aweme.feed.long_press_panel.modules.LongPressPanelAbsModule r7, java.lang.String r8) {
        /*
            java.lang.String r0 = "<this>"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r6, r0)
            java.lang.String r0 = "parent"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r7, r0)
            java.lang.String r0 = "token"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r8, r0)
            X.0eNS r1 = com.ss.android.ugc.aweme.feed.long_press_panel.ab.LongPressPanelModuleConfig.LIZ()
            com.ss.android.ugc.aweme.feed.long_press_panel.base.LPPPanelSpace r0 = com.ss.android.ugc.aweme.feed.long_press_panel.base.LPPPanelSpace.PRIORITY_INTERACTIVE
            java.lang.String r0 = r0.getToken()
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r8, r0)
            if (r0 == 0) goto L5c
            if (r1 == 0) goto L95
            java.util.List r5 = r1.LIZJ()
        L25:
            java.util.ArrayList r4 = new java.util.ArrayList
            r4.<init>()
            r0 = 10
            int r0 = kotlin.collections.CollectionsKt.collectionSizeOrDefault(r6, r0)
            int r1 = kotlin.collections.MapsKt.mapCapacity(r0)
            r0 = 16
            int r0 = kotlin.ranges.RangesKt.coerceAtLeast(r1, r0)
            java.util.LinkedHashMap r3 = new java.util.LinkedHashMap
            r3.<init>(r0)
            java.util.Iterator r2 = r6.iterator()
        L43:
            boolean r0 = r2.hasNext()
            if (r0 == 0) goto L9c
            java.lang.Object r1 = r2.next()
            r0 = r1
            com.ss.android.ugc.aweme.feed.long_press_panel.modules.LongPressPanelAbsModule r0 = (com.ss.android.ugc.aweme.feed.long_press_panel.modules.LongPressPanelAbsModule) r0
            X.0Wt5 r0 = r0.LJJ()
            java.lang.String r0 = LIZIZ(r0)
            r3.put(r0, r1)
            goto L43
        L5c:
            com.ss.android.ugc.aweme.feed.long_press_panel.base.LPPPanelSpace r0 = com.ss.android.ugc.aweme.feed.long_press_panel.base.LPPPanelSpace.PRIORITY_SHARE
            java.lang.String r0 = r0.getToken()
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r8, r0)
            if (r0 == 0) goto L6f
            if (r1 == 0) goto L95
            java.util.List r5 = r1.LIZLLL()
            goto L25
        L6f:
            com.ss.android.ugc.aweme.feed.long_press_panel.base.LPPPanelSpace r0 = com.ss.android.ugc.aweme.feed.long_press_panel.base.LPPPanelSpace.PRIORITY_FEEDBACK_CONTROL
            java.lang.String r0 = r0.getToken()
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r8, r0)
            if (r0 == 0) goto L82
            if (r1 == 0) goto L95
            java.util.List r5 = r1.LIZIZ()
            goto L25
        L82:
            com.ss.android.ugc.aweme.feed.long_press_panel.base.LPPPanelSpace r0 = com.ss.android.ugc.aweme.feed.long_press_panel.base.LPPPanelSpace.PRIORITY_CONFIGURATION
            java.lang.String r0 = r0.getToken()
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r8, r0)
            if (r0 == 0) goto L97
            if (r1 == 0) goto L95
            java.util.List r5 = r1.LIZ()
            goto L25
        L95:
            r5 = 0
            goto L25
        L97:
            java.util.List r5 = kotlin.collections.CollectionsKt.emptyList()
            goto L25
        L9c:
            if (r5 == 0) goto Lb6
            java.util.Iterator r1 = r5.iterator()
        La2:
            boolean r0 = r1.hasNext()
            if (r0 == 0) goto Lb6
            java.lang.Object r0 = r1.next()
            java.lang.Object r0 = r3.get(r0)
            if (r0 == 0) goto La2
            r4.add(r0)
            goto La2
        Lb6:
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1090580eNR.LIZJ(java.util.List, com.ss.android.ugc.aweme.feed.long_press_panel.modules.LongPressPanelAbsModule, java.lang.String):java.util.List");
    }
}
