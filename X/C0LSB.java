package X;

import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.0LSB, reason: invalid class name */
/* loaded from: classes6.dex */
public final class C0LSB<T> {
    public final C0LS9 LIZ;
    public final String LIZIZ;
    public final T LIZJ;

    public final T LIZ() {
        T t2;
        JSONObject extraJson = this.LIZ.getExtraJson();
        if (extraJson == null || (t2 = (T) extraJson.opt(this.LIZIZ)) == null) {
            return this.LIZJ;
        }
        return t2;
    }

    public C0LSB(C0LS9 store, String key, T t2) {
        Intrinsics.checkNotNullParameter(store, "store");
        Intrinsics.checkNotNullParameter(key, "key");
        this.LIZ = store;
        this.LIZIZ = key;
        this.LIZJ = t2;
    }
}
