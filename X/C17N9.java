package X;

import com.bytedance.android.livesdk.log.filter.ILiveLogFilter;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.17N9, reason: invalid class name */
/* loaded from: classes39.dex */
public class C17N9 implements C0IQG<Object> {
    public final ILiveLogFilter<Object> LIZ;

    public final void LIZJ() {
        this.LIZ.remove("lottery_id");
    }

    @Override // X.C0IQG
    public final Map<String, String> getMap() {
        Map<String, String> map = this.LIZ.getMap();
        Intrinsics.checkNotNullExpressionValue(map, "getMap(...)");
        return map;
    }

    public C17N9(ILiveLogFilter<Object> filter) {
        Intrinsics.checkNotNullParameter(filter, "filter");
        this.LIZ = filter;
    }

    public final void LIZ(Map<String, String> map) {
        Intrinsics.checkNotNullParameter(map, "map");
        this.LIZ.filter(map);
    }

    public final void LIZIZ(String key, String value) {
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(value, "value");
        this.LIZ.put(key, value);
    }
}
