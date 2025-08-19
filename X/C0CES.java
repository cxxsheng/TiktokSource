package X;

import com.bytedance.android.livesdk.log.filter.IMiddlewareLiveLinkmicSceneFilter;
import com.bytedance.android.livesdk.log.filter.LinkmicSceneData;
import java.util.Map;

/* renamed from: X.0CES, reason: invalid class name */
/* loaded from: classes52.dex */
public final class C0CES extends AbstractC1816306xC<LinkmicSceneData> implements IMiddlewareLiveLinkmicSceneFilter {
    public String LIZIZ = "";

    @Override // X.AbstractC1816306xC, com.bytedance.android.livesdk.log.filter.ILiveLogFilter
    public final void filter(Map<String, String> map) {
        super.filter(map);
        if (map != null) {
            map.put("function_type", this.LIZIZ);
        }
    }

    @Override // X.AbstractC1816306xC, com.bytedance.android.livesdk.log.filter.ILiveLogFilter
    public final void setData(LinkmicSceneData linkmicSceneData) {
        LinkmicSceneData linkmicSceneData2 = linkmicSceneData;
        if (linkmicSceneData2 != null) {
            int scene = linkmicSceneData2.getScene();
            if (scene != 5) {
                if (scene == 9) {
                    this.LIZIZ = "multi_ktv";
                    return;
                }
                return;
            }
            this.LIZIZ = "fm";
        }
    }
}
