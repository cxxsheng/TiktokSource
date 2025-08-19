package X;

import com.ss.android.ugc.aweme.shortvideo.publish.EndResult;
import com.ss.android.ugc.aweme.shortvideo.publish.PublishModel;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Ue0, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public final class C781250Ue0 {
    public final EndResult LIZ;
    public final PublishModel LIZIZ;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, this.LIZIZ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C781250Ue0) {
            return CheckNpe.checkEqual(((C781250Ue0) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("GeneralSearchTopicFragmentPanel$SearchPublishFinishEvent:%s,%s", LIZ());
    }

    public C781250Ue0(EndResult result, PublishModel model) {
        Intrinsics.checkNotNullParameter(result, "result");
        Intrinsics.checkNotNullParameter(model, "model");
        this.LIZ = result;
        this.LIZIZ = model;
    }
}
