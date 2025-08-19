package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.shortvideo.subtitle.Utterance;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.List;
import java.util.Objects;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0FuC, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C409090FuC {

    @SerializedName("vid")
    public String LIZ;

    @SerializedName("utterances")
    public List<Utterance> LIZIZ;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, this.LIZIZ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C409090FuC) {
            return CheckNpe.checkEqual(((C409090FuC) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("FeedbackBody:%s,%s", LIZ());
    }

    public C409090FuC() {
        this("", CollectionsKt__CollectionsKt.emptyList());
    }

    public C409090FuC(String vid, List<Utterance> utterances) {
        Intrinsics.checkNotNullParameter(vid, "vid");
        Intrinsics.checkNotNullParameter(utterances, "utterances");
        this.LIZ = vid;
        this.LIZIZ = utterances;
    }
}
