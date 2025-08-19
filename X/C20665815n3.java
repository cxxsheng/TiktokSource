package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.share.command.CommandGood;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.15n3, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes38.dex */
public final class C20665815n3 {

    @SerializedName("return_page")
    public final Integer LIZ;

    @SerializedName("product")
    public final C20660615mD LIZIZ;

    @SerializedName("goods")
    public final CommandGood LIZJ;

    @SerializedName("page")
    public final Integer LIZLLL;

    @SerializedName("log_info_map")
    public final Map<String, String> LJ;

    @SerializedName("push_data")
    public final C968280bCB LJFF;

    @SerializedName("dialog_info")
    public final C1919770zwq LJI;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C20665815n3)) {
            return false;
        }
        C20665815n3 c20665815n3 = (C20665815n3) obj;
        return Intrinsics.areEqual(this.LIZ, c20665815n3.LIZ) && Intrinsics.areEqual(this.LIZIZ, c20665815n3.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c20665815n3.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c20665815n3.LIZLLL) && Intrinsics.areEqual(this.LJ, c20665815n3.LJ) && Intrinsics.areEqual(this.LJFF, c20665815n3.LJFF) && Intrinsics.areEqual(this.LJI, c20665815n3.LJI);
    }

    public final int hashCode() {
        Integer num = this.LIZ;
        int iHashCode = (num == null ? 0 : num.hashCode()) * 31;
        C20660615mD c20660615mD = this.LIZIZ;
        int iHashCode2 = (iHashCode + (c20660615mD == null ? 0 : c20660615mD.hashCode())) * 31;
        CommandGood commandGood = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (commandGood == null ? 0 : commandGood.hashCode())) * 31;
        Integer num2 = this.LIZLLL;
        int iHashCode4 = (iHashCode3 + (num2 == null ? 0 : num2.hashCode())) * 31;
        Map<String, String> map = this.LJ;
        int iHashCode5 = (iHashCode4 + (map == null ? 0 : map.hashCode())) * 31;
        C968280bCB c968280bCB = this.LJFF;
        int iHashCode6 = (iHashCode5 + (c968280bCB == null ? 0 : c968280bCB.hashCode())) * 31;
        C1919770zwq c1919770zwq = this.LJI;
        return iHashCode6 + (c1919770zwq != null ? c1919770zwq.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ShareReflowProduct(returnPage=");
        sb.append(this.LIZ);
        sb.append(", product=");
        sb.append(this.LIZIZ);
        sb.append(", goods=");
        sb.append(this.LIZJ);
        sb.append(", destinationPage=");
        sb.append(this.LIZLLL);
        sb.append(", logInfoMap=");
        sb.append(this.LJ);
        sb.append(", pushInfo=");
        sb.append(this.LJFF);
        sb.append(", dialogInfo=");
        sb.append(this.LJI);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final Integer LIZ() {
        return this.LIZLLL;
    }

    public final C1919770zwq LIZIZ() {
        return this.LJI;
    }

    public final CommandGood LIZJ() {
        return this.LIZJ;
    }

    public final Map<String, String> LIZLLL() {
        return this.LJ;
    }

    public final C20660615mD LJ() {
        return this.LIZIZ;
    }

    public final C968280bCB LJFF() {
        return this.LJFF;
    }

    public C20665815n3() {
        this(null, null, null, 0, null, null, null);
    }

    public C20665815n3(Integer num, C20660615mD c20660615mD, CommandGood commandGood, Integer num2, Map<String, String> map, C968280bCB c968280bCB, C1919770zwq c1919770zwq) {
        this.LIZ = num;
        this.LIZIZ = c20660615mD;
        this.LIZJ = commandGood;
        this.LIZLLL = num2;
        this.LJ = map;
        this.LJFF = c968280bCB;
        this.LJI = c1919770zwq;
    }
}
