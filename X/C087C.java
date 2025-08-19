package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.util.Arrays;

/* renamed from: X.087C, reason: invalid class name */
/* loaded from: classes45.dex */
public final class C087C {

    @SerializedName("open")
    public boolean LIZ;

    @SerializedName("scene_config")
    public String[] LIZIZ;

    public final String[] LIZ() {
        return this.LIZIZ;
    }

    public final boolean LIZIZ() {
        return this.LIZ;
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("CpuAbnormalConfig{open=");
        sb.append(this.LIZ);
        sb.append(", sceneConfig=");
        sb.append(Arrays.toString(this.LIZIZ));
        sb.append('}');
        return StringBuilderCache.release(sb);
    }
}
