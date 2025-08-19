package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.shortvideo.aigc.model.ret.AigcEnhanceAipModel;
import com.ss.android.ugc.aweme.shortvideo.aigc.model.ret.AigcEnhanceFeatureTags;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.List;
import java.util.Objects;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Tz1, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C768800Tz1 {

    @SerializedName("filePath")
    public final String LIZ;

    @SerializedName("resourceIds")
    public final List<String> LIZIZ;

    @SerializedName("aip")
    public final AigcEnhanceAipModel LIZJ;

    @SerializedName("tags")
    public final AigcEnhanceFeatureTags LIZLLL;

    public final Object[] LIZLLL() {
        return new Object[]{this.LIZ, this.LIZIZ, this.LIZJ, this.LIZLLL};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C768800Tz1) {
            return CheckNpe.checkEqual(((C768800Tz1) obj).LIZLLL(), LIZLLL());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZLLL());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("AigcEnhanceScriptResult:%s,%s,%s,%s", LIZLLL());
    }

    public final AigcEnhanceAipModel LIZ() {
        return this.LIZJ;
    }

    public final List<String> LIZIZ() {
        return this.LIZIZ;
    }

    public final String LIZJ() {
        return this.LIZ;
    }

    public final AigcEnhanceFeatureTags LJ() {
        return this.LIZLLL;
    }

    public C768800Tz1() {
        this("", CollectionsKt__CollectionsKt.emptyList(), new AigcEnhanceAipModel("", "", "", false, false), new AigcEnhanceFeatureTags(CollectionsKt__CollectionsKt.emptyList(), CollectionsKt__CollectionsKt.emptyList(), CollectionsKt__CollectionsKt.emptyList()));
    }

    public C768800Tz1(String filePath, List<String> effectIds, AigcEnhanceAipModel aipModel, AigcEnhanceFeatureTags tags) {
        Intrinsics.checkNotNullParameter(filePath, "filePath");
        Intrinsics.checkNotNullParameter(effectIds, "effectIds");
        Intrinsics.checkNotNullParameter(aipModel, "aipModel");
        Intrinsics.checkNotNullParameter(tags, "tags");
        this.LIZ = filePath;
        this.LIZIZ = effectIds;
        this.LIZJ = aipModel;
        this.LIZLLL = tags;
    }
}
