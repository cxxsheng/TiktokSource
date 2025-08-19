package X;

import android.content.Context;
import com.bytedance.bpea.cert.token.TokenCert;
import com.bytedance.bpea.entry.api.appjump.AppJumpEntry;
import com.ss.android.socialbase.appdownloader.AppDownloader;
import com.ss.android.socialbase.appdownloader.AppTaskBuilder;
import com.ss.android.socialbase.downloader.constants.DownloadConstants;
import com.ss.android.socialbase.downloader.depend.AbsDownloadListener;
import com.ss.android.socialbase.downloader.downloader.Downloader;
import com.ss.android.socialbase.downloader.exception.BaseException;
import com.ss.android.socialbase.downloader.model.DownloadInfo;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.diversion.DiversionAppService;
import com.ss.android.ugc.aweme.diversion.ReportShortChainHelper;
import kotlin.jvm.internal.ALambdaS169S1100000_44;
import kotlin.jvm.internal.ALambdaS95S1000000_44;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.19NU, reason: invalid class name */
/* loaded from: classes40.dex */
public final class C19NU implements C05DI {
    public final /* synthetic */ DiversionAppService LIZ;
    public final /* synthetic */ C19NX LIZIZ;
    public final /* synthetic */ boolean LIZJ;
    public final /* synthetic */ Context LIZLLL;

    @Override // X.C05DI
    public final void onDismiss() {
        this.LIZ.LIZJ = false;
        C05DI c05di = this.LIZIZ.LJIIJJI;
        if (c05di != null) {
            c05di.onDismiss();
        }
    }

    @Override // X.C05DI
    public final void LIZIZ() {
        this.LIZ.LIZJ = false;
        C05DI c05di = this.LIZIZ.LJIIJJI;
        if (c05di != null) {
            c05di.LIZIZ();
        }
        C19NJ c19nj = this.LIZIZ.LJIIJ;
        boolean z = this.LIZJ;
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        Intrinsics.checkNotNullExpressionValue(eventMapBuilderNewBuilder, "newBuilder(...)");
        C19NO.LIZ(eventMapBuilderNewBuilder, c19nj, z);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("kuaduan_cancel_click", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.diversion.DiversionEventReportHelper", "com.ss.android.ugc.aweme.diversion.DiversionEventReportHelper", "mobDialogClickCancel", "(Lcom/ss/android/ugc/aweme/diversion/model/DiversionEnterParams;Z)V", "0");
    }

    @Override // X.C05DI
    public final void onShow() {
        this.LIZ.LIZJ = true;
        C05DI c05di = this.LIZIZ.LJIIJJI;
        if (c05di != null) {
            c05di.onShow();
        }
        C19NJ c19nj = this.LIZIZ.LJIIJ;
        boolean z = this.LIZJ;
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        Intrinsics.checkNotNullExpressionValue(eventMapBuilderNewBuilder, "newBuilder(...)");
        C19NO.LIZ(eventMapBuilderNewBuilder, c19nj, z);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("kuaduan_window_show", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.diversion.DiversionEventReportHelper", "com.ss.android.ugc.aweme.diversion.DiversionEventReportHelper", "mobDialogShow", "(Lcom/ss/android/ugc/aweme/diversion/model/DiversionEnterParams;Z)V", "0");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v9, types: [X.19NY] */
    @Override // X.C05DI
    public final void LIZ() {
        C19NX c19nx = this.LIZIZ;
        if (c19nx.LJII || this.LIZJ) {
            ReportShortChainHelper.LIZIZ(ReportShortChainHelper.LIZ(c19nx), c19nx.LJIILIIL);
        }
        if (this.LIZJ) {
            TokenCert tokenCert = new TokenCert(this.LIZIZ.LIZIZ);
            String url = this.LIZIZ.LIZJ;
            Intrinsics.checkNotNullParameter(url, "url");
            AppJumpEntry.checkStartActivityAuth(tokenCert, null, new ALambdaS95S1000000_44(url, 3));
        } else {
            final DiversionAppService diversionAppService = this.LIZ;
            final Context context = this.LIZLLL;
            final C19NX c19nx2 = this.LIZIZ;
            diversionAppService.getClass();
            String packageName = c19nx2.LIZ;
            TokenCert tokenCert2 = new TokenCert(c19nx2.LIZIZ);
            if (c19nx2.LJII) {
                Intrinsics.checkNotNullParameter(context, "context");
                Intrinsics.checkNotNullParameter(packageName, "packageName");
                AppJumpEntry.checkStartActivityAuth(tokenCert2, null, new ALambdaS169S1100000_44(context, packageName, 0));
            } else {
                final InterfaceC21570519Nc interfaceC21570519Nc = c19nx2.LJIIIZ;
                String downloadUrl = ReportShortChainHelper.LIZ(c19nx2);
                diversionAppService.LIZIZ = true;
                final long jCurrentTimeMillis = System.currentTimeMillis();
                AbsDownloadListener absDownloadListener = new AbsDownloadListener() { // from class: X.19NV
                    @Override // com.ss.android.socialbase.downloader.depend.AbsDownloadListener, com.ss.android.socialbase.downloader.depend.IDownloadListener
                    public final void onCanceled(DownloadInfo downloadInfo) {
                        super.onCanceled(downloadInfo);
                        diversionAppService.LIZIZ = false;
                        InterfaceC21570519Nc interfaceC21570519Nc2 = interfaceC21570519Nc;
                        if (interfaceC21570519Nc2 != null) {
                            interfaceC21570519Nc2.onCanceled();
                        }
                    }

                    @Override // com.ss.android.socialbase.downloader.depend.AbsDownloadListener, com.ss.android.socialbase.downloader.depend.IDownloadListener
                    public final void onPause(DownloadInfo downloadInfo) {
                        Integer numValueOf;
                        super.onPause(downloadInfo);
                        InterfaceC21570519Nc interfaceC21570519Nc2 = interfaceC21570519Nc;
                        if (interfaceC21570519Nc2 != null) {
                            if (downloadInfo != null) {
                                numValueOf = Integer.valueOf(downloadInfo.getDownloadProcess());
                            } else {
                                numValueOf = null;
                            }
                            interfaceC21570519Nc2.LIZLLL(numValueOf);
                        }
                    }

                    @Override // com.ss.android.socialbase.downloader.depend.AbsDownloadListener, com.ss.android.socialbase.downloader.depend.IDownloadListener
                    public final void onProgress(DownloadInfo downloadInfo) {
                        Integer numValueOf;
                        super.onProgress(downloadInfo);
                        InterfaceC21570519Nc interfaceC21570519Nc2 = interfaceC21570519Nc;
                        if (interfaceC21570519Nc2 != null) {
                            if (downloadInfo != null) {
                                numValueOf = Integer.valueOf(downloadInfo.getDownloadProcess());
                            } else {
                                numValueOf = null;
                            }
                            interfaceC21570519Nc2.LIZ(numValueOf);
                        }
                    }

                    @Override // com.ss.android.socialbase.downloader.depend.AbsDownloadListener, com.ss.android.socialbase.downloader.depend.IDownloadListener
                    public final void onStart(DownloadInfo downloadInfo) {
                        Integer numValueOf;
                        super.onStart(downloadInfo);
                        InterfaceC21570519Nc interfaceC21570519Nc2 = interfaceC21570519Nc;
                        String str = null;
                        if (interfaceC21570519Nc2 != null) {
                            if (downloadInfo != null) {
                                numValueOf = Integer.valueOf(downloadInfo.getDownloadProcess());
                            } else {
                                numValueOf = null;
                            }
                            interfaceC21570519Nc2.LIZJ(numValueOf);
                        }
                        C19NJ c19nj = c19nx2.LJIIJ;
                        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
                        if (c19nj != null) {
                            str = c19nj.LIZJ;
                        }
                        eventMapBuilderNewBuilder.appendParam("app", str);
                        C19NO.LIZIZ(eventMapBuilderNewBuilder, c19nj);
                        TrackerAttributionWrapper.mobClickHelperOnEventV3("download_bar_show", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.diversion.DiversionEventReportHelper", "com.ss.android.ugc.aweme.diversion.DiversionEventReportHelper", "mobProgressViewShow", "(Lcom/ss/android/ugc/aweme/diversion/model/DiversionEnterParams;)V", "0");
                    }

                    @Override // com.ss.android.socialbase.downloader.depend.AbsDownloadListener, com.ss.android.socialbase.downloader.depend.IDownloadListener
                    public final void onSuccessed(DownloadInfo downloadInfo) {
                        super.onSuccessed(downloadInfo);
                        diversionAppService.LIZIZ = false;
                        C19NO.LIZJ(c19nx2.LJIIJ, Long.valueOf(System.currentTimeMillis() - jCurrentTimeMillis), null, null, 12);
                        InterfaceC21570519Nc interfaceC21570519Nc2 = interfaceC21570519Nc;
                        if (interfaceC21570519Nc2 != null) {
                            interfaceC21570519Nc2.onRemove();
                        }
                    }

                    @Override // com.ss.android.socialbase.downloader.depend.AbsDownloadListener, com.ss.android.socialbase.downloader.depend.IDownloadListener
                    public final void onFailed(DownloadInfo downloadInfo, BaseException baseException) {
                        Integer numValueOf;
                        String errorMessage;
                        super.onFailed(downloadInfo, baseException);
                        C19NJ c19nj = c19nx2.LJIIJ;
                        if (baseException != null) {
                            numValueOf = Integer.valueOf(baseException.getErrorCode());
                            errorMessage = baseException.getErrorMessage();
                        } else {
                            numValueOf = null;
                            errorMessage = null;
                        }
                        C19NO.LIZJ(c19nj, null, numValueOf, errorMessage, 2);
                        diversionAppService.LIZIZ = false;
                        InterfaceC21570519Nc interfaceC21570519Nc2 = interfaceC21570519Nc;
                        if (interfaceC21570519Nc2 != null) {
                            interfaceC21570519Nc2.onRemove();
                        }
                    }
                };
                Intrinsics.checkNotNullParameter(context, "context");
                Intrinsics.checkNotNullParameter(packageName, "packageName");
                Intrinsics.checkNotNullParameter(downloadUrl, "downloadUrl");
                AppTaskBuilder appTaskBuilder = new AppTaskBuilder(context, downloadUrl, tokenCert2);
                appTaskBuilder.showNotification(true);
                appTaskBuilder.mainThreadListener(absDownloadListener);
                appTaskBuilder.packageName(packageName);
                appTaskBuilder.mimeType(DownloadConstants.MIME_APK);
                final int iAddDownloadTask = AppDownloader.getInstance().addDownloadTask(appTaskBuilder);
                if (interfaceC21570519Nc != 0) {
                    interfaceC21570519Nc.LIZIZ(new InterfaceC1455705g8() { // from class: X.19NY
                        @Override // X.InterfaceC1455705g8
                        public final void cancel() {
                            String str;
                            C19NJ c19nj = c19nx2.LJIIJ;
                            EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
                            if (c19nj != null) {
                                str = c19nj.LIZJ;
                            } else {
                                str = null;
                            }
                            eventMapBuilderNewBuilder.appendParam("app", str);
                            C19NO.LIZIZ(eventMapBuilderNewBuilder, c19nj);
                            TrackerAttributionWrapper.mobClickHelperOnEventV3("download_cancel_click", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.diversion.DiversionEventReportHelper", "com.ss.android.ugc.aweme.diversion.DiversionEventReportHelper", "mobClickCancelDownload", "(Lcom/ss/android/ugc/aweme/diversion/model/DiversionEnterParams;)V", "0");
                            Downloader.getInstance(context).cancel(iAddDownloadTask);
                        }

                        @Override // X.InterfaceC1455705g8
                        public final void LIZ() {
                            String str;
                            Downloader downloader = Downloader.getInstance(context);
                            if (downloader.isDownloading(iAddDownloadTask)) {
                                downloader.pause(iAddDownloadTask);
                                C19NJ c19nj = c19nx2.LJIIJ;
                                EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
                                if (c19nj != null) {
                                    str = c19nj.LIZJ;
                                } else {
                                    str = null;
                                }
                                eventMapBuilderNewBuilder.appendParam("app", str);
                                C19NO.LIZIZ(eventMapBuilderNewBuilder, c19nj);
                                TrackerAttributionWrapper.mobClickHelperOnEventV3("download_pause_click", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.diversion.DiversionEventReportHelper", "com.ss.android.ugc.aweme.diversion.DiversionEventReportHelper", "mobClickPauseDownload", "(Lcom/ss/android/ugc/aweme/diversion/model/DiversionEnterParams;)V", "0");
                                return;
                            }
                            downloader.resume(iAddDownloadTask);
                        }
                    });
                }
            }
        }
        this.LIZ.LIZJ = false;
        C05DI c05di = this.LIZIZ.LJIIJJI;
        if (c05di != null) {
            c05di.LIZ();
        }
        C19NJ c19nj = this.LIZIZ.LJIIJ;
        boolean z = this.LIZJ;
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        Intrinsics.checkNotNullExpressionValue(eventMapBuilderNewBuilder, "newBuilder(...)");
        C19NO.LIZ(eventMapBuilderNewBuilder, c19nj, z);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("kuaduan_open_click", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.diversion.DiversionEventReportHelper", "com.ss.android.ugc.aweme.diversion.DiversionEventReportHelper", "mobDialogClickOpen", "(Lcom/ss/android/ugc/aweme/diversion/model/DiversionEnterParams;Z)V", "0");
    }

    public C19NU(DiversionAppService diversionAppService, C19NX c19nx, boolean z, Context context) {
        this.LIZ = diversionAppService;
        this.LIZIZ = c19nx;
        this.LIZJ = z;
        this.LIZLLL = context;
    }
}
