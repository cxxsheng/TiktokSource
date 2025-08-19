package X;

import com.bytedance.android.ec.model.live.ECCustomizedElement;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0OLD, reason: invalid class name */
/* loaded from: classes7.dex */
public final class C0OLD {

    @SerializedName("jump_url")
    public final String LIZ;

    @SerializedName("left_content")
    public final List<ECCustomizedElement> LIZIZ;

    @SerializedName("right_content")
    public final List<ECCustomizedElement> LIZJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0OLD)) {
            return false;
        }
        C0OLD c0old = (C0OLD) obj;
        return Intrinsics.areEqual(this.LIZ, c0old.LIZ) && Intrinsics.areEqual(this.LIZIZ, c0old.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c0old.LIZJ);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        List<ECCustomizedElement> list = this.LIZIZ;
        int iHashCode2 = (iHashCode + (list == null ? 0 : list.hashCode())) * 31;
        List<ECCustomizedElement> list2 = this.LIZJ;
        return iHashCode2 + (list2 != null ? list2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("RelatedHeader(jumpUrl=");
        sb.append(this.LIZ);
        sb.append(", leftContent=");
        sb.append(this.LIZIZ);
        sb.append(", rightContent=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String LIZ() {
        return this.LIZ;
    }

    public final List<ECCustomizedElement> LIZIZ() {
        return this.LIZIZ;
    }

    public final List<ECCustomizedElement> LIZJ() {
        return this.LIZJ;
    }

    public C0OLD() {
        this(null, null, null);
    }

    public C0OLD(String str, List<ECCustomizedElement> list, List<ECCustomizedElement> list2) {
        this.LIZ = str;
        this.LIZIZ = list;
        this.LIZJ = list2;
    }
}
