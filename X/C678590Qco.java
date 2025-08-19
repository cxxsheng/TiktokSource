package X;

import com.ss.android.ugc.aweme.mediachoose.helper.MediaModel;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.List;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Qco, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C678590Qco {
    public final C678150Qc6 LIZ;
    public final List<MediaModel> LIZIZ;

    public final Object[] LIZIZ() {
        return new Object[]{this.LIZ, this.LIZIZ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C678590Qco) {
            return CheckNpe.checkEqual(((C678590Qco) obj).LIZIZ(), LIZIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("MediaRequestData:%s,%s", LIZIZ());
    }

    public C678590Qco(C678150Qc6 param, List<MediaModel> mediaModelList) {
        Intrinsics.checkNotNullParameter(param, "param");
        Intrinsics.checkNotNullParameter(mediaModelList, "mediaModelList");
        this.LIZ = param;
        this.LIZIZ = mediaModelList;
    }

    public static C678590Qco LIZ(C678590Qco c678590Qco, List mediaModelList) {
        C678150Qc6 param = c678590Qco.LIZ;
        c678590Qco.getClass();
        Intrinsics.checkNotNullParameter(param, "param");
        Intrinsics.checkNotNullParameter(mediaModelList, "mediaModelList");
        return new C678590Qco(param, mediaModelList);
    }
}
