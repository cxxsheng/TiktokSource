package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.util.ArrayList;
import java.util.List;

/* renamed from: X.0CIA, reason: invalid class name */
/* loaded from: classes52.dex */
public final class C0CIA {

    @SerializedName("Type")
    public String LIZ;

    @SerializedName("VolumeInfos")
    public List<C0CJ8> LIZIZ = new ArrayList();

    @SerializedName("StatsInfos")
    public List<C0CJ7> LIZJ = new ArrayList();

    public final List<C0CJ7> LIZ() {
        return this.LIZJ;
    }

    public final String LIZIZ() {
        return this.LIZ;
    }

    public final List<C0CJ8> LIZJ() {
        return this.LIZIZ;
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PublicStreamSystemTypeSEI(type=");
        sb.append(this.LIZ);
        sb.append(", volumeInfos=");
        sb.append(this.LIZIZ);
        sb.append(", statsInfos=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }
}
