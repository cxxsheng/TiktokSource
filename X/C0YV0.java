package X;

import android.view.View;
import com.ss.android.download.api.download.DownloadController;
import com.ss.android.download.api.download.DownloadModel;
import com.ss.android.download.api.download.DownloadStatusChangeListener;
import com.ss.android.download.api.model.DownloadShortInfo;
import com.ss.android.ugc.aweme.ad.container.bottomsheet.SearchAdDownloadButton;
import com.ss.android.ugc.aweme.ad.download.AppDownloadServiceDelegate;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAd;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0YV0, reason: invalid class name */
/* loaded from: classes15.dex */
public final class C0YV0 {
    public final View LIZ;
    public final Aweme LIZIZ;
    public AwemeRawAd LIZJ;
    public String LIZLLL;
    public SearchAdDownloadButton LJ;
    public final C879380YUz LJFF = new DownloadStatusChangeListener() { // from class: X.0YUz
        @Override // com.ss.android.download.api.download.DownloadStatusChangeListener
        public final void onIdle() {
            this.a.getClass();
            SearchAdDownloadButton searchAdDownloadButton = this.a.LJ;
            if (searchAdDownloadButton != null) {
                searchAdDownloadButton.onIdle();
            }
        }

        @Override // com.ss.android.download.api.download.DownloadStatusChangeListener
        public final void onDownloadFailed(DownloadShortInfo shortInfo) {
            Intrinsics.checkNotNullParameter(shortInfo, "shortInfo");
            this.a.getClass();
            SearchAdDownloadButton searchAdDownloadButton = this.a.LJ;
            if (searchAdDownloadButton != null) {
                searchAdDownloadButton.onDownloadFailed(shortInfo);
            }
        }

        @Override // com.ss.android.download.api.download.DownloadStatusChangeListener
        public final void onDownloadFinished(DownloadShortInfo shortInfo) {
            Intrinsics.checkNotNullParameter(shortInfo, "shortInfo");
            this.a.getClass();
            SearchAdDownloadButton searchAdDownloadButton = this.a.LJ;
            if (searchAdDownloadButton != null) {
                searchAdDownloadButton.onDownloadFinished(shortInfo);
            }
        }

        @Override // com.ss.android.download.api.download.DownloadStatusChangeListener
        public final void onInstalled(DownloadShortInfo shortInfo) {
            Intrinsics.checkNotNullParameter(shortInfo, "shortInfo");
            this.a.getClass();
            SearchAdDownloadButton searchAdDownloadButton = this.a.LJ;
            if (searchAdDownloadButton != null) {
                searchAdDownloadButton.onInstalled(shortInfo);
            }
        }

        @Override // com.ss.android.download.api.download.DownloadStatusChangeListener
        public final void onDownloadStart(DownloadModel downloadModel, DownloadController downloadController) {
            Intrinsics.checkNotNullParameter(downloadModel, "downloadModel");
            this.a.getClass();
            SearchAdDownloadButton searchAdDownloadButton = this.a.LJ;
        }

        @Override // com.ss.android.download.api.download.DownloadStatusChangeListener
        public final void onDownloadActive(DownloadShortInfo shortInfo, int i) {
            Intrinsics.checkNotNullParameter(shortInfo, "shortInfo");
            this.a.getClass();
            SearchAdDownloadButton searchAdDownloadButton = this.a.LJ;
            if (searchAdDownloadButton != null) {
                searchAdDownloadButton.onDownloadActive(shortInfo, i);
            }
        }

        @Override // com.ss.android.download.api.download.DownloadStatusChangeListener
        public final void onDownloadPaused(DownloadShortInfo shortInfo, int i) {
            Intrinsics.checkNotNullParameter(shortInfo, "shortInfo");
            this.a.getClass();
            SearchAdDownloadButton searchAdDownloadButton = this.a.LJ;
            if (searchAdDownloadButton != null) {
                searchAdDownloadButton.onDownloadPaused(shortInfo, i);
            }
        }
    };

    public final void LIZ() {
        String str = this.LIZLLL;
        if (str != null && str.length() != 0) {
            AppDownloadServiceDelegate.LJIIL().LJIIJ().unbind(this.LIZLLL, hashCode());
            this.LIZLLL = null;
        }
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [X.0YUz] */
    public C0YV0(View view, Aweme aweme) {
        this.LIZ = view;
        this.LIZIZ = aweme;
    }
}
