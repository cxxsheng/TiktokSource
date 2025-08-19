package X;

import android.os.Build;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.libcore.context.SAppContext;
import com.bytedance.libcore.datastore.GenUploadInfoRes;
import com.bytedance.libcore.datastore.RecordFileRes;
import com.bytedance.libcore.network.IFileApi;
import com.bytedance.lightleakcananry.LightLeakCanary;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.Gson;
import io.reactivex.Single;
import io.reactivex.functions.Consumer;
import io.reactivex.schedulers.Schedulers;
import java.io.File;
import kotlin.io.FilesKt__UtilsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0j7H, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1272760j7H {
    public static long LIZ;
    public static final /* synthetic */ int LIZIZ = 0;

    public static void LIZJ(File file, boolean z, boolean z2) {
        C1273100j7p c1273100j7p = C1273100j7p.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("uploadFinish ");
        sb.append(z);
        sb.append(" success ");
        sb.append(z2);
        sb.append(' ');
        sb.append((Object) file.getName());
        c1273100j7p.log("HprofService", StringBuilderCache.release(sb));
        if (file.exists()) {
            if (z2 || !z) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_delete(file);
            }
        }
    }

    public static void LIZ(double d, long j, File parentDir, File targetZipFile) {
        Intrinsics.checkNotNullParameter(parentDir, "parentDir");
        Intrinsics.checkNotNullParameter(targetZipFile, "targetZipFile");
        if (!SAppContext.LIZ.LIZIZ()) {
            return;
        }
        C1273100j7p c1273100j7p = C1273100j7p.LIZ;
        int i = Build.VERSION.SDK_INT;
        c1273100j7p.log("HprofService", Intrinsics.stringPlus("dumpMemoryAndUpload SDK_INT ", Integer.valueOf(i)));
        if (i > 32) {
            return;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (jCurrentTimeMillis - LIZ < 5000) {
            return;
        }
        LIZ = jCurrentTimeMillis;
        try {
            boolean z = LightLeakCanary.LIZ;
            if (LightLeakCanary.LJFF() < d) {
                return;
            }
            if (parentDir.exists()) {
                FilesKt__UtilsKt.deleteRecursively(parentDir);
            }
            parentDir.mkdirs();
            if (parentDir.getFreeSpace() < Runtime.getRuntime().maxMemory() * 1.5d) {
                c1273100j7p.log("HprofService", "freeSize not enough");
                return;
            }
            Runtime.getRuntime().gc();
            c1273100j7p.log("HprofService", "dumpHprof");
            C1272770j7I.LIZ(j, parentDir, targetZipFile);
            c1273100j7p.log("HprofService", Intrinsics.stringPlus("dumpHprof end ", Long.valueOf(System.currentTimeMillis() - j)));
            c1273100j7p.log("HprofService", Intrinsics.stringPlus("targetZipFile exists ", Boolean.valueOf(targetZipFile.exists())));
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.lib.n.hp", "dummem2", "java/lang/Throwable", ProfileManager.VERSION);
        }
    }

    public static void LIZIZ(final boolean z, final boolean z2, final File targetZipFile, final int i, final long j, final long j2) {
        final C1274250j9g c1274250j9gLIZ;
        Intrinsics.checkNotNullParameter(targetZipFile, "targetZipFile");
        C1273100j7p.LIZ.log("HprofService", Intrinsics.stringPlus("tryUploadHprofZipFile isFeedbackMode ", Boolean.valueOf(z)));
        InterfaceC1272780j7J interfaceC1272780j7J = C1272790j7K.LIZ;
        if (interfaceC1272780j7J == null) {
            c1274250j9gLIZ = null;
        } else {
            c1274250j9gLIZ = interfaceC1272780j7J.LIZ();
        }
        InterfaceC1272780j7J interfaceC1272780j7J2 = C1272790j7K.LIZ;
        if (interfaceC1272780j7J2 != null && interfaceC1272780j7J2.LIZJ() && c1274250j9gLIZ != null) {
            Single.just(1).observeOn(Schedulers.io()).subscribe(new Consumer() { // from class: X.0j9X
                @Override // io.reactivex.functions.Consumer
                public final void accept(Object obj) {
                    long j3 = j;
                    final File targetZipFile2 = targetZipFile;
                    final int i2 = i;
                    InterfaceC1273320j8B interfaceC1273320j8B = c1274250j9gLIZ;
                    final long j4 = j2;
                    final boolean z3 = z;
                    final boolean z4 = z2;
                    Intrinsics.checkNotNullParameter(targetZipFile2, "$targetZipFile");
                    try {
                        if (System.currentTimeMillis() - j3 > 604800000) {
                            C1273100j7p.LIZ.log("HprofService", Intrinsics.stringPlus("dump file time > 7 day,delete ", targetZipFile2.getName()));
                            if (targetZipFile2.exists()) {
                                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_delete(targetZipFile2);
                                return;
                            }
                            return;
                        }
                        C1273100j7p c1273100j7p = C1273100j7p.LIZ;
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("feedbackId ");
                        sb.append(i2);
                        sb.append(" name ");
                        sb.append((Object) targetZipFile2.getName());
                        c1273100j7p.log("HprofService", StringBuilderCache.release(sb));
                        IFileApi.LIZ.getClass();
                        Gson gson = IFileApi.Companion.LIZLLL;
                        C1274200j9b c1274200j9b = new C1274200j9b();
                        c1274200j9b.LIZIZ(i2);
                        c1274200j9b.LIZ(j4);
                        String json = gson.toJson(c1274200j9b);
                        Intrinsics.checkNotNullExpressionValue(json, "IFileApi.gson.toJson(FeedbackInfo().apply {\n                            this.feedbackId = feedbackId\n                            this.buildTime = buildTime\n                        })");
                        GenUploadInfoRes genUploadInfoResLIZ = IFileApi.Companion.LIZ(1, json);
                        if (genUploadInfoResLIZ != null && genUploadInfoResLIZ.getCode() == 200) {
                            interfaceC1273320j8B.LIZ(genUploadInfoResLIZ.getDomain(), genUploadInfoResLIZ.getAccessKey(), genUploadInfoResLIZ.getSecretKey(), genUploadInfoResLIZ.getSpaceName(), genUploadInfoResLIZ.getSession(), targetZipFile2, new InterfaceC1274210j9c() { // from class: X.0j9Z
                                @Override // X.InterfaceC1274210j9c
                                public final void LIZ(final String str, final boolean z5) {
                                    Single singleObserveOn = Single.just(1).observeOn(Schedulers.io());
                                    final boolean z6 = z3;
                                    final File file = targetZipFile2;
                                    final boolean z7 = z4;
                                    final int i3 = i2;
                                    final long j5 = j4;
                                    singleObserveOn.subscribe(new Consumer() { // from class: X.0j9Y
                                        @Override // io.reactivex.functions.Consumer
                                        public final void accept(Object obj2) {
                                            boolean z8 = z5;
                                            boolean z9 = z6;
                                            File targetZipFile3 = file;
                                            String str2 = str;
                                            boolean z10 = z7;
                                            int i4 = i3;
                                            long j6 = j5;
                                            Intrinsics.checkNotNullParameter(targetZipFile3, "$targetZipFile");
                                            boolean z11 = false;
                                            try {
                                                if (!z8) {
                                                    C1272760j7H.LIZJ(targetZipFile3, z9, false);
                                                    return;
                                                }
                                                IFileApi.LIZ.getClass();
                                                Gson gson2 = IFileApi.Companion.LIZLLL;
                                                C1274200j9b c1274200j9b2 = new C1274200j9b();
                                                c1274200j9b2.LIZIZ(i4);
                                                c1274200j9b2.LIZ(j6);
                                                String json2 = gson2.toJson(c1274200j9b2);
                                                Intrinsics.checkNotNullExpressionValue(json2, "IFileApi.gson.toJson(FeedbackInfo().apply {\n                                                    this.feedbackId = feedbackId\n                                                    this.buildTime = buildTime\n                                                })");
                                                RecordFileRes recordFileResLIZIZ = IFileApi.Companion.LIZIZ(1, str2, json2, z10);
                                                if (recordFileResLIZIZ != null && recordFileResLIZIZ.getCode() == 200) {
                                                    z11 = true;
                                                }
                                                C1272760j7H.LIZJ(targetZipFile3, z9, z11);
                                            } catch (Throwable th) {
                                                CatcherTrace.reportThrowable(th, "c.b.lib.n.HprofService$tryUploadHprofZipFile$1$1", "uploadFinish$lambda-1", "java/lang/Throwable", ProfileManager.VERSION);
                                            }
                                        }
                                    });
                                }
                            });
                        }
                    } catch (Throwable th) {
                        CatcherTrace.reportThrowable(th, "c.b.lib.n.hp", "truphpzfil15", "java/lang/Throwable", ProfileManager.VERSION);
                    }
                }
            });
        }
    }
}
