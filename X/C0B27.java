package X;

import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0B27, reason: invalid class name */
/* loaded from: classes52.dex */
public final class C0B27 {

    @SerializedName("main_text")
    public final String LIZ;

    @SerializedName("room_list")
    public final List<Room> LIZIZ;

    @SerializedName("insert_anchor_id")
    public final String LIZJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0B27)) {
            return false;
        }
        C0B27 c0b27 = (C0B27) obj;
        return Intrinsics.areEqual(this.LIZ, c0b27.LIZ) && Intrinsics.areEqual(this.LIZIZ, c0b27.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c0b27.LIZJ);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        List<Room> list = this.LIZIZ;
        int iHashCode2 = (iHashCode + (list == null ? 0 : list.hashCode())) * 31;
        String str2 = this.LIZJ;
        return iHashCode2 + (str2 != null ? str2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("EndPageTabliveResponse(mainText=");
        sb.append(this.LIZ);
        sb.append(", roomList=");
        sb.append(this.LIZIZ);
        sb.append(", insertAnchorId=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String LIZ() {
        return this.LIZJ;
    }

    public final String LIZIZ() {
        return this.LIZ;
    }

    public final List<Room> LIZJ() {
        return this.LIZIZ;
    }

    public C0B27() {
        this(null, null, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C0B27(String str, List<? extends Room> list, String str2) {
        this.LIZ = str;
        this.LIZIZ = list;
        this.LIZJ = str2;
    }
}
