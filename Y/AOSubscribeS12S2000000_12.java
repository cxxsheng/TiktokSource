package Y;

import X.C1748690vUu;
import X.C19586211dJ;
import X.C1FMJ;
import X.C445990HUc;
import X.C503920Jil;
import X.C504250JjI;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.im.platform.PlatformAbility;
import com.ss.android.socialbase.downloader.exception.BaseException;
import com.ss.android.socialbase.downloader.model.DownloadInfo;
import com.ss.android.ugc.aweme.im.business.sharemergepage.util.ShareMergeDownloader;
import com.ss.android.ugc.aweme.im.sdk.chat.model.MergeMsgInfo;
import com.ss.android.ugc.aweme.utils.GsonUtil;
import com.ss.android.ugc.aweme.video.local.LocalVideoPlayerManager;
import io.reactivex.ObservableEmitter;
import io.reactivex.ObservableOnSubscribe;
import java.io.File;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes5.dex */
public class AOSubscribeS12S2000000_12 implements ObservableOnSubscribe {
    public final int $t;
    public String s0;
    public String s1;

    @Override // io.reactivex.ObservableOnSubscribe
    public final void subscribe(ObservableEmitter<String> observableEmitter) throws Exception {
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
        }
    }

    public static final void subscribe$0(AOSubscribeS12S2000000_12 aOSubscribeS12S2000000_12, final ObservableEmitter it) {
        Intrinsics.checkNotNullParameter(it, "it");
        if (TextUtils.isEmpty(aOSubscribeS12S2000000_12.s0)) {
            it.onNext("");
            it.onComplete();
        } else if (!LocalVideoPlayerManager.LIZLLL().LJIIJJI(aOSubscribeS12S2000000_12.s0, aOSubscribeS12S2000000_12.s1, new C1FMJ() { // from class: X.0Jew
            @Override // X.C1FMJ
            public final void onFailed() {
                it.onNext("");
                it.onComplete();
            }

            @Override // X.C1FMJ
            public final void onSuccess(String str) {
                if (new File(str).exists()) {
                    ObservableEmitter<String> observableEmitter = it;
                    Intrinsics.checkNotNull(str);
                    observableEmitter.onNext(str);
                } else {
                    it.onNext("");
                }
                it.onComplete();
            }
        })) {
            it.onNext("");
            it.onComplete();
        }
    }

    public static final void subscribe$1(AOSubscribeS12S2000000_12 aOSubscribeS12S2000000_12, ObservableEmitter it) throws Exception {
        Intrinsics.checkNotNullParameter(it, "it");
        try {
            ShareMergeDownloader shareMergeDownloader = ShareMergeDownloader.LIZ;
            String str = aOSubscribeS12S2000000_12.s0;
            shareMergeDownloader.getClass();
            File fileLIZ = ShareMergeDownloader.LIZ(str);
            if (fileLIZ.exists()) {
                String strLIZ = C445990HUc.LIZ(ShareMergeDownloader.LIZ(aOSubscribeS12S2000000_12.s0), aOSubscribeS12S2000000_12.s1);
                if (strLIZ != null) {
                    C503920Jil c503920Jil = (C503920Jil) GsonUtil.fromJson(strLIZ, C503920Jil.class);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_delete(fileLIZ);
                    List<MergeMsgInfo> listLIZ = c503920Jil.LIZ();
                    if (listLIZ != null && C1748690vUu.LIZIZ(listLIZ)) {
                        it.onNext(listLIZ);
                        it.onComplete();
                        return;
                    } else {
                        it.onNext(CollectionsKt__CollectionsKt.emptyList());
                        return;
                    }
                }
                throw new Exception("no file");
            }
            throw new Exception("not find local file");
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.bu.sharemergepage.uti.ShareMergeDownloader$CheckLocalFile$start$1", "sub1", "java/lang/Exception", ProfileManager.VERSION);
            it.onError(e);
        }
    }

    public static final void subscribe$2(AOSubscribeS12S2000000_12 aOSubscribeS12S2000000_12, final ObservableEmitter it) {
        Intrinsics.checkNotNullParameter(it, "it");
        ShareMergeDownloader shareMergeDownloader = ShareMergeDownloader.LIZ;
        String str = aOSubscribeS12S2000000_12.s0;
        shareMergeDownloader.getClass();
        File fileLIZ = ShareMergeDownloader.LIZ(str);
        C19586211dJ c19586211dJLIZIZ = PlatformAbility.LIZIZ.getDownload().LIZIZ(aOSubscribeS12S2000000_12.s1);
        c19586211dJLIZIZ.LIZIZ.name(fileLIZ.getName());
        c19586211dJLIZIZ.LIZIZ.savePath(fileLIZ.getParent());
        c19586211dJLIZIZ.LIZIZ.monitorScene("im_share_merge_copy_from_im");
        c19586211dJLIZIZ.LIZIZ.subThreadListener(new C504250JjI() { // from class: X.0JjC
            @Override // X.C504250JjI, com.ss.android.socialbase.downloader.depend.IDownloadListener
            public final void onSuccessed(DownloadInfo downloadInfo) {
                super.onSuccessed(downloadInfo);
                it.onNext(0);
            }

            @Override // X.C504250JjI, com.ss.android.socialbase.downloader.depend.IDownloadListener
            public final void onFailed(DownloadInfo downloadInfo, BaseException baseException) {
                super.onFailed(downloadInfo, baseException);
                ObservableEmitter<Integer> observableEmitter = it;
                Throwable exc = baseException;
                if (baseException == null) {
                    exc = new Exception("download failed");
                }
                observableEmitter.onError(exc);
            }
        });
        c19586211dJLIZIZ.LJIILLIIL();
    }

    public AOSubscribeS12S2000000_12(String str, String str2, int i) {
        this.$t = i;
        this.s0 = str;
        this.s1 = str2;
    }
}
