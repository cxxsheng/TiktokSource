package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.MiPushMessage;

/* renamed from: X.14Zs, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes37.dex */
public final class C20329314Zs {

    @SerializedName(MiPushMessage.KEY_TOPIC)
    public final String LIZ;

    @SerializedName("business")
    public final long LIZIZ;

    @SerializedName("deviceid")
    public String LIZJ;

    @SerializedName("secuid")
    public String LIZLLL;

    public final long LIZ() {
        return this.LIZIZ;
    }

    public final String LIZIZ() {
        return this.LIZJ;
    }

    public final String LIZJ() {
        return this.LIZLLL;
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Topic{topic='");
        sb.append(this.LIZ);
        sb.append('\'');
        sb.append(", business=");
        sb.append(this.LIZIZ);
        sb.append(", did='");
        sb.append(this.LIZJ);
        sb.append('\'');
        sb.append(", uid='");
        sb.append(this.LIZLLL);
        sb.append('\'');
        sb.append('}');
        return StringBuilderCache.release(sb);
    }

    public final void LIZLLL(String str) {
        this.LIZJ = str;
    }

    public final void LJ(String str) {
        this.LIZLLL = str;
    }

    public C20329314Zs(String str, long j) {
        this.LIZ = str;
        this.LIZIZ = j;
    }
}
