package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.ug.sdk.luckydog.service.model.PollSettingsModel;
import com.google.gson.annotations.SerializedName;

/* renamed from: X.14vs, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes37.dex */
public class C20465714vs {

    @SerializedName("polling_interval")
    public int LIZ;

    @SerializedName("version")
    public int LIZIZ;

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("polling_interval: ");
        sb.append(this.LIZ);
        sb.append(" version: ");
        sb.append(this.LIZIZ);
        return StringBuilderCache.release(sb);
    }

    public C20465714vs(PollSettingsModel pollSettingsModel) {
    }

    public final boolean equals(Object obj) {
        C20465714vs c20465714vs;
        if (!(obj instanceof C20465714vs) || (c20465714vs = (C20465714vs) obj) == null || c20465714vs.LIZ != this.LIZ || c20465714vs.LIZIZ != this.LIZIZ) {
            return false;
        }
        return true;
    }
}
