package X;

import com.ss.android.ugc.aweme.shortvideo.edit.VideoPublishEditModel;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import com.ss.android.ugc.tools.sticker.manager.BaseSticker;
import java.util.List;
import java.util.Objects;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0SA7, reason: invalid class name */
/* loaded from: classes10.dex */
public final class C0SA7 {
    public final String LIZ;
    public final int LIZIZ;
    public final VideoPublishEditModel LIZJ;
    public final String LIZLLL;
    public final List<? extends BaseSticker> LJ;

    public C0SA7() {
        throw null;
    }

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, Integer.valueOf(this.LIZIZ), this.LIZJ, this.LIZLLL, this.LJ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C0SA7) {
            return CheckNpe.checkEqual(((C0SA7) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("DownloadMobParam:%s,%s,%s,%s,%s", LIZ());
    }

    public C0SA7(String contentType, int i, VideoPublishEditModel model, List stickers, int i2) {
        String downloadPath;
        if ((i2 & 8) != 0) {
            downloadPath = "";
        } else {
            downloadPath = null;
        }
        stickers = (i2 & 16) != 0 ? CollectionsKt__CollectionsKt.emptyList() : stickers;
        Intrinsics.checkNotNullParameter(contentType, "contentType");
        Intrinsics.checkNotNullParameter(model, "model");
        Intrinsics.checkNotNullParameter(downloadPath, "downloadPath");
        Intrinsics.checkNotNullParameter(stickers, "stickers");
        this.LIZ = contentType;
        this.LIZIZ = i;
        this.LIZJ = model;
        this.LIZLLL = downloadPath;
        this.LJ = stickers;
    }
}
