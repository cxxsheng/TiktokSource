package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.ss.ugc.aweme.ChimeVideoInfo;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0kHY, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public final class C1317570kHY {

    @SerializedName("identifierV2")
    public final String LIZ;

    @SerializedName("chime_video_list")
    public final List<ChimeVideoInfo> LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1317570kHY)) {
            return false;
        }
        C1317570kHY c1317570kHY = (C1317570kHY) obj;
        return Intrinsics.areEqual(this.LIZ, c1317570kHY.LIZ) && Intrinsics.areEqual(this.LIZIZ, c1317570kHY.LIZIZ);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        List<ChimeVideoInfo> list = this.LIZIZ;
        return iHashCode + (list != null ? list.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ChimeVideoAweme(identifierV2=");
        sb.append(this.LIZ);
        sb.append(", chimeVideoList=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final List<ChimeVideoInfo> LIZ() {
        return this.LIZIZ;
    }

    public final String LIZIZ() {
        return this.LIZ;
    }

    public C1317570kHY(String str, List<ChimeVideoInfo> list) {
        this.LIZ = str;
        this.LIZIZ = list;
    }
}
