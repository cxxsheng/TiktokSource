package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.0AY1, reason: invalid class name */
/* loaded from: classes51.dex */
public final class C0AY1 extends C0V0Q {

    @SerializedName("current_info")
    public final JSONObject LIZLLL;

    @SerializedName("recommend_name_list")
    public final List<String> LJ;

    @SerializedName("sync_ticket")
    public final String LJFF;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0AY1)) {
            return false;
        }
        C0AY1 c0ay1 = (C0AY1) obj;
        return Intrinsics.areEqual(this.LIZLLL, c0ay1.LIZLLL) && Intrinsics.areEqual(this.LJ, c0ay1.LJ) && Intrinsics.areEqual(this.LJFF, c0ay1.LJFF);
    }

    public final int hashCode() {
        JSONObject jSONObject = this.LIZLLL;
        int iHashCode = (jSONObject == null ? 0 : jSONObject.hashCode()) * 31;
        List<String> list = this.LJ;
        return ((iHashCode + (list != null ? list.hashCode() : 0)) * 31) + this.LJFF.hashCode();
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("SyncUserInfo2TtData(currentInfo=");
        sb.append(this.LIZLLL);
        sb.append(", recommendNameList=");
        sb.append(this.LJ);
        sb.append(", syncTicket=");
        sb.append(this.LJFF);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String LIZJ() {
        return this.LJFF;
    }

    public C0AY1() {
        this(null, null, "");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0AY1(JSONObject jSONObject, List<String> list, String syncTicket) {
        super(0, "");
        Intrinsics.checkNotNullParameter(syncTicket, "syncTicket");
        this.LIZLLL = jSONObject;
        this.LJ = list;
        this.LJFF = syncTicket;
    }
}
