package X;

import com.ss.android.ugc.aweme.shortvideo.publish.PublishModel;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Ubf, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public final class C779800Ubf {
    public final int LIZ;
    public final PublishModel LIZIZ;

    public final Object[] LIZ() {
        return new Object[]{Integer.valueOf(this.LIZ), this.LIZIZ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C779800Ubf) {
            return CheckNpe.checkEqual(((C779800Ubf) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("GeneralSearchTopicFragmentPanel$SearchPublishProgressEvent:%s,%s", LIZ());
    }

    public C779800Ubf(int i, PublishModel model) {
        Intrinsics.checkNotNullParameter(model, "model");
        this.LIZ = i;
        this.LIZIZ = model;
    }
}
