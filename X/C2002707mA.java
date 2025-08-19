package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.scene.Scene;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.feed.panel.TabChangeType;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.07mA, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes45.dex */
public final class C2002707mA {

    @SerializedName(Scene.SCENE_SERVICE)
    public final String LIZ;

    @SerializedName("event_type_list")
    public final List<String> LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C2002707mA)) {
            return false;
        }
        C2002707mA c2002707mA = (C2002707mA) obj;
        return Intrinsics.areEqual(this.LIZ, c2002707mA.LIZ) && Intrinsics.areEqual(this.LIZIZ, c2002707mA.LIZIZ);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        List<String> list = this.LIZIZ;
        return iHashCode + (list != null ? list.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("SceneConfig(_scene=");
        sb.append(this.LIZ);
        sb.append(", _eventTypeList=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C2002707mA() {
        this(null, null);
    }

    public final List<String> LIZ() {
        List<String> listEmptyList = this.LIZIZ;
        if (listEmptyList == null) {
            listEmptyList = CollectionsKt__CollectionsKt.emptyList();
        }
        return CollectionsKt___CollectionsKt.filterNotNull(listEmptyList);
    }

    public final TabChangeType LIZIZ() {
        C2002807mB c2002807mB = TabChangeType.Companion;
        String str = this.LIZ;
        c2002807mB.getClass();
        TabChangeType tabChangeType = TabChangeType.map$delegate.getValue().get(str);
        if (tabChangeType == null) {
            return TabChangeType.UNKNOWN;
        }
        return tabChangeType;
    }

    public C2002707mA(String str) {
        this(str, null);
    }

    public C2002707mA(String str, List<String> list) {
        this.LIZ = str;
        this.LIZIZ = list;
    }
}
