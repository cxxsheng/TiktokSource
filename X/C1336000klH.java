package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.choosepopup.EventConfig;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0klH, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public final class C1336000klH {

    @SerializedName("items")
    public final List<C1335990klG> LIZ;

    @SerializedName("source_aweme_id")
    public final String LIZIZ;

    @SerializedName("enter_method")
    public final String LIZJ;

    @SerializedName("cancel_text")
    public final String LIZLLL;

    @SerializedName("show_event")
    public final EventConfig LJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1336000klH)) {
            return false;
        }
        C1336000klH c1336000klH = (C1336000klH) obj;
        return Intrinsics.areEqual(this.LIZ, c1336000klH.LIZ) && Intrinsics.areEqual(this.LIZIZ, c1336000klH.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c1336000klH.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c1336000klH.LIZLLL) && Intrinsics.areEqual(this.LJ, c1336000klH.LJ);
    }

    public final int hashCode() {
        List<C1335990klG> list = this.LIZ;
        int iHashCode = (list == null ? 0 : list.hashCode()) * 31;
        String str = this.LIZIZ;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.LIZLLL;
        int iHashCode4 = (iHashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31;
        EventConfig eventConfig = this.LJ;
        return iHashCode4 + (eventConfig != null ? eventConfig.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Config(items=");
        sb.append(this.LIZ);
        sb.append(", sourceAwemeId=");
        sb.append(this.LIZIZ);
        sb.append(", enterMethod=");
        sb.append(this.LIZJ);
        sb.append(", cancelText=");
        sb.append(this.LIZLLL);
        sb.append(", showEvent=");
        sb.append(this.LJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String LIZ() {
        return this.LIZLLL;
    }

    public final String LIZIZ() {
        return this.LIZJ;
    }

    public final List<C1335990klG> LIZJ() {
        return this.LIZ;
    }

    public final EventConfig LIZLLL() {
        return this.LJ;
    }

    public final String LJ() {
        return this.LIZIZ;
    }

    public C1336000klH() {
        this(null, null, null, null, null);
    }

    public C1336000klH(List<C1335990klG> list, String str, String str2, String str3, EventConfig eventConfig) {
        this.LIZ = list;
        this.LIZIZ = str;
        this.LIZJ = str2;
        this.LIZLLL = str3;
        this.LJ = eventConfig;
    }
}
