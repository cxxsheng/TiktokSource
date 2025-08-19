package Y;

import X.C1269560j27;
import X.C1275310jBO;
import X.C436270Gww;
import android.content.Context;
import android.content.SharedPreferences;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.liko.leakdetector.LeakDetectorInstaller;
import com.bytedance.liko.leakdetector.strategy.miniupload.hprofile.UploadOOMHprofApi;
import com.bytedance.liko.memoryexplorer.MemoryConfig;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.tailor.Tailor;
import com.ss.android.ugc.aweme.keva.KevaSpAopHook;
import com.ss.android.ugc.aweme.shortvideo.view.AwemeCancelableProgressDialog;
import java.io.File;
import java.util.ArrayList;
import java.util.concurrent.Callable;
import kotlin.TypeCastException;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;

/* loaded from: classes21.dex */
public class ACallableS56S0101000_27 implements Callable {
    public final int $t;
    public int i1;
    public Object l0;

    @Override // java.util.concurrent.Callable
    public final Object call() {
        switch (this.$t) {
            case 0:
                return call$0(this);
            case 1:
                return call$1(this);
            case 2:
                return call$2(this);
            default:
                return null;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final Object call$1(ACallableS56S0101000_27 aCallableS56S0101000_27) {
        AwemeCancelableProgressDialog awemeCancelableProgressDialog = (AwemeCancelableProgressDialog) ((Ref.ObjectRef) aCallableS56S0101000_27.l0).element;
        if (awemeCancelableProgressDialog != null) {
            awemeCancelableProgressDialog.setProgress(aCallableS56S0101000_27.i1);
            return Unit.INSTANCE;
        }
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final Object call$2(ACallableS56S0101000_27 aCallableS56S0101000_27) {
        AwemeCancelableProgressDialog awemeCancelableProgressDialog = (AwemeCancelableProgressDialog) ((Ref.ObjectRef) aCallableS56S0101000_27.l0).element;
        if (awemeCancelableProgressDialog != null) {
            awemeCancelableProgressDialog.setProgress(aCallableS56S0101000_27.i1);
            return Unit.INSTANCE;
        }
        return null;
    }

    public static final Object call$0(ACallableS56S0101000_27 aCallableS56S0101000_27) {
        Context context;
        SharedPreferences sharedPreferences;
        String string;
        String str;
        Context context2;
        SharedPreferences sharedPreferences2;
        String string2;
        if ((aCallableS56S0101000_27.i1 & 2) != 0 && (context2 = (Context) aCallableS56S0101000_27.l0) != null && (sharedPreferences2 = KevaSpAopHook.getSharedPreferences(context2, "LeakDetectorSp", 0)) != null && (string2 = sharedPreferences2.getString("ld_oom_dump_file", null)) != null) {
            if ((aCallableS56S0101000_27.i1 & 16) != 0) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("OOM UploadHprof right now:");
                sb.append(string2);
                StringBuilderCache.release(sb);
                new Object() { // from class: X.0jBO
                    public final UploadOOMHprofApi LIZ;

                    /* JADX WARN: Removed duplicated region for block: B:11:0x007e  */
                    {
                        /*
                            r10 = this;
                            r10.<init>()
                            X.0jBP r0 = com.bytedance.liko.leakdetector.strategy.miniupload.hprofile.UploadOOMHprofApi.LIZ
                            r0.getClass()
                            X.12jK r6 = new X.12jK
                            r6.<init>()
                            java.lang.String r0 = "https://i.snssdk.com/"
                            r6.LIZ(r0)
                            com.google.gson.Gson r0 = new com.google.gson.Gson
                            r0.<init>()
                            X.0jZp r1 = new X.0jZp
                            r1.<init>(r0)
                            java.util.List<retrofit2.Converter$Factory> r0 = r6.LIZLLL
                            java.util.ArrayList r0 = (java.util.ArrayList) r0
                            r0.add(r1)
                            X.0sbY r1 = new X.0sbY
                            r1.<init>()
                            java.util.List<X.0sbX> r0 = r6.LJ
                            java.util.ArrayList r0 = (java.util.ArrayList) r0
                            r0.add(r1)
                            r2 = 8400100(0x802ce4, float:1.1771047E-38)
                            boolean r0 = com.bytedance.helios.statichook.api.HeliosOptimize.shouldSkip(r2, r6)
                            if (r0 != 0) goto L7e
                            r1 = 0
                            java.lang.Object[] r7 = new java.lang.Object[r1]
                            boolean r0 = com.bytedance.helios.statichook.api.HeliosOptimize.shouldSkip(r2, r6, r7)
                            if (r0 != 0) goto L7e
                            com.bytedance.helios.statichook.api.HeliosApiHook r2 = new com.bytedance.helios.statichook.api.HeliosApiHook
                            r2.<init>()
                            com.bytedance.helios.statichook.api.ExtraInfo r9 = new com.bytedance.helios.statichook.api.ExtraInfo
                            java.lang.String r0 = "()Lretrofit2/Retrofit;"
                            r9.<init>(r1, r0)
                            r0 = 372945460(0x163ab234, float:1.5081191E-25)
                            r9.setHashTokenValue(r0)
                            r9.psm = r1
                            r3 = 8400100(0x802ce4, float:1.1771047E-38)
                            java.lang.String r4 = "retrofit2/Retrofit$Builder"
                            java.lang.String r5 = "build"
                            java.lang.String r8 = "retrofit2.Retrofit"
                            com.bytedance.helios.statichook.api.Result r1 = r2.preInvoke(r3, r4, r5, r6, r7, r8, r9)
                            boolean r0 = r1.isIntercept()
                            if (r0 == 0) goto L7e
                            java.lang.Object r0 = r1.getReturnValue()
                            retrofit2.Retrofit r0 = (retrofit2.Retrofit) r0
                        L6e:
                            java.lang.Class<com.bytedance.liko.leakdetector.strategy.miniupload.hprofile.UploadOOMHprofApi> r1 = com.bytedance.liko.leakdetector.strategy.miniupload.hprofile.UploadOOMHprofApi.class
                            java.lang.Object r1 = r0.create(r1)
                            java.lang.String r0 = "retrofit.create(UploadOOMHprofApi::class.java)"
                            kotlin.jvm.internal.Intrinsics.checkExpressionValueIsNotNull(r1, r0)
                            com.bytedance.liko.leakdetector.strategy.miniupload.hprofile.UploadOOMHprofApi r1 = (com.bytedance.liko.leakdetector.strategy.miniupload.hprofile.UploadOOMHprofApi) r1
                            r10.LIZ = r1
                            return
                        L7e:
                            retrofit2.Retrofit r0 = r6.LIZIZ()
                            goto L6e
                        */
                        throw new UnsupportedOperationException("Method not decompiled: X.C1275310jBO.<init>():void");
                    }

                    public static void LIZ(Context context3, String str2) {
                        if (context3 != null) {
                            try {
                                Object systemService = context3.getSystemService("connectivity");
                                if (systemService != null) {
                                    NetworkInfo networkInfoCom_ss_android_ugc_aweme_lancet_network_ConnecttivityManagerLancet_getActiveNetworkInfo = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_network_ConnecttivityManagerLancet_getActiveNetworkInfo((ConnectivityManager) systemService);
                                    if (networkInfoCom_ss_android_ugc_aweme_lancet_network_ConnecttivityManagerLancet_getActiveNetworkInfo == null || !networkInfoCom_ss_android_ugc_aweme_lancet_network_ConnecttivityManagerLancet_getActiveNetworkInfo.isAvailable() || 1 != networkInfoCom_ss_android_ugc_aweme_lancet_network_ConnecttivityManagerLancet_getActiveNetworkInfo.getType() || TextUtils.isEmpty(str2)) {
                                        return;
                                    }
                                    try {
                                        File file = new File(str2);
                                        if (file.exists() && Tailor.isHprofValid(str2)) {
                                            String parent = file.getParent();
                                            String updateVerionCode = C1269510j22.LIZIZ(file);
                                            StringBuilder sb2 = StringBuilderCache.get();
                                            sb2.append(parent);
                                            sb2.append("/.mini.hprof");
                                            String strRelease = StringBuilderCache.release(sb2);
                                            Tailor.tailorHprof(str2, strRelease);
                                            File file2 = new File(strRelease);
                                            if (file2.exists()) {
                                                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_delete(new File(str2));
                                            }
                                            ArrayList arrayList = new ArrayList(4);
                                            if (file2.exists()) {
                                                arrayList.add(strRelease);
                                            } else {
                                                arrayList.add(str2);
                                            }
                                            StringBuilder sb3 = StringBuilderCache.get();
                                            sb3.append(parent);
                                            sb3.append("/.maps");
                                            if (new File(StringBuilderCache.release(sb3)).exists()) {
                                                StringBuilder sb4 = StringBuilderCache.get();
                                                sb4.append(parent);
                                                sb4.append("/.maps");
                                                arrayList.add(StringBuilderCache.release(sb4));
                                                StringBuilder sb5 = StringBuilderCache.get();
                                                sb5.append(parent);
                                                sb5.append("/.fds");
                                                arrayList.add(StringBuilderCache.release(sb5));
                                                StringBuilder sb6 = StringBuilderCache.get();
                                                sb6.append(parent);
                                                sb6.append("/.threads");
                                                arrayList.add(StringBuilderCache.release(sb6));
                                                StringBuilder sb7 = StringBuilderCache.get();
                                                sb7.append(parent);
                                                sb7.append("/.stacks");
                                                arrayList.add(StringBuilderCache.release(sb7));
                                            }
                                            C444920HPz.LIZ(parent, arrayList);
                                            if (file.exists()) {
                                                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_delete(file);
                                            }
                                            if (file2.exists()) {
                                                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_delete(file2);
                                            }
                                            if (TextUtils.isEmpty(parent)) {
                                                return;
                                            }
                                            StringBuilder sb8 = StringBuilderCache.get();
                                            sb8.append(parent);
                                            sb8.append("/dump.xzip");
                                            if (!new File(StringBuilderCache.release(sb8)).exists()) {
                                                return;
                                            }
                                            Intrinsics.checkExpressionValueIsNotNull(updateVerionCode, "updateVerionCode");
                                            StringBuilder sb9 = StringBuilderCache.get();
                                            sb9.append("shouldUpload:");
                                            sb9.append(false);
                                            StringBuilderCache.release(sb9);
                                            return;
                                        }
                                        return;
                                    } catch (Exception e) {
                                        CatcherTrace.reportThrowable(e, "c.b.lik1.leakdetector.str.miniupload.UploadHprofTask", "up", "java/lang/Exception", ProfileManager.VERSION);
                                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                                        return;
                                    }
                                }
                            } catch (Exception e2) {
                                CatcherTrace.reportThrowable(e2, "c.b.lik1.leakdetector.str.miniupload.UploadHprofTask", "iswif", "java/lang/Exception", ProfileManager.VERSION);
                                return;
                            }
                        }
                        throw new TypeCastException("null cannot be cast to non-null type android.net.ConnectivityManager");
                    }
                };
                C1275310jBO.LIZ((Context) aCallableS56S0101000_27.l0, string2);
                C1269560j27.LIZIZ((Context) aCallableS56S0101000_27.l0, null);
            } else if (C436270Gww.LIZ() < 0.4f) {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("OOM anlaysis right now:");
                sb2.append(string2);
                StringBuilderCache.release(sb2);
                LeakDetectorInstaller.INSTANCE.runAnalysis(string2);
                C1269560j27.LIZIZ((Context) aCallableS56S0101000_27.l0, null);
            }
        }
        if ((aCallableS56S0101000_27.i1 & 4) != 0 && (str = MemoryConfig.getMemoryConfig().dumpFilePath) != null) {
            if ((aCallableS56S0101000_27.i1 & 16) != 0) {
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append("direct UploadHprof right now:");
                sb3.append(str);
                StringBuilderCache.release(sb3);
                new Object() { // from class: X.0jBO
                    public final UploadOOMHprofApi LIZ;

                    public C1275310jBO() throws SecurityException {
                        /*
                            this = this;
                            r10.<init>()
                            X.0jBP r0 = com.bytedance.liko.leakdetector.strategy.miniupload.hprofile.UploadOOMHprofApi.LIZ
                            r0.getClass()
                            X.12jK r6 = new X.12jK
                            r6.<init>()
                            java.lang.String r0 = "https://i.snssdk.com/"
                            r6.LIZ(r0)
                            com.google.gson.Gson r0 = new com.google.gson.Gson
                            r0.<init>()
                            X.0jZp r1 = new X.0jZp
                            r1.<init>(r0)
                            java.util.List<retrofit2.Converter$Factory> r0 = r6.LIZLLL
                            java.util.ArrayList r0 = (java.util.ArrayList) r0
                            r0.add(r1)
                            X.0sbY r1 = new X.0sbY
                            r1.<init>()
                            java.util.List<X.0sbX> r0 = r6.LJ
                            java.util.ArrayList r0 = (java.util.ArrayList) r0
                            r0.add(r1)
                            r2 = 8400100(0x802ce4, float:1.1771047E-38)
                            boolean r0 = com.bytedance.helios.statichook.api.HeliosOptimize.shouldSkip(r2, r6)
                            if (r0 != 0) goto L7e
                            r1 = 0
                            java.lang.Object[] r7 = new java.lang.Object[r1]
                            boolean r0 = com.bytedance.helios.statichook.api.HeliosOptimize.shouldSkip(r2, r6, r7)
                            if (r0 != 0) goto L7e
                            com.bytedance.helios.statichook.api.HeliosApiHook r2 = new com.bytedance.helios.statichook.api.HeliosApiHook
                            r2.<init>()
                            com.bytedance.helios.statichook.api.ExtraInfo r9 = new com.bytedance.helios.statichook.api.ExtraInfo
                            java.lang.String r0 = "()Lretrofit2/Retrofit;"
                            r9.<init>(r1, r0)
                            r0 = 372945460(0x163ab234, float:1.5081191E-25)
                            r9.setHashTokenValue(r0)
                            r9.psm = r1
                            r3 = 8400100(0x802ce4, float:1.1771047E-38)
                            java.lang.String r4 = "retrofit2/Retrofit$Builder"
                            java.lang.String r5 = "build"
                            java.lang.String r8 = "retrofit2.Retrofit"
                            com.bytedance.helios.statichook.api.Result r1 = r2.preInvoke(r3, r4, r5, r6, r7, r8, r9)
                            boolean r0 = r1.isIntercept()
                            if (r0 == 0) goto L7e
                            java.lang.Object r0 = r1.getReturnValue()
                            retrofit2.Retrofit r0 = (retrofit2.Retrofit) r0
                        L6e:
                            java.lang.Class<com.bytedance.liko.leakdetector.strategy.miniupload.hprofile.UploadOOMHprofApi> r1 = com.bytedance.liko.leakdetector.strategy.miniupload.hprofile.UploadOOMHprofApi.class
                            java.lang.Object r1 = r0.create(r1)
                            java.lang.String r0 = "retrofit.create(UploadOOMHprofApi::class.java)"
                            kotlin.jvm.internal.Intrinsics.checkExpressionValueIsNotNull(r1, r0)
                            com.bytedance.liko.leakdetector.strategy.miniupload.hprofile.UploadOOMHprofApi r1 = (com.bytedance.liko.leakdetector.strategy.miniupload.hprofile.UploadOOMHprofApi) r1
                            r10.LIZ = r1
                            return
                        L7e:
                            retrofit2.Retrofit r0 = r6.LIZIZ()
                            goto L6e
                        */
                        throw new UnsupportedOperationException("Method not decompiled: X.C1275310jBO.<init>():void");
                    }

                    public static void LIZ(Context context3, String str2) {
                        if (context3 != null) {
                            try {
                                Object systemService = context3.getSystemService("connectivity");
                                if (systemService != null) {
                                    NetworkInfo networkInfoCom_ss_android_ugc_aweme_lancet_network_ConnecttivityManagerLancet_getActiveNetworkInfo = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_network_ConnecttivityManagerLancet_getActiveNetworkInfo((ConnectivityManager) systemService);
                                    if (networkInfoCom_ss_android_ugc_aweme_lancet_network_ConnecttivityManagerLancet_getActiveNetworkInfo == null || !networkInfoCom_ss_android_ugc_aweme_lancet_network_ConnecttivityManagerLancet_getActiveNetworkInfo.isAvailable() || 1 != networkInfoCom_ss_android_ugc_aweme_lancet_network_ConnecttivityManagerLancet_getActiveNetworkInfo.getType() || TextUtils.isEmpty(str2)) {
                                        return;
                                    }
                                    try {
                                        File file = new File(str2);
                                        if (file.exists() && Tailor.isHprofValid(str2)) {
                                            String parent = file.getParent();
                                            String updateVerionCode = C1269510j22.LIZIZ(file);
                                            StringBuilder sb22 = StringBuilderCache.get();
                                            sb22.append(parent);
                                            sb22.append("/.mini.hprof");
                                            String strRelease = StringBuilderCache.release(sb22);
                                            Tailor.tailorHprof(str2, strRelease);
                                            File file2 = new File(strRelease);
                                            if (file2.exists()) {
                                                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_delete(new File(str2));
                                            }
                                            ArrayList arrayList = new ArrayList(4);
                                            if (file2.exists()) {
                                                arrayList.add(strRelease);
                                            } else {
                                                arrayList.add(str2);
                                            }
                                            StringBuilder sb32 = StringBuilderCache.get();
                                            sb32.append(parent);
                                            sb32.append("/.maps");
                                            if (new File(StringBuilderCache.release(sb32)).exists()) {
                                                StringBuilder sb4 = StringBuilderCache.get();
                                                sb4.append(parent);
                                                sb4.append("/.maps");
                                                arrayList.add(StringBuilderCache.release(sb4));
                                                StringBuilder sb5 = StringBuilderCache.get();
                                                sb5.append(parent);
                                                sb5.append("/.fds");
                                                arrayList.add(StringBuilderCache.release(sb5));
                                                StringBuilder sb6 = StringBuilderCache.get();
                                                sb6.append(parent);
                                                sb6.append("/.threads");
                                                arrayList.add(StringBuilderCache.release(sb6));
                                                StringBuilder sb7 = StringBuilderCache.get();
                                                sb7.append(parent);
                                                sb7.append("/.stacks");
                                                arrayList.add(StringBuilderCache.release(sb7));
                                            }
                                            C444920HPz.LIZ(parent, arrayList);
                                            if (file.exists()) {
                                                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_delete(file);
                                            }
                                            if (file2.exists()) {
                                                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_delete(file2);
                                            }
                                            if (TextUtils.isEmpty(parent)) {
                                                return;
                                            }
                                            StringBuilder sb8 = StringBuilderCache.get();
                                            sb8.append(parent);
                                            sb8.append("/dump.xzip");
                                            if (!new File(StringBuilderCache.release(sb8)).exists()) {
                                                return;
                                            }
                                            Intrinsics.checkExpressionValueIsNotNull(updateVerionCode, "updateVerionCode");
                                            StringBuilder sb9 = StringBuilderCache.get();
                                            sb9.append("shouldUpload:");
                                            sb9.append(false);
                                            StringBuilderCache.release(sb9);
                                            return;
                                        }
                                        return;
                                    } catch (Exception e) {
                                        CatcherTrace.reportThrowable(e, "c.b.lik1.leakdetector.str.miniupload.UploadHprofTask", "up", "java/lang/Exception", ProfileManager.VERSION);
                                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                                        return;
                                    }
                                }
                            } catch (Exception e2) {
                                CatcherTrace.reportThrowable(e2, "c.b.lik1.leakdetector.str.miniupload.UploadHprofTask", "iswif", "java/lang/Exception", ProfileManager.VERSION);
                                return;
                            }
                        }
                        throw new TypeCastException("null cannot be cast to non-null type android.net.ConnectivityManager");
                    }
                };
                C1275310jBO.LIZ((Context) aCallableS56S0101000_27.l0, str);
            } else if (C436270Gww.LIZ() > 0.4f) {
                StringBuilder sb4 = StringBuilderCache.get();
                sb4.append("direct anlaysis right now:");
                sb4.append(str);
                StringBuilderCache.release(sb4);
                LeakDetectorInstaller.INSTANCE.runAnalysis(str);
            }
        }
        if ((aCallableS56S0101000_27.i1 & 8) != 0 && (context = (Context) aCallableS56S0101000_27.l0) != null && (sharedPreferences = KevaSpAopHook.getSharedPreferences(context, "LeakDetectorSp", 0)) != null && (string = sharedPreferences.getString("ld_memory_peak_dump_file", null)) != null) {
            if ((aCallableS56S0101000_27.i1 & 16) != 0) {
                StringBuilder sb5 = StringBuilderCache.get();
                sb5.append("MemoryPeak UploadHprof right now:");
                sb5.append(string);
                StringBuilderCache.release(sb5);
                new Object() { // from class: X.0jBO
                    public final UploadOOMHprofApi LIZ;

                    public C1275310jBO() throws SecurityException {
                        /*
                            this = this;
                            r10.<init>()
                            X.0jBP r0 = com.bytedance.liko.leakdetector.strategy.miniupload.hprofile.UploadOOMHprofApi.LIZ
                            r0.getClass()
                            X.12jK r6 = new X.12jK
                            r6.<init>()
                            java.lang.String r0 = "https://i.snssdk.com/"
                            r6.LIZ(r0)
                            com.google.gson.Gson r0 = new com.google.gson.Gson
                            r0.<init>()
                            X.0jZp r1 = new X.0jZp
                            r1.<init>(r0)
                            java.util.List<retrofit2.Converter$Factory> r0 = r6.LIZLLL
                            java.util.ArrayList r0 = (java.util.ArrayList) r0
                            r0.add(r1)
                            X.0sbY r1 = new X.0sbY
                            r1.<init>()
                            java.util.List<X.0sbX> r0 = r6.LJ
                            java.util.ArrayList r0 = (java.util.ArrayList) r0
                            r0.add(r1)
                            r2 = 8400100(0x802ce4, float:1.1771047E-38)
                            boolean r0 = com.bytedance.helios.statichook.api.HeliosOptimize.shouldSkip(r2, r6)
                            if (r0 != 0) goto L7e
                            r1 = 0
                            java.lang.Object[] r7 = new java.lang.Object[r1]
                            boolean r0 = com.bytedance.helios.statichook.api.HeliosOptimize.shouldSkip(r2, r6, r7)
                            if (r0 != 0) goto L7e
                            com.bytedance.helios.statichook.api.HeliosApiHook r2 = new com.bytedance.helios.statichook.api.HeliosApiHook
                            r2.<init>()
                            com.bytedance.helios.statichook.api.ExtraInfo r9 = new com.bytedance.helios.statichook.api.ExtraInfo
                            java.lang.String r0 = "()Lretrofit2/Retrofit;"
                            r9.<init>(r1, r0)
                            r0 = 372945460(0x163ab234, float:1.5081191E-25)
                            r9.setHashTokenValue(r0)
                            r9.psm = r1
                            r3 = 8400100(0x802ce4, float:1.1771047E-38)
                            java.lang.String r4 = "retrofit2/Retrofit$Builder"
                            java.lang.String r5 = "build"
                            java.lang.String r8 = "retrofit2.Retrofit"
                            com.bytedance.helios.statichook.api.Result r1 = r2.preInvoke(r3, r4, r5, r6, r7, r8, r9)
                            boolean r0 = r1.isIntercept()
                            if (r0 == 0) goto L7e
                            java.lang.Object r0 = r1.getReturnValue()
                            retrofit2.Retrofit r0 = (retrofit2.Retrofit) r0
                        L6e:
                            java.lang.Class<com.bytedance.liko.leakdetector.strategy.miniupload.hprofile.UploadOOMHprofApi> r1 = com.bytedance.liko.leakdetector.strategy.miniupload.hprofile.UploadOOMHprofApi.class
                            java.lang.Object r1 = r0.create(r1)
                            java.lang.String r0 = "retrofit.create(UploadOOMHprofApi::class.java)"
                            kotlin.jvm.internal.Intrinsics.checkExpressionValueIsNotNull(r1, r0)
                            com.bytedance.liko.leakdetector.strategy.miniupload.hprofile.UploadOOMHprofApi r1 = (com.bytedance.liko.leakdetector.strategy.miniupload.hprofile.UploadOOMHprofApi) r1
                            r10.LIZ = r1
                            return
                        L7e:
                            retrofit2.Retrofit r0 = r6.LIZIZ()
                            goto L6e
                        */
                        throw new UnsupportedOperationException("Method not decompiled: X.C1275310jBO.<init>():void");
                    }

                    public static void LIZ(Context context3, String str2) {
                        if (context3 != null) {
                            try {
                                Object systemService = context3.getSystemService("connectivity");
                                if (systemService != null) {
                                    NetworkInfo networkInfoCom_ss_android_ugc_aweme_lancet_network_ConnecttivityManagerLancet_getActiveNetworkInfo = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_network_ConnecttivityManagerLancet_getActiveNetworkInfo((ConnectivityManager) systemService);
                                    if (networkInfoCom_ss_android_ugc_aweme_lancet_network_ConnecttivityManagerLancet_getActiveNetworkInfo == null || !networkInfoCom_ss_android_ugc_aweme_lancet_network_ConnecttivityManagerLancet_getActiveNetworkInfo.isAvailable() || 1 != networkInfoCom_ss_android_ugc_aweme_lancet_network_ConnecttivityManagerLancet_getActiveNetworkInfo.getType() || TextUtils.isEmpty(str2)) {
                                        return;
                                    }
                                    try {
                                        File file = new File(str2);
                                        if (file.exists() && Tailor.isHprofValid(str2)) {
                                            String parent = file.getParent();
                                            String updateVerionCode = C1269510j22.LIZIZ(file);
                                            StringBuilder sb22 = StringBuilderCache.get();
                                            sb22.append(parent);
                                            sb22.append("/.mini.hprof");
                                            String strRelease = StringBuilderCache.release(sb22);
                                            Tailor.tailorHprof(str2, strRelease);
                                            File file2 = new File(strRelease);
                                            if (file2.exists()) {
                                                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_delete(new File(str2));
                                            }
                                            ArrayList arrayList = new ArrayList(4);
                                            if (file2.exists()) {
                                                arrayList.add(strRelease);
                                            } else {
                                                arrayList.add(str2);
                                            }
                                            StringBuilder sb32 = StringBuilderCache.get();
                                            sb32.append(parent);
                                            sb32.append("/.maps");
                                            if (new File(StringBuilderCache.release(sb32)).exists()) {
                                                StringBuilder sb42 = StringBuilderCache.get();
                                                sb42.append(parent);
                                                sb42.append("/.maps");
                                                arrayList.add(StringBuilderCache.release(sb42));
                                                StringBuilder sb52 = StringBuilderCache.get();
                                                sb52.append(parent);
                                                sb52.append("/.fds");
                                                arrayList.add(StringBuilderCache.release(sb52));
                                                StringBuilder sb6 = StringBuilderCache.get();
                                                sb6.append(parent);
                                                sb6.append("/.threads");
                                                arrayList.add(StringBuilderCache.release(sb6));
                                                StringBuilder sb7 = StringBuilderCache.get();
                                                sb7.append(parent);
                                                sb7.append("/.stacks");
                                                arrayList.add(StringBuilderCache.release(sb7));
                                            }
                                            C444920HPz.LIZ(parent, arrayList);
                                            if (file.exists()) {
                                                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_delete(file);
                                            }
                                            if (file2.exists()) {
                                                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_delete(file2);
                                            }
                                            if (TextUtils.isEmpty(parent)) {
                                                return;
                                            }
                                            StringBuilder sb8 = StringBuilderCache.get();
                                            sb8.append(parent);
                                            sb8.append("/dump.xzip");
                                            if (!new File(StringBuilderCache.release(sb8)).exists()) {
                                                return;
                                            }
                                            Intrinsics.checkExpressionValueIsNotNull(updateVerionCode, "updateVerionCode");
                                            StringBuilder sb9 = StringBuilderCache.get();
                                            sb9.append("shouldUpload:");
                                            sb9.append(false);
                                            StringBuilderCache.release(sb9);
                                            return;
                                        }
                                        return;
                                    } catch (Exception e) {
                                        CatcherTrace.reportThrowable(e, "c.b.lik1.leakdetector.str.miniupload.UploadHprofTask", "up", "java/lang/Exception", ProfileManager.VERSION);
                                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                                        return;
                                    }
                                }
                            } catch (Exception e2) {
                                CatcherTrace.reportThrowable(e2, "c.b.lik1.leakdetector.str.miniupload.UploadHprofTask", "iswif", "java/lang/Exception", ProfileManager.VERSION);
                                return;
                            }
                        }
                        throw new TypeCastException("null cannot be cast to non-null type android.net.ConnectivityManager");
                    }
                };
                C1275310jBO.LIZ((Context) aCallableS56S0101000_27.l0, string);
                C1269560j27.LIZ((Context) aCallableS56S0101000_27.l0, null);
            } else if (C436270Gww.LIZ() > 0.4f) {
                StringBuilder sb6 = StringBuilderCache.get();
                sb6.append("MemoryPeak anlaysis right now:");
                sb6.append(string);
                StringBuilderCache.release(sb6);
                LeakDetectorInstaller.INSTANCE.runAnalysis(string);
                C1269560j27.LIZ((Context) aCallableS56S0101000_27.l0, null);
            }
        }
        return Unit.INSTANCE;
    }

    public ACallableS56S0101000_27(int i, Object obj, int i2) {
        this.$t = i2;
        this.i1 = i;
        this.l0 = obj;
    }
}
