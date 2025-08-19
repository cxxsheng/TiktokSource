package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.scene.Scene;
import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.01dt, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C422601dt {

    @SerializedName("enable")
    public final int LIZ;

    @SerializedName(Scene.SCENE_SERVICE)
    public final List<String> LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C422601dt)) {
            return false;
        }
        C422601dt c422601dt = (C422601dt) obj;
        return this.LIZ == c422601dt.LIZ && Intrinsics.areEqual(this.LIZIZ, c422601dt.LIZIZ);
    }

    public final int hashCode() {
        int i = this.LIZ * 31;
        List<String> list = this.LIZIZ;
        return i + (list == null ? 0 : list.hashCode());
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("C2HideButtonConfig(enable=");
        sb.append(this.LIZ);
        sb.append(", scene=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final int LIZ() {
        return this.LIZ;
    }

    public final List<String> LIZIZ() {
        return this.LIZIZ;
    }

    public C422601dt() {
        this(0, CollectionsKt__CollectionsKt.emptyList());
    }

    public C422601dt(int i, List<String> list) {
        this.LIZ = i;
        this.LIZIZ = list;
    }
}
