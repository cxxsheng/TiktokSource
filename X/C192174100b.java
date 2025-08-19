package X;

import com.bytedance.android.shopping.commentv3.data.TabTypeEnum;
import com.bytedance.common.profilesdk.ProfileManager;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsJVMKt;

/* renamed from: X.100b, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes33.dex */
public final class C192174100b {
    public static Map LIZ() {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("id", ProfileManager.VERSION);
        linkedHashMap.put("name", "全部");
        linkedHashMap.put("sentiment", 1);
        linkedHashMap.put("tag_type", Integer.valueOf(TabTypeEnum.TAB.getType()));
        return MapsKt__MapsJVMKt.mapOf(TuplesKt.to("selected_tab", linkedHashMap));
    }
}
