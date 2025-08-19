package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0FnZ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C404980FnZ {

    @SerializedName("msg_id")
    public String LIZ;

    @SerializedName("user_sub_action")
    public Long LIZIZ;

    @SerializedName("remember_action")
    public Long LIZJ;

    @SerializedName("reminder_list")
    public List<C1801830wsc> LIZLLL;

    @SerializedName("tpl_check")
    public Boolean LJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C404980FnZ)) {
            return false;
        }
        C404980FnZ c404980FnZ = (C404980FnZ) obj;
        return Intrinsics.areEqual(this.LIZ, c404980FnZ.LIZ) && Intrinsics.areEqual(this.LIZIZ, c404980FnZ.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c404980FnZ.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c404980FnZ.LIZLLL) && Intrinsics.areEqual(this.LJ, c404980FnZ.LJ);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        Long l = this.LIZIZ;
        int iHashCode2 = (iHashCode + (l == null ? 0 : l.hashCode())) * 31;
        Long l2 = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (l2 == null ? 0 : l2.hashCode())) * 31;
        List<C1801830wsc> list = this.LIZLLL;
        int iHashCode4 = (iHashCode3 + (list == null ? 0 : list.hashCode())) * 31;
        Boolean bool = this.LJ;
        return iHashCode4 + (bool != null ? bool.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("SubscribeAction(messageId=");
        sb.append(this.LIZ);
        sb.append(", userSubscribeAction=");
        sb.append(this.LIZIZ);
        sb.append(", rememberAction=");
        sb.append(this.LIZJ);
        sb.append(", reminderList=");
        sb.append(this.LIZLLL);
        sb.append(", hasCheck=");
        sb.append(this.LJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C404980FnZ() {
        this(null, null, null, null, null);
    }

    public C404980FnZ(String str, Long l, Long l2, List<C1801830wsc> list, Boolean bool) {
        this.LIZ = str;
        this.LIZIZ = l;
        this.LIZJ = l2;
        this.LIZLLL = list;
        this.LJ = bool;
    }
}
