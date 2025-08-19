package X;

import com.ss.android.ugc.aweme.sticker.download.DownloadStickerAndHintIconCombiner;
import com.ss.android.ugc.aweme.sticker.repository.api.IStickerDownloader;
import com.ss.android.ugc.aweme.sticker.repository.internals.downloader.StickerDownloaderExtensionKt;
import com.ss.android.ugc.aweme.sticker.utils.StickerTools;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import io.reactivex.disposables.CompositeDisposable;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Gpe, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C431750Gpe implements C0RVJ {
    public final IStickerDownloader a;
    public final C0RWK b;
    public final C0G77 c;
    public final InterfaceC431800Gpj d;
    public final Function0<CompositeDisposable> e;

    @Override // X.C0RVJ
    public final void LJIILIIL(C701120RVj request, C0RVP c0rvp) {
        Intrinsics.checkNotNullParameter(request, "request");
    }

    @Override // X.C0RVJ
    public final void LJJI(C701120RVj request, C0RVP c0rvp) {
        Intrinsics.checkNotNullParameter(request, "request");
    }

    @Override // X.C0RVJ
    public final void LJIL(C701120RVj key, C0RVP c0rvp) {
        Integer numValueOf;
        Intrinsics.checkNotNullParameter(key, "key");
        Effect effect = key.LIZ;
        boolean zLIZ = this.b.LIZ(effect);
        if (c0rvp != null) {
            this.c.LJIIL.invoke(effect);
            C700680RTr c700680RTr = key.LIZJ;
            if (c700680RTr != null) {
                numValueOf = Integer.valueOf(c700680RTr.LIZIZ);
            } else {
                numValueOf = null;
            }
            C431760Gpf c431760Gpf = new C431760Gpf(zLIZ ? 1 : 0, numValueOf, c0rvp, this.d, this.c.LJIILIIL);
            DownloadStickerAndHintIconCombiner downloadStickerAndHintIconCombiner = new DownloadStickerAndHintIconCombiner(zLIZ, this.a, key.LIZJ, this.c.LJIIIIZZ, false, -1, -1);
            downloadStickerAndHintIconCombiner.setCheckHintIconOnMain(this.c.LJIIJ);
            downloadStickerAndHintIconCombiner.setOptiCheckHintIcon(this.c.LJIIJJI);
            CompositeDisposable compositeDisposableLIZIZ = downloadStickerAndHintIconCombiner.LIZIZ(effect, c431760Gpf);
            if (compositeDisposableLIZIZ != null) {
                this.e.invoke().add(compositeDisposableLIZIZ);
                return;
            }
            return;
        }
        if (zLIZ && StickerTools.LIZ.isDownLoadIgnored(effect, zLIZ, this.a, false) && C431770Gpg.LIZIZ(effect)) {
            return;
        }
        StickerDownloaderExtensionKt.LIZ(this.a, effect, key.LIZIZ, false, key.LIZJ);
    }

    public C431750Gpe(C1357810lKS downloader, C0RWK fileService, C0G77 configure, C420600GUl c420600GUl, Function0 disposableProvider) {
        Intrinsics.checkNotNullParameter(downloader, "downloader");
        Intrinsics.checkNotNullParameter(fileService, "fileService");
        Intrinsics.checkNotNullParameter(configure, "configure");
        Intrinsics.checkNotNullParameter(disposableProvider, "disposableProvider");
        this.a = downloader;
        this.b = fileService;
        this.c = configure;
        this.d = c420600GUl;
        this.e = disposableProvider;
    }
}
