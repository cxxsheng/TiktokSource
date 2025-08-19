package Y;

import X.C019B;
import X.C1918400zud;
import X.C20726415wp;
import X.C536020KtR;
import X.InterfaceC20731315xc;
import X.InterfaceC20731415xd;
import X.InterfaceC542450L9c;
import X.InterfaceC542460L9d;
import android.content.Context;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.ies.ugc.aweme.plugin.v2.SPILoadTask;
import com.bytedance.ies.ugc.aweme.plugin.v2.abs.ServiceLoadSuccessCallback;
import com.bytedance.ies.ugc.aweme.plugin.v2.ext.Hive;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ttve.vealgorithm.VEAlgorithm;
import com.ss.android.ttve.vealgorithm.params.VEAlgorithmResult;
import com.ss.android.ttve.vealgorithm.params.VEBorderDetectParam;
import com.ss.android.ttve.vealgorithm.params.VEBorderDetectResult;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.account.service.IAccountUserService;
import com.ss.android.ugc.aweme.feed.model.Video;
import com.ss.android.ugc.aweme.feed.share.DownloadImageAndMusicHelper;
import com.ss.android.ugc.aweme.privacy.service.PrivacyPermissionService;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.services.IExternalService;
import com.ss.android.ugc.aweme.services.external.IABTestService;
import com.ss.android.ugc.aweme.services.external.ui.BlackAreaDetectResultWrapper;
import com.ss.android.ugc.aweme.share.ShareDependServiceImpl;
import com.ss.android.ugc.aweme.shortvideo.edit.model.VideoFileInfo;
import com.ss.android.ugc.aweme.shortvideo.util.ToolsLogUtil;
import com.ss.android.ugc.aweme.social.StoryServiceImpl;
import com.ss.android.ugc.aweme.video.FileHelper;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.vesdk.VESDK;
import io.reactivex.ObservableEmitter;
import io.reactivex.ObservableOnSubscribe;
import java.io.File;
import java.util.concurrent.ExecutorService;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;

/* loaded from: classes5.dex */
public class AOSubscribeS4S1210000_12 implements ObservableOnSubscribe {
    public final int $t;
    public Object l1;
    public Object l2;
    public String s0;
    public boolean z3;

    @Override // io.reactivex.ObservableOnSubscribe
    public final void subscribe(ObservableEmitter<String> observableEmitter) throws NoSuchMethodException, SecurityException {
        switch (this.$t) {
            case 0:
                subscribe$0(this, observableEmitter);
                break;
            case 1:
                subscribe$1(this, observableEmitter);
                break;
        }
    }

    /* JADX WARN: Type inference failed for: r1v3, types: [X.0L9Z] */
    /* JADX WARN: Type inference failed for: r3v2, types: [X.0eac] */
    public static final void subscribe$1(AOSubscribeS4S1210000_12 aOSubscribeS4S1210000_12, final ObservableEmitter emitter) throws NoSuchMethodException, SecurityException {
        Intrinsics.checkNotNullParameter(emitter, "emitter");
        if (aOSubscribeS4S1210000_12.z3 && aOSubscribeS4S1210000_12.s0 != null) {
            IExternalService.Companion.getOrDefault$default(IExternalService.Companion, null, 1, null).storyService().avPerformanceLog(0, "stream-edit-black-detect", "start");
            if (!StoryServiceImpl.LJIIJJI) {
                StoryServiceImpl.LJIIJJI = true;
                VESDK.init(((Context) aOSubscribeS4S1210000_12.l1).getApplicationContext(), new File(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getFilesDir(((Context) aOSubscribeS4S1210000_12.l1).getApplicationContext()), "asve").getAbsolutePath());
            }
            final ?? r3 = new InterfaceC542450L9c() { // from class: X.0eac
                public VEAlgorithm LIZ;

                public final void LIZIZ() {
                    VEAlgorithm vEAlgorithm = this.LIZ;
                    if (vEAlgorithm != null) {
                        vEAlgorithm.start();
                    }
                }

                @Override // X.InterfaceC542450L9c
                public final void destroy() {
                    VEAlgorithm vEAlgorithm = this.LIZ;
                    if (vEAlgorithm != null) {
                        vEAlgorithm.destroy();
                    }
                }

                @Override // X.InterfaceC542450L9c
                public final C542430L9a getResult() {
                    VEAlgorithmResult result;
                    VEBorderDetectResult vEBorderDetectResult;
                    int i;
                    int i2;
                    int i3;
                    int i4;
                    VEAlgorithm vEAlgorithm = this.LIZ;
                    if (vEAlgorithm != null && (result = vEAlgorithm.getResult()) != null && (result instanceof VEBorderDetectResult) && (i = (vEBorderDetectResult = (VEBorderDetectResult) result).x1) != -1 && (i2 = vEBorderDetectResult.y1) != -1 && (i3 = vEBorderDetectResult.x2) != -1 && (i4 = vEBorderDetectResult.y2) != -1) {
                        float f = vEBorderDetectResult.frameWidth;
                        float f2 = (i * 1.0f) / f;
                        float f3 = (i3 * 1.0f) / f;
                        float f4 = vEBorderDetectResult.frameHeight;
                        return new C542430L9a(true, Math.min(f2, 1.0f), Math.min((i2 * 1.0f) / f4, 1.0f), Math.min(f3, 1.0f), Math.min((i4 * 1.0f) / f4, 1.0f), vEBorderDetectResult.frameWidth, vEBorderDetectResult.frameHeight);
                    }
                    return new C542430L9a(0);
                }

                public final void LIZ(String path, final C0L9Z callback) {
                    Intrinsics.checkNotNullParameter(path, "path");
                    Intrinsics.checkNotNullParameter(callback, "callback");
                    VEAlgorithm vEAlgorithm = new VEAlgorithm();
                    VEBorderDetectParam vEBorderDetectParam = new VEBorderDetectParam();
                    vEBorderDetectParam.path = path;
                    vEAlgorithm.init(vEBorderDetectParam);
                    vEAlgorithm.setProcessListener(new InterfaceC1098730eaa() { // from class: X.0L9e
                        @Override // X.InterfaceC1098730eaa
                        public final void LIZ(float f, boolean z) {
                            callback.LIZ(f, z);
                        }
                    });
                    this.LIZ = vEAlgorithm;
                }
            };
            String str = aOSubscribeS4S1210000_12.s0;
            final Ref.BooleanRef booleanRef = (Ref.BooleanRef) aOSubscribeS4S1210000_12.l2;
            r3.LIZ(str, new InterfaceC542460L9d() { // from class: X.0L9Z
                @Override // X.InterfaceC542460L9d
                public final void LIZ(float f, boolean z) {
                    if (!booleanRef.element) {
                        if (f >= 1.0f || z) {
                            IExternalService.Companion.getOrDefault$default(IExternalService.Companion, null, 1, null).storyService().avPerformanceLog(2, "stream-edit-black-detect", "end");
                            booleanRef.element = true;
                            C542430L9a result = r3.getResult();
                            emitter.onNext(new BlackAreaDetectResultWrapper(false, -2.0f, -2.0f, -2.0f, -2.0f, 0, 0).copy(result.LIZ, result.LIZIZ, result.LIZJ, result.LIZLLL, result.LJ, result.LJFF, result.LJI));
                            emitter.onComplete();
                            ExecutorService executorServiceCom_ss_android_ugc_aweme_lancet_ThreadPoolLancet_newSingleThreadExecutor = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThreadPoolLancet_newSingleThreadExecutor();
                            final InterfaceC542450L9c interfaceC542450L9c = r3;
                            executorServiceCom_ss_android_ugc_aweme_lancet_ThreadPoolLancet_newSingleThreadExecutor.submit(new Runnable() { // from class: X.0L9b
                                public CallbackRunnable _d_p;

                                @Override // java.lang.Runnable
                                public final void run() {
                                    interfaceC542450L9c.destroy();
                                }
                            });
                        }
                    }
                }
            });
            r3.LIZIZ();
            return;
        }
        emitter.onNext(new BlackAreaDetectResultWrapper(false, -2.0f, -2.0f, -2.0f, -2.0f, 0, 0));
        emitter.onComplete();
    }

    public static final void subscribe$0(AOSubscribeS4S1210000_12 aOSubscribeS4S1210000_12, final ObservableEmitter it) {
        C1918400zud c1918400zudLJJJZ;
        IABTestService iABTestServiceAbTestService;
        String curUserId;
        Intrinsics.checkNotNullParameter(it, "it");
        C20726415wp c20726415wp = C20726415wp.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("[composeWaterMark] inputPath:");
        sb.append(aOSubscribeS4S1210000_12.s0);
        ToolsLogUtil.i(c20726415wp, StringBuilderCache.release(sb));
        Video video = null;
        if (C019B.LIZ()) {
            String authorUid = ((DownloadImageAndMusicHelper) aOSubscribeS4S1210000_12.l1).LIZIZ.getAuthorUid();
            IAccountUserService iAccountUserServiceUserService = AccountProxyService.userService();
            if (iAccountUserServiceUserService != null) {
                curUserId = iAccountUserServiceUserService.getCurUserId();
            } else {
                curUserId = null;
            }
            if (TextUtils.equals(authorUid, curUserId)) {
                ((DownloadImageAndMusicHelper) aOSubscribeS4S1210000_12.l1).getClass();
                PrivacyPermissionService privacyPermissionService = PrivacyPermissionService.LIZIZ;
                if (!privacyPermissionService.selfWaterMarkSettingExperimentIsEnabled() || !privacyPermissionService.isWaterMarkChecked(null)) {
                    File fileLIZLLL = ((DownloadImageAndMusicHelper) aOSubscribeS4S1210000_12.l1).LIZLLL(aOSubscribeS4S1210000_12.s0);
                    it.onNext(fileLIZLLL.getAbsolutePath());
                    it.onComplete();
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("[composeWaterMark] copyToMediaFile:");
                    sb2.append(fileLIZLLL);
                    ToolsLogUtil.i(c20726415wp, StringBuilderCache.release(sb2));
                    return;
                }
            }
        }
        IExternalService orNull = IExternalService.Companion.getOrNull();
        if (orNull != null && (iABTestServiceAbTestService = orNull.abTestService()) != null && !iABTestServiceAbTestService.enableSaveImageToVideoLocalWaterMask()) {
            it.onNext(((DownloadImageAndMusicHelper) aOSubscribeS4S1210000_12.l1).LIZLLL(aOSubscribeS4S1210000_12.s0).getAbsolutePath());
            it.onComplete();
            ToolsLogUtil.i(c20726415wp, "[composeWaterMark] disableSaveImageToVideoLocalWaterMask");
            return;
        }
        StringBuilder sb3 = StringBuilderCache.get();
        String str = InterfaceC20731415xd.LJFF;
        sb3.append(str);
        sb3.append(((DownloadImageAndMusicHelper) aOSubscribeS4S1210000_12.l1).LJI);
        sb3.append(".mp4");
        String strRelease = StringBuilderCache.release(sb3);
        if (!FileHelper.LIZ(strRelease)) {
            FileHelper.LIZJ(str, false);
        }
        final Function1 function1 = (Function1) aOSubscribeS4S1210000_12.l2;
        final DownloadImageAndMusicHelper downloadImageAndMusicHelper = (DownloadImageAndMusicHelper) aOSubscribeS4S1210000_12.l1;
        InterfaceC20731315xc interfaceC20731315xc = new InterfaceC20731315xc() { // from class: X.0KtL
            @Override // X.InterfaceC20731315xc
            public final void onProgress(int i) {
                function1.invoke(Float.valueOf((i / 2.0f) + 50.0f));
            }

            @Override // X.InterfaceC20731315xc
            public final void onError(int i) {
                C20726415wp c20726415wp2 = C20726415wp.LIZIZ;
                StringBuilder sb4 = StringBuilderCache.get();
                sb4.append("[composeWaterMark] onError errorCode:");
                sb4.append(i);
                ToolsLogUtil.i(c20726415wp2, StringBuilderCache.release(sb4));
                it.onNext("");
                it.onComplete();
            }

            @Override // X.InterfaceC20731315xc
            public final void onSuccess(String path) {
                String absolutePath;
                Intrinsics.checkNotNullParameter(path, "path");
                C20726415wp c20726415wp2 = C20726415wp.LIZIZ;
                StringBuilder sb4 = StringBuilderCache.get();
                sb4.append("[composeWaterMark] onSuccess canceled:");
                sb4.append(downloadImageAndMusicHelper.LJIIIIZZ);
                ToolsLogUtil.i(c20726415wp2, StringBuilderCache.release(sb4));
                DownloadImageAndMusicHelper downloadImageAndMusicHelper2 = downloadImageAndMusicHelper;
                String str2 = "";
                if (downloadImageAndMusicHelper2.LJIIIIZZ) {
                    it.onNext("");
                    it.onComplete();
                    return;
                }
                File fileLIZLLL2 = downloadImageAndMusicHelper2.LIZLLL(path);
                StringBuilder sb5 = StringBuilderCache.get();
                sb5.append("[composeWaterMark] onSuccess targetFile:");
                sb5.append(fileLIZLLL2);
                ToolsLogUtil.i(c20726415wp2, StringBuilderCache.release(sb5));
                ObservableEmitter<String> observableEmitter = it;
                if (fileLIZLLL2 != null && (absolutePath = fileLIZLLL2.getAbsolutePath()) != null) {
                    str2 = absolutePath;
                }
                observableEmitter.onNext(str2);
                it.onComplete();
            }
        };
        final C536020KtR c536020KtR = new C536020KtR();
        c536020KtR.LIZ = aOSubscribeS4S1210000_12.s0;
        c536020KtR.LIZIZ = strRelease;
        User author = downloadImageAndMusicHelper.LIZIZ.getAuthor();
        if (author != null) {
            c1918400zudLJJJZ = ShareDependServiceImpl.LJJLIIIJ().LJJJZ(author);
        } else {
            c1918400zudLJJJZ = null;
        }
        if (aOSubscribeS4S1210000_12.z3) {
            Video video2 = ((DownloadImageAndMusicHelper) aOSubscribeS4S1210000_12.l1).LIZIZ.getVideo();
            if (video2 != null) {
                DownloadImageAndMusicHelper downloadImageAndMusicHelper2 = (DownloadImageAndMusicHelper) aOSubscribeS4S1210000_12.l1;
                boolean z = aOSubscribeS4S1210000_12.z3;
                downloadImageAndMusicHelper2.getClass();
                video = DownloadImageAndMusicHelper.LJFF(video2, z);
            }
        } else {
            video = ((DownloadImageAndMusicHelper) aOSubscribeS4S1210000_12.l1).LIZIZ.getVideo();
        }
        c536020KtR.LIZJ = c1918400zudLJJJZ;
        c536020KtR.LIZLLL = video;
        c536020KtR.LJ = true;
        c536020KtR.LJFF = false;
        c536020KtR.LJI = interfaceC20731315xc;
        c536020KtR.LJII = false;
        SPILoadTask sPILoadTaskLoadService = Hive.INSTANCE.loadService(IExternalService.class);
        final DownloadImageAndMusicHelper downloadImageAndMusicHelper3 = (DownloadImageAndMusicHelper) aOSubscribeS4S1210000_12.l1;
        final String str2 = aOSubscribeS4S1210000_12.s0;
        final boolean z2 = aOSubscribeS4S1210000_12.z3;
        sPILoadTaskLoadService.addOnSuccess(new ServiceLoadSuccessCallback() { // from class: X.0KtQ
            @Override // com.bytedance.ies.ugc.aweme.plugin.v2.abs.ServiceLoadSuccessCallback
            public final void onSuccess(Object obj, String str3) {
                VideoFileInfo videoFileInfo;
                Video videoLJFF;
                IExternalService iExternalService = (IExternalService) obj;
                if (C21629519e6.LJJJJZI(downloadImageAndMusicHelper3.LIZIZ) && (videoFileInfo = iExternalService.infoService().getVideoFileInfo(str2)) != null && (videoFileInfo.getWidth() != c536020KtR.LIZLLL.getWidth() || videoFileInfo.getHeight() != c536020KtR.LIZLLL.getHeight())) {
                    C536020KtR c536020KtR2 = c536020KtR;
                    Video video3 = c536020KtR2.LIZLLL;
                    if (video3 != null) {
                        DownloadImageAndMusicHelper downloadImageAndMusicHelper4 = downloadImageAndMusicHelper3;
                        boolean z3 = z2;
                        downloadImageAndMusicHelper4.getClass();
                        videoLJFF = DownloadImageAndMusicHelper.LJFF(video3, z3);
                        videoLJFF.setWidth(videoFileInfo.getWidth());
                        videoLJFF.setHeight(videoFileInfo.getHeight());
                    } else {
                        videoLJFF = null;
                    }
                    c536020KtR2.LIZLLL = videoLJFF;
                }
                iExternalService.abilityService().waterMarkService().waterMark(c536020KtR);
            }
        }).requireByUser("composeWaterMark");
    }

    /* JADX WARN: Multi-variable type inference failed */
    public AOSubscribeS4S1210000_12(String str, String str2, DownloadImageAndMusicHelper downloadImageAndMusicHelper, boolean z, Function1<? super Float, Unit> function1) {
        this.$t = function1;
        this.s0 = str;
        this.l1 = str2;
        this.z3 = downloadImageAndMusicHelper;
        this.l2 = z;
    }
}
