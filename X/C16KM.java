package X;

import com.ss.android.ugc.aweme.poi.anchor.settings.PoiVideoSetting;
import com.ss.android.ugc.aweme.poi.anchor.settings.PoiVideoSettingEntity;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;

/* renamed from: X.16KM, reason: invalid class name */
/* loaded from: classes38.dex */
public final class C16KM {
    public static List LIZ() {
        List<String> listLJIIIIZZ;
        List listMutableListOf = CollectionsKt__CollectionsKt.mutableListOf("creation_id", "cached_latitude", "cached_longitude", "shoot_way", "top_ids_by_video", "enable_prefetch", "challenge_ids", "aweme_id", "recommend_poi_id", "is_image_album_style", "native_container_id", "default_poi_mode");
        PoiVideoSetting.LIZ.getClass();
        PoiVideoSettingEntity poiVideoSettingEntityLJFF = PoiVideoSetting.LJFF();
        if (poiVideoSettingEntityLJFF != null && (listLJIIIIZZ = poiVideoSettingEntityLJFF.LJIIIIZZ()) != null) {
            listMutableListOf.addAll(listLJIIIIZZ);
        }
        return listMutableListOf;
    }
}
