package X;

import com.ss.android.ugc.aweme.shortvideo.aigc.model.ret.AigcEnhanceAipModel;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0GTw, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C420450GTw extends AbstractC420440GTv {
    public final AigcEnhanceAipModel LIZ;
    public final boolean LIZIZ;

    public C420450GTw() {
        this(0);
    }

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, Boolean.valueOf(this.LIZIZ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C420450GTw) {
            return CheckNpe.checkEqual(((C420450GTw) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("AigcTaskEnhanceAipModel:%s,%s", LIZ());
    }

    public /* synthetic */ C420450GTw(int i) {
        this(new AigcEnhanceAipModel("", "", "", false, false), false);
    }

    public C420450GTw(AigcEnhanceAipModel feature, boolean z) {
        Intrinsics.checkNotNullParameter(feature, "feature");
        this.LIZ = feature;
        this.LIZIZ = z;
    }
}
