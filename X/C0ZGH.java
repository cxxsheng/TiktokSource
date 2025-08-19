package X;

import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.0ZGH, reason: invalid class name */
/* loaded from: classes15.dex */
public final class C0ZGH {
    public final int LIZ;
    public final String LIZIZ;
    public final JSONObject LIZJ;

    public C0ZGH(int i, String key, JSONObject storageData) {
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(storageData, "storageData");
        this.LIZ = i;
        this.LIZIZ = key;
        this.LIZJ = storageData;
    }
}
