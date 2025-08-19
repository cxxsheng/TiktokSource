package X;

import android.app.Activity;
import android.app.Service;
import android.os.Process;
import android.os.SystemClock;
import com.GlobalProxyLancet;
import com.bytedance.bdp.app.interactgame.placeholder.InteractProcessXService;
import com.bytedance.bdp.app.interactgame.process.manager.InteractLaunchInfoPool;
import com.bytedance.bdp.app.interactgame.util.InteractStartUpModeHelper;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.bdpbase.schema.SchemaInfo;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.tt.miniapp.launch.MiniAppLaunchConfig;
import com.tt.miniapp.process.bdpipc.mini.MiniAppChildProcessMultiInsInnerIpcProvider;
import com.tt.miniapp.process.manager.base.FileNameInfo;
import com.tt.miniapp.process.manager.base.LaunchActivityInfo;
import com.tt.miniapp.process.manager.base.LaunchBindInfo;
import com.tt.miniapp.process.manager.base.LaunchInfo;
import com.tt.miniapp.process.manager.base.LaunchStatus;
import com.tt.miniapp.process.manager.base.ProcessMonitor;
import com.tt.miniapp.process.manager.base.ProcessType;
import com.xiaomi.mipush.sdk.Constants;
import java.io.File;
import java.io.FileFilter;
import kotlin.Lazy;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.text.StringsKt__StringsJVMKt;

/* renamed from: X.0Iua, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C485770Iua extends LaunchInfo {
    public final int LIZ;
    public final Class<? extends Activity> LIZIZ;
    public final Class<? extends Activity> LIZJ;
    public final Class<? extends Activity> LIZLLL;
    public final Class<? extends Activity> LJ;
    public final String LJFF;

    @Override // com.tt.miniapp.process.manager.base.LaunchInfo
    public final int getIndex() {
        return this.LIZ;
    }

    @Override // com.tt.miniapp.process.manager.base.LaunchInfo
    public final ProcessType getProcessType() {
        return ProcessType.MiniAppX;
    }

    @Override // com.tt.miniapp.process.manager.base.LaunchInfo
    public final Class<? extends Service> getServiceClass() {
        return InteractProcessXService.class;
    }

    @Override // com.tt.miniapp.process.manager.base.LaunchInfo
    public final ProcessMonitor getProcessMonitor() {
        return InteractLaunchInfoPool.LIZJ();
    }

    @Override // com.tt.miniapp.process.manager.base.LaunchInfo
    public final void checkAndReleaseCache() {
        InteractLaunchInfoPool.LIZ(new Runnable() { // from class: X.0Iue
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                if (this.a.getCurFileInfoStatus() == null) {
                    this.a.setMLaunchConfig(null);
                    this.a.setMSchema(null);
                }
            }
        });
    }

    @Override // com.tt.miniapp.process.manager.base.LaunchInfo
    public final LaunchStatus curStatus() {
        LaunchStatus launchStatus;
        LaunchBindInfo curBindInfo = getCurBindInfo();
        if (curBindInfo == null || (launchStatus = curBindInfo.status) == null) {
            return LaunchStatus.Idle.INSTANCE;
        }
        return launchStatus;
    }

    @Override // com.tt.miniapp.process.manager.base.LaunchInfo
    public final String getBindAppId() {
        LaunchBindInfo curBindInfo = getCurBindInfo();
        if (curBindInfo != null) {
            return curBindInfo.appId;
        }
        return null;
    }

    @Override // com.tt.miniapp.process.manager.base.LaunchInfo
    public final long getLastActiveTime() {
        LaunchBindInfo curBindInfo = getCurBindInfo();
        if (curBindInfo != null) {
            return curBindInfo.activeRt;
        }
        return 0L;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.tt.miniapp.process.manager.base.LaunchInfo
    public final LaunchBindInfo getCurBindInfo() {
        final Ref.ObjectRef objectRef = new Ref.ObjectRef();
        InteractLaunchInfoPool.LIZ(new Runnable() { // from class: X.0Iug
            public CallbackRunnable _d_p;

            /* JADX WARN: Type inference failed for: r3v0, types: [T, com.tt.miniapp.process.manager.base.LaunchBindInfo] */
            @Override // java.lang.Runnable
            public final void run() throws Exception {
                Class<? extends Activity> cls;
                FileNameInfo curFileInfoStatus = this.a.getCurFileInfoStatus();
                if (curFileInfoStatus == null) {
                    return;
                }
                Ref.ObjectRef<LaunchBindInfo> objectRef2 = objectRef;
                C485770Iua c485770Iua = this.a;
                String str = curFileInfoStatus.appId;
                LaunchStatus launchStatus = curFileInfoStatus.status;
                boolean z = curFileInfoStatus.isForeground;
                long j = curFileInfoStatus.versionCode;
                long j2 = curFileInfoStatus.activeRt;
                Integer num = curFileInfoStatus.processId;
                Integer num2 = curFileInfoStatus.activityId;
                if (num2 != null) {
                    int iIntValue = num2.intValue();
                    if (iIntValue != 1) {
                        if (iIntValue != 2) {
                            if (iIntValue != 3) {
                                if (iIntValue == 4) {
                                    cls = c485770Iua.LJ;
                                } else {
                                    c485770Iua.getClass();
                                    StringBuilder sb = StringBuilderCache.get();
                                    sb.append("bind not exist ActivityId:");
                                    sb.append(iIntValue);
                                    throw new Exception(StringBuilderCache.release(sb));
                                }
                            } else {
                                cls = c485770Iua.LIZLLL;
                            }
                        } else {
                            cls = c485770Iua.LIZJ;
                        }
                    } else {
                        cls = c485770Iua.LIZIZ;
                    }
                } else {
                    cls = null;
                }
                objectRef2.element = new LaunchBindInfo(c485770Iua, str, launchStatus, z, j, j2, num, cls, curFileInfoStatus.uniqueId);
            }
        });
        return (LaunchBindInfo) objectRef.element;
    }

    @Override // com.tt.miniapp.process.manager.base.LaunchInfo
    public final void release() {
        synchronized (this) {
            setMLaunchConfig(null);
            setMSchema(null);
            InteractLaunchInfoPool.LIZ(new Runnable() { // from class: X.0Iud
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    File localInfoFile = this.a.getLocalInfoFile();
                    if (localInfoFile != null) {
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_delete(localInfoFile);
                    }
                    String str = this.a.LJFF;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("release:");
                    sb.append(this.a.LIZ);
                    BdpLogger.i(str, StringBuilderCache.release(sb));
                }
            });
        }
    }

    @Override // com.tt.miniapp.process.manager.base.LaunchInfo
    public final void forceRelease() {
        String bindAppId = getBindAppId();
        if (bindAppId == null) {
            return;
        }
        ((MiniAppChildProcessMultiInsInnerIpcProvider) InteractLaunchInfoPool.LIZJ().getBdpIpc().create(MiniAppChildProcessMultiInsInnerIpcProvider.class)).killMiniApp(bindAppId);
        release();
        String str = this.LJFF;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("forceRelease:");
        sb.append(this.LIZ);
        BdpLogger.i(str, StringBuilderCache.release(sb));
    }

    /* JADX WARN: Code restructure failed: missing block: B:23:0x0054, code lost:
    
        if (com.bytedance.bdp.bdpbase.util.ProcessUtil.checkProcessExist(com.bytedance.bdp.appbase.BdpBaseApp.getApplication(), r0.intValue()) == true) goto L24;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final com.tt.miniapp.process.manager.base.FileNameInfo getCurFileInfoStatus() {
        /*
            r6 = this;
            java.io.File r5 = r6.getLocalInfoFile()
            r4 = 0
            if (r5 != 0) goto L8
            return r4
        L8:
            java.lang.String r1 = r5.getName()
            if (r1 != 0) goto Lf
            return r4
        Lf:
            com.tt.miniapp.process.manager.base.FileNameInfo$Companion r0 = com.tt.miniapp.process.manager.base.FileNameInfo.Companion
            com.tt.miniapp.process.manager.base.FileNameInfo r3 = r0.toFileName(r1)
            if (r3 == 0) goto L71
            int r1 = r3.indexId
            if (r1 < 0) goto L71
            kotlin.Lazy r0 = com.bytedance.bdp.app.interactgame.process.manager.InteractLaunchInfoPool.LJIIIZ
            java.lang.Object r0 = r0.getValue()
            java.lang.Number r0 = (java.lang.Number) r0
            int r0 = r0.intValue()
            if (r1 > r0) goto L71
            android.app.Application r0 = com.bytedance.bdp.appbase.BdpBaseApp.getApplication()
            boolean r0 = com.bytedance.bdp.bdpbase.util.ProcessUtil.isMainProcess(r0)
            r2 = 1
            if (r0 == 0) goto L57
            int r1 = com.bytedance.bdp.app.interactgame.process.manager.InteractLaunchInfoPool.LIZJ
            int r0 = r3.mainId
            if (r1 != r0) goto L44
            com.tt.miniapp.process.manager.base.LaunchStatus r1 = r3.status
            com.tt.miniapp.process.manager.base.LaunchStatus$Env r0 = com.tt.miniapp.process.manager.base.LaunchStatus.Env.INSTANCE
            int r0 = r1.compareTo(r0)
            if (r0 < 0) goto L56
        L44:
            java.lang.Integer r0 = r3.processId
            if (r0 == 0) goto L6d
            int r1 = r0.intValue()
            android.app.Application r0 = com.bytedance.bdp.appbase.BdpBaseApp.getApplication()
            boolean r0 = com.bytedance.bdp.bdpbase.util.ProcessUtil.checkProcessExist(r0, r1)
            if (r0 != r2) goto L6d
        L56:
            return r3
        L57:
            java.lang.Integer r0 = r3.processId
            if (r0 == 0) goto L56
            int r1 = r0.intValue()
            android.app.Application r0 = com.bytedance.bdp.appbase.BdpBaseApp.getApplication()
            boolean r0 = com.bytedance.bdp.bdpbase.util.ProcessUtil.checkProcessExist(r0, r1)
            if (r0 != 0) goto L56
            com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_delete(r5)
            return r4
        L6d:
            com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_delete(r5)
            return r4
        L71:
            com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_delete(r5)
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C485770Iua.getCurFileInfoStatus():com.tt.miniapp.process.manager.base.FileNameInfo");
    }

    @Override // com.tt.miniapp.process.manager.base.LaunchInfo
    public final LaunchActivityInfo getLaunchActivity() {
        SchemaInfo.LaunchMode launchMode;
        Lazy lazy = InteractStartUpModeHelper.LIZ;
        SchemaInfo mSchema = getMSchema();
        if (mSchema == null || (launchMode = mSchema.getLaunchMode()) == null) {
            launchMode = InteractStartUpModeHelper.LIZ(mSchema).launchMode;
        }
        if (launchMode == SchemaInfo.LaunchMode.HOST_STACK) {
            MiniAppLaunchConfig mLaunchConfig = getMLaunchConfig();
            if (mLaunchConfig != null && mLaunchConfig.isLaunchWithFloatStyle()) {
                return new LaunchActivityInfo(true, this.LJ);
            }
            return new LaunchActivityInfo(true, this.LIZLLL);
        }
        MiniAppLaunchConfig mLaunchConfig2 = getMLaunchConfig();
        if (mLaunchConfig2 != null && mLaunchConfig2.isLaunchWithFloatStyle()) {
            return new LaunchActivityInfo(false, this.LIZJ);
        }
        return new LaunchActivityInfo(false, this.LIZIZ);
    }

    public final File getLocalInfoFile() {
        File[] fileArrListFiles = ((File) InteractLaunchInfoPool.LIZLLL.getValue()).listFiles(new FileFilter() { // from class: X.0Iuc
            @Override // java.io.FileFilter
            public final boolean accept(File file) {
                if (!file.isFile()) {
                    return false;
                }
                String name = file.getName();
                Intrinsics.checkNotNullExpressionValue(name, "file.name");
                StringBuilder sb = StringBuilderCache.get();
                sb.append(this.LIZ.LIZ);
                sb.append('_');
                if (!StringsKt__StringsJVMKt.startsWith$default(name, StringBuilderCache.release(sb), false, 2, null)) {
                    return false;
                }
                return true;
            }
        });
        if (fileArrListFiles != null) {
            if (fileArrListFiles.length != 0 && fileArrListFiles.length > 1) {
                StringBuilder sb = new StringBuilder("[");
                for (File file : fileArrListFiles) {
                    sb.append(file.getName());
                    sb.append(Constants.ACCEPT_TIME_SEPARATOR_SP);
                }
                sb.append("]");
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("getInfoFile file list is ");
                sb2.append(fileArrListFiles.length);
                sb2.append(':');
                sb2.append((Object) sb);
                BdpLogger.e("ProcessManager", StringBuilderCache.release(sb2));
            }
            if (fileArrListFiles.length != 0) {
                return fileArrListFiles[0];
            }
            return null;
        }
        return null;
    }

    @Override // com.tt.miniapp.process.manager.base.LaunchInfo
    public final boolean bindActivity(final Class<? extends Activity> cls) {
        final Ref.BooleanRef booleanRef = new Ref.BooleanRef();
        InteractLaunchInfoPool.LIZ(new Runnable() { // from class: X.0Iuf
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() throws Exception {
                int iMyPid;
                Integer numValueOf;
                int i;
                FileNameInfo curFileInfoStatus = this.a.getCurFileInfoStatus();
                if (curFileInfoStatus == null) {
                    return;
                }
                LaunchStatus launchStatus = curFileInfoStatus.status;
                LaunchStatus launchStatus2 = LaunchStatus.Env.INSTANCE;
                if (launchStatus.compareTo(launchStatus2) >= 0) {
                    launchStatus2 = curFileInfoStatus.status;
                }
                Integer num = curFileInfoStatus.processId;
                if (num != null) {
                    iMyPid = num.intValue();
                } else {
                    iMyPid = Process.myPid();
                }
                Class<? extends Activity> cls2 = cls;
                if (cls2 != null) {
                    C485770Iua c485770Iua = this.a;
                    if (Intrinsics.areEqual(cls2, c485770Iua.LIZIZ)) {
                        i = 1;
                    } else if (Intrinsics.areEqual(cls2, c485770Iua.LIZJ)) {
                        i = 2;
                    } else if (Intrinsics.areEqual(cls2, c485770Iua.LIZLLL)) {
                        i = 3;
                    } else if (Intrinsics.areEqual(cls2, c485770Iua.LJ)) {
                        i = 4;
                    } else {
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("indexId:");
                        sb.append(c485770Iua.LIZ);
                        sb.append(" bind not exist Activity:");
                        sb.append(cls2);
                        sb.append(' ');
                        throw new Exception(StringBuilderCache.release(sb));
                    }
                    numValueOf = Integer.valueOf(i);
                } else {
                    numValueOf = null;
                }
                FileNameInfo fileNameInfoCreate = FileNameInfo.Companion.create(curFileInfoStatus.indexId, curFileInfoStatus.mainId, curFileInfoStatus.appId, launchStatus2, curFileInfoStatus.isForeground, curFileInfoStatus.versionCode, curFileInfoStatus.activeRt, Integer.valueOf(iMyPid), numValueOf, curFileInfoStatus.uniqueId);
                booleanRef.element = this.a.updateFileInfo(fileNameInfoCreate);
            }
        });
        return booleanRef.element;
    }

    @Override // com.tt.miniapp.process.manager.base.LaunchInfo
    public final boolean envReady(final long j) {
        final Ref.BooleanRef booleanRef = new Ref.BooleanRef();
        InteractLaunchInfoPool.LIZ(new Runnable() { // from class: X.0Iui
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                FileNameInfo curFileInfoStatus = this.a.getCurFileInfoStatus();
                if (curFileInfoStatus == null) {
                    return;
                }
                LaunchStatus launchStatus = curFileInfoStatus.status;
                LaunchStatus.Ready ready = LaunchStatus.Ready.INSTANCE;
                if (launchStatus.compareTo(ready) >= 0) {
                    return;
                }
                FileNameInfo fileNameInfoCreate = FileNameInfo.Companion.create(curFileInfoStatus.indexId, curFileInfoStatus.mainId, curFileInfoStatus.appId, ready, curFileInfoStatus.isForeground, j, curFileInfoStatus.activeRt, curFileInfoStatus.processId, curFileInfoStatus.activityId, curFileInfoStatus.uniqueId);
                booleanRef.element = this.a.updateFileInfo(fileNameInfoCreate);
            }
        });
        return booleanRef.element;
    }

    @Override // com.tt.miniapp.process.manager.base.LaunchInfo
    public final boolean setForeBackground(final boolean z) {
        final Ref.BooleanRef booleanRef = new Ref.BooleanRef();
        InteractLaunchInfoPool.LIZ(new Runnable() { // from class: X.0Iuj
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                boolean z2;
                long jElapsedRealtime;
                FileNameInfo curFileInfoStatus = this.a.getCurFileInfoStatus();
                if (curFileInfoStatus == null || (z2 = z) == curFileInfoStatus.isForeground) {
                    return;
                }
                FileNameInfo.Companion companion = FileNameInfo.Companion;
                int i = curFileInfoStatus.indexId;
                int i2 = curFileInfoStatus.mainId;
                String str = curFileInfoStatus.appId;
                LaunchStatus launchStatus = curFileInfoStatus.status;
                long j = curFileInfoStatus.versionCode;
                if (z2) {
                    jElapsedRealtime = SystemClock.elapsedRealtime();
                } else {
                    jElapsedRealtime = curFileInfoStatus.activeRt;
                }
                booleanRef.element = this.a.updateFileInfo(companion.create(i, i2, str, launchStatus, z2, j, jElapsedRealtime, curFileInfoStatus.processId, curFileInfoStatus.activityId, curFileInfoStatus.uniqueId));
            }
        });
        return booleanRef.element;
    }

    @Override // com.tt.miniapp.process.manager.base.LaunchInfo
    public final boolean bindContext(final String uniqueId) {
        Intrinsics.checkNotNullParameter(uniqueId, "uniqueId");
        final Ref.BooleanRef booleanRef = new Ref.BooleanRef();
        InteractLaunchInfoPool.LIZ(new Runnable() { // from class: X.0Iuh
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                int iMyPid;
                FileNameInfo curFileInfoStatus = this.a.getCurFileInfoStatus();
                if (curFileInfoStatus == null || curFileInfoStatus.uniqueId != null) {
                    return;
                }
                LaunchStatus launchStatus = curFileInfoStatus.status;
                LaunchStatus launchStatus2 = LaunchStatus.Env.INSTANCE;
                if (launchStatus.compareTo(launchStatus2) >= 0) {
                    launchStatus2 = curFileInfoStatus.status;
                }
                Integer num = curFileInfoStatus.processId;
                if (num != null) {
                    iMyPid = num.intValue();
                } else {
                    iMyPid = Process.myPid();
                }
                FileNameInfo fileNameInfoCreate = FileNameInfo.Companion.create(curFileInfoStatus.indexId, curFileInfoStatus.mainId, curFileInfoStatus.appId, launchStatus2, curFileInfoStatus.isForeground, curFileInfoStatus.versionCode, curFileInfoStatus.activeRt, Integer.valueOf(iMyPid), curFileInfoStatus.activityId, uniqueId);
                booleanRef.element = this.a.updateFileInfo(fileNameInfoCreate);
            }
        });
        return booleanRef.element;
    }

    public final boolean updateFileInfo(FileNameInfo fileNameInfo) {
        File localInfoFile = getLocalInfoFile();
        File file = new File((File) InteractLaunchInfoPool.LIZLLL.getValue(), fileNameInfo.toFileName());
        try {
            if (localInfoFile != null) {
                return localInfoFile.renameTo(file);
            }
            return file.createNewFile();
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.bd.ap.int4.pro3.man.int119", "ufii", "java/lang/Exception", ProfileManager.VERSION);
            return false;
        }
    }

    @Override // com.tt.miniapp.process.manager.base.LaunchInfo
    public final void bindSchema(MiniAppLaunchConfig launchConfig, final SchemaInfo schema) {
        Intrinsics.checkNotNullParameter(launchConfig, "launchConfig");
        Intrinsics.checkNotNullParameter(schema, "schema");
        synchronized (this) {
            String bindAppId = getBindAppId();
            if (bindAppId != null && !Intrinsics.areEqual(bindAppId, schema.getAppId())) {
                throw new Exception("can not reBind");
            }
            final long jElapsedRealtime = SystemClock.elapsedRealtime();
            setMSchema(schema);
            setMLaunchConfig(launchConfig);
            InteractLaunchInfoPool.LIZ(new Runnable() { // from class: X.0Iub
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    if (this.a.getCurFileInfoStatus() == null) {
                        this.a.updateFileInfo(FileNameInfo.Companion.create(this.a.LIZ, InteractLaunchInfoPool.LIZJ, schema.getAppId(), LaunchStatus.Bind.INSTANCE, false, 0L, jElapsedRealtime, null, null, null));
                        String str = this.a.LJFF;
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("bindSchema:");
                        sb.append(this.a.LIZ);
                        sb.append(" appId:");
                        sb.append(schema.getAppId());
                        BdpLogger.i(str, StringBuilderCache.release(sb));
                    }
                }
            });
        }
    }

    public C485770Iua(int i, Class<? extends Activity> activity, Class<? extends Activity> floatActivity, Class<? extends Activity> stackActivity, Class<? extends Activity> floatStackActivity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(floatActivity, "floatActivity");
        Intrinsics.checkNotNullParameter(stackActivity, "stackActivity");
        Intrinsics.checkNotNullParameter(floatStackActivity, "floatStackActivity");
        this.LIZ = i;
        this.LIZIZ = activity;
        this.LIZJ = floatActivity;
        this.LIZLLL = stackActivity;
        this.LJ = floatStackActivity;
        this.LJFF = "InteractAppXLaunchInfo";
    }
}
