package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.ktv.download.KtvResourceFetcher;
import com.ss.android.ugc.aweme.music.service.KtvDownloadResponse;
import com.ss.android.ugc.aweme.music.ui.DoubleBallLoadingDialog;
import com.ss.android.ugc.aweme.shortvideo.model.MusicWaveBean;
import com.ss.android.ugc.aweme.shortvideo.util.ToolsLogUtil;
import com.ss.android.ugc.music_legacy.DownloadException;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1DRm, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes44.dex */
public final class C2260111DRm implements InterfaceC20148213ll {
    public final /* synthetic */ KtvResourceFetcher LIZ;

    @Override // X.InterfaceC20148213ll
    public final void onStart() {
    }

    @Override // X.InterfaceC20148213ll
    public final void onCancel() {
        this.LIZ.LJFF();
        C2260041DRf c2260041DRf = this.LIZ.LJIIJ;
        if (c2260041DRf == null) {
            Intrinsics.throwUninitializedPropertyAccessException("downloadListener");
            c2260041DRf = null;
        }
        c2260041DRf.LIZIZ(1, new DownloadException(10003, "download cancel"));
    }

    public C2260111DRm(KtvResourceFetcher ktvResourceFetcher) {
        this.LIZ = ktvResourceFetcher;
    }

    @Override // X.InterfaceC20148213ll
    public final void LIZIZ(DownloadException error) {
        Intrinsics.checkNotNullParameter(error, "error");
        this.LIZ.LJFF();
        C2260041DRf c2260041DRf = this.LIZ.LJIIJ;
        if (c2260041DRf == null) {
            Intrinsics.throwUninitializedPropertyAccessException("downloadListener");
            c2260041DRf = null;
        }
        c2260041DRf.LIZIZ(1, error);
    }

    @Override // X.InterfaceC20148213ll
    public final void onProgress(int i) {
        float f;
        float f2;
        int i2;
        KtvResourceFetcher ktvResourceFetcher = this.LIZ;
        if (ktvResourceFetcher.LJIIIIZZ == null) {
            f = 10;
            f2 = i / 100.0f;
            i2 = 45;
        } else {
            f = 40;
            f2 = i / 100.0f;
            i2 = 30;
        }
        int i3 = (int) (f + (f2 * i2));
        DoubleBallLoadingDialog doubleBallLoadingDialog = ktvResourceFetcher.LJ;
        if (doubleBallLoadingDialog != null) {
            doubleBallLoadingDialog.setProgress(i3);
        }
    }

    @Override // X.InterfaceC20148213ll
    public final void LIZ(String musicFile, MusicWaveBean musicWaveBean) {
        Intrinsics.checkNotNullParameter(musicFile, "musicFile");
        KtvDownloadResponse ktvDownloadResponse = this.LIZ.LJIIIZ;
        if (ktvDownloadResponse == null) {
            Intrinsics.throwUninitializedPropertyAccessException("response");
            ktvDownloadResponse = null;
        }
        ktvDownloadResponse.setOriginalAudioPath(musicFile);
        C2260241DRz c2260241DRz = C2260241DRz.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("fetch originalAudioPath path=");
        sb.append(musicFile);
        ToolsLogUtil.d(c2260241DRz, "KtvResourceFetcher", StringBuilderCache.release(sb));
        final KtvResourceFetcher ktvResourceFetcher = this.LIZ;
        C1DRP c1drp = ktvResourceFetcher.LIZIZ;
        UrlModel urlModel = ktvResourceFetcher.LJI;
        Intrinsics.checkNotNull(urlModel);
        c1drp.LIZJ(urlModel, new InterfaceC20148213ll() { // from class: X.1DRn
            @Override // X.InterfaceC20148213ll
            public final void onStart() {
            }

            @Override // X.InterfaceC20148213ll
            public final void onCancel() {
                ktvResourceFetcher.LJFF();
                C2260041DRf c2260041DRf = ktvResourceFetcher.LJIIJ;
                if (c2260041DRf == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("downloadListener");
                    c2260041DRf = null;
                }
                c2260041DRf.LIZIZ(2, new DownloadException(10003, "download cancel"));
            }

            @Override // X.InterfaceC20148213ll
            public final void LIZIZ(DownloadException error) {
                Intrinsics.checkNotNullParameter(error, "error");
                ktvResourceFetcher.LJFF();
                C2260041DRf c2260041DRf = ktvResourceFetcher.LJIIJ;
                if (c2260041DRf == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("downloadListener");
                    c2260041DRf = null;
                }
                c2260041DRf.LIZIZ(2, error);
            }

            @Override // X.InterfaceC20148213ll
            public final void onProgress(int i) {
                float f;
                float f2;
                int i2;
                KtvResourceFetcher ktvResourceFetcher2 = ktvResourceFetcher;
                if (ktvResourceFetcher2.LJIIIIZZ == null) {
                    f = 55;
                    f2 = i / 100.0f;
                    i2 = 44;
                } else {
                    f = 70;
                    f2 = i / 100.0f;
                    i2 = 29;
                }
                int i3 = (int) (f + (f2 * i2));
                DoubleBallLoadingDialog doubleBallLoadingDialog = ktvResourceFetcher2.LJ;
                if (doubleBallLoadingDialog != null) {
                    doubleBallLoadingDialog.setProgress(i3);
                }
            }

            @Override // X.InterfaceC20148213ll
            public final void LIZ(String musicFile2, MusicWaveBean musicWaveBean2) {
                Intrinsics.checkNotNullParameter(musicFile2, "musicFile");
                KtvDownloadResponse ktvDownloadResponse2 = ktvResourceFetcher.LJIIIZ;
                KtvDownloadResponse ktvDownloadResponse3 = null;
                if (ktvDownloadResponse2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("response");
                    ktvDownloadResponse2 = null;
                }
                ktvDownloadResponse2.setAccompanimentAudioPath(musicFile2);
                C2260241DRz c2260241DRz2 = C2260241DRz.LIZIZ;
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("fetch accompanimentAudio path=");
                sb2.append(musicFile2);
                ToolsLogUtil.d(c2260241DRz2, "KtvResourceFetcher", StringBuilderCache.release(sb2));
                C2260041DRf c2260041DRf = ktvResourceFetcher.LJIIJ;
                if (c2260041DRf == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("downloadListener");
                    c2260041DRf = null;
                }
                KtvDownloadResponse ktvDownloadResponse4 = ktvResourceFetcher.LJIIIZ;
                if (ktvDownloadResponse4 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("response");
                } else {
                    ktvDownloadResponse3 = ktvDownloadResponse4;
                }
                c2260041DRf.LIZ(ktvDownloadResponse3);
                ktvResourceFetcher.LJFF();
            }
        });
    }
}
