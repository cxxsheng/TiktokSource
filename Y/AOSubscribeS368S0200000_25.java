package Y;

import X.C1139670fec;
import X.C1139830fes;
import android.app.Dialog;
import android.content.Context;
import android.text.TextUtils;
import com.bytedance.common.utility.DigestUtils;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.agilelogger.ALog;
import com.ss.android.socialbase.downloader.depend.AbsDownloadListener;
import com.ss.android.socialbase.downloader.downloader.BaseDownloader;
import com.ss.android.socialbase.downloader.downloader.Downloader;
import com.ss.android.socialbase.downloader.exception.BaseException;
import com.ss.android.socialbase.downloader.model.DownloadInfo;
import com.ss.android.socialbase.downloader.model.DownloadTask;
import com.ss.android.ugc.aweme.lottie.LottieFileManager;
import com.ss.android.ugc.aweme.utils.FileUtils;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import io.reactivex.ObservableEmitter;
import io.reactivex.ObservableOnSubscribe;
import java.io.File;
import java.util.LinkedHashSet;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes19.dex */
public class AOSubscribeS368S0200000_25 implements ObservableOnSubscribe {
    public final int $t;
    public Object l0;
    public Object l1;

    @Override // io.reactivex.ObservableOnSubscribe
    public final void subscribe(ObservableEmitter<Dialog> observableEmitter) throws Throwable {
        switch (this.$t) {
            case 0:
                subscribe$0(this, observableEmitter);
                break;
            case 1:
                subscribe$1(this, observableEmitter);
                break;
            case 2:
                subscribe$2(this, observableEmitter);
                break;
            case 3:
                subscribe$3(this, observableEmitter);
                break;
        }
    }

    public static final void subscribe$1(AOSubscribeS368S0200000_25 aOSubscribeS368S0200000_25, final ObservableEmitter it) {
        Intrinsics.checkNotNullParameter(it, "it");
        FileUtils.LIZJ(((LottieFileManager) aOSubscribeS368S0200000_25.l0).LJI(), false);
        DownloadTask downloadTaskWith = BaseDownloader.with((Context) aOSubscribeS368S0200000_25.l1);
        downloadTaskWith.url(((LottieFileManager) aOSubscribeS368S0200000_25.l0).LIZIZ);
        downloadTaskWith.savePath(C1139670fec.LIZ(((LottieFileManager) aOSubscribeS368S0200000_25.l0).LIZ));
        downloadTaskWith.name(((LottieFileManager) aOSubscribeS368S0200000_25.l0).LJ(true));
        downloadTaskWith.monitorScene("lottie_file_manager_4");
        final LottieFileManager lottieFileManager = (LottieFileManager) aOSubscribeS368S0200000_25.l0;
        final Context context = (Context) aOSubscribeS368S0200000_25.l1;
        downloadTaskWith.subThreadListener(new AbsDownloadListener() { // from class: X.0fea
            @Override // com.ss.android.socialbase.downloader.depend.AbsDownloadListener, com.ss.android.socialbase.downloader.depend.IDownloadListener
            public final void onPrepare(DownloadInfo downloadInfo) {
                Integer numValueOf;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("downloadFile onPrepare, id=");
                if (downloadInfo != null) {
                    numValueOf = Integer.valueOf(downloadInfo.getId());
                } else {
                    numValueOf = null;
                }
                sb.append(numValueOf);
                sb.append(", isMainThread=");
                lottieFileManager.getClass();
                sb.append(LottieFileManager.LJIIIIZZ());
                ALog.i("LottieFileManager", StringBuilderCache.release(sb));
                super.onPrepare(downloadInfo);
            }

            @Override // com.ss.android.socialbase.downloader.depend.AbsDownloadListener, com.ss.android.socialbase.downloader.depend.IDownloadListener
            public final void onSuccessed(final DownloadInfo downloadInfo) {
                Integer numValueOf;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("downloadFile onSuccessed, id=");
                if (downloadInfo != null) {
                    numValueOf = Integer.valueOf(downloadInfo.getId());
                } else {
                    numValueOf = null;
                }
                sb.append(numValueOf);
                sb.append(", isMainThread=");
                lottieFileManager.getClass();
                sb.append(LottieFileManager.LJIIIIZZ());
                ALog.i("LottieFileManager", StringBuilderCache.release(sb));
                LottieFileManager lottieFileManager2 = lottieFileManager;
                final Context context2 = context;
                Runnable runnable = new Runnable() { // from class: X.0fIz
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        Integer numValueOf2;
                        DownloadInfo downloadInfo2 = downloadInfo;
                        if (downloadInfo2 != null && (numValueOf2 = Integer.valueOf(downloadInfo2.getId())) != null) {
                            Set<Integer> set = LottieFileManager.LJ.get(Integer.valueOf(context2.hashCode()));
                            if (set != null) {
                                set.remove(numValueOf2);
                            }
                        }
                    }
                };
                lottieFileManager2.getClass();
                LottieFileManager.LJIIL(runnable);
                String strLJII = lottieFileManager.LJII();
                File file = new File(strLJII);
                LottieFileManager lottieFileManager3 = lottieFileManager;
                if (lottieFileManager3.LIZ(file, lottieFileManager3.LIZJ)) {
                    it.onNext(strLJII);
                } else {
                    it.onError(new Exception("lottie file doesn't match md5"));
                }
            }

            @Override // com.ss.android.socialbase.downloader.depend.AbsDownloadListener, com.ss.android.socialbase.downloader.depend.IDownloadListener
            public final void onFailed(final DownloadInfo downloadInfo, BaseException e) {
                Integer numValueOf;
                Intrinsics.checkNotNullParameter(e, "e");
                StringBuilder sb = StringBuilderCache.get();
                sb.append("downloadFile onFailed, id=");
                if (downloadInfo != null) {
                    numValueOf = Integer.valueOf(downloadInfo.getId());
                } else {
                    numValueOf = null;
                }
                sb.append(numValueOf);
                sb.append(", isMainThread=");
                lottieFileManager.getClass();
                sb.append(LottieFileManager.LJIIIIZZ());
                ALog.i("LottieFileManager", StringBuilderCache.release(sb));
                LottieFileManager lottieFileManager2 = lottieFileManager;
                final Context context2 = context;
                Runnable runnable = new Runnable() { // from class: X.0fIy
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        Integer numValueOf2;
                        DownloadInfo downloadInfo2 = downloadInfo;
                        if (downloadInfo2 != null && (numValueOf2 = Integer.valueOf(downloadInfo2.getId())) != null) {
                            Set<Integer> set = LottieFileManager.LJ.get(Integer.valueOf(context2.hashCode()));
                            if (set != null) {
                                set.remove(numValueOf2);
                            }
                        }
                    }
                };
                lottieFileManager2.getClass();
                LottieFileManager.LJIIL(runnable);
                it.onError(e);
            }
        });
        final int iDownload = downloadTaskWith.download();
        LottieFileManager lottieFileManager2 = (LottieFileManager) aOSubscribeS368S0200000_25.l0;
        final Context context2 = (Context) aOSubscribeS368S0200000_25.l1;
        Runnable runnable = new Runnable() { // from class: X.02Hv
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                int iHashCode = context2.hashCode();
                ConcurrentHashMap<Integer, Set<Integer>> concurrentHashMap = LottieFileManager.LJ;
                if (concurrentHashMap.get(Integer.valueOf(iHashCode)) == null) {
                    concurrentHashMap.put(Integer.valueOf(iHashCode), new LinkedHashSet());
                }
                Set<Integer> set = concurrentHashMap.get(Integer.valueOf(iHashCode));
                if (set != null) {
                    set.add(Integer.valueOf(iDownload));
                }
            }
        };
        lottieFileManager2.getClass();
        LottieFileManager.LJIIL(runnable);
    }

    public static final void subscribe$2(AOSubscribeS368S0200000_25 aOSubscribeS368S0200000_25, final ObservableEmitter it) {
        Intrinsics.checkNotNullParameter(it, "it");
        com.ss.android.ugc.aweme.specact.legacy.LottieFileManager.LJIIL(((com.ss.android.ugc.aweme.specact.legacy.LottieFileManager) aOSubscribeS368S0200000_25.l0).LJI());
        FileUtils.LIZJ(((com.ss.android.ugc.aweme.specact.legacy.LottieFileManager) aOSubscribeS368S0200000_25.l0).LJIIIIZZ(), false);
        DownloadTask downloadTaskWith = BaseDownloader.with((Context) aOSubscribeS368S0200000_25.l1);
        downloadTaskWith.url(((com.ss.android.ugc.aweme.specact.legacy.LottieFileManager) aOSubscribeS368S0200000_25.l0).LIZLLL());
        downloadTaskWith.savePath(((com.ss.android.ugc.aweme.specact.legacy.LottieFileManager) aOSubscribeS368S0200000_25.l0).LJI());
        com.ss.android.ugc.aweme.specact.legacy.LottieFileManager lottieFileManager = (com.ss.android.ugc.aweme.specact.legacy.LottieFileManager) aOSubscribeS368S0200000_25.l0;
        lottieFileManager.LIZLLL();
        downloadTaskWith.name(lottieFileManager.LJ(true));
        downloadTaskWith.monitorScene("lottie_file_resource_1");
        final com.ss.android.ugc.aweme.specact.legacy.LottieFileManager lottieFileManager2 = (com.ss.android.ugc.aweme.specact.legacy.LottieFileManager) aOSubscribeS368S0200000_25.l0;
        final Context context = (Context) aOSubscribeS368S0200000_25.l1;
        downloadTaskWith.subThreadListener(new AbsDownloadListener() { // from class: X.0ff0
            @Override // com.ss.android.socialbase.downloader.depend.AbsDownloadListener, com.ss.android.socialbase.downloader.depend.IDownloadListener
            public final void onPause(DownloadInfo downloadInfo) {
                super.onPause(downloadInfo);
                if (downloadInfo != null) {
                    Downloader.getInstance(context).removeSubThreadListener(downloadInfo.getId(), this);
                }
            }

            @Override // com.ss.android.socialbase.downloader.depend.AbsDownloadListener, com.ss.android.socialbase.downloader.depend.IDownloadListener
            public final void onSuccessed(DownloadInfo downloadInfo) {
                String strLJIIIZ = lottieFileManager2.LJIIIZ();
                if (com.ss.android.ugc.aweme.specact.legacy.LottieFileManager.LIZ(new File(strLJIIIZ), lottieFileManager2.LIZLLL)) {
                    it.onNext(strLJIIIZ);
                } else {
                    ObservableEmitter<String> observableEmitter = it;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("FIle in  ");
                    sb.append(lottieFileManager2.LJ);
                    sb.append(" doesnot match md5");
                    observableEmitter.onError(new Exception(StringBuilderCache.release(sb)));
                }
                if (downloadInfo != null) {
                    Downloader.getInstance(context).removeSubThreadListener(downloadInfo.getId(), this);
                }
            }

            @Override // com.ss.android.socialbase.downloader.depend.AbsDownloadListener, com.ss.android.socialbase.downloader.depend.IDownloadListener
            public final void onFailed(DownloadInfo downloadInfo, BaseException e) {
                Intrinsics.checkNotNullParameter(e, "e");
                it.onError(e);
                if (downloadInfo != null) {
                    Downloader.getInstance(context).removeSubThreadListener(downloadInfo.getId(), this);
                }
            }
        });
        downloadTaskWith.download();
    }

    public static final void subscribe$3(AOSubscribeS368S0200000_25 aOSubscribeS368S0200000_25, final ObservableEmitter it) {
        Intrinsics.checkNotNullParameter(it, "it");
        FileUtils.LJIIIZ(((C1139830fes) aOSubscribeS368S0200000_25.l0).LIZ());
        FileUtils.LIZJ(((C1139830fes) aOSubscribeS368S0200000_25.l0).LIZLLL(), false);
        DownloadTask downloadTaskWith = BaseDownloader.with((Context) aOSubscribeS368S0200000_25.l1);
        downloadTaskWith.url(((C1139830fes) aOSubscribeS368S0200000_25.l0).LIZIZ());
        downloadTaskWith.savePath(((C1139830fes) aOSubscribeS368S0200000_25.l0).LIZ());
        downloadTaskWith.monitorScene("ug_campaign_common_lottie_file_manager");
        downloadTaskWith.setCacheLifeTimeMax(1209600L);
        C1139830fes c1139830fes = (C1139830fes) aOSubscribeS368S0200000_25.l0;
        c1139830fes.LIZIZ();
        downloadTaskWith.name(c1139830fes.LIZJ(true));
        final C1139830fes c1139830fes2 = (C1139830fes) aOSubscribeS368S0200000_25.l0;
        downloadTaskWith.subThreadListener(new AbsDownloadListener() { // from class: X.0fet
            @Override // com.ss.android.socialbase.downloader.depend.AbsDownloadListener, com.ss.android.socialbase.downloader.depend.IDownloadListener
            public final void onSuccessed(DownloadInfo downloadInfo) {
                String strLJ = c1139830fes2.LJ();
                File file = new File(strLJ);
                String str = c1139830fes2.LIZLLL;
                if (file.exists() && TextUtils.equals(DigestUtils.md5Hex(file), str)) {
                    it.onNext(strLJ);
                    return;
                }
                ObservableEmitter<String> observableEmitter = it;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("FIle in  ");
                sb.append(c1139830fes2.LJ);
                sb.append(" doesnot match md5");
                observableEmitter.onError(new Exception(StringBuilderCache.release(sb)));
            }

            @Override // com.ss.android.socialbase.downloader.depend.AbsDownloadListener, com.ss.android.socialbase.downloader.depend.IDownloadListener
            public final void onFailed(DownloadInfo downloadInfo, BaseException e) {
                Intrinsics.checkNotNullParameter(e, "e");
                it.onError(e);
            }
        });
        downloadTaskWith.download();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:100:0x023b  */
    /* JADX WARN: Removed duplicated region for block: B:128:0x02ef  */
    /* JADX WARN: Removed duplicated region for block: B:129:0x02ff  */
    /* JADX WARN: Removed duplicated region for block: B:131:0x031a  */
    /* JADX WARN: Removed duplicated region for block: B:134:0x0320  */
    /* JADX WARN: Removed duplicated region for block: B:142:0x038e  */
    /* JADX WARN: Removed duplicated region for block: B:148:0x03c3  */
    /* JADX WARN: Removed duplicated region for block: B:175:0x04ce  */
    /* JADX WARN: Removed duplicated region for block: B:178:0x021a A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:35:0x00f5 A[PHI: r1
      0x00f5: PHI (r1v27 android.view.View) = (r1v8 android.view.View), (r1v29 android.view.View), (r1v29 android.view.View) binds: [B:34:0x00f4, B:46:0x0138, B:48:0x0141] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:39:0x010f A[PHI: r1
      0x010f: PHI (r1v30 android.view.View) = (r1v38 android.view.View), (r1v39 android.view.View) binds: [B:31:0x00ef, B:38:0x010d] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:42:0x011a  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x0136  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x013a  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x0149  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x01aa  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x01b2  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x01c3  */
    /* JADX WARN: Removed duplicated region for block: B:95:0x0222  */
    /* JADX WARN: Type inference failed for: r1v32, types: [T, android.view.View, android.widget.LinearLayout] */
    /* JADX WARN: Type inference failed for: r1v33, types: [T, android.view.View, android.widget.LinearLayout] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void subscribe$0(Y.AOSubscribeS368S0200000_25 r22, io.reactivex.ObservableEmitter r23) throws java.lang.Throwable {
        /*
            Method dump skipped, instructions count: 1233
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: Y.AOSubscribeS368S0200000_25.subscribe$0(Y.AOSubscribeS368S0200000_25, io.reactivex.ObservableEmitter):void");
    }

    public AOSubscribeS368S0200000_25(Object obj, Object obj2, int i) {
        this.$t = i;
        this.l0 = obj;
        this.l1 = obj2;
    }
}
