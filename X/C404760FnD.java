package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.scene.Scene;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0FnD, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C404760FnD {

    @SerializedName(Scene.SCENE_SERVICE)
    public final String LIZ;

    @SerializedName("aweme_id")
    public final String LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C404760FnD)) {
            return false;
        }
        C404760FnD c404760FnD = (C404760FnD) obj;
        return Intrinsics.areEqual(this.LIZ, c404760FnD.LIZ) && Intrinsics.areEqual(this.LIZIZ, c404760FnD.LIZIZ);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.LIZIZ;
        return iHashCode + (str2 != null ? str2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("UnExposedData(scene=");
        sb.append(this.LIZ);
        sb.append(", aid=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C404760FnD() {
        this("", "");
    }

    public C404760FnD(String str, String str2) {
        this.LIZ = str;
        this.LIZIZ = str2;
    }
}
