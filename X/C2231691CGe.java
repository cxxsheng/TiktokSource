package X;

import android.content.Context;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.cloudcontrol.library.utils.Worker;
import com.ss.android.ugc.aweme.app.event.EventJsonBuilder;
import com.ss.android.ugc.aweme.base.TerminalMonitor;
import com.ss.android.ugc.aweme.im.IMProxy;
import com.ss.android.ugc.aweme.services.IExternalService;
import com.ss.android.ugc.aweme.services.external.ICacheService;
import com.ss.android.ugc.aweme.video.FileHelper;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.io.File;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1CGe, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes43.dex */
public final class C2231691CGe {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZ(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        ICacheService iCacheServiceCacheConfig = IExternalService.Companion.getOrDefault$default(IExternalService.Companion, null, 1, null).configService().cacheConfig();
        iCacheServiceCacheConfig.clearEffectCache();
        iCacheServiceCacheConfig.clearMvCache();
        C13J7.LIZ().clearCache();
        FileHelper.LJIJ(FileHelper.LJIIJJI());
        FileHelper.LJIJ(FileHelper.LJIIJ());
        FileHelper.LJIJ(iCacheServiceCacheConfig.getLrcExternalCacheDir());
        FileHelper.LJIJ(iCacheServiceCacheConfig.getExternalFaceCacheDir());
        FileHelper.LJIJI(FileHelper.LJIIJ().getPath());
        Worker.postWorker(new Runnable() { // from class: X.1CGf
            public CallbackRunnable _d_p;
            public final /* synthetic */ boolean a = true;

            @Override // java.lang.Runnable
            public final void run() {
                String strRootDir;
                File[] fileArrListFiles;
                EventJsonBuilder eventJsonBuilderNewBuilder = EventJsonBuilder.newBuilder();
                eventJsonBuilderNewBuilder.addValuePair("force", Boolean.FALSE);
                TerminalMonitor.monitorCommonLog("aweme_clean_cached_files", eventJsonBuilderNewBuilder.build());
                boolean z = this.a;
                if (!C2231721CGh.LIZ) {
                    try {
                        strRootDir = IExternalService.Companion.getOrDefault().configService().cacheConfig().rootDir();
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sho.uti.fil4", "cle1fica", "java/lang/Exception", ProfileManager.VERSION);
                        strRootDir = "";
                    }
                    File file = new File(strRootDir);
                    if (file.exists() && (fileArrListFiles = file.listFiles()) != null && fileArrListFiles.length != 0) {
                        if (!z && FileHelper.LJFF(strRootDir) < 52428800) {
                            return;
                        }
                        C2231721CGh.LIZ = true;
                        C2231721CGh.LJIILLIIL(fileArrListFiles, C2231721CGh.LJFF());
                        C2231721CGh.LIZ = false;
                    }
                }
            }
        });
        String absolutePath = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getFilesDir(AppContextManager.INSTANCE.getApplicationContext()).getAbsolutePath();
        StringBuilder sb = StringBuilderCache.get();
        sb.append(absolutePath);
        sb.append("/aweme_monitor");
        File file = new File(StringBuilderCache.release(sb));
        if (!file.exists()) {
            file.mkdir();
        }
        FileHelper.LJIJ(file);
        IMProxy.get().getMiscService().clearImCache();
        FileHelper.LJIJ(FileHelper.LJIILIIL());
    }
}
