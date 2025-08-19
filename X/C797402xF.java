package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.scene.Scene;
import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.02xF, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes12.dex */
public final class C797402xF {

    @SerializedName(Scene.SCENE_SERVICE)
    public final String LIZ;

    @SerializedName("replace_remain_type")
    public final List<String> LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C797402xF)) {
            return false;
        }
        C797402xF c797402xF = (C797402xF) obj;
        return Intrinsics.areEqual(this.LIZ, c797402xF.LIZ) && Intrinsics.areEqual(this.LIZIZ, c797402xF.LIZIZ);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        List<String> list = this.LIZIZ;
        return iHashCode + (list != null ? list.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PartialRefreshItemConfig(scene=");
        sb.append(this.LIZ);
        sb.append(", replaceRemainType=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final List<String> LIZ() {
        return this.LIZIZ;
    }

    public C797402xF() {
        this("", CollectionsKt__CollectionsJVMKt.listOf("ad"));
    }

    public C797402xF(String str, List<String> list) {
        this.LIZ = str;
        this.LIZIZ = list;
    }
}
