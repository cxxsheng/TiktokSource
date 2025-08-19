package X;

import com.bytedance.ies.ugc.aweme.poi.toolkit.mob.event.Params;
import com.bytedance.sdk.xbridge.cn.utils.ConvertUtils;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.0c57, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C1002340c57 extends Params {
    public final Map<String, String> LIZ;

    @Override // com.bytedance.ies.ugc.aweme.poi.toolkit.mob.event.Params
    public final Object LIZIZ() {
        return this.LIZ;
    }

    @Override // X.InterfaceC1002430c5G
    public final JSONObject toJson() {
        ConvertUtils convertUtils = ConvertUtils.INSTANCE;
        Map<String, String> map = this.LIZ;
        convertUtils.getClass();
        return ConvertUtils.LIZJ(0, map);
    }

    public C1002340c57(Map<String, String> map) {
        Intrinsics.checkNotNullParameter(map, "map");
        this.LIZ = map;
    }

    @Override // X.InterfaceC1002430c5G
    public final Object get(String key) {
        Intrinsics.checkNotNullParameter(key, "key");
        return this.LIZ.get(key);
    }

    @Override // X.InterfaceC1002430c5G
    public final boolean has(String key) {
        Intrinsics.checkNotNullParameter(key, "key");
        return this.LIZ.containsKey(key);
    }

    @Override // X.InterfaceC1002430c5G
    public final void LIZ(Object obj, String key) {
        Intrinsics.checkNotNullParameter(key, "key");
        C1002370c5A.LIZJ(this.LIZ, key, String.valueOf(obj));
    }

    @Override // com.bytedance.ies.ugc.aweme.poi.toolkit.mob.event.Params
    public final void put(String key, Object obj) {
        Intrinsics.checkNotNullParameter(key, "key");
        this.LIZ.put(key, String.valueOf(obj));
    }
}
