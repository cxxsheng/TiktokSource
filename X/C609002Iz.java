package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.02Iz, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C609002Iz {

    @SerializedName("feature_collection")
    public final String LIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C609002Iz) && Intrinsics.areEqual(this.LIZ, ((C609002Iz) obj).LIZ);
    }

    public final int hashCode() {
        String str = this.LIZ;
        if (str == null) {
            return 0;
        }
        return str.hashCode();
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("SceneConfig(featureCollection=");
        sb.append(this.LIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String LIZ() {
        return this.LIZ;
    }

    public C609002Iz() {
        this(null);
    }

    public C609002Iz(String str) {
        this.LIZ = str;
    }
}
