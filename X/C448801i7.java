package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.scene.Scene;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.01i7, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C448801i7<T> {

    @SerializedName("marketing")
    public final String LIZ;

    @SerializedName("data")
    public final T LIZIZ;

    @SerializedName("event")
    public final String LIZJ;

    @SerializedName(Scene.SCENE_SERVICE)
    public final String LIZLLL;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C448801i7)) {
            return false;
        }
        C448801i7 c448801i7 = (C448801i7) obj;
        return Intrinsics.areEqual(this.LIZ, c448801i7.LIZ) && Intrinsics.areEqual(this.LIZIZ, c448801i7.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c448801i7.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c448801i7.LIZLLL);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        T t2 = this.LIZIZ;
        int iHashCode2 = (iHashCode + (t2 == null ? 0 : t2.hashCode())) * 31;
        String str2 = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.LIZLLL;
        return iHashCode3 + (str3 != null ? str3.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("FeedRewardRequestBody(marketing=");
        sb.append(this.LIZ);
        sb.append(", data=");
        sb.append(this.LIZIZ);
        sb.append(", event=");
        sb.append(this.LIZJ);
        sb.append(", scene=");
        sb.append(this.LIZLLL);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C448801i7() {
        this(null, null, null, null);
    }

    public C448801i7(String str, T t2, String str2, String str3) {
        this.LIZ = str;
        this.LIZIZ = t2;
        this.LIZJ = str2;
        this.LIZLLL = str3;
    }
}
