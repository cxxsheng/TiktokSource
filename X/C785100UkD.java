package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.ArrayList;
import java.util.Objects;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0UkD, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public final class C785100UkD {

    @SerializedName("open_download_optimize")
    public boolean LIZ;

    @SerializedName("open_style_optimize")
    public boolean LIZIZ;

    @SerializedName("open_style_default")
    public boolean LIZJ;

    @SerializedName("switch_text_list")
    public ArrayList<String> LIZLLL;

    public final Object[] LIZ() {
        return new Object[]{Boolean.valueOf(this.LIZ), Boolean.valueOf(this.LIZIZ), Boolean.valueOf(this.LIZJ), this.LIZLLL};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C785100UkD) {
            return CheckNpe.checkEqual(((C785100UkD) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("LoadingSettingData:%s,%s,%s,%s", LIZ());
    }

    public final ArrayList<String> LIZIZ() {
        return this.LIZLLL;
    }

    public C785100UkD() {
        this(true, true, true, CollectionsKt__CollectionsKt.arrayListOf("边看视频边赚钱，卡上不缺钱", "来这里，和朋友一起赚钱", "一起走路打卡，边变健康边赚钱", "按时吃饭能赚钱", "早睡早起的鸟儿有钱赚"));
    }

    public C785100UkD(boolean z, boolean z2, boolean z3, ArrayList<String> switchTextList) {
        Intrinsics.checkNotNullParameter(switchTextList, "switchTextList");
        this.LIZ = z;
        this.LIZIZ = z2;
        this.LIZJ = z3;
        this.LIZLLL = switchTextList;
    }
}
