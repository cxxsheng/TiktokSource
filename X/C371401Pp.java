package X;

import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.Group;
import com.ss.android.ugc.aweme.discover.mixfeed.viewholder.VideoTagType;
import java.util.Map;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsJVMKt;

@ABKey("search_multi_column_card_tag_config")
/* renamed from: X.01Pp, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C371401Pp {

    @Group(isDefault = true, value = "默认")
    public static final Map<String, Integer> LIZ;
    public static final Map<String, Integer> LIZIZ;

    static {
        Map<String, Integer> mapMapOf = MapsKt__MapsJVMKt.mapOf(TuplesKt.to(String.valueOf(VideoTagType.JING_XUAN.getValue()), 1));
        LIZ = mapMapOf;
        Map<String, Integer> map = (Map) ABManager.getInstance().getValueSafely(true, "search_multi_column_card_tag_config", 31744, Map.class, mapMapOf);
        if (map != null) {
            mapMapOf = map;
        }
        LIZIZ = mapMapOf;
    }
}
