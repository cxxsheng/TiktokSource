package X;

import Y.ARunnableS11S0200100_27;
import android.content.Context;
import android.os.Debug;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.crash.Npth;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.sweep.tools.collector.BaseCollector;
import com.bytedance.tailor.Tailor;
import com.google.gson.Gson;
import com.ss.android.ugc.aweme.keva.KevaSpAopHook;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import java.io.File;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ExecutorService;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Triple;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.io.FilesKt__FileReadWriteKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;

/* renamed from: X.0irK, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1262870irK extends BaseCollector {
    public C1262510iqk LJFF;
    public final String LIZLLL = "last_dump_time_";
    public final String LJ = "liko_hprof_dump";
    public long LJI = 86400000;

    @Override // com.bytedance.sweep.tools.collector.BaseCollector, X.InterfaceC1262660iqz
    public final List<C1262700ir3> LIZLLL() {
        Unit unit;
        File[] fileArrListFiles;
        long j = -1;
        C1261880ipj.LIZ(2, -1L, "");
        ArrayList arrayList = new ArrayList();
        C1261800ipb c1261800ipb = this.LIZIZ;
        if (c1261800ipb == null) {
            return arrayList;
        }
        try {
            String str = C1262920irP.LIZ;
            Intrinsics.checkNotNull(c1261800ipb);
            File fileLIZLLL = C1262920irP.LIZLLL(c1261800ipb.LIZ, "liko");
            if (fileLIZLLL != null && (fileArrListFiles = fileLIZLLL.listFiles()) != null) {
                int length = fileArrListFiles.length;
                int i = 0;
                while (i < length) {
                    File dumpDir = fileArrListFiles[i];
                    C1261880ipj.LIZ(3, j, "");
                    Intrinsics.checkNotNullExpressionValue(dumpDir, "dumpDir");
                    Triple tripleLJI = LJI(dumpDir);
                    if (tripleLJI == null) {
                        C444910HPy.LIZJ(dumpDir);
                    } else {
                        C1261880ipj.LIZ(4, j, ((C1262860irJ) tripleLJI.getThird()).LIZJ());
                        String str2 = C1262920irP.LIZ;
                        File file = new File(dumpDir, ".mini.hprof");
                        if (file.exists()) {
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_delete(file);
                        }
                        long jCurrentTimeMillis = System.currentTimeMillis();
                        C1261880ipj.LIZ(5, j, ((C1262860irJ) tripleLJI.getThird()).LIZJ());
                        if (!Tailor.isHprofValid(((File) tripleLJI.getFirst()).getAbsolutePath())) {
                            C444910HPy.LIZJ(dumpDir);
                        } else {
                            Tailor.tailorHprof(((File) tripleLJI.getFirst()).getAbsolutePath(), file.getAbsolutePath());
                            long jCurrentTimeMillis2 = System.currentTimeMillis();
                            C1261880ipj.LIZ(6, jCurrentTimeMillis2 - jCurrentTimeMillis, ((C1262860irJ) tripleLJI.getThird()).LIZJ());
                            File file2 = new File(dumpDir, C1262920irP.LIZLLL);
                            if (file2.exists()) {
                                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_delete(file2);
                            }
                            C1261880ipj.LIZ(7, -1L, ((C1262860irJ) tripleLJI.getThird()).LIZJ());
                            String absolutePath = dumpDir.getAbsolutePath();
                            Intrinsics.checkNotNullExpressionValue(absolutePath, "dumpDir.absolutePath");
                            String name = file2.getName();
                            Intrinsics.checkNotNullExpressionValue(name, "zipFile.name");
                            C444900HPx.LIZIZ(absolutePath, name, CollectionsKt__CollectionsJVMKt.listOf(file.getAbsolutePath()));
                            C1261880ipj.LIZ(8, System.currentTimeMillis() - jCurrentTimeMillis2, ((C1262860irJ) tripleLJI.getThird()).LIZJ());
                            if (file2.exists() && file2.length() > 0) {
                                String str3 = (String) tripleLJI.getSecond();
                                String strLIZJ = ((C1262860irJ) tripleLJI.getThird()).LIZJ();
                                if (strLIZJ == null) {
                                    strLIZJ = "";
                                }
                                arrayList.add(new C1262700ir3(2, file2, str3, dumpDir, strLIZJ));
                            }
                        }
                    }
                    i++;
                    j = -1;
                }
                unit = Unit.INSTANCE;
            } else {
                unit = null;
            }
            Result.m1866constructorimpl(unit);
            return arrayList;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.sw.t.collector.HprofCollector", "getAllUploadFileInfo", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th));
            return arrayList;
        }
    }

    @Override // com.bytedance.sweep.tools.collector.BaseCollector, X.InterfaceC1262660iqz
    public final void LIZIZ(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        C1262920irP.LIZ(context, "liko");
    }

    @Override // com.bytedance.sweep.tools.collector.BaseCollector
    public final void LJ(C1261800ipb config) {
        Intrinsics.checkNotNullParameter(config, "config");
        super.LJ(config);
        LIZ(config);
    }

    @Override // com.bytedance.sweep.tools.collector.BaseCollector, X.InterfaceC1262660iqz
    public final void LIZ(C1261800ipb config) {
        boolean zLJFF;
        int iLJ;
        Intrinsics.checkNotNullParameter(config, "config");
        super.LIZ(config);
        C1261800ipb c1261800ipb = this.LIZIZ;
        if (c1261800ipb == null) {
            return;
        }
        Intrinsics.checkNotNull(c1261800ipb);
        if (c1261800ipb.LJI.containsKey(2)) {
            C1261800ipb c1261800ipb2 = this.LIZIZ;
            Intrinsics.checkNotNull(c1261800ipb2);
            String str = (String) ((LinkedHashMap) c1261800ipb2.LJI).get(2);
            if (str != null) {
                Gson gson = C1261760ipX.LIZ;
                C1262510iqk c1262510iqk = (C1262510iqk) GsonProtectorUtils.fromJson(C1261760ipX.LIZ, str, C1262510iqk.class);
                this.LJFF = c1262510iqk;
                if (c1262510iqk == null) {
                    zLJFF = false;
                } else {
                    zLJFF = c1262510iqk.LJFF();
                }
                this.LIZ = zLJFF;
                if (c1262510iqk != null && (iLJ = c1262510iqk.LJ()) > 0) {
                    this.LJI = iLJ * 60 * 60 * 1000;
                }
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:36:0x00c3  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static kotlin.Triple LJI(java.io.File r13) {
        /*
            java.lang.String r9 = "1"
            java.lang.String r8 = "java/lang/Throwable"
            java.lang.String r7 = "chdumdir"
            java.lang.String r6 = "c.b.sw.t.collector.HprofCollector"
            java.lang.String r0 = X.C1262920irP.LIZ
            java.lang.String r0 = "dir"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r13, r0)
            java.io.File r5 = new java.io.File
            java.lang.String r0 = "dump.hprof"
            r5.<init>(r13, r0)
            java.io.File r1 = new java.io.File
            java.lang.String r0 = X.C1262920irP.LIZ
            r1.<init>(r13, r0)
            r1.exists()
            boolean r0 = r5.exists()
            r4 = 0
            if (r0 != 0) goto L28
            return r4
        L28:
            long r10 = r5.length()
            r1 = 0
            int r0 = (r10 > r1 ? 1 : (r10 == r1 ? 0 : -1))
            if (r0 != 0) goto L33
            return r4
        L33:
            java.io.File r10 = X.C1262920irP.LJ(r13)
            boolean r0 = r10.exists()
            java.lang.String r3 = ""
            if (r0 == 0) goto Lc9
            r12 = 1
            java.lang.String r3 = kotlin.io.FilesKt.readText$default(r10, r4, r12, r4)     // Catch: java.lang.Throwable -> Lb4
            com.google.gson.Gson r11 = X.C1261760ipX.LIZ     // Catch: java.lang.Throwable -> Lb4
            java.lang.Class<X.0irJ> r0 = X.C1262860irJ.class
            java.lang.Object r2 = r11.fromJson(r3, r0)     // Catch: java.lang.Throwable -> Lb4
            X.0irJ r2 = (X.C1262860irJ) r2     // Catch: java.lang.Throwable -> Lb4
            int r0 = r2.LIZLLL()     // Catch: java.lang.Throwable -> Lb7
            int r0 = r0 + 1
            r2.LJIILLIIL(r0)     // Catch: java.lang.Throwable -> Lb7
            java.io.File r1 = new java.io.File     // Catch: java.lang.Throwable -> L9c
            java.lang.String r0 = X.C1262920irP.LIZJ     // Catch: java.lang.Throwable -> L9c
            r1.<init>(r13, r0)     // Catch: java.lang.Throwable -> L9c
            boolean r0 = r1.exists()     // Catch: java.lang.Throwable -> L9c
            if (r0 == 0) goto La0
            java.lang.String r1 = kotlin.io.FilesKt.readText$default(r1, r4, r12, r4)     // Catch: java.lang.Throwable -> L9c
            java.lang.Class<X.04di> r0 = X.C1185904di.class
            java.lang.Object r11 = r11.fromJson(r1, r0)     // Catch: java.lang.Throwable -> L9c
            X.04di r11 = (X.C1185904di) r11     // Catch: java.lang.Throwable -> L9c
            java.util.Map r0 = r11.LIZ()     // Catch: java.lang.Throwable -> L9c
            if (r0 == 0) goto La0
            boolean r0 = r0.isEmpty()     // Catch: java.lang.Throwable -> L9c
            if (r0 != 0) goto La0
            java.util.Map r0 = r2.LIZIZ()     // Catch: java.lang.Throwable -> L9c
            if (r0 != 0) goto L8a
            java.util.Map r0 = r11.LIZ()     // Catch: java.lang.Throwable -> L9c
            r2.LJIIIIZZ(r0)     // Catch: java.lang.Throwable -> L9c
            goto La0
        L8a:
            java.util.Map r1 = r2.LIZIZ()     // Catch: java.lang.Throwable -> L9c
            kotlin.jvm.internal.Intrinsics.checkNotNull(r1)     // Catch: java.lang.Throwable -> L9c
            java.util.Map r0 = r11.LIZ()     // Catch: java.lang.Throwable -> L9c
            kotlin.jvm.internal.Intrinsics.checkNotNull(r0)     // Catch: java.lang.Throwable -> L9c
            r1.putAll(r0)     // Catch: java.lang.Throwable -> L9c
            goto La0
        L9c:
            r0 = move-exception
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r0, r6, r7, r8, r9)     // Catch: java.lang.Throwable -> Lb7
        La0:
            com.google.gson.Gson r0 = X.C1261760ipX.LIZ     // Catch: java.lang.Throwable -> Lb7
            java.lang.String r1 = r0.toJson(r2)     // Catch: java.lang.Throwable -> Lb7
            java.lang.String r0 = "GsonUtil.getGson().toJson(info)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r0)     // Catch: java.lang.Throwable -> Lb7
            r0 = 2
            kotlin.io.FilesKt.writeText$default(r10, r1, r4, r0, r4)     // Catch: java.lang.Throwable -> Lb1
            r3 = r1
            goto Lbd
        Lb1:
            r0 = move-exception
            r3 = r1
            goto Lb8
        Lb4:
            r0 = move-exception
            r2 = r4
            goto Lb8
        Lb7:
            r0 = move-exception
        Lb8:
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r0, r6, r7, r8, r9)
            if (r2 == 0) goto Lc9
        Lbd:
            boolean r0 = r2.LJ()
            if (r0 == 0) goto Lc9
            kotlin.Triple r0 = new kotlin.Triple
            r0.<init>(r5, r3, r2)
            return r0
        Lc9:
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1262870irK.LJI(java.io.File):kotlin.Triple");
    }

    @Override // com.bytedance.sweep.tools.collector.BaseCollector, X.InterfaceC1262660iqz
    public final void LIZJ(final Context context, final Map map, final boolean z) {
        String str;
        String str2;
        Intrinsics.checkNotNullParameter(context, "context");
        if (!this.LIZ || this.LJFF == null) {
            return;
        }
        final String str3 = (String) map.get("sub_type");
        String str4 = "";
        if (str3 == null) {
            str3 = "";
        }
        long j = KevaSpAopHook.getSharedPreferences(context, this.LJ, 0).getLong(Intrinsics.stringPlus(this.LIZLLL, str3), 0L);
        C1261800ipb c1261800ipb = this.LIZIZ;
        if (c1261800ipb == null) {
            str = null;
        } else {
            str = c1261800ipb.LJIIIZ;
        }
        if (!StringsKt__StringsJVMKt.equals$default(str, "local_test", false, 2, null)) {
            C1261800ipb c1261800ipb2 = this.LIZIZ;
            if (c1261800ipb2 == null) {
                str2 = null;
            } else {
                str2 = c1261800ipb2.LJIIIZ;
            }
            if (!StringsKt__StringsJVMKt.equals$default(str2, "qtp", false, 2, null) && !map.containsKey("force_dump") && System.currentTimeMillis() - j < this.LJI) {
                String str5 = (String) map.get("sub_type");
                if (str5 != null) {
                    str4 = str5;
                }
                C1261880ipj.LIZ(-1, -1L, str4);
                return;
            }
        }
        Runnable runnable = new Runnable() { // from class: X.0irO
            @Override // java.lang.Runnable
            public final void run() {
                C1262870irK this$0 = this.a;
                Context context2 = context;
                String subType = str3;
                Map map2 = map;
                boolean z2 = z;
                Intrinsics.checkNotNullParameter(this$0, "this$0");
                Intrinsics.checkNotNullParameter(context2, "$context");
                Intrinsics.checkNotNullParameter(subType, "$subType");
                try {
                    KevaSpAopHook.getSharedPreferences(context2, this$0.LJ, 0).edit().putLong(Intrinsics.stringPlus(this$0.LIZLLL, subType), System.currentTimeMillis()).apply();
                    File fileLIZIZ = C1262920irP.LIZIZ(context2, "liko");
                    Object objValueOf = null;
                    if (fileLIZIZ != null) {
                        C1262860irJ c1262860irJLIZ = C1262850irI.LIZ(context2, map2);
                        String infoJson = C1261760ipX.LIZ.toJson(c1262860irJLIZ);
                        String absolutePath = C1262920irP.LJ(fileLIZIZ).getAbsolutePath();
                        Intrinsics.checkNotNullExpressionValue(absolutePath, "MemoryFileUtils.parseInfoFile(it).absolutePath");
                        File fileLIZ = C444910HPy.LIZ(absolutePath, true);
                        if (fileLIZ != null) {
                            Intrinsics.checkNotNullExpressionValue(infoJson, "infoJson");
                            FilesKt__FileReadWriteKt.writeText$default(fileLIZ, infoJson, null, 2, null);
                        }
                        File file = new File(fileLIZIZ, "dump.hprof");
                        long jCurrentTimeMillis = System.currentTimeMillis();
                        C1261880ipj.LIZ(0, -1L, c1262860irJLIZ.LIZJ());
                        if (!z2) {
                            Npth.dumpHprof(file.getAbsolutePath());
                            TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
                            QmiHandler.setName2(transmitHandler, "HprofCollector_dump$lambda-5");
                            objValueOf = Boolean.valueOf(transmitHandler.postDelayed(new ARunnableS11S0200100_27(file, c1262860irJLIZ, jCurrentTimeMillis, 0), 60000L));
                        } else {
                            Debug.dumpHprofData(file.getAbsolutePath());
                            C1261880ipj.LIZ(1, System.currentTimeMillis() - jCurrentTimeMillis, c1262860irJLIZ.LIZJ());
                            objValueOf = Unit.INSTANCE;
                        }
                    }
                    Result.m1866constructorimpl(objValueOf);
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.b.sw.t.collector.HprofCollector", "dump$lambda-5", "java/lang/Throwable", ProfileManager.VERSION);
                    Result.m1866constructorimpl(ResultKt.createFailure(th));
                }
            }
        };
        if (z) {
            runnable.run();
        } else {
            ((ExecutorService) this.LIZJ.getValue()).execute(runnable);
        }
    }
}
