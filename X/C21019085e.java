package X;

import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.ies.abmock.settings.SettingsKey;
import java.util.List;
import java.util.Map;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;

@SettingsKey("privacy_map_scene_config")
/* renamed from: X.085e, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes45.dex */
public final class C21019085e {

    @Group(isDefault = true, value = "默认")
    public static final Map<String, List<Integer>> LIZ;
    public static final Map<String, List<Object>> LIZIZ;

    static {
        Map<String, List<Integer>> mapMapOf = MapsKt__MapsKt.mapOf(TuplesKt.to("homepage_hot", CollectionsKt__CollectionsKt.listOf((Object[]) new Integer[]{0, 1})), TuplesKt.to("homepage_familiar", CollectionsKt__CollectionsKt.listOf((Object[]) new Integer[]{0, 1})), TuplesKt.to("others_homepage", CollectionsKt__CollectionsKt.listOf((Object[]) new Integer[]{0, 1})), TuplesKt.to("recommend_list", CollectionsKt__CollectionsKt.listOf((Object[]) new Integer[]{0, 1, 2})), TuplesKt.to("addressbook_list", CollectionsKt__CollectionsKt.listOf((Object[]) new Integer[]{0, 1, 3})), TuplesKt.to("viewer_list", CollectionsKt__CollectionsKt.listOf((Object[]) new Integer[]{0, 1})), TuplesKt.to("like_list", CollectionsKt__CollectionsKt.listOf((Object[]) new Integer[]{0, 1})), TuplesKt.to("at_list", CollectionsKt__CollectionsKt.listOf((Object[]) new Integer[]{0, 1})), TuplesKt.to("publish_visible_list", CollectionsKt__CollectionsKt.listOf((Object[]) new Integer[]{0, 1, 3})), TuplesKt.to("play_check", CollectionsKt__CollectionsKt.listOf((Object[]) new Integer[]{0, 1, 4})));
        LIZ = mapMapOf;
        LIZIZ = (Map) SettingsManager.getInstance().getValueSafely("privacy_map_scene_config", Map.class, mapMapOf);
    }

    public static C114J LIZIZ(String scene) {
        Intrinsics.checkNotNullParameter(scene, "scene");
        return new C114J(LIZ(0, scene), LIZ(1, scene), LIZ(2, scene), LIZ(3, scene), LIZ(4, scene));
    }

    public static boolean LIZ(int i, String str) {
        List<Object> list;
        Number number;
        Map<String, List<Object>> map = LIZIZ;
        if (map != null && (list = map.get(str)) != null) {
            for (Object obj : list) {
                if ((obj instanceof Number) && (number = (Number) obj) != null && number.intValue() == i) {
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
}
