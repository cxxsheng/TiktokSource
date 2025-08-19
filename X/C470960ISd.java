package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0ISd, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C470960ISd {
    public final C01GO LIZ;
    public final C470950ISc LIZIZ;
    public final C310230Bz8 LIZJ;

    public C470960ISd() {
        this(null, 7);
    }

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, this.LIZIZ, this.LIZJ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C470960ISd) {
            return CheckNpe.checkEqual(((C470960ISd) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("PreviewUIConfig:%s,%s,%s", LIZ());
    }

    public C470960ISd(C470950ISc videoEditViewConfig, int i) {
        C01GO stickerEditViewConfig;
        if ((i & 1) != 0) {
            stickerEditViewConfig = new C01GO(0);
        } else {
            stickerEditViewConfig = null;
        }
        videoEditViewConfig = (i & 2) != 0 ? new C470950ISc(0, 63) : videoEditViewConfig;
        C310230Bz8 exitFullScreenIconConfig = (i & 4) != 0 ? new C310230Bz8(0) : null;
        Intrinsics.checkNotNullParameter(stickerEditViewConfig, "stickerEditViewConfig");
        Intrinsics.checkNotNullParameter(videoEditViewConfig, "videoEditViewConfig");
        Intrinsics.checkNotNullParameter(exitFullScreenIconConfig, "exitFullScreenIconConfig");
        this.LIZ = stickerEditViewConfig;
        this.LIZIZ = videoEditViewConfig;
        this.LIZJ = exitFullScreenIconConfig;
    }
}
