package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0MpX, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C584560MpX {

    @SerializedName("page_name")
    public final ArrayList<String> LIZ;

    @SerializedName("use_white_board")
    public final Integer LIZIZ;

    @SerializedName("pause_to_stop")
    public final Integer LIZJ;

    @SerializedName("delay_remove_un_exposure")
    public final Integer LIZLLL;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C584560MpX)) {
            return false;
        }
        C584560MpX c584560MpX = (C584560MpX) obj;
        return Intrinsics.areEqual(this.LIZ, c584560MpX.LIZ) && Intrinsics.areEqual(this.LIZIZ, c584560MpX.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c584560MpX.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c584560MpX.LIZLLL);
    }

    public final int hashCode() {
        ArrayList<String> arrayList = this.LIZ;
        int iHashCode = (arrayList == null ? 0 : arrayList.hashCode()) * 31;
        Integer num = this.LIZIZ;
        int iHashCode2 = (iHashCode + (num == null ? 0 : num.hashCode())) * 31;
        Integer num2 = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (num2 == null ? 0 : num2.hashCode())) * 31;
        Integer num3 = this.LIZLLL;
        return iHashCode3 + (num3 != null ? num3.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("EnterPdOptSetting(pageName=");
        sb.append(this.LIZ);
        sb.append(", useWhiteBoard=");
        sb.append(this.LIZIZ);
        sb.append(", pauseToStop=");
        sb.append(this.LIZJ);
        sb.append(", delayRemoveUnExposure=");
        sb.append(this.LIZLLL);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C584560MpX() {
        this(null, null, null, null);
    }

    public final boolean LIZ(String str) {
        ArrayList<String> arrayList;
        Integer num;
        if (str == null) {
            return false;
        }
        ArrayList<String> arrayList2 = this.LIZ;
        if (((arrayList2 == null || !arrayList2.contains("all_page")) && ((arrayList = this.LIZ) == null || !arrayList.contains(str))) || (num = this.LIZLLL) == null || num.intValue() != 1) {
            return false;
        }
        return true;
    }

    public final boolean LIZIZ(String str) {
        ArrayList<String> arrayList;
        Integer num;
        if (str == null) {
            return false;
        }
        ArrayList<String> arrayList2 = this.LIZ;
        if (((arrayList2 == null || !arrayList2.contains("all_page")) && ((arrayList = this.LIZ) == null || !arrayList.contains(str))) || (num = this.LIZJ) == null || num.intValue() != 1) {
            return false;
        }
        return true;
    }

    public final boolean LIZJ(String str) {
        ArrayList<String> arrayList;
        Integer num;
        if (str == null) {
            return false;
        }
        ArrayList<String> arrayList2 = this.LIZ;
        if (((arrayList2 == null || !arrayList2.contains("all_page")) && ((arrayList = this.LIZ) == null || !arrayList.contains(str))) || (num = this.LIZIZ) == null || num.intValue() != 1) {
            return false;
        }
        return true;
    }

    public C584560MpX(ArrayList<String> arrayList, Integer num, Integer num2, Integer num3) {
        this.LIZ = arrayList;
        this.LIZIZ = num;
        this.LIZJ = num2;
        this.LIZLLL = num3;
    }
}
