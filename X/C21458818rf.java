package X;

import com.ss.android.excitingvideo.model.VideoCacheModel;
import com.ss.android.mannor_data.model.ComponentData;
import com.ss.android.mannor_data.model.StyleTemplate;
import java.util.Map;

/* renamed from: X.18rf, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes40.dex */
public final class C21458818rf {
    public static boolean LIZ(VideoCacheModel videoCacheModel) {
        StyleTemplate drawExtraStyleTemplate;
        Map<String, ComponentData> componentDataMap;
        if (videoCacheModel == null || videoCacheModel.getVideoAdList().size() <= 0 || (drawExtraStyleTemplate = videoCacheModel.getDrawExtraStyleTemplate()) == null || (componentDataMap = drawExtraStyleTemplate.getComponentDataMap()) == null || !(!componentDataMap.isEmpty())) {
            return false;
        }
        return true;
    }
}
