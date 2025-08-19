package X;

import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1DpE, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes46.dex */
public final class C2271771DpE {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZIZ(C1334550kiw startParam, String sessionId) {
        Intrinsics.checkNotNullParameter(startParam, "startParam");
        Intrinsics.checkNotNullParameter(sessionId, "sessionId");
        InterfaceC2271681Dp5 interfaceC2271681Dp5LJFF = C2271821DpJ.LJFF();
        C19904312nW c19904312nW = new C19904312nW();
        c19904312nW.LIZJ("group_id", startParam.LIZJ);
        c19904312nW.LIZJ("enter_from", startParam.LIZLLL);
        c19904312nW.LIZIZ(startParam.LIZ, "group_time");
        c19904312nW.LIZJ("vs_session_id", sessionId);
        C2271821DpJ.LIZ().LJFF();
        c19904312nW.LIZJ("vs_entrance_type", "trending_line");
        c19904312nW.LIZJ("vs_title", startParam.LJ);
        Map<String, String> map = c19904312nW.LIZ;
        Intrinsics.checkNotNullExpressionValue(map, "builder(...)");
        interfaceC2271681Dp5LJFF.onEventV3("click_figure_identification", map);
    }

    public static void LIZ(C1334550kiw startParam, String sessionId, String searchId, String exitType, long j) {
        Intrinsics.checkNotNullParameter(startParam, "startParam");
        Intrinsics.checkNotNullParameter(sessionId, "sessionId");
        Intrinsics.checkNotNullParameter(searchId, "searchId");
        Intrinsics.checkNotNullParameter(exitType, "exitType");
        InterfaceC2271681Dp5 interfaceC2271681Dp5LJFF = C2271821DpJ.LJFF();
        C19904312nW c19904312nW = new C19904312nW();
        c19904312nW.LIZJ("group_id", startParam.LIZJ);
        c19904312nW.LIZJ("vs_session_id", sessionId);
        c19904312nW.LIZJ("exit_type", exitType);
        c19904312nW.LIZIZ(j, "duration");
        C2271821DpJ.LIZ().LJFF();
        c19904312nW.LIZJ("vs_entrance_type", "trending_line");
        c19904312nW.LIZJ("search_id", searchId);
        Map<String, String> map = c19904312nW.LIZ;
        Intrinsics.checkNotNullExpressionValue(map, "builder(...)");
        interfaceC2271681Dp5LJFF.onEventV3("click_visual_search_exit", map);
    }
}
