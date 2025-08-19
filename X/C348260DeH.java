package X;

import com.bytedance.android.ec.common.api.IExplainReplayParamsManager;
import java.util.HashMap;
import java.util.Map;

/* renamed from: X.0DeH, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public final class C348260DeH implements IExplainReplayParamsManager {
    public final HashMap<String, String> LIZ = new HashMap<>();

    @Override // com.bytedance.android.ec.common.api.IExplainReplayParamsManager
    public final void clearParams() {
        this.LIZ.clear();
    }

    @Override // com.bytedance.android.ec.common.api.IExplainReplayParamsManager
    public final void setCommonParams(Map<String, String> map) {
        this.LIZ.clear();
        if (map != null) {
            this.LIZ.putAll(map);
        }
    }
}
