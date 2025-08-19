package X;

import com.ss.android.ugc.aweme.shortvideo.infini.InfiniPackData;
import com.ss.android.ugc.aweme.shortvideo.infini.UploadData;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0TGL, reason: invalid class name */
/* loaded from: classes11.dex */
public final class C0TGL {
    public static final UploadData.Image LIZ(InfiniPackData infiniPackData) {
        Intrinsics.checkNotNullParameter(infiniPackData, "<this>");
        return infiniPackData.getSyntheticData().getImageUploadData();
    }

    public static final UploadData.Video LIZJ(InfiniPackData infiniPackData) {
        Intrinsics.checkNotNullParameter(infiniPackData, "<this>");
        return infiniPackData.getSyntheticData().getVideoUploadData();
    }

    public static final UploadData.Image LIZIZ(InfiniPackData infiniPackData) {
        Intrinsics.checkNotNullParameter(infiniPackData, "<this>");
        return infiniPackData.getSyntheticData().getVideoUploadData().getLowVersionData();
    }
}
