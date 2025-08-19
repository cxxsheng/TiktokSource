package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.goldbooster_api.popup.PopupStruct;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0fqo, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1147230fqo {

    @SerializedName("remain_num")
    public final int LIZ;

    @SerializedName("remain_amount")
    public final int LIZIZ;

    @SerializedName("amount_type")
    public final String LIZJ;

    @SerializedName("remind_text")
    public final String LIZLLL;

    @SerializedName("popup")
    public final PopupStruct LJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1147230fqo)) {
            return false;
        }
        C1147230fqo c1147230fqo = (C1147230fqo) obj;
        return this.LIZ == c1147230fqo.LIZ && this.LIZIZ == c1147230fqo.LIZIZ && Intrinsics.areEqual(this.LIZJ, c1147230fqo.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c1147230fqo.LIZLLL) && Intrinsics.areEqual(this.LJ, c1147230fqo.LJ);
    }

    public final int hashCode() {
        int i = ((this.LIZ * 31) + this.LIZIZ) * 31;
        String str = this.LIZJ;
        int iHashCode = (i + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.LIZLLL;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        PopupStruct popupStruct = this.LJ;
        return iHashCode2 + (popupStruct != null ? popupStruct.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("RedPackConsumeInfo(remainNum=");
        sb.append(this.LIZ);
        sb.append(", remainAmount=");
        sb.append(this.LIZIZ);
        sb.append(", amountType=");
        sb.append(this.LIZJ);
        sb.append(", remindText=");
        sb.append(this.LIZLLL);
        sb.append(", popupData=");
        sb.append(this.LJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final PopupStruct LIZ() {
        return this.LJ;
    }

    public final int LIZIZ() {
        return this.LIZIZ;
    }

    public C1147230fqo() {
        this(0, 0, "", "", null);
    }

    public C1147230fqo(int i, int i2, String str, String str2, PopupStruct popupStruct) {
        this.LIZ = i;
        this.LIZIZ = i2;
        this.LIZJ = str;
        this.LIZLLL = str2;
        this.LJ = popupStruct;
    }
}
