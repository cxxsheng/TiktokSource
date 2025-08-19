package X;

import android.content.Context;
import android.os.Environment;
import android.util.Log;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.bytedance.android.gamecp.common.utils.ToastUtil;
import com.bytedance.android.gamecp.host_api.cloudgame.CGDownloadMediaType;
import com.bytedance.android.gamecp.host_api.cloudgame.IXPlayApiForLive;
import com.bytedance.gamecp.cloudgame_impl.dialog.DoubleBallLoadingDialog;
import com.bytedance.gamecp.cloudgame_impl.providerv2.CGCoreProvider;
import com.bytedance.gamecp.cloudgame_impl.providerv2.base.CloudGameRuntimeProvider;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.socialbase.downloader.depend.AbsDownloadListener;
import com.ss.android.socialbase.downloader.downloader.BaseDownloader;
import com.ss.android.socialbase.downloader.exception.BaseException;
import com.ss.android.socialbase.downloader.model.DownloadInfo;
import com.ss.android.socialbase.downloader.model.DownloadTask;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import java.io.File;
import java.nio.ByteBuffer;
import java.util.Map;
import java.util.UUID;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import org.json.JSONObject;

@CloudGameRuntimeProvider(isLazyInit = false)
/* renamed from: X.1231, reason: invalid class name */
/* loaded from: classes35.dex */
public final class AnonymousClass1231 extends C123Y implements InterfaceC197468127r {
    public boolean b;
    public DoubleBallLoadingDialog c;
    public final String d;
    public final String e;

    @Override // X.InterfaceC197468127r
    public final void LJI(int i, String str, IXPlayApiForLive.CloudGameState cloudGameState) {
    }

    @Override // X.InterfaceC197468127r
    public final void LJJIIJ(IXPlayApiForLive.CloudGameState cloudGameState) {
    }

    @Override // X.InterfaceC197468127r
    public final void LJJIJIIJIL() {
    }

    @Override // X.InterfaceC197468127r
    public final void LJJIJIL(int i, String str) {
    }

    @Override // com.bytedance.android.gamecp.host_api.cloudgame.IXPlayApiForLive.PlayerListener
    public final void onCommonNotify(Map<String, ? extends Object> map) {
    }

    @Override // com.bytedance.android.gamecp.host_api.cloudgame.IXPlayApiForLive.PlayerListener
    public final void onInitFail(int i, String str) {
    }

    @Override // com.bytedance.android.gamecp.host_api.cloudgame.IXPlayApiForLive.PlayerListener
    public final void onInitReqSuccess() {
    }

    @Override // com.bytedance.android.gamecp.host_api.cloudgame.IXPlayApiForLive.PlayerListener
    public final void onLogin() {
        IXPlayApiForLive.PlayerListener.DefaultImpls.onLogin(this);
    }

    @Override // com.bytedance.android.gamecp.host_api.cloudgame.IXPlayApiForLive.PlayerListener
    public final void onPlaySuccess() {
        IXPlayApiForLive.PlayerListener.DefaultImpls.onPlaySuccess(this);
    }

    @Override // com.bytedance.android.gamecp.host_api.cloudgame.IXPlayApiForLive.PlayerListener
    public final void onReceiveExitGameRequest() {
        IXPlayApiForLive.PlayerListener.DefaultImpls.onReceiveExitGameRequest(this);
    }

    public AnonymousClass1231() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getExternalStorageDirectory().getPath());
        sb.append('/');
        sb.append(Environment.DIRECTORY_DCIM);
        this.d = StringBuilderCache.release(sb);
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append(Environment.DIRECTORY_PICTURES);
        sb2.append(File.separator);
        sb2.append("douyin");
        this.e = StringBuilderCache.release(sb2);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v5, types: [X.1232] */
    @Override // com.bytedance.android.gamecp.host_api.cloudgame.IXPlayApiForLive.PlayerListener
    public final void onInitSuccess() {
        CGCoreProvider cGCoreProvider;
        IXPlayApiForLive iXPlayApiForLive;
        C197347123a.LIZLLL("CGMediaDownloadProvider", "onInitSuccess");
        C19758012Bz c19758012Bz = this.a;
        if (c19758012Bz != null && (cGCoreProvider = (CGCoreProvider) c19758012Bz.LIZ(Reflection.getOrCreateKotlinClass(CGCoreProvider.class))) != null && (iXPlayApiForLive = cGCoreProvider.c) != 0) {
            iXPlayApiForLive.LJIJ(new C12DA() { // from class: X.1232
                @Override // X.C12DA
                public final void LIZ() {
                }

                @Override // X.C12DA
                public final void onSaveVideoWithUrl(String url) {
                    Intrinsics.checkNotNullParameter(url, "url");
                }

                @Override // X.C12DA
                public final void onSaveImageWithUrl(String url) {
                    InterfaceC197466127p interfaceC197466127p;
                    Context context;
                    String str;
                    InterfaceC197466127p interfaceC197466127p2;
                    FragmentActivity activity;
                    Intrinsics.checkNotNullParameter(url, "url");
                    final AnonymousClass1231 anonymousClass1231 = this.LIZ;
                    final CGDownloadMediaType cGDownloadMediaType = CGDownloadMediaType.IMAGE;
                    if (anonymousClass1231.b) {
                        C197347123a.LIZ("CGMediaDownloadProvider", "正在下载中");
                        return;
                    }
                    anonymousClass1231.b = true;
                    C19758012Bz c19758012Bz2 = anonymousClass1231.a;
                    String absolutePath = null;
                    if (c19758012Bz2 != null && (interfaceC197466127p = c19758012Bz2.LIZ) != null && (context = interfaceC197466127p.getContext()) != null) {
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append(UUID.randomUUID());
                        int i = C0PID.LIZ[cGDownloadMediaType.ordinal()];
                        if (i != 1) {
                            if (i == 2) {
                                str = ".jpg";
                            } else {
                                throw new NoWhenBranchMatchedException();
                            }
                        } else {
                            str = ".mp4";
                        }
                        sb.append(str);
                        String strRelease = StringBuilderCache.release(sb);
                        StringBuilder sb2 = StringBuilderCache.get();
                        File fileCom_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getExternalCacheDir = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getExternalCacheDir(context);
                        if (fileCom_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getExternalCacheDir != null) {
                            absolutePath = fileCom_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getExternalCacheDir.getAbsolutePath();
                        }
                        sb2.append(absolutePath);
                        sb2.append("/cloudGameDownloadTemp");
                        String strRelease2 = StringBuilderCache.release(sb2);
                        C197347123a.LIZLLL("CGMediaDownloadProvider", "展示双色球");
                        C19758012Bz c19758012Bz3 = anonymousClass1231.a;
                        if (c19758012Bz3 != null && (interfaceC197466127p2 = c19758012Bz3.LIZ) != null && (activity = interfaceC197466127p2.getActivity()) != null) {
                            DoubleBallLoadingDialog doubleBallLoadingDialog = new DoubleBallLoadingDialog(activity, "正在下载");
                            anonymousClass1231.c = doubleBallLoadingDialog;
                            C122J.LIZJ(doubleBallLoadingDialog);
                        }
                        DownloadTask downloadTaskWith = BaseDownloader.with(context);
                        downloadTaskWith.url(url);
                        downloadTaskWith.monitorScene("game_xplay_save_video_to_album");
                        downloadTaskWith.name(strRelease);
                        downloadTaskWith.savePath(strRelease2);
                        downloadTaskWith.retryCount(3);
                        downloadTaskWith.mainThreadListener(new AbsDownloadListener() { // from class: X.1230
                            @Override // com.ss.android.socialbase.downloader.depend.AbsDownloadListener, com.ss.android.socialbase.downloader.depend.IDownloadListener
                            public final void onProgress(DownloadInfo downloadInfo) {
                            }

                            @Override // com.ss.android.socialbase.downloader.depend.AbsDownloadListener, com.ss.android.socialbase.downloader.depend.IDownloadListener
                            public final void onCanceled(DownloadInfo downloadInfo) {
                                anonymousClass1231.LJJJJZI("下载失败，取消下载");
                            }

                            /* JADX WARN: Removed duplicated region for block: B:17:0x0029 A[PHI: r7
                              0x0029: PHI (r7v2 java.lang.String) = (r7v0 java.lang.String), (r7v3 java.lang.String) binds: [B:16:0x0027, B:14:0x0024] A[DONT_GENERATE, DONT_INLINE]] */
                            @Override // com.ss.android.socialbase.downloader.depend.AbsDownloadListener, com.ss.android.socialbase.downloader.depend.IDownloadListener
                            /*
                                Code decompiled incorrectly, please refer to instructions dump.
                                To view partially-correct add '--show-bad-code' argument
                            */
                            public final void onSuccessed(com.ss.android.socialbase.downloader.model.DownloadInfo r12) {
                                /*
                                    r11 = this;
                                    X.1231 r2 = r1
                                    com.bytedance.android.gamecp.host_api.cloudgame.CGDownloadMediaType r3 = r2
                                    X.12Bz r0 = r2.a
                                    if (r0 == 0) goto L6e
                                    X.127p r0 = r0.LIZ
                                    if (r0 == 0) goto L6e
                                    androidx.fragment.app.FragmentActivity r5 = r0.getActivity()
                                    if (r5 == 0) goto L6e
                                    java.lang.String r6 = r2.e
                                    int r1 = android.os.Build.VERSION.SDK_INT
                                    r0 = 29
                                    if (r1 >= r0) goto L1c
                                    java.lang.String r6 = r2.d
                                L1c:
                                    java.lang.String r8 = ""
                                    if (r12 == 0) goto L26
                                    java.lang.String r7 = r12.getName()
                                    if (r7 != 0) goto L29
                                L26:
                                    r7 = r8
                                    if (r12 == 0) goto L30
                                L29:
                                    java.lang.String r0 = r12.getTargetFilePath()
                                    if (r0 == 0) goto L30
                                    r8 = r0
                                L30:
                                    int r0 = r8.length()
                                    if (r0 != 0) goto L3c
                                    java.lang.String r0 = "sourceAbsolutePath is null"
                                    r2.LJJJJZI(r0)
                                    return
                                L3c:
                                    java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
                                    java.lang.String r0 = "saveToAlbum sourceAbsolutePath="
                                    r1.append(r0)
                                    r1.append(r8)
                                    java.lang.String r0 = ", destPath="
                                    r1.append(r0)
                                    r1.append(r6)
                                    java.lang.String r1 = com.bytedance.memoryx.StringBuilderCache.release(r1)
                                    java.lang.String r0 = "CGMediaDownloadProvider"
                                    X.C197347123a.LIZLLL(r0, r1)
                                    com.bytedance.android.gamecp.host_api.service.IHostService r0 = com.bytedance.android.gamecp.host_api.HostProxy.getHostService()
                                    com.bytedance.android.gamecp.host_api.cloudgame.IHostCloudGameService r4 = r0.getCloudGameService()
                                    int r9 = r3.getType()
                                    com.bytedance.gamecp.cloudgame_impl.providerv2.CGMediaDownloadProvider$saveToAlbum$1 r10 = new com.bytedance.gamecp.cloudgame_impl.providerv2.CGMediaDownloadProvider$saveToAlbum$1
                                    r10.<init>()
                                    r4.LJJJLIIL(r5, r6, r7, r8, r9, r10)
                                    return
                                L6e:
                                    java.lang.String r0 = "activity == null"
                                    r2.LJJJJZI(r0)
                                    return
                                */
                                throw new UnsupportedOperationException("Method not decompiled: X.AnonymousClass1230.onSuccessed(com.ss.android.socialbase.downloader.model.DownloadInfo):void");
                            }

                            @Override // com.ss.android.socialbase.downloader.depend.AbsDownloadListener, com.ss.android.socialbase.downloader.depend.IDownloadListener
                            public final void onFailed(DownloadInfo downloadInfo, BaseException baseException) {
                                super.onFailed(downloadInfo, baseException);
                                AnonymousClass1231 anonymousClass12312 = anonymousClass1231;
                                StringBuilder sb3 = StringBuilderCache.get();
                                sb3.append("下载失败，e=");
                                sb3.append(Log.getStackTraceString(baseException));
                                anonymousClass12312.LJJJJZI(StringBuilderCache.release(sb3));
                            }
                        });
                        downloadTaskWith.download();
                        return;
                    }
                    C197347123a.LIZ("CGMediaDownloadProvider", "context == null");
                }
            });
        }
    }

    @Override // com.bytedance.android.gamecp.host_api.cloudgame.IXPlayApiForLive.PlayerListener
    public void onPlayEvent(IXPlayApiForLive.PlayerEvent playerEvent) {
        C122K.onPlayEvent(this, playerEvent);
    }

    @Override // com.bytedance.android.gamecp.host_api.cloudgame.IXPlayApiForLive.PlayerListener
    public final void onReceiveCustomMsg(String str) {
        IXPlayApiForLive.PlayerListener.DefaultImpls.onReceiveCustomMsg(this, str);
    }

    @Override // com.bytedance.android.gamecp.host_api.cloudgame.IXPlayApiForLive.PlayerListener
    public final void onReceivePodInfo(JSONObject jSONObject) {
        IXPlayApiForLive.PlayerListener.DefaultImpls.onReceivePodInfo(this, jSONObject);
    }

    public final void LJJJJZI(String str) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("下载失败，msg=");
        sb.append(str);
        C197347123a.LIZLLL("CGMediaDownloadProvider", StringBuilderCache.release(sb));
        ToastUtil.LIZIZ("下载失败", 0);
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "CGMediaDownloadProvider_hideLoadingBall");
        transmitHandler.post(new AnonymousClass1233(this));
        this.b = false;
    }

    @Override // com.bytedance.android.gamecp.host_api.cloudgame.IXPlayApiForLive.PlayerListener
    public void onCommonBizEvent(int i, Map<String, String> map) {
        C122K.onCommonBizEvent(this, i, map);
    }

    @Override // com.bytedance.android.gamecp.host_api.cloudgame.IXPlayApiForLive.PlayerListener
    public final void onError(String str, String str2) {
        IXPlayApiForLive.PlayerListener.DefaultImpls.onError(this, str, str2);
    }

    @Override // com.bytedance.android.gamecp.host_api.cloudgame.IXPlayApiForLive.PlayerListener
    public final void onPlayFail(int i, String str) {
        IXPlayApiForLive.PlayerListener.DefaultImpls.onPlayFail(this, i, str);
    }

    @Override // com.bytedance.android.gamecp.host_api.cloudgame.IXPlayApiForLive.PlayerListener
    public final void onReceiveLoginResult(int i, String str) {
        IXPlayApiForLive.PlayerListener.DefaultImpls.onReceiveLoginResult(this, i, str);
    }

    @Override // com.bytedance.android.gamecp.host_api.cloudgame.IXPlayApiForLive.PlayerListener
    public final void onSwitchResolution(Integer num, String str) {
        IXPlayApiForLive.PlayerListener.DefaultImpls.onSwitchResolution(this, num, str);
    }

    @Override // com.bytedance.android.gamecp.host_api.cloudgame.IXPlayApiForLive.PlayerListener
    public final void LJJIFFI(String action, JSONObject jSONObject) {
        Intrinsics.checkNotNullParameter(action, "action");
    }

    @Override // com.bytedance.android.gamecp.host_api.cloudgame.IXPlayApiForLive.PlayerListener
    public final void onFirstFrameCancel(int i, String error) {
        Intrinsics.checkNotNullParameter(error, "error");
    }

    @Override // com.bytedance.android.gamecp.host_api.cloudgame.IXPlayApiForLive.PlayerListener
    public final void showShareImageDialog(String imagePath, boolean z) {
        Intrinsics.checkNotNullParameter(imagePath, "imagePath");
    }

    @Override // com.bytedance.android.gamecp.host_api.cloudgame.IXPlayApiForLive.PlayerListener
    public final void onAudioFrame(ByteBuffer byteBuffer, int i, int i2, int i3) {
        IXPlayApiForLive.PlayerListener.DefaultImpls.onAudioFrame(this, byteBuffer, i, i2, i3);
    }

    @Override // com.bytedance.android.gamecp.host_api.cloudgame.IXPlayApiForLive.PlayerListener
    public final void onVideoFrame(ByteBuffer byteBuffer, String str, int i, int i2, long j) {
        IXPlayApiForLive.PlayerListener.DefaultImpls.onVideoFrame(this, byteBuffer, str, i, i2, j);
    }
}
