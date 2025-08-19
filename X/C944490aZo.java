package X;

import android.app.Application;
import android.content.Context;
import android.content.SharedPreferences;
import com.GlobalProxyLancet;
import com.bytedance.android.live.room.IRoomService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livehostapi.foundation.IHostContext;
import com.bytedance.android.livesdk.chatroom.RoomContext;
import com.bytedance.android.livesdkapi.depend.live.ILiveRoomService;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.crash.Npth;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.services.apm.api.IFileUploadCallback;
import com.bytedance.tailor.Tailor;
import com.ss.android.ugc.aweme.keva.KevaSpAopHook;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.zip.ZipEntry;
import java.util.zip.ZipOutputStream;
import kotlin.internal.ProgressionUtilKt;
import kotlin.io.CloseableKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0aZo, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class C944490aZo {
    public static volatile boolean LIZ;
    public static final C944510aZq LIZIZ = new C944510aZq(new C445580HSn(), new InterfaceC944540aZt() { // from class: X.0aZv
        @Override // X.InterfaceC944540aZt
        public final File LIZ(Context context, File hprofFile) {
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(hprofFile, "hprofFile");
            try {
                Npth.dumpHprof(hprofFile.getAbsolutePath());
                long progressionLastElement = ProgressionUtilKt.getProgressionLastElement(0L, 180000L, 500L);
                long j = 0;
                if (0 <= progressionLastElement) {
                    while (!hprofFile.exists()) {
                        try {
                            Thread.sleep(500L);
                        } catch (InterruptedException e) {
                            CatcherTrace.reportThrowable(e, "c.b.a.li.pe.hpr.npt1", "dumhp", "java/lang/InterruptedException", ProfileManager.VERSION);
                        }
                        if (j != progressionLastElement) {
                            j += 500;
                        } else {
                            return hprofFile;
                        }
                    }
                    return hprofFile;
                }
                return hprofFile;
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.a.li.pe.hpr.npt1", "dumhp", "java/lang/Throwable", ProfileManager.VERSION);
                if (hprofFile.exists()) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_delete(hprofFile);
                }
                return null;
            }
        }
    });
    public static final AtomicBoolean LIZJ = new AtomicBoolean(true);

    @JvmStatic
    public static final boolean LIZ() {
        RoomContext roomContextLIZLLL;
        C944500aZp value = C915000ZoF.LIZ.getValue();
        boolean z = value.LIZ;
        if (z && value.LIZLLL) {
            return true;
        }
        if ((!z && !value.LIZLLL) || (roomContextLIZLLL = C04YG.LIZLLL(RoomContext.R9, null, 0L, 3)) == null) {
            return false;
        }
        if (roomContextLIZLLL.isAnchor().getValue().booleanValue()) {
            if (value.LIZ) {
                return true;
            }
        } else if (value.LIZLLL) {
            return true;
        }
        return false;
    }

    public static void LIZIZ(HashMap map) {
        Long lValueOf;
        map.put("dump_type", "threshold");
        Room currentRoom = ((ILiveRoomService) ServiceManager.LJIIJ(IRoomService.class)).getCurrentRoom();
        if (currentRoom != null) {
            lValueOf = Long.valueOf(currentRoom.getRoomId());
        } else {
            lValueOf = null;
        }
        map.put("room_id", String.valueOf(lValueOf));
        C2359291HGy.LIZLLL().sendLog("ttlive_start_live_dump_info", map, new Object[0]);
    }

    @JvmStatic
    public static final void LIZJ(Map<String, Long> map) {
        Application applicationLIZ;
        Long l;
        long jCurrentTimeMillis;
        InterfaceC445590HSo c445580HSn;
        File file;
        SharedPreferences.Editor editorEdit;
        SharedPreferences.Editor editorPutLong;
        File fileCom_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getExternalFilesDir;
        File[] fileArrListFiles;
        if (map != null && (applicationLIZ = C442650HHg.LIZ()) != null && !LIZ && (l = map.get("mem_java_used")) != null) {
            long jLongValue = l.longValue();
            long jMaxMemory = Runtime.getRuntime().maxMemory();
            if (jLongValue > 0 && jMaxMemory > 0) {
                C944500aZp value = C915000ZoF.LIZ.getValue();
                long j = (jLongValue * 100) / jMaxMemory;
                final File file2 = null;
                if (j < value.LJFF) {
                    if (LIZJ.getAndSet(false) && (fileCom_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getExternalFilesDir = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getExternalFilesDir(applicationLIZ, "live.hprofdumpper")) != null && fileCom_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getExternalFilesDir.exists() && (fileArrListFiles = fileCom_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getExternalFilesDir.listFiles()) != null) {
                        for (File file3 : fileArrListFiles) {
                            if (file3 != null) {
                                if (Intrinsics.areEqual(file3.getName(), "dump.zip")) {
                                    file2 = file3;
                                } else {
                                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_delete(file3);
                                }
                            }
                        }
                        if (file2 != null && file2.exists()) {
                            final File file4 = new File(fileCom_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getExternalFilesDir, "dump.zip.bak");
                            if (file4.exists()) {
                                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_delete(file4);
                            }
                            if (!file2.renameTo(file4)) {
                                if (file2.exists()) {
                                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_delete(file2);
                                    return;
                                }
                                return;
                            } else {
                                LIZ = true;
                                C944510aZq c944510aZq = LIZIZ;
                                IFileUploadCallback iFileUploadCallback = new IFileUploadCallback() { // from class: X.0aZr
                                    @Override // com.bytedance.services.apm.api.IFileUploadCallback
                                    public final void onSuccess() {
                                        boolean z = C944490aZo.LIZ;
                                        C944490aZo.LIZLLL(file4, true);
                                    }

                                    @Override // com.bytedance.services.apm.api.IFileUploadCallback
                                    public final void onFail(String str) {
                                        boolean z = C944490aZo.LIZ;
                                        C944490aZo.LIZLLL(file4, false);
                                    }
                                };
                                c944510aZq.getClass();
                                c944510aZq.LIZ.LIZ(file4, iFileUploadCallback);
                                return;
                            }
                        }
                        return;
                    }
                    return;
                }
                long jCurrentTimeMillis2 = System.currentTimeMillis();
                if (C944550aZu.LIZ == null) {
                    C944550aZu.LIZ = KevaSpAopHook.getSharedPreferences(applicationLIZ, "live_hprofdumpper_sp", 0);
                }
                SharedPreferences sharedPreferences = C944550aZu.LIZ;
                if (sharedPreferences == null) {
                    jCurrentTimeMillis = System.currentTimeMillis();
                } else {
                    jCurrentTimeMillis = sharedPreferences.getLong("last_dump_time", 0L);
                }
                if (jCurrentTimeMillis2 - jCurrentTimeMillis < value.LIZ()) {
                    return;
                }
                if (C944550aZu.LIZ == null) {
                    C944550aZu.LIZ = KevaSpAopHook.getSharedPreferences(applicationLIZ, "live_hprofdumpper_sp", 0);
                }
                SharedPreferences sharedPreferences2 = C944550aZu.LIZ;
                if (sharedPreferences2 != null && (editorEdit = sharedPreferences2.edit()) != null && (editorPutLong = editorEdit.putLong("last_dump_time", jCurrentTimeMillis2)) != null) {
                    editorPutLong.apply();
                }
                C944510aZq c944510aZq2 = LIZIZ;
                if (Intrinsics.areEqual(value.LIZIZ, "ttlive")) {
                    c445580HSn = new C930610aDQ();
                } else {
                    c445580HSn = new C445580HSn();
                }
                c944510aZq2.getClass();
                c944510aZq2.LIZ = c445580HSn;
                IHostContext iHostContext = (IHostContext) ServiceManager.getService(IHostContext.class);
                if (iHostContext == null || iHostContext.getServerDeviceId() == null) {
                    return;
                }
                HashMap map2 = new HashMap();
                File fileCom_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getExternalFilesDir2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getExternalFilesDir(applicationLIZ, "live.hprofdumpper");
                if (fileCom_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getExternalFilesDir2 == null || (!fileCom_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getExternalFilesDir2.exists() && !fileCom_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getExternalFilesDir2.mkdirs())) {
                    file = null;
                } else {
                    file = new File(fileCom_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getExternalFilesDir2, "dump.hprof");
                }
                if (file != null) {
                    map2.put("dump_status", "start");
                    LIZIZ(map2);
                    File fileLIZ = c944510aZq2.LIZIZ.LIZ(applicationLIZ, file);
                    if (fileLIZ != null && fileLIZ.exists() && fileLIZ.length() > 0) {
                        map2.put("dump_status", "dump_success");
                        LIZIZ(map2);
                        if (value.LJ && fileLIZ.length() >= 104857600) {
                            File file5 = new File(fileLIZ.getParentFile(), "mini.hprof");
                            try {
                                Tailor.tailorHprof(fileLIZ.getAbsolutePath(), file5.getAbsolutePath());
                            } catch (Throwable th) {
                                CatcherTrace.reportThrowable(th, "c.b.a.li.pe.hpr1", "crohp", "java/lang/Throwable", ProfileManager.VERSION);
                                if (file5.exists()) {
                                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_delete(file5);
                                }
                                file5 = null;
                            }
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_delete(fileLIZ);
                            if (file5 == null) {
                                HashMap map3 = new HashMap();
                                map3.put("dump_status", "crop_fail");
                                LIZIZ(map3);
                                return;
                            }
                            fileLIZ = file5;
                        }
                        File file6 = new File(fileLIZ.getParentFile(), "dump.zip");
                        try {
                            ZipOutputStream zipOutputStream = new ZipOutputStream(new FileOutputStream(file6));
                            try {
                                zipOutputStream.putNextEntry(new ZipEntry(fileLIZ.getName()));
                                LJ(fileLIZ, zipOutputStream);
                                zipOutputStream.closeEntry();
                                CloseableKt.closeFinally(zipOutputStream, null);
                                file2 = file6;
                            } catch (Throwable th2) {
                                th = th2;
                                try {
                                    CatcherTrace.reportThrowable(th, "c.b.a.li.pe.hpr1", "z", "java/lang/Throwable", ProfileManager.VERSION);
                                    try {
                                        throw th;
                                    } catch (Throwable th3) {
                                        th = th3;
                                        CloseableKt.closeFinally(zipOutputStream, th);
                                        throw th;
                                    }
                                } catch (Throwable th4) {
                                    th = th4;
                                    th = null;
                                }
                            }
                        } catch (Throwable th5) {
                            CatcherTrace.reportThrowable(th5, "c.b.a.li.pe.hpr1", "z", "java/lang/Throwable", ProfileManager.VERSION);
                            if (file6.exists()) {
                                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_delete(file6);
                            }
                        }
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_delete(fileLIZ);
                        if (file2 == null) {
                            map2.put("dump_status", "zip_fail");
                            LIZIZ(map2);
                            return;
                        }
                        LIZ = true;
                        C944510aZq c944510aZq3 = LIZIZ;
                        IFileUploadCallback iFileUploadCallback2 = new IFileUploadCallback() { // from class: X.0aZs
                            @Override // com.bytedance.services.apm.api.IFileUploadCallback
                            public final void onSuccess() {
                                boolean z = C944490aZo.LIZ;
                                C944490aZo.LIZLLL(file2, true);
                            }

                            @Override // com.bytedance.services.apm.api.IFileUploadCallback
                            public final void onFail(String str) {
                                boolean z = C944490aZo.LIZ;
                                C944490aZo.LIZLLL(file2, false);
                            }
                        };
                        c944510aZq3.getClass();
                        c944510aZq3.LIZ.LIZ(file2, iFileUploadCallback2);
                        return;
                    }
                }
                map2.put("dump_status", "dump_fail");
                LIZIZ(map2);
            }
        }
    }

    public static void LIZLLL(File file, boolean z) {
        String str;
        HashMap map = new HashMap();
        if (z) {
            str = "upload_success";
        } else {
            str = "upload_fail";
        }
        map.put("dump_status", str);
        LIZIZ(map);
        if (file.exists()) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_delete(file);
        }
        LIZ = false;
    }

    public static void LJ(File file, ZipOutputStream zipOutputStream) throws Throwable {
        FileInputStream fileInputStream = new FileInputStream(file);
        Throwable th = null;
        try {
            byte[] bArr = new byte[4096];
            while (true) {
                int i = fileInputStream.read(bArr);
                if (i >= 0) {
                    zipOutputStream.write(bArr, 0, i);
                } else {
                    CloseableKt.closeFinally(fileInputStream, null);
                    return;
                }
            }
        } catch (Throwable th2) {
            try {
                CatcherTrace.reportThrowable(th2, "c.b.a.li.pe.hpr1", "wrfitz", "java/lang/Throwable", ProfileManager.VERSION);
            } catch (Throwable th3) {
                th = th3;
            }
            try {
                throw th2;
            } catch (Throwable th4) {
                th = th4;
                th = th2;
                CloseableKt.closeFinally(fileInputStream, th);
                throw th;
            }
        }
    }
}
