package com.bytedance.android.live.liveinteract.digitavatar.videoavatar;

import X.C0CCE;
import X.C0CGZ;
import X.C0Q6W;
import X.C1621630sBy;
import X.C309360Bxj;
import X.C309430Bxq;
import X.InterfaceC1702406ep;
import Y.AConsumerS94S0100000_6;
import com.GlobalProxyLancet;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.liveinteract.digitavatar.AvatarGender;
import com.bytedance.android.live.liveinteract.digitavatar.DigitAvatarMsgController;
import com.bytedance.android.live.liveinteract.digitavatar.videoavatar.VideoDigitAvatarBgController;
import com.bytedance.android.livesdk.message.model.MD5;
import com.bytedance.android.livesdkapi.model.VideoDigitAvatarBgConfig;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.socialbase.downloader.depend.AbsDownloadListener;
import com.ss.android.socialbase.downloader.downloader.BaseDownloader;
import com.ss.android.socialbase.downloader.exception.BaseException;
import com.ss.android.socialbase.downloader.model.DownloadInfo;
import com.ss.android.socialbase.downloader.model.DownloadTask;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import io.reactivex.subjects.BehaviorSubject;
import java.io.File;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS358S0000000_6;
import kotlin.jvm.internal.ALambdaS890S0100000_6;
import kotlin.jvm.internal.Intrinsics;
import kotlin.random.Random;

/* loaded from: classes52.dex */
public final class VideoDigitAvatarBgController {
    public final DigitAvatarMsgController LIZ;
    public final boolean LIZIZ;
    public boolean LIZJ;
    public DownloadTask LIZLLL;
    public File LJ;
    public final CompositeDisposable LJFF;
    public int LJI;

    public final void LIZIZ(File bgFile) {
        DigitAvatarMsgController digitAvatarMsgController = this.LIZ;
        digitAvatarMsgController.getClass();
        Intrinsics.checkNotNullParameter(bgFile, "bgFile");
        digitAvatarMsgController.LIZIZ(8192, 205, 0, bgFile.getAbsolutePath());
    }

    public final void LIZ(AvatarGender gender, boolean z) {
        String maleBg;
        Intrinsics.checkNotNullParameter(gender, "gender");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("loadBgAndSend： ");
        sb.append(gender);
        sb.append(", useSmallBg=");
        sb.append(z);
        ALogger.i("KtvDigitAvatar", StringBuilderCache.release(sb));
        this.LJ = null;
        VideoDigitAvatarBgConfig videoDigitAvatarBgConfig = (VideoDigitAvatarBgConfig) C0Q6W.LLZIL.getValue(null, C0Q6W.LIZ[220]);
        if (z) {
            maleBg = videoDigitAvatarBgConfig.getSmallBgList().get(Random.Default.nextInt(videoDigitAvatarBgConfig.getSmallBgList().size()));
        } else if (gender == AvatarGender.Female) {
            maleBg = videoDigitAvatarBgConfig.getFemaleBg();
        } else {
            maleBg = videoDigitAvatarBgConfig.getMaleBg();
        }
        String str = C0CGZ.LIZ;
        File fileCom_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getExternalCacheDir = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getExternalCacheDir(C1621630sBy.LJI());
        String str2 = C0CGZ.LIZJ;
        File file = new File(fileCom_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getExternalCacheDir, str2);
        if (!file.exists()) {
            file.mkdirs();
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append(MD5.hexdigest(maleBg));
        sb2.append(".png");
        File file2 = new File(file, StringBuilderCache.release(sb2));
        if (file2.exists()) {
            if (this.LIZJ) {
                LIZIZ(file2);
                return;
            } else {
                this.LJ = file2;
                return;
            }
        }
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append("download image： ");
        sb3.append(maleBg);
        ALogger.i("KtvDigitAvatar", StringBuilderCache.release(sb3));
        StringBuilder sb4 = StringBuilderCache.get();
        sb4.append(MD5.hexdigest(maleBg));
        sb4.append(".png");
        String strRelease = StringBuilderCache.release(sb4);
        DownloadTask downloadTask = this.LIZLLL;
        if (downloadTask != null) {
            downloadTask.subThreadListener(null);
        }
        DownloadTask downloadTaskWith = BaseDownloader.with(C1621630sBy.LJI());
        downloadTaskWith.url(maleBg);
        downloadTaskWith.name(strRelease);
        File file3 = new File(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getExternalCacheDir(C1621630sBy.LJI()), str2);
        if (!file3.exists()) {
            file3.mkdirs();
        }
        downloadTaskWith.savePath(file3.getAbsolutePath());
        downloadTaskWith.monitorScene("live_video_talk_room_digit_avatar");
        downloadTaskWith.subThreadListener(new AbsDownloadListener() { // from class: X.0KG1
            @Override // com.ss.android.socialbase.downloader.depend.AbsDownloadListener, com.ss.android.socialbase.downloader.depend.IDownloadListener
            public final void onCanceled(DownloadInfo downloadInfo) {
                super.onCanceled(downloadInfo);
            }

            @Override // com.ss.android.socialbase.downloader.depend.AbsDownloadListener, com.ss.android.socialbase.downloader.depend.IDownloadListener
            public final void onSuccessed(DownloadInfo downloadInfo) {
                String targetFilePath;
                super.onSuccessed(downloadInfo);
                ALogger.i("KtvDigitAvatar", "download image success");
                if (downloadInfo != null && (targetFilePath = downloadInfo.getTargetFilePath()) != null) {
                    VideoDigitAvatarBgController videoDigitAvatarBgController = this.a;
                    File file4 = new File(targetFilePath);
                    if (videoDigitAvatarBgController.LIZJ) {
                        videoDigitAvatarBgController.LIZIZ(file4);
                    } else {
                        videoDigitAvatarBgController.LJ = file4;
                    }
                }
            }

            @Override // com.ss.android.socialbase.downloader.depend.AbsDownloadListener, com.ss.android.socialbase.downloader.depend.IDownloadListener
            public final void onFailed(DownloadInfo downloadInfo, BaseException baseException) {
                super.onFailed(downloadInfo, baseException);
                ALogger.e("KtvDigitAvatar", "download image fail", baseException);
            }
        });
        downloadTaskWith.download();
        this.LIZLLL = downloadTaskWith;
    }

    public VideoDigitAvatarBgController(DigitAvatarMsgController effectMsgController, boolean z, boolean z2) {
        InterfaceC1702406ep<C0CCE> interfaceC1702406epLLIIZ;
        C0CCE value;
        BehaviorSubject behaviorSubjectLJJIIJ;
        Disposable disposableSubscribe;
        Intrinsics.checkNotNullParameter(effectMsgController, "effectMsgController");
        this.LIZ = effectMsgController;
        this.LIZIZ = z;
        CompositeDisposable compositeDisposable = new CompositeDisposable();
        this.LJFF = compositeDisposable;
        this.LJI = C309430Bxq.LJ();
        if (z2 && (interfaceC1702406epLLIIZ = C309360Bxj.LJFF().LLIIZ()) != null && (value = interfaceC1702406epLLIIZ.getValue()) != null && (behaviorSubjectLJJIIJ = value.LJJIIJ()) != null && (disposableSubscribe = behaviorSubjectLJJIIJ.subscribe(new AConsumerS94S0100000_6((Function1) new ALambdaS890S0100000_6(this, 99), 48), new AConsumerS94S0100000_6((Function1) AFLambdaS358S0000000_6.get$arr$(43), 48))) != null) {
            compositeDisposable.add(disposableSubscribe);
        }
    }
}
