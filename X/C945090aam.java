package X;

import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.xiaomi.mipush.sdk.Constants;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0aam, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class C945090aam {
    public static final HashSet<Integer> LIZ = new HashSet<>();
    public static final HashSet<Integer> LIZIZ = new HashSet<>();

    public static void LIZ(String cellType, String clickPosition, String str) {
        Intrinsics.checkNotNullParameter(cellType, "cellType");
        Intrinsics.checkNotNullParameter(clickPosition, "clickPosition");
        HashMap map = new HashMap();
        map.put("cell_type", cellType);
        map.put("click_position", clickPosition);
        if (str != null && str.length() != 0) {
            map.put("keyword", str);
        }
        TrackerAttributionWrapper.mobClickHelperOnEventV3("reco_assistant_cell_click", map, "com.ss.android.ugc.aweme.feed.llm.assist.RAMobHelper", "com.ss.android.ugc.aweme.feed.llm.assist.RAMobHelper", "mobClickCell", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "0");
    }

    public static void LIZIZ(int i, String cellType, List list) {
        String strJoinToString$default;
        String string;
        Intrinsics.checkNotNullParameter(cellType, "cellType");
        HashSet<Integer> hashSet = LIZ;
        if (hashSet.contains(Integer.valueOf(i))) {
            return;
        }
        hashSet.add(Integer.valueOf(i));
        HashMap map = new HashMap();
        map.put("cell_type", cellType);
        if (Intrinsics.areEqual(cellType, "option")) {
            if (list == null || (strJoinToString$default = CollectionsKt___CollectionsKt.joinToString$default(list, Constants.ACCEPT_TIME_SEPARATOR_SP, null, null, 0, null, null, 62, null)) == null) {
                strJoinToString$default = "";
            }
            map.put("keyword", strJoinToString$default);
            if (list == null || (string = Integer.valueOf(list.size()).toString()) == null) {
                string = "0";
            }
            map.put("option_num", string);
        }
        TrackerAttributionWrapper.mobClickHelperOnEventV3("reco_assistant_cell_show", map, "com.ss.android.ugc.aweme.feed.llm.assist.RAMobHelper", "com.ss.android.ugc.aweme.feed.llm.assist.RAMobHelper", "mobShowCell", "(Ljava/lang/String;Ljava/util/List;)V", "0");
    }
}
