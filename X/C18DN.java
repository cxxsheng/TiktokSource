package X;

import com.ss.android.ugc.aweme.shortvideo.publish.PublishModel;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.18DN, reason: invalid class name */
/* loaded from: classes40.dex */
public final class C18DN {
    public final int LIZ;
    public final PublishModel LIZIZ;

    public final Object[] LIZ() {
        return new Object[]{Integer.valueOf(this.LIZ), this.LIZIZ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C18DN) {
            return CheckNpe.checkEqual(((C18DN) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("SearchTopicPublishWrapper$SearchTopicPublishProgressEvent:%s,%s", LIZ());
    }

    public C18DN(int i, PublishModel model) {
        Intrinsics.checkNotNullParameter(model, "model");
        this.LIZ = i;
        this.LIZIZ = model;
    }
}
