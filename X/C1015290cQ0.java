package X;

import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0cQ0, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C1015290cQ0 extends AbstractC1015100cPh {
    public final JSONObject LIZ;

    @Override // X.AbstractC1015100cPh
    public final Object LIZIZ() {
        return this.LIZ;
    }

    @Override // X.InterfaceC1014840cPH
    public final JSONObject toJson() {
        return this.LIZ;
    }

    public C1015290cQ0(JSONObject jsonObject) {
        Intrinsics.checkNotNullParameter(jsonObject, "jsonObject");
        this.LIZ = jsonObject;
    }

    @Override // X.InterfaceC1014840cPH
    public final Object get(String key) {
        Intrinsics.checkNotNullParameter(key, "key");
        return this.LIZ.opt(key);
    }

    @Override // X.InterfaceC1014840cPH
    public final boolean has(String key) {
        Intrinsics.checkNotNullParameter(key, "key");
        return this.LIZ.has(key);
    }

    @Override // X.InterfaceC1014840cPH
    public final void put(String key, Object obj) throws JSONException {
        Intrinsics.checkNotNullParameter(key, "key");
        this.LIZ.put(key, obj);
    }

    @Override // X.InterfaceC1014840cPH
    public final void LIZ(Object obj, String key) throws JSONException {
        Intrinsics.checkNotNullParameter(key, "key");
        if (this.LIZ.opt(key) == null) {
            put(key, obj);
        }
    }
}
