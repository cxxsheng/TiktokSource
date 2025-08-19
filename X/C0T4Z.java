package X;

import com.ss.android.ugc.aweme.shortvideo.model.VideoCreation;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0T4Z, reason: invalid class name */
/* loaded from: classes11.dex */
public final class C0T4Z {
    public final VideoCreation LIZ;
    public final C0T4S LIZIZ;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, this.LIZIZ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C0T4Z) {
            return CheckNpe.checkEqual(((C0T4Z) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("UploadTaskResult:%s,%s", LIZ());
    }

    public final C0T4S LIZIZ() {
        return this.LIZIZ;
    }

    public final VideoCreation LIZJ() {
        return this.LIZ;
    }

    public C0T4Z(VideoCreation videoCreation, C0T4S processData) {
        Intrinsics.checkNotNullParameter(videoCreation, "videoCreation");
        Intrinsics.checkNotNullParameter(processData, "processData");
        this.LIZ = videoCreation;
        this.LIZIZ = processData;
    }
}
