package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.feed.model.AnchorInfo;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.01eZ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C426801eZ {

    @SerializedName("anchor_info")
    public final Map<String, AnchorInfo> LIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C426801eZ) && Intrinsics.areEqual(this.LIZ, ((C426801eZ) obj).LIZ);
    }

    public final int hashCode() {
        Map<String, AnchorInfo> map = this.LIZ;
        if (map == null) {
            return 0;
        }
        return map.hashCode();
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("AnchorInfoStruct(anchorInfo=");
        sb.append(this.LIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final Map<String, AnchorInfo> LIZ() {
        return this.LIZ;
    }

    public C426801eZ() {
        this(null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C426801eZ(Map<String, ? extends AnchorInfo> map) {
        this.LIZ = map;
    }
}
