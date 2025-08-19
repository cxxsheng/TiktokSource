package X;

import android.net.Uri;
import com.bytedance.android.gamecp.common.track.GamecpTracker;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.11go, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes35.dex */
public final class C19607911go {
    public static final /* synthetic */ int LIZ = 0;

    public static Uri LIZ(Integer num, String originSchema, String enterFrom, String detailLoc) {
        C19604711gI c19604711gI;
        String str;
        String str2;
        String str3;
        String str4;
        String strLJI;
        String str5;
        String str6;
        String string;
        Map<String, String> map;
        Map<String, String> map2;
        Intrinsics.checkNotNullParameter(originSchema, "originSchema");
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        Intrinsics.checkNotNullParameter(detailLoc, "detailLoc");
        C1627510sLS c1627510sLSLJFF = C183P.LJFF(C19617511iM.class);
        Integer numValueOf = null;
        if (!(c1627510sLSLJFF instanceof C19617511iM)) {
            c1627510sLSLJFF = null;
        }
        C19617511iM c19617511iM = (C19617511iM) c1627510sLSLJFF;
        C1627510sLS c1627510sLSLJFF2 = C183P.LJFF(C19602311fu.class);
        if (!(c1627510sLSLJFF2 instanceof C19602311fu)) {
            c1627510sLSLJFF2 = null;
        }
        C19602311fu c19602311fu = (C19602311fu) c1627510sLSLJFF2;
        GamecpTracker gamecpTracker = GamecpTracker.LIZ;
        C0IQF c0iqfLJIIIIZZ = GamecpTracker.LJIIIIZZ(C19712811xj.class);
        if (c0iqfLJIIIIZZ instanceof C19604711gI) {
            c19604711gI = (C19604711gI) c0iqfLJIIIIZZ;
        } else {
            c19604711gI = null;
        }
        Uri.Builder builderAppendQueryParameter = Uri.parse(originSchema).buildUpon().appendQueryParameter("refer", enterFrom).appendQueryParameter("enter_from", enterFrom);
        String str7 = "";
        if (c19617511iM == null || (str = c19617511iM.f) == null) {
            str = "";
        }
        Uri.Builder builderAppendQueryParameter2 = builderAppendQueryParameter.appendQueryParameter("promote_game_id", str);
        if (c19617511iM == null || (str2 = c19617511iM.g) == null) {
            str2 = "";
        }
        Uri.Builder builderAppendQueryParameter3 = builderAppendQueryParameter2.appendQueryParameter("promote_game_name", str2);
        if (c19604711gI == null || (map2 = c19604711gI.LIZ) == null || (str3 = map2.get("biz_mode")) == null) {
            str3 = "";
        }
        Uri.Builder builderAppendQueryParameter4 = builderAppendQueryParameter3.appendQueryParameter("biz_mode", str3);
        if (c19604711gI == null || (map = c19604711gI.LIZ) == null || (str4 = map.get("biz_type")) == null) {
            str4 = "";
        }
        Uri.Builder builderAppendQueryParameter5 = builderAppendQueryParameter4.appendQueryParameter("biz_type", str4).appendQueryParameter("promote_detail_tab", "tab_game_detail").appendQueryParameter("detail_tab_loc", detailLoc);
        if (c19617511iM != null) {
            numValueOf = Integer.valueOf(c19617511iM.e);
        }
        Uri.Builder builderAppendQueryParameter6 = builderAppendQueryParameter5.appendQueryParameter("promote_scene", C19608011gp.LIZ(numValueOf));
        if (c19604711gI == null) {
            strLJI = "";
        } else {
            strLJI = c19604711gI.LJI();
        }
        Uri.Builder builderAppendQueryParameter7 = builderAppendQueryParameter6.appendQueryParameter("promote_scene_sub", strLJI);
        if (c19602311fu == null || (str5 = c19602311fu.i) == null) {
            str5 = "";
        }
        Uri.Builder builderAppendQueryParameter8 = builderAppendQueryParameter7.appendQueryParameter("log_pb", str5);
        if (c19602311fu == null || (str6 = c19602311fu.C) == null) {
            str6 = "";
        }
        Uri.Builder builderAppendQueryParameter9 = builderAppendQueryParameter8.appendQueryParameter("official_enter_from", str6);
        if (num != null && (string = num.toString()) != null) {
            str7 = string;
        }
        Uri uriBuild = builderAppendQueryParameter9.appendQueryParameter("video_card_order", str7).build();
        Intrinsics.checkNotNullExpressionValue(uriBuild, "build(...)");
        return uriBuild;
    }
}
