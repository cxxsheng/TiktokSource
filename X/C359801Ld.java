package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.util.Arrays;

/* renamed from: X.01Ld, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C359801Ld {

    @SerializedName("config")
    public String[] LIZ;

    public final String[] LIZ() {
        return this.LIZ;
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("SceneBean:{config=");
        sb.append(Arrays.toString(this.LIZ));
        sb.append('}');
        return StringBuilderCache.release(sb);
    }
}
