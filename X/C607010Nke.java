package X;

import com.bytedance.android.window.shop.eventcard.windowability.WindowAnchorAbility;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.JsonArray;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Nke, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C607010Nke {

    @SerializedName("anchor_target")
    public final String LIZ;

    @SerializedName("anchor_index")
    public final Integer LIZIZ;

    @SerializedName("anchor_position")
    public final WindowAnchorAbility.AnchorPosition LIZJ;

    @SerializedName("mix_full_items")
    public final JsonArray LIZLLL;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C607010Nke)) {
            return false;
        }
        C607010Nke c607010Nke = (C607010Nke) obj;
        return Intrinsics.areEqual(this.LIZ, c607010Nke.LIZ) && Intrinsics.areEqual(this.LIZIZ, c607010Nke.LIZIZ) && this.LIZJ == c607010Nke.LIZJ && Intrinsics.areEqual(this.LIZLLL, c607010Nke.LIZLLL);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        Integer num = this.LIZIZ;
        int iHashCode2 = (iHashCode + (num == null ? 0 : num.hashCode())) * 31;
        WindowAnchorAbility.AnchorPosition anchorPosition = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (anchorPosition == null ? 0 : anchorPosition.hashCode())) * 31;
        JsonArray jsonArray = this.LIZLLL;
        return iHashCode3 + (jsonArray != null ? jsonArray.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("AbilityDTO(anchorTarget=");
        sb.append(this.LIZ);
        sb.append(", anchorIndex=");
        sb.append(this.LIZIZ);
        sb.append(", anchorPosition=");
        sb.append(this.LIZJ);
        sb.append(", cards=");
        sb.append(this.LIZLLL);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final Integer LIZ() {
        return this.LIZIZ;
    }

    public final WindowAnchorAbility.AnchorPosition LIZIZ() {
        return this.LIZJ;
    }

    public final String LIZJ() {
        return this.LIZ;
    }

    public final JsonArray LIZLLL() {
        return this.LIZLLL;
    }

    public C607010Nke(String str, Integer num, WindowAnchorAbility.AnchorPosition anchorPosition, JsonArray jsonArray) {
        this.LIZ = str;
        this.LIZIZ = num;
        this.LIZJ = anchorPosition;
        this.LIZLLL = jsonArray;
    }
}
