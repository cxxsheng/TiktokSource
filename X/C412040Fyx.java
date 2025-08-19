package X;

import com.bytedance.locallife.poi.settings.IPoiSetting;
import com.ss.android.ugc.aweme.poi.perf.PoiRenderTaskConfig;
import com.ss.android.ugc.aweme.poi.settings.PoiSetting;
import kotlin.Pair;

/* renamed from: X.0Fyx, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C412040Fyx {
    public final Pair<String, PoiRenderTaskConfig> LIZ() {
        PoiRenderTaskConfig poiRenderTaskConfigLJJIIZ;
        PoiSetting poiSettingLIZ = IPoiSetting.LIZ();
        if (poiSettingLIZ != null) {
            poiRenderTaskConfigLJJIIZ = poiSettingLIZ.LJJIIZ();
        } else {
            poiRenderTaskConfigLJJIIZ = null;
        }
        return new Pair<>("poi_detail_0vv_event", poiRenderTaskConfigLJJIIZ);
    }
}
