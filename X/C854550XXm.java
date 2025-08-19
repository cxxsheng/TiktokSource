package X;

import android.text.TextUtils;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0XXm, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes14.dex */
public final class C854550XXm {

    @SerializedName("component_id")
    public final String LIZ;

    @SerializedName("guide_bubble_id")
    public final String LIZIZ;

    @SerializedName("guide_tips_config")
    public final C854540XXl LIZJ;

    @SerializedName("items")
    public final List<C854560XXn> LIZLLL;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C854550XXm)) {
            return false;
        }
        C854550XXm c854550XXm = (C854550XXm) obj;
        return Intrinsics.areEqual(this.LIZ, c854550XXm.LIZ) && Intrinsics.areEqual(this.LIZIZ, c854550XXm.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c854550XXm.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c854550XXm.LIZLLL);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.LIZIZ;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        C854540XXl c854540XXl = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (c854540XXl == null ? 0 : c854540XXl.hashCode())) * 31;
        List<C854560XXn> list = this.LIZLLL;
        return iHashCode3 + (list != null ? list.hashCode() : 0);
    }

    public final String LIZ() {
        return this.LIZ;
    }

    public final String LIZIZ() {
        return this.LIZIZ;
    }

    public final C854540XXl LIZJ() {
        return this.LIZJ;
    }

    public final List<C854560XXn> LIZLLL() {
        return this.LIZLLL;
    }

    public C854550XXm() {
        this("", "", null, null);
    }

    public final boolean LJ() {
        List<C854560XXn> list;
        if (TextUtils.isEmpty(this.LIZ) || (list = this.LIZLLL) == null || list.isEmpty()) {
            return false;
        }
        List<C854560XXn> list2 = this.LIZLLL;
        Intrinsics.checkNotNull(list2);
        Iterator<C854560XXn> it = list2.iterator();
        while (it.hasNext()) {
            if (!it.next().LIZJ()) {
                return false;
            }
        }
        return true;
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("GuideTip(componentId=");
        sb.append(this.LIZ);
        sb.append(", guideBubbleId=");
        sb.append(this.LIZIZ);
        sb.append(", items=");
        sb.append(this.LIZLLL);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C854550XXm(String str, String str2, C854540XXl c854540XXl, List<C854560XXn> list) {
        this.LIZ = str;
        this.LIZIZ = str2;
        this.LIZJ = c854540XXl;
        this.LIZLLL = list;
    }
}
