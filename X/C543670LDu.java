package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;

/* renamed from: X.0LDu, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public class C543670LDu {

    @SerializedName("start")
    public int LIZ = -1;

    public boolean LIZ() {
        return true;
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PublishTitleMarker{start=");
        sb.append(this.LIZ);
        sb.append('}');
        return StringBuilderCache.release(sb);
    }
}
