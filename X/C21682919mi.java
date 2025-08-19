package X;

import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.19mi, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes41.dex */
public final class C21682919mi {
    public final int LIZ;
    public final int LIZIZ;

    public C21682919mi(JSONObject json) {
        Intrinsics.checkNotNullParameter(json, "json");
        this.LIZ = json.optInt("backoff_ratio", 0);
        this.LIZIZ = json.optInt("max_request_frequency", 10);
    }
}
