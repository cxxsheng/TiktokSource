package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.List;
import java.util.Objects;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.07w5, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes45.dex */
public final class C2064207w5 {

    @SerializedName("keywords")
    public final List<String> LIZ;

    @SerializedName("jank_proguard_word")
    public final List<String> LIZIZ;

    public final Object[] LIZJ() {
        return new Object[]{this.LIZ, this.LIZIZ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C2064207w5) {
            return CheckNpe.checkEqual(((C2064207w5) obj).LIZJ(), LIZJ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZJ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("ScalpelKeyWordsConfig:%s,%s", LIZJ());
    }

    public final List<String> LIZ() {
        return this.LIZIZ;
    }

    public final List<String> LIZIZ() {
        return this.LIZ;
    }

    public C2064207w5() {
        this(CollectionsKt__CollectionsKt.emptyList(), CollectionsKt__CollectionsKt.emptyList());
    }

    public C2064207w5(List<String> keywords, List<String> jankProguardWord) {
        Intrinsics.checkNotNullParameter(keywords, "keywords");
        Intrinsics.checkNotNullParameter(jankProguardWord, "jankProguardWord");
        this.LIZ = keywords;
        this.LIZIZ = jankProguardWord;
    }
}
