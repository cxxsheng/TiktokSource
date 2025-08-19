package X;

import com.bytedance.lighten.loader.SmartImageView;
import com.ss.android.ugc.aweme.discover.model.globaldoodle.BackgroundImage;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0ge0, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1177730ge0 implements C0ZDS {
    public final SmartImageView LIZ;
    public final BackgroundImage LIZIZ;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, this.LIZIZ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1177730ge0) {
            return CheckNpe.checkEqual(((C1177730ge0) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("SearchGlobalBgHolder$ScrollImageData:%s,%s", LIZ());
    }

    public C1177730ge0(SmartImageView scrollView, BackgroundImage image) {
        Intrinsics.checkNotNullParameter(scrollView, "scrollView");
        Intrinsics.checkNotNullParameter(image, "image");
        this.LIZ = scrollView;
        this.LIZIZ = image;
    }
}
