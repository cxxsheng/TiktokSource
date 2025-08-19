package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.util.Arrays;

/* renamed from: X.01NT, reason: invalid class name */
/* loaded from: classes.dex */
public final class C01NT {

    @SerializedName("open")
    public boolean LIZ;

    @SerializedName("clean_config")
    public String[] LIZIZ;

    public final String[] LIZ() {
        return this.LIZIZ;
    }

    public final boolean LIZIZ() {
        return this.LIZ;
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("GeneralCleanSettingBean{open=");
        sb.append(this.LIZ);
        sb.append(", cleanConfig=");
        sb.append(Arrays.toString(this.LIZIZ));
        sb.append('}');
        return StringBuilderCache.release(sb);
    }
}
