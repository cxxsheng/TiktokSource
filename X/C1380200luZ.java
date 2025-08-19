package X;

import com.ss.android.ugc.aweme.tools.infini.sticker.panel.feature.model.DownloadStatus;
import com.ss.ugc.effectplatform.model.net.InfoStickerEffect;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0luZ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes24.dex */
public final class C1380200luZ {
    public final InfoStickerEffect LIZ;
    public DownloadStatus LIZIZ;
    public int LIZJ;

    public final void LIZ(DownloadStatus downloadStatus) {
        Intrinsics.checkNotNullParameter(downloadStatus, "<set-?>");
        this.LIZIZ = downloadStatus;
    }

    public C1380200luZ(InfoStickerEffect effect) {
        Intrinsics.checkNotNullParameter(effect, "effect");
        this.LIZ = effect;
        this.LIZIZ = DownloadStatus.NULL;
    }
}
