package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.scene.Scene;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.01fQ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C432101fQ {

    @SerializedName(Scene.SCENE_SERVICE)
    public String LIZ;

    @SerializedName("suspend_duration")
    public Integer LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C432101fQ)) {
            return false;
        }
        C432101fQ c432101fQ = (C432101fQ) obj;
        return Intrinsics.areEqual(this.LIZ, c432101fQ.LIZ) && Intrinsics.areEqual(this.LIZIZ, c432101fQ.LIZIZ);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        Integer num = this.LIZIZ;
        return iHashCode + (num != null ? num.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("SysThreadSuspensionConfig(scene=");
        sb.append(this.LIZ);
        sb.append(", suspendDuration=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String LIZ() {
        return this.LIZ;
    }

    public final Integer LIZIZ() {
        return this.LIZIZ;
    }

    public C432101fQ() {
        this("", -1);
    }

    public C432101fQ(String str, Integer num) {
        this.LIZ = str;
        this.LIZIZ = num;
    }
}
