package X;

import com.bytedance.ies.ugc.aweme.interest.uploader.model.UploadFileType;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.List;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0T7t, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C745940T7t {
    public final List<String> LIZ;
    public final UploadFileType LIZIZ;

    public final int hashCode() {
        return Objects.hash(this.LIZ);
    }

    public final String toString() {
        return CheckNpe.toStringFormat("ImageMedia:%s", this.LIZ);
    }

    public C745940T7t(List<String> imageList) {
        Intrinsics.checkNotNullParameter(imageList, "imageList");
        this.LIZ = imageList;
        this.LIZIZ = UploadFileType.IMAGE;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C745940T7t)) {
            return false;
        }
        return CheckNpe.checkEqual(new Object[]{((C745940T7t) obj).LIZ}, new Object[]{this.LIZ});
    }
}
