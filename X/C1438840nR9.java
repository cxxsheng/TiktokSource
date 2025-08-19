package X;

import com.GlobalProxyLancet;
import com.bytedance.android.live.broadcastgame.effectgame.base.SafeThreadEffectFetchCallBackDelegate;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.utils.FileUtils;
import com.bytedance.android.live.effect.api.LiveEffectContext;
import com.bytedance.android.live.effect.api.LiveEffectContextFactoryDelegate$Type;
import com.bytedance.android.livesdkapi.depend.model.Sticker;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.socialbase.downloader.depend.AbsDownloadListener;
import com.ss.android.socialbase.downloader.downloader.BaseDownloader;
import com.ss.android.socialbase.downloader.exception.BaseException;
import com.ss.android.socialbase.downloader.model.DownloadInfo;
import com.ss.android.socialbase.downloader.model.DownloadTask;
import com.ss.android.ugc.effectmanager.common.task.ExceptionResult;
import java.io.File;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* renamed from: X.0nR9, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1438840nR9 {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZJ(Sticker sticker, SafeThreadEffectFetchCallBackDelegate safeThreadEffectFetchCallBackDelegate) {
        boolean z;
        String strSubstring;
        String str = sticker.getGameInfo().LIZ;
        if (str != null && !StringsKt__StringsKt.isBlank(str)) {
            z = false;
        } else {
            z = true;
        }
        if (!z) {
            String str2 = sticker.getGameInfo().LIZIZ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append(sticker.getUnzipPath());
            sb.append(File.separator);
            int iLastIndexOf$default = StringsKt__StringsKt.lastIndexOf$default((CharSequence) str2, ".", 0, false, 6, (Object) null);
            if (iLastIndexOf$default == -1) {
                strSubstring = str2;
            } else {
                strSubstring = str2.substring(0, iLastIndexOf$default);
                Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
            }
            sb.append(strSubstring);
            String strRelease = StringBuilderCache.release(sb);
            C1434840nKh gameInfo = sticker.getGameInfo();
            gameInfo.getClass();
            Intrinsics.checkNotNullParameter(strRelease, "<set-?>");
            gameInfo.LIZJ = strRelease;
            if (!new File(strRelease).exists()) {
                LIZLLL(1, safeThreadEffectFetchCallBackDelegate, sticker, strRelease, str2);
                return;
            } else {
                if (safeThreadEffectFetchCallBackDelegate == null) {
                    return;
                }
                safeThreadEffectFetchCallBackDelegate.LIZIZ(2, true, 1, sticker);
                return;
            }
        }
        if (safeThreadEffectFetchCallBackDelegate == null) {
            return;
        }
        safeThreadEffectFetchCallBackDelegate.LIZIZ(2, true, 1, sticker);
    }

    public static void LIZ(Sticker sticker, C1464280o6B gameExtra) {
        boolean z;
        String strLJIJ;
        String str;
        Intrinsics.checkNotNullParameter(sticker, "sticker");
        Intrinsics.checkNotNullParameter(gameExtra, "gameExtra");
        List<String> list = LiveEffectContext.LJII;
        sticker.setDownloaded(C1435400nLb.LIZ(LiveEffectContextFactoryDelegate$Type.DEFAULT).LIZIZ().getLiveComposerPresenter().H4(sticker));
        gameExtra.LJLZ = sticker;
        C1434840nKh gameInfo = sticker.getGameInfo();
        gameInfo.getClass();
        String str2 = sticker.getGameInfo().LIZ;
        if (str2 != null && !StringsKt__StringsKt.isBlank(str2)) {
            z = false;
        } else {
            z = true;
        }
        if (!z) {
            String strSubstring = sticker.getGameInfo().LIZIZ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append(sticker.getUnzipPath());
            sb.append(File.separator);
            int iLastIndexOf$default = StringsKt__StringsKt.lastIndexOf$default((CharSequence) strSubstring, ".", 0, false, 6, (Object) null);
            if (iLastIndexOf$default != -1) {
                strSubstring = strSubstring.substring(0, iLastIndexOf$default);
                Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
            }
            sb.append(strSubstring);
            String strRelease = StringBuilderCache.release(sb);
            C1434840nKh gameInfo2 = sticker.getGameInfo();
            gameInfo2.getClass();
            Intrinsics.checkNotNullParameter(strRelease, "<set-?>");
            gameInfo2.LIZJ = strRelease;
        }
        List<String> listLJJIIZI = gameExtra.LJJIIZI();
        if (listLJJIIZI != null && !listLJJIIZI.isEmpty() && (strLJIJ = gameExtra.LJIJ()) != null && !StringsKt__StringsKt.isBlank(strLJIJ)) {
            String strLJIJ2 = gameExtra.LJIJ();
            Intrinsics.checkNotNull(strLJIJ2);
            Intrinsics.checkNotNullParameter(strLJIJ2, "<set-?>");
            gameInfo.LIZIZ = strLJIJ2;
            StringBuilder sb2 = StringBuilderCache.get();
            List<String> listLJJIIZI2 = gameExtra.LJJIIZI();
            if (listLJJIIZI2 != null) {
                str = listLJJIIZI2.get(0);
            } else {
                str = null;
            }
            sb2.append(str);
            sb2.append(gameInfo.LIZIZ);
            String strRelease2 = StringBuilderCache.release(sb2);
            Intrinsics.checkNotNullParameter(strRelease2, "<set-?>");
            gameInfo.LIZ = strRelease2;
        }
    }

    public static void LIZIZ(final Sticker sticker, final int i, final InterfaceC1438860nRB interfaceC1438860nRB) {
        final SafeThreadEffectFetchCallBackDelegate safeThreadEffectFetchCallBackDelegate;
        Intrinsics.checkNotNullParameter(sticker, "sticker");
        List<String> list = LiveEffectContext.LJII;
        InterfaceC1432340nGf liveComposerPresenter = C1435400nLb.LIZ(LiveEffectContextFactoryDelegate$Type.DEFAULT).LIZIZ().getLiveComposerPresenter();
        if (liveComposerPresenter == null) {
            return;
        }
        if (interfaceC1438860nRB != null) {
            safeThreadEffectFetchCallBackDelegate = new SafeThreadEffectFetchCallBackDelegate(interfaceC1438860nRB);
        } else {
            safeThreadEffectFetchCallBackDelegate = null;
        }
        sticker.setDownloaded(liveComposerPresenter.H4(sticker));
        if (!sticker.isDownloaded()) {
            final long jIncrementAndGet = C1438870nRC.LIZ.incrementAndGet();
            liveComposerPresenter.E4(new InterfaceC1434110nJW() { // from class: X.0nRA
                @Override // X.InterfaceC1435540nLp
                public final void LLJJI(Sticker sticker2) {
                    String name;
                    Sticker sticker3;
                    SafeThreadEffectFetchCallBackDelegate safeThreadEffectFetchCallBackDelegate2;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append('[');
                    sb.append(jIncrementAndGet);
                    sb.append("]download start sticker: ");
                    if (sticker2 != null) {
                        name = sticker2.getName();
                    } else {
                        name = null;
                    }
                    sb.append(name);
                    ALogger.i("EffectResourceLoadUtils", StringBuilderCache.release(sb));
                    if (i == 1 && (sticker3 = sticker) != null && (safeThreadEffectFetchCallBackDelegate2 = safeThreadEffectFetchCallBackDelegate) != null) {
                        safeThreadEffectFetchCallBackDelegate2.LIZ(1, sticker3);
                    }
                }

                @Override // X.InterfaceC1434110nJW
                public final void onProgress(int i2, long j) {
                    SafeThreadEffectFetchCallBackDelegate safeThreadEffectFetchCallBackDelegate2 = safeThreadEffectFetchCallBackDelegate;
                    if (safeThreadEffectFetchCallBackDelegate2 != null) {
                        safeThreadEffectFetchCallBackDelegate2.LIZJ(1, i2, j, sticker);
                    }
                }

                @Override // X.InterfaceC1435540nLp
                public final void LJZI(Sticker sticker2, String str) {
                    String name;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append('[');
                    sb.append(jIncrementAndGet);
                    sb.append("]download success panel: ");
                    sb.append(str);
                    sb.append(" sticker: ");
                    if (sticker2 != null) {
                        name = sticker2.getName();
                    } else {
                        name = null;
                    }
                    sb.append(name);
                    ALogger.i("EffectResourceLoadUtils", StringBuilderCache.release(sb));
                    if (sticker2 != null) {
                        Sticker sticker3 = sticker;
                        SafeThreadEffectFetchCallBackDelegate safeThreadEffectFetchCallBackDelegate2 = safeThreadEffectFetchCallBackDelegate;
                        int i2 = i;
                        List<String> list2 = LiveEffectContext.LJII;
                        sticker3.setDownloaded(C1435400nLb.LIZ(LiveEffectContextFactoryDelegate$Type.DEFAULT).LIZIZ().getLiveComposerPresenter().H4(sticker2));
                        if (safeThreadEffectFetchCallBackDelegate2 != null) {
                            safeThreadEffectFetchCallBackDelegate2.LIZIZ(1, false, i2, sticker3);
                        }
                        C1438840nR9.LIZJ(sticker3, safeThreadEffectFetchCallBackDelegate2);
                    }
                }

                @Override // X.InterfaceC1435540nLp
                public final void LJJLIIIJILLIZJL(String str, Sticker sticker2, ExceptionResult exceptionResult) {
                    String name;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append('[');
                    sb.append(jIncrementAndGet);
                    sb.append("]download fail panel[");
                    sb.append(i);
                    sb.append("]: ");
                    sb.append(str);
                    sb.append(" sticker: ");
                    if (sticker2 != null) {
                        name = sticker2.getName();
                    } else {
                        name = null;
                    }
                    sb.append(name);
                    ALogger.e("EffectResourceLoadUtils", StringBuilderCache.release(sb));
                    int i2 = i;
                    if (i2 >= 3) {
                        SafeThreadEffectFetchCallBackDelegate safeThreadEffectFetchCallBackDelegate2 = safeThreadEffectFetchCallBackDelegate;
                        if (safeThreadEffectFetchCallBackDelegate2 != null) {
                            safeThreadEffectFetchCallBackDelegate2.LIZLLL(1, sticker, exceptionResult);
                            return;
                        }
                        return;
                    }
                    C1438840nR9.LIZIZ(sticker, i2 + 1, interfaceC1438860nRB);
                }
            }, sticker, "livegame");
        } else {
            if (safeThreadEffectFetchCallBackDelegate != null) {
                safeThreadEffectFetchCallBackDelegate.LIZIZ(1, true, 1, sticker);
            }
            LIZJ(sticker, safeThreadEffectFetchCallBackDelegate);
        }
    }

    public static void LIZLLL(final int i, final InterfaceC1438860nRB interfaceC1438860nRB, final Sticker sticker, final String str, final String str2) {
        String str3 = sticker.getGameInfo().LIZ;
        DownloadTask downloadTaskWith = BaseDownloader.with(C1621630sBy.LJI());
        downloadTaskWith.url(str3);
        downloadTaskWith.name(str2);
        StringBuilder sb = StringBuilderCache.get();
        sb.append(str);
        sb.append("_zip");
        downloadTaskWith.savePath(StringBuilderCache.release(sb));
        downloadTaskWith.monitorScene("live_revenue_effect_play_resource");
        downloadTaskWith.subThreadListener(new AbsDownloadListener() { // from class: X.0nRO
            @Override // com.ss.android.socialbase.downloader.depend.AbsDownloadListener, com.ss.android.socialbase.downloader.depend.IDownloadListener
            public final void onStart(DownloadInfo downloadInfo) {
                super.onStart(downloadInfo);
                InterfaceC1438860nRB interfaceC1438860nRB2 = interfaceC1438860nRB;
                if (interfaceC1438860nRB2 != null) {
                    interfaceC1438860nRB2.LIZ(2, sticker);
                }
            }

            @Override // com.ss.android.socialbase.downloader.depend.AbsDownloadListener, com.ss.android.socialbase.downloader.depend.IDownloadListener
            public final void onProgress(DownloadInfo downloadInfo) {
                super.onProgress(downloadInfo);
                if (downloadInfo != null) {
                    InterfaceC1438860nRB interfaceC1438860nRB2 = interfaceC1438860nRB;
                    Sticker sticker2 = sticker;
                    int curBytes = (int) ((downloadInfo.getCurBytes() / downloadInfo.getTotalBytes()) * 100);
                    if (interfaceC1438860nRB2 != null) {
                        interfaceC1438860nRB2.LIZJ(2, curBytes, downloadInfo.getTotalBytes(), sticker2);
                    }
                }
            }

            @Override // com.ss.android.socialbase.downloader.depend.AbsDownloadListener, com.ss.android.socialbase.downloader.depend.IDownloadListener
            public final void onSuccessed(DownloadInfo downloadInfo) {
                String targetFilePath;
                super.onSuccessed(downloadInfo);
                if (downloadInfo != null && (targetFilePath = downloadInfo.getTargetFilePath()) != null) {
                    String str4 = str;
                    if (!StringsKt__StringsKt.isBlank(targetFilePath)) {
                        try {
                            StringBuilder sb2 = StringBuilderCache.get();
                            sb2.append(str4);
                            sb2.append("_zip");
                            FileUtils.unZipFolder(targetFilePath, StringBuilderCache.release(sb2));
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_delete(new File(targetFilePath));
                            StringBuilder sb3 = StringBuilderCache.get();
                            sb3.append(str4);
                            sb3.append("_zip");
                            new File(StringBuilderCache.release(sb3)).renameTo(new File(str4));
                        } catch (Exception e) {
                            CatcherTrace.reportThrowable(e, "c.b.a.l.bro2.effectgame.ba.EffectResourceLoadUtils$loadEffectGuideResource$1", "osuc3", "java/lang/Exception", ProfileManager.VERSION);
                            ALogger.e("EffectResourceLoadUtils unZipFolder", e);
                        }
                    }
                }
                InterfaceC1438860nRB interfaceC1438860nRB2 = interfaceC1438860nRB;
                if (interfaceC1438860nRB2 != null) {
                    interfaceC1438860nRB2.LIZIZ(2, false, i, sticker);
                }
            }

            @Override // com.ss.android.socialbase.downloader.depend.AbsDownloadListener, com.ss.android.socialbase.downloader.depend.IDownloadListener
            public final void onFailed(DownloadInfo downloadInfo, BaseException baseException) {
                String targetFilePath;
                String targetFilePath2;
                super.onFailed(downloadInfo, baseException);
                int i2 = i;
                if (i2 >= 3) {
                    ExceptionResult exceptionResult = new ExceptionResult(-1, baseException);
                    InterfaceC1438860nRB interfaceC1438860nRB2 = interfaceC1438860nRB;
                    if (interfaceC1438860nRB2 != null) {
                        interfaceC1438860nRB2.LIZLLL(2, sticker, exceptionResult);
                    }
                } else {
                    C1438840nR9.LIZLLL(i2 + 1, interfaceC1438860nRB, sticker, str, str2);
                }
                if (downloadInfo != null && (targetFilePath = downloadInfo.getTargetFilePath()) != null && StringsKt__StringsKt.isBlank(targetFilePath)) {
                    if (downloadInfo != null) {
                        targetFilePath2 = downloadInfo.getTargetFilePath();
                    } else {
                        targetFilePath2 = null;
                    }
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_delete(new File(targetFilePath2));
                }
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("count: ");
                sb2.append(i);
                sb2.append(' ');
                sb2.append(baseException);
                ALogger.e("EffectResourceLoadUtils", StringBuilderCache.release(sb2));
            }
        });
        downloadTaskWith.download();
    }
}
