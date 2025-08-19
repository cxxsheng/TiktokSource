package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.11Be, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes33.dex */
public final class C19501111Be {

    @SerializedName("task_id")
    public final int LIZ;

    @SerializedName("scene_type")
    public final int LIZIZ;

    @SerializedName("count")
    public final int LIZJ;

    @SerializedName("is_preview")
    public final Boolean LIZLLL;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C19501111Be)) {
            return false;
        }
        C19501111Be c19501111Be = (C19501111Be) obj;
        return this.LIZ == c19501111Be.LIZ && this.LIZIZ == c19501111Be.LIZIZ && this.LIZJ == c19501111Be.LIZJ && Intrinsics.areEqual(this.LIZLLL, c19501111Be.LIZLLL);
    }

    public final int hashCode() {
        int i = ((((this.LIZ * 31) + this.LIZIZ) * 31) + this.LIZJ) * 31;
        Boolean bool = this.LIZLLL;
        return i + (bool == null ? 0 : bool.hashCode());
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("TaskInfo(taskId=");
        sb.append(this.LIZ);
        sb.append(", sceneType=");
        sb.append(this.LIZIZ);
        sb.append(", count=");
        sb.append(this.LIZJ);
        sb.append(", isPreview=");
        sb.append(this.LIZLLL);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final int LIZ() {
        return this.LIZJ;
    }

    public final int LIZIZ() {
        return this.LIZIZ;
    }

    public final int LIZJ() {
        return this.LIZ;
    }

    public final Boolean LIZLLL() {
        return this.LIZLLL;
    }

    public C19501111Be() {
        this(0, 0, 0, null);
    }

    public C19501111Be(int i, int i2, int i3, Boolean bool) {
        this.LIZ = i;
        this.LIZIZ = i2;
        this.LIZJ = i3;
        this.LIZLLL = bool;
    }
}
