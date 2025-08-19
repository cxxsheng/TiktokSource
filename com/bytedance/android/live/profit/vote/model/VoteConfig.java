package com.bytedance.android.live.profit.vote.model;

import X.C1641000shD;
import X.C17NX;
import X.C20470514we;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* loaded from: classes39.dex */
public final class VoteConfig {
    public static final /* synthetic */ int LIZ = 0;

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* loaded from: classes36.dex */
    public static final class Plan {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ Plan[] $VALUES;
        public static final Plan A;
        public static final Plan B;
        public static final Plan C;

        public static EnumEntries<Plan> getEntries() {
            return $ENTRIES;
        }

        public static Plan[] values() {
            return (Plan[]) $VALUES.clone();
        }

        static {
            Plan plan = new Plan("A", 0);
            A = plan;
            Plan plan2 = new Plan("B", 1);
            B = plan2;
            Plan plan3 = new Plan("C", 2);
            C = plan3;
            Plan[] planArr = {plan, plan2, plan3};
            $VALUES = planArr;
            $ENTRIES = EnumEntriesKt.enumEntries(planArr);
        }

        public static Plan valueOf(String str) {
            return (Plan) Enum.valueOf(Plan.class, str);
        }

        public Plan(String str, int i) {
        }
    }

    public static String LIZ() {
        String strLIZIZ;
        C17NX c17nxLIZ = C20470514we.LIZ();
        if (c17nxLIZ == null || (strLIZIZ = c17nxLIZ.LIZIZ()) == null || strLIZIZ.length() == 0) {
            if (C1641000shD.LIZ()) {
                return "sslocal://webcast_webview?url=https%3A%2F%2Fwebcast.amemv.com%2Ffalcon%2Fwebcast_douyin%2Fpage%2Fgift_pk%2Fdetails%2Findex.html&type=popup&gravity=center&web_bg_color=%2300000000&title=&hide_more=0&hide_nav_bar=1&hide_status_bar=0&radius=4&open_animate=1&height=386&width=280";
            }
            return "";
        }
        return strLIZIZ;
    }

    public static String LIZIZ() {
        String strLIZLLL;
        C17NX c17nxLIZ = C20470514we.LIZ();
        if (c17nxLIZ == null || (strLIZLLL = c17nxLIZ.LIZLLL()) == null || strLIZLLL.length() == 0) {
            if (C1641000shD.LIZ()) {
                return "sslocal://webcast_webview?url=https%3A%2F%2Fwebcast.amemv.com%2Ffalcon%2Fwebcast_douyin%2Fpage%2Fgift_pk%2Fdetails_v2%2Findex.html&type=popup&width_percent=100&rate_height=450&gravity=bottom&web_bg_color=%2300000000&title=&hide_more=0&hide_nav_bar=1&hide_status_bar=0&radius=8&open_animate=1";
            }
            return "";
        }
        return strLIZLLL;
    }

    public static Plan LIZJ() {
        Integer numLJFF;
        C17NX c17nxLIZ = C20470514we.LIZ();
        if (c17nxLIZ != null && (numLJFF = c17nxLIZ.LJFF()) != null) {
            if (numLJFF.intValue() == 1) {
                return Plan.A;
            }
            if (numLJFF.intValue() == 2) {
                return Plan.B;
            }
            if (numLJFF.intValue() == 3) {
                return Plan.C;
            }
        }
        return Plan.A;
    }

    public static boolean LIZLLL(boolean z) {
        C17NX c17nxLIZ;
        Integer numLJFF;
        if (!z && ((c17nxLIZ = C20470514we.LIZ()) == null || (numLJFF = c17nxLIZ.LJFF()) == null || numLJFF.intValue() <= 0)) {
            return false;
        }
        return true;
    }
}
