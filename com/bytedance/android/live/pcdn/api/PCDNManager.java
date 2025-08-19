package com.bytedance.android.live.pcdn.api;

import X.C1HKD;
import com.GlobalProxyLancet;
import com.bytedance.android.live.pcdn.api.IPCDNDownloadTask;
import com.bytedance.android.live.pcdn.api.IPCDNDownloaderListener;
import com.bytedance.android.live.pcdn.api.PCDNLogger;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.lang.reflect.Constructor;
import java.util.Collections;
import java.util.List;
import kotlin.TypeCastException;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes48.dex */
public final class PCDNManager {
    public static IPCDNDownloader defaultDownloader;
    public static final PCDNManager INSTANCE = new PCDNManager();
    public static final C1HKD emptyDownloader = new IPCDNDownloader() { // from class: X.1HKD
        @Override // com.bytedance.android.live.pcdn.api.IPCDNDownloader
        public final void destroy() {
            PCDNLogger.INSTANCE.i("PCDNManager", "destroy");
        }

        @Override // com.bytedance.android.live.pcdn.api.IPCDNDownloader
        public final List<String> getAllCompleteFiles() {
            PCDNLogger.INSTANCE.i("PCDNManager", "getAllCompleteFiles");
            return Collections.emptyList();
        }

        @Override // com.bytedance.android.live.pcdn.api.IPCDNDownloader
        public final List<IPCDNDownloadTask> resumeAllUnfinishedTasks() {
            PCDNLogger.INSTANCE.i("PCDNManager", "resumeAllUnfinishedTasks");
            return Collections.emptyList();
        }

        @Override // com.bytedance.android.live.pcdn.api.IPCDNDownloader
        public final int deleteFile(String str) {
            PCDNLogger.INSTANCE.i("PCDNManager", "deleteFile");
            return 0;
        }

        @Override // com.bytedance.android.live.pcdn.api.IPCDNDownloader
        public final int deleteTask(IPCDNDownloadTask iPCDNDownloadTask) {
            PCDNLogger.INSTANCE.i("PCDNManager", "deleteTask");
            return 0;
        }

        @Override // com.bytedance.android.live.pcdn.api.IPCDNDownloader
        public final String getStringValue(String str) {
            PCDNLogger.INSTANCE.i("PCDNManager", "getStringValue");
            return null;
        }

        @Override // com.bytedance.android.live.pcdn.api.IPCDNDownloader
        public final int init(String str, IPCDNDownloaderListener iPCDNDownloaderListener) {
            PCDNLogger.INSTANCE.i("PCDNManager", "init");
            return -1;
        }

        @Override // com.bytedance.android.live.pcdn.api.IPCDNDownloader
        public final int setStringValue(String str, String str2) {
            PCDNLogger.INSTANCE.i("PCDNManager", "setStringValue");
            return 0;
        }

        @Override // com.bytedance.android.live.pcdn.api.IPCDNDownloader
        public final IPCDNDownloadTask createTask(String str, String str2, String str3) {
            PCDNLogger.INSTANCE.i("PCDNManager", "createTask");
            return null;
        }
    };

    public final IPCDNDownloader getDownloader() {
        IPCDNDownloader iPCDNDownloader = defaultDownloader;
        if (iPCDNDownloader != null) {
            return iPCDNDownloader;
        }
        initDownloader();
        if (defaultDownloader != null) {
            PCDNLogger.INSTANCE.w("PCDNManager", "getDownloader: defaultDownloader !=null");
            IPCDNDownloader iPCDNDownloader2 = defaultDownloader;
            if (iPCDNDownloader2 == null) {
                throw new TypeCastException("null cannot be cast to non-null type com.bytedance.android.live.pcdn.api.IPCDNDownloader");
            }
            return iPCDNDownloader2;
        }
        PCDNLogger.INSTANCE.w("PCDNManager", "getDownloader: defaultDownloader == null, use emptyDownloader");
        return emptyDownloader;
    }

    private final void initDownloader() {
        IPCDNDownloader iPCDNDownloader;
        try {
            Constructor constructor = GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName("com.bytedance.android.live.pcdn.impl.PCDNDownloader").getConstructor(new Class[0]);
            Intrinsics.checkExpressionValueIsNotNull(constructor, "clazz.getConstructor()");
            Object objNewInstance = constructor.newInstance(new Object[0]);
            Intrinsics.checkExpressionValueIsNotNull(objNewInstance, "constructor.newInstance()");
            if (objNewInstance instanceof IPCDNDownloader) {
                PCDNLogger.INSTANCE.i("PCDNManager", "initDownloader: obj is PCDNDownloader ");
                iPCDNDownloader = (IPCDNDownloader) objNewInstance;
            } else {
                PCDNLogger.INSTANCE.w("PCDNManager", "initDownloader: obj not is PCDNDownloader");
                iPCDNDownloader = null;
            }
            defaultDownloader = iPCDNDownloader;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.l.pcdn.api.PCDNManager", "initDownloader", "java/lang/Throwable", ProfileManager.VERSION);
            PCDNLogger.INSTANCE.e("PCDNManager", "initDownloader failed", th);
        }
    }
}
