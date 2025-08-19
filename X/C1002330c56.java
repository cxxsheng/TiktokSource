package X;

import com.bytedance.ies.ugc.aweme.poi.toolkit.mob.event.Params;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0c56, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C1002330c56 extends Params {
    public final JSONObject LIZ;

    @Override // com.bytedance.ies.ugc.aweme.poi.toolkit.mob.event.Params
    public final Object LIZIZ() {
        return this.LIZ;
    }

    @Override // X.InterfaceC1002430c5G
    public final JSONObject toJson() {
        return this.LIZ;
    }

    public C1002330c56(JSONObject jsonObject) {
        Intrinsics.checkNotNullParameter(jsonObject, "jsonObject");
        this.LIZ = jsonObject;
    }

    @Override // X.InterfaceC1002430c5G
    public final Object get(String key) {
        Intrinsics.checkNotNullParameter(key, "key");
        return this.LIZ.opt(key);
    }

    @Override // X.InterfaceC1002430c5G
    public final boolean has(String key) {
        Intrinsics.checkNotNullParameter(key, "key");
        return this.LIZ.has(key);
    }

    @Override // com.bytedance.ies.ugc.aweme.poi.toolkit.mob.event.Params
    public final void put(String key, Object obj) throws JSONException {
        Intrinsics.checkNotNullParameter(key, "key");
        this.LIZ.put(key, obj);
    }

    @Override // X.InterfaceC1002430c5G
    public final void LIZ(Object obj, String key) {
        Intrinsics.checkNotNullParameter(key, "key");
        if (this.LIZ.opt(key) == null) {
            put(key, obj);
        }
    }
}
