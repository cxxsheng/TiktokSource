package X;

import com.ss.android.ugc.aweme.sticker.repository.api.IStickerDownloader;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import com.ss.android.ugc.tools.repository.internal.downloader.AbstractCukaieDownloader;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0lKS, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes24.dex */
public final class C1357810lKS extends AbstractCukaieDownloader<C701120RVj, Effect, C1357880lKZ> implements IStickerDownloader {
    public final InterfaceC1357800lKR LJII;

    @Override // com.ss.android.ugc.tools.repository.internal.downloader.AbstractCukaieDownloader
    public final String LJII(C701120RVj c701120RVj) {
        C701120RVj key = c701120RVj;
        Intrinsics.checkNotNullParameter(key, "key");
        return key.LIZ.getEffectId();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1357810lKS(InterfaceC1357800lKR actualDownloader, int i) {
        super(i);
        Intrinsics.checkNotNullParameter(actualDownloader, "actualDownloader");
        this.LJII = actualDownloader;
    }

    @Override // com.ss.android.ugc.tools.repository.internal.downloader.AbstractCukaieDownloader
    public final void LJ(Object key, C1358060lKr callback) {
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(callback, "callback");
        this.LJII.LIZIZ(key, callback);
    }

    @Override // com.ss.android.ugc.tools.repository.internal.downloader.AbstractCukaieDownloader
    public final void LJI(Object key, String position) {
        Intrinsics.checkNotNullParameter(position, "position");
        Intrinsics.checkNotNullParameter(key, "key");
    }

    @Override // com.ss.android.ugc.aweme.sticker.repository.api.IStickerDownloader
    public final boolean LIZ(Effect effect, boolean z, boolean z2) {
        Intrinsics.checkNotNullParameter(effect, "effect");
        return this.LJII.LIZ(effect, z, z2);
    }
}
