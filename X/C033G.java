package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.scene.Scene;
import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.033G, reason: invalid class name */
/* loaded from: classes12.dex */
public final class C033G {

    @SerializedName(Scene.SCENE_SERVICE)
    public String LIZ;

    @SerializedName("notice_lists")
    public List<AnonymousClass1561> LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C033G)) {
            return false;
        }
        C033G c033g = (C033G) obj;
        return Intrinsics.areEqual(this.LIZ, c033g.LIZ) && Intrinsics.areEqual(this.LIZIZ, c033g.LIZIZ);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        List<AnonymousClass1561> list = this.LIZIZ;
        return iHashCode + (list != null ? list.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("SubNoticeListStruct(scene=");
        sb.append(this.LIZ);
        sb.append(", list=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final List<AnonymousClass1561> LIZ() {
        return this.LIZIZ;
    }

    public final String LIZIZ() {
        return this.LIZ;
    }

    public C033G() {
        this(null, null);
    }

    public C033G(String str, List<AnonymousClass1561> list) {
        this.LIZ = str;
        this.LIZIZ = list;
    }
}
