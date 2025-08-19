package com.bytedance.android.live.ai.impl.services.asr;

import X.C442650HHg;
import X.C777230UUc;
import X.C911390ZiQ;
import X.C911870ZjC;
import X.C917970Zt2;
import X.C918340Ztd;
import X.C918360Ztf;
import X.InterfaceC911610Zim;
import X.InterfaceC918370Ztg;
import android.content.SharedPreferences;
import android.os.Looper;
import com.GlobalProxyLancet;
import com.bytedance.android.live.ai.api.InferResponse;
import com.bytedance.android.live.ai.api.business.asr.AsrResultStrategy;
import com.bytedance.android.live.ai.impl.algomanage.core.CoreStrategy;
import com.bytedance.android.live.ai.impl.services.AlgorithmServiceRegistry;
import com.bytedance.android.live.ai.impl.services.asr.ASRModelManager;
import com.bytedance.android.live.ai.impl.services.asr.IASRModelManager$ModelStatus;
import com.bytedance.android.live.ai.impl.utils.FeatureUtils;
import com.bytedance.android.live.core.utils.FileUtils;
import com.bytedance.android.live.core.utils.GlobalHandler;
import com.bytedance.android.livehostapi.foundation.depend.PluginType;
import com.bytedance.android.livesdk.config.ai.LiveAiAsrConfig;
import com.bytedance.android.livesdk.log.ILiveLogger;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.concurrent.TTExecutors;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.io.File;
import java.io.FilenameFilter;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS320S0000000_22;
import kotlin.jvm.internal.ALambdaS853S0100000_22;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes16.dex */
public final class ASRModelManager implements InterfaceC911610Zim {
    public static final ASRModelManager a = new ASRModelManager();
    public static final LiveAiAsrConfig b = C917970Zt2.LJIIIZ.getValue();
    public static final Lazy c = LazyKt__LazyJVMKt.lazy(AFLambdaS320S0000000_22.get$arr$(141));
    public static final Lazy d = LazyKt__LazyJVMKt.lazy(AFLambdaS320S0000000_22.get$arr$(140));
    public static final AtomicBoolean e = new AtomicBoolean(false);
    public static final AtomicBoolean f = new AtomicBoolean(false);
    public static final CopyOnWriteArrayList<InterfaceC918370Ztg> g = new CopyOnWriteArrayList<>();
    public static volatile IASRModelManager$ModelStatus h = IASRModelManager$ModelStatus.UNKNOWN;

    public static SharedPreferences LJIIL() {
        return (SharedPreferences) c.getValue();
    }

    public static Long LJIIJJI() {
        SharedPreferences sharedPreferencesLJIIL = LJIIL();
        if (sharedPreferencesLJIIL != null) {
            Long lValueOf = Long.valueOf(sharedPreferencesLJIIL.getLong("asr_model_version", 0L));
            if (lValueOf.longValue() > 0) {
                return lValueOf;
            }
            return null;
        }
        return null;
    }

    public static void LJIILLIIL() {
        if (!e.compareAndSet(false, true)) {
            return;
        }
        TTExecutors.getNormalExecutor().submit(new Runnable() { // from class: X.0Zk2
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                try {
                    ASRModelManager aSRModelManager = ASRModelManager.a;
                    JSONObject jSONObjectLIZIZ = ASRModelManager.LIZIZ();
                    Map<Class<? extends AbstractC911030Zhq>, CoreStrategy<? extends AbstractC911030Zhq, ? extends InferResponse>> map = AlgorithmServiceRegistry.LIZ;
                    AlgorithmServiceRegistry.LIZ(new AbstractC911030Zhq(String.valueOf(System.currentTimeMillis()), jSONObjectLIZIZ) { // from class: X.0Zk1
                        /* JADX WARN: Illegal instructions before constructor call */
                        {
                            ASRModelManager callback = ASRModelManager.a;
                            Intrinsics.checkNotNullParameter(token, "token");
                            Intrinsics.checkNotNullParameter(jSONObjectLIZIZ, "params");
                            Intrinsics.checkNotNullParameter(callback, "callback");
                            super(token, callback, "client_predict_asr", jSONObjectLIZIZ);
                        }
                    });
                } catch (Exception e2) {
                    CatcherTrace.reportThrowable(e2, "c.b.a.l.ai.im.ser.asr.ASRModelManager$requestRemoteModelInfo$1", "ru", "java/lang/Exception", ProfileManager.VERSION);
                    ASRModelManager.e.set(false);
                    ASRModelManager.a.LJIJ(IASRModelManager$ModelStatus.FAILED);
                }
            }
        });
    }

    public static JSONObject LIZIZ() throws JSONException {
        boolean z;
        JSONObject jSONObject = new JSONObject();
        Long lLJIIJJI = LJIIJJI();
        String str = FeatureUtils.a;
        String packageName = PluginType.AsrSo.getPackageName();
        Intrinsics.checkNotNullExpressionValue(packageName, "getPackageName(...)");
        Integer numLIZ = FeatureUtils.LIZ(packageName);
        jSONObject.putOpt("asr_model_version", lLJIIJJI);
        jSONObject.putOpt("asr_plugin_version", numLIZ);
        if (h == IASRModelManager$ModelStatus.VALID) {
            z = true;
        } else {
            z = false;
        }
        jSONObject.putOpt("asr_model_fit", Boolean.valueOf(z));
        return jSONObject;
    }

    public static boolean LJFF() {
        String string;
        SharedPreferences sharedPreferencesLJIIL = LJIIL();
        if (sharedPreferencesLJIIL != null) {
            string = sharedPreferencesLJIIL.getString("asr_model_zip_path", "");
        } else {
            string = null;
        }
        if (string == null || string.length() == 0 || !FileUtils.checkFileExists(string)) {
            return false;
        }
        return true;
    }

    public final C777230UUc LJIIIZ() {
        String string;
        SharedPreferences sharedPreferencesLJIIL = LJIIL();
        boolean z = true;
        if (sharedPreferencesLJIIL == null || (string = sharedPreferencesLJIIL.getString("asr_model_path", "")) == null || string.length() <= 0) {
            string = null;
        }
        Long lLJIIJJI = LJIIJJI();
        if (h != IASRModelManager$ModelStatus.VALID) {
            z = false;
        }
        return new C777230UUc(string, lLJIIJJI, z, h);
    }

    public static C918360Ztf LJIIJ() {
        String string;
        long j;
        long j2;
        SharedPreferences sharedPreferencesLJIIL = LJIIL();
        String string2 = null;
        if (sharedPreferencesLJIIL != null) {
            string = sharedPreferencesLJIIL.getString("asr_model_path", "");
        } else {
            string = null;
        }
        SharedPreferences sharedPreferencesLJIIL2 = LJIIL();
        if (sharedPreferencesLJIIL2 != null) {
            j = sharedPreferencesLJIIL2.getLong("asr_model_version", 0L);
        } else {
            j = 0;
        }
        SharedPreferences sharedPreferencesLJIIL3 = LJIIL();
        if (sharedPreferencesLJIIL3 != null) {
            string2 = sharedPreferencesLJIIL3.getString("asr_model_zip_path", "");
        }
        SharedPreferences sharedPreferencesLJIIL4 = LJIIL();
        if (sharedPreferencesLJIIL4 != null) {
            j2 = sharedPreferencesLJIIL4.getLong("asr_model_update_time", 0L);
        } else {
            j2 = 0;
        }
        return new C918360Ztf(j, j2, string, string2);
    }

    public final void LIZJ() {
        boolean z = e.get();
        boolean z2 = f.get();
        if (!z && !z2) {
            if (h == IASRModelManager$ModelStatus.UPDATING) {
                boolean z3 = C911390ZiQ.LIZ;
                C911390ZiQ.LIZ("LAI-ASRModelManager", "Skip check: status is UPDATING");
                return;
            } else {
                LJIJ(IASRModelManager$ModelStatus.CHECKING);
                TTExecutors.getNormalExecutor().submit(new Runnable() { // from class: X.0Zk3
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        try {
                            ASRModelManager.a.LJIILL();
                        } catch (Exception e2) {
                            CatcherTrace.reportThrowable(e2, "c.b.a.l.ai.im.ser.asr.ASRModelManager$checkAndUpdate$1", "ru", "java/lang/Exception", ProfileManager.VERSION);
                            ASRModelManager.a.LJIJ(IASRModelManager$ModelStatus.FAILED);
                        }
                    }
                });
                return;
            }
        }
        boolean z4 = C911390ZiQ.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Skip check: isChecking=");
        sb.append(z);
        sb.append(", isUpdating=");
        sb.append(z2);
        C911390ZiQ.LIZ("LAI-ASRModelManager", StringBuilderCache.release(sb));
    }

    public final void LJIILIIL() {
        int i = C918340Ztd.LIZ[h.ordinal()];
        if (i != 1) {
            if (i != 2 && i != 3) {
                if (i != 4) {
                    boolean z = C911390ZiQ.LIZ;
                    C911390ZiQ.LIZ("LAI-ASRModelManager", "Remote check failed, setting to failed");
                    LJIJ(IASRModelManager$ModelStatus.FAILED);
                    return;
                }
                boolean z2 = C911390ZiQ.LIZ;
                C911390ZiQ.LIZ("LAI-ASRModelManager", "Remote check failed during checking phase");
                IASRModelManager$ModelStatus iASRModelManager$ModelStatusLJ = LJ();
                if (iASRModelManager$ModelStatusLJ == IASRModelManager$ModelStatus.NEED_EXTRACT && !LJFF()) {
                    C911390ZiQ.LIZ("LAI-ASRModelManager", "Need extraction but no zip available");
                    LJIJ(IASRModelManager$ModelStatus.FAILED);
                    return;
                } else {
                    LJIJ(iASRModelManager$ModelStatusLJ);
                    return;
                }
            }
            boolean z3 = C911390ZiQ.LIZ;
            C911390ZiQ.LIZ("LAI-ASRModelManager", "Remote check failed, current model is invalid");
            LJIJ(IASRModelManager$ModelStatus.FAILED);
            return;
        }
        boolean z4 = C911390ZiQ.LIZ;
        C911390ZiQ.LIZ("LAI-ASRModelManager", "Remote check failed, keeping valid model");
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x001b  */
    /* JADX WARN: Removed duplicated region for block: B:15:0x0028  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static com.bytedance.android.live.ai.impl.services.asr.IASRModelManager$ModelStatus LJ() {
        /*
            android.content.SharedPreferences r2 = LJIIL()
            if (r2 == 0) goto L25
            java.lang.String r1 = "asr_model_path"
            java.lang.String r0 = ""
            java.lang.String r2 = r2.getString(r1, r0)
            if (r2 == 0) goto L26
            int r0 = r2.length()
            if (r0 == 0) goto L26
            r0 = 0
        L17:
            java.lang.String r4 = "LAI-ASRModelManager"
            if (r0 == 0) goto L28
            boolean r0 = X.C911390ZiQ.LIZ
            java.lang.String r0 = "No model path recorded"
            X.C911390ZiQ.LIZ(r4, r0)
            com.bytedance.android.live.ai.impl.services.asr.IASRModelManager$ModelStatus r0 = com.bytedance.android.live.ai.impl.services.asr.IASRModelManager$ModelStatus.NEED_EXTRACT
            return r0
        L25:
            r2 = 0
        L26:
            r0 = 1
            goto L17
        L28:
            boolean r0 = com.bytedance.android.live.core.utils.FileUtils.checkFileExists(r2)
            if (r0 != 0) goto L46
            boolean r0 = X.C911390ZiQ.LIZ
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "Model file not exist: "
            r1.append(r0)
            r1.append(r2)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            X.C911390ZiQ.LIZ(r4, r0)
            com.bytedance.android.live.ai.impl.services.asr.IASRModelManager$ModelStatus r0 = com.bytedance.android.live.ai.impl.services.asr.IASRModelManager$ModelStatus.NEED_EXTRACT
            return r0
        L46:
            kotlin.Pair r2 = LIZLLL(r2)
            java.lang.Object r0 = r2.getFirst()
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            boolean r1 = r0.booleanValue()
            java.lang.Object r0 = r2.getSecond()
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            boolean r0 = r0.booleanValue()
            if (r1 == 0) goto Ld5
            if (r0 == 0) goto Ld5
            java.lang.Long r7 = LJIIJJI()
            if (r7 == 0) goto Lbd
            long r5 = r7.longValue()
            r1 = 0
            int r0 = (r5 > r1 ? 1 : (r5 == r1 ? 0 : -1))
            if (r0 <= 0) goto Lbd
            long r5 = r7.longValue()
            com.bytedance.android.livesdk.config.ai.LiveAiAsrConfig r3 = com.bytedance.android.live.ai.impl.services.asr.ASRModelManager.b
            int r0 = r3.getMinAsrModelVersion()
            long r1 = (long) r0
            int r0 = (r5 > r1 ? 1 : (r5 == r1 ? 0 : -1))
            if (r0 >= 0) goto La5
            boolean r0 = X.C911390ZiQ.LIZ
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "Model version too old: "
            r1.append(r0)
            r1.append(r7)
            java.lang.String r0 = " < "
            r1.append(r0)
            int r0 = r3.getMinAsrModelVersion()
            r1.append(r0)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            X.C911390ZiQ.LIZ(r4, r0)
            com.bytedance.android.live.ai.impl.services.asr.IASRModelManager$ModelStatus r0 = com.bytedance.android.live.ai.impl.services.asr.IASRModelManager$ModelStatus.INVALID
            return r0
        La5:
            boolean r0 = X.C911390ZiQ.LIZ
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "Local model is valid, version: "
            r1.append(r0)
            r1.append(r7)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            X.C911390ZiQ.LIZ(r4, r0)
            com.bytedance.android.live.ai.impl.services.asr.IASRModelManager$ModelStatus r0 = com.bytedance.android.live.ai.impl.services.asr.IASRModelManager$ModelStatus.VALID
            return r0
        Lbd:
            boolean r0 = X.C911390ZiQ.LIZ
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "Model version invalid: "
            r1.append(r0)
            r1.append(r7)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            X.C911390ZiQ.LIZ(r4, r0)
            com.bytedance.android.live.ai.impl.services.asr.IASRModelManager$ModelStatus r0 = com.bytedance.android.live.ai.impl.services.asr.IASRModelManager$ModelStatus.INVALID
            return r0
        Ld5:
            boolean r0 = X.C911390ZiQ.LIZ
            java.lang.String r0 = "Model file integrity check failed"
            X.C911390ZiQ.LIZ(r4, r0)
            com.bytedance.android.live.ai.impl.services.asr.IASRModelManager$ModelStatus r0 = com.bytedance.android.live.ai.impl.services.asr.IASRModelManager$ModelStatus.NEED_EXTRACT
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.live.ai.impl.services.asr.ASRModelManager.LJ():com.bytedance.android.live.ai.impl.services.asr.IASRModelManager$ModelStatus");
    }

    public static boolean LJIL() {
        boolean z;
        String string;
        SharedPreferences sharedPreferencesLJIIL = LJIIL();
        String string2 = null;
        if (sharedPreferencesLJIIL != null) {
            string2 = sharedPreferencesLJIIL.getString("asr_model_path", "");
        }
        long j = LJIIJ().LIZIZ;
        if (string2 != null && string2.length() != 0) {
            z = false;
        } else {
            z = true;
        }
        if (!z && string2 != null && string2.length() != 0 && FileUtils.checkFileExists(string2)) {
            Pair pairLIZLLL = LIZLLL(string2);
            boolean zBooleanValue = ((Boolean) pairLIZLLL.getFirst()).booleanValue();
            boolean zBooleanValue2 = ((Boolean) pairLIZLLL.getSecond()).booleanValue();
            if (zBooleanValue && zBooleanValue2) {
                boolean z2 = C911390ZiQ.LIZ;
                C911390ZiQ.LIZ("LAI-ASRModelManager", "Current model is valid");
                return true;
            }
        }
        boolean z3 = C911390ZiQ.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Current model invalid, re-extracting with version: ");
        sb.append(j);
        C911390ZiQ.LIZ("LAI-ASRModelManager", StringBuilderCache.release(sb));
        SharedPreferences sharedPreferencesLJIIL2 = LJIIL();
        if (sharedPreferencesLJIIL2 == null || (string = sharedPreferencesLJIIL2.getString("asr_model_zip_path", "")) == null || string.length() == 0 || !FileUtils.checkFileExists(string) || !LJII(Long.valueOf(j), string)) {
            return false;
        }
        return true;
    }

    public final void LJIILL() {
        try {
            IASRModelManager$ModelStatus iASRModelManager$ModelStatusLJ = LJ();
            boolean z = C911390ZiQ.LIZ;
            C911390ZiQ.LIZ("LAI-ASRModelManager", "Local model status: " + iASRModelManager$ModelStatusLJ);
            int i = C918340Ztd.LIZ[iASRModelManager$ModelStatusLJ.ordinal()];
            if (i != 1 && i != 2) {
                if (i != 3) {
                    C911390ZiQ.LIZ("LAI-ASRModelManager", "Unexpected local status: " + iASRModelManager$ModelStatusLJ);
                    LJIJ(IASRModelManager$ModelStatus.FAILED);
                    return;
                }
                C911390ZiQ.LIZ("LAI-ASRModelManager", "Model needs extraction, trying local zip");
                if (LJIJJ(this)) {
                    C911390ZiQ.LIZ("LAI-ASRModelManager", "Local extraction successful");
                    IASRModelManager$ModelStatus iASRModelManager$ModelStatus = IASRModelManager$ModelStatus.VALID;
                    LJIJ(iASRModelManager$ModelStatus);
                    if (LJIJI(iASRModelManager$ModelStatus)) {
                        C911390ZiQ.LIZ("LAI-ASRModelManager", "Checking for updates");
                        LJIILLIIL();
                        return;
                    }
                    return;
                }
                C911390ZiQ.LIZ("LAI-ASRModelManager", "Local extraction failed, requesting remote update");
                LJIILLIIL();
                return;
            }
            if (LJIJI(iASRModelManager$ModelStatusLJ)) {
                C911390ZiQ.LIZ("LAI-ASRModelManager", "Requesting remote update for status: " + iASRModelManager$ModelStatusLJ);
                LJIILLIIL();
                return;
            }
            C911390ZiQ.LIZ("LAI-ASRModelManager", "No remote update needed, status: " + iASRModelManager$ModelStatusLJ);
            LJIJ(iASRModelManager$ModelStatusLJ);
        } catch (Exception e2) {
            CatcherTrace.reportThrowable(e2, "c.b.a.l.ai.im.ser.asr.ASRModelManager", "performCheckAndUpdateFlow", "java/lang/Exception", ProfileManager.VERSION);
            LJIJ(IASRModelManager$ModelStatus.FAILED);
        }
    }

    public static File LJIIIIZZ(long j) {
        File fileCom_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getExternalCacheDir = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getExternalCacheDir(C442650HHg.LIZ());
        StringBuilder sb = StringBuilderCache.get();
        sb.append("asr_model_");
        sb.append(j);
        return new File(fileCom_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getExternalCacheDir, StringBuilderCache.release(sb));
    }

    public static boolean LJIJI(IASRModelManager$ModelStatus iASRModelManager$ModelStatus) {
        int i = C918340Ztd.LIZ[iASRModelManager$ModelStatus.ordinal()];
        if (i != 1) {
            if (i == 2 || i == 3) {
                return true;
            }
        } else {
            SharedPreferences sharedPreferencesLJIIL = LJIIL();
            long j = 0;
            if (sharedPreferencesLJIIL != null) {
                j = sharedPreferencesLJIIL.getLong("asr_model_update_time", 0L);
            }
            if (System.currentTimeMillis() - j > b.LJIILJJIL() * 1000) {
                return true;
            }
        }
        return false;
    }

    public final void LJIJ(final IASRModelManager$ModelStatus iASRModelManager$ModelStatus) {
        if (h != iASRModelManager$ModelStatus) {
            IASRModelManager$ModelStatus iASRModelManager$ModelStatus2 = h;
            h = iASRModelManager$ModelStatus;
            boolean z = C911390ZiQ.LIZ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("Model status: ");
            sb.append(iASRModelManager$ModelStatus2);
            sb.append(" -> ");
            sb.append(iASRModelManager$ModelStatus);
            C911390ZiQ.LIZ("LAI-ASRModelManager", StringBuilderCache.release(sb));
            final C777230UUc c777230UUcLJIIIZ = LJIIIZ();
            GlobalHandler.LIZIZ().post(new Runnable(c777230UUcLJIIIZ) { // from class: X.0Ztb
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    CopyOnWriteArrayList<InterfaceC918370Ztg> copyOnWriteArrayList = ASRModelManager.g;
                    IASRModelManager$ModelStatus iASRModelManager$ModelStatus3 = this.a;
                    Iterator<InterfaceC918370Ztg> it = copyOnWriteArrayList.iterator();
                    while (it.hasNext()) {
                        try {
                            it.next().LJIILJJIL(iASRModelManager$ModelStatus3);
                        } catch (Exception e2) {
                            CatcherTrace.reportThrowable(e2, "c.b.a.l.ai.im.ser.asr.ASRModelManager$notifyModelStatusChanged$1", "ru", "java/lang/Exception", ProfileManager.VERSION);
                        }
                    }
                }
            });
        }
    }

    public static void LJI(final long j) {
        File fileCom_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getExternalCacheDir;
        File[] fileArrListFiles;
        if (b.LJII() && (fileCom_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getExternalCacheDir = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getExternalCacheDir(C442650HHg.LIZ())) != null && fileCom_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getExternalCacheDir.isDirectory() && (fileArrListFiles = fileCom_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getExternalCacheDir.listFiles(new FilenameFilter() { // from class: X.0H8W
            @Override // java.io.FilenameFilter
            public final boolean accept(File file, String str) {
                Intrinsics.checkNotNull(str);
                if (!StringsKt__StringsJVMKt.startsWith$default(str, "asr_model_", false, 2, null)) {
                    return false;
                }
                StringBuilder sb = StringBuilderCache.get();
                sb.append("asr_model_");
                sb.append(j);
                if (Intrinsics.areEqual(str, StringBuilderCache.release(sb))) {
                    return false;
                }
                return true;
            }
        })) != null) {
            for (File file : fileArrListFiles) {
                boolean z = C911390ZiQ.LIZ;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("Deleting old model: ");
                sb.append(file.getName());
                C911390ZiQ.LIZ("LAI-ASRModelManager", StringBuilderCache.release(sb));
                final ALambdaS853S0100000_22 aLambdaS853S0100000_22 = new ALambdaS853S0100000_22(file, 269);
                if (Intrinsics.areEqual(Looper.myLooper(), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper())) {
                    TTExecutors.getNormalExecutor().submit(new Runnable(aLambdaS853S0100000_22) { // from class: X.0UWI
                        public CallbackRunnable _d_p;
                        public final /* synthetic */ Function0 a;

                        {
                            Intrinsics.checkNotNullParameter(aLambdaS853S0100000_22, "function");
                            this.a = aLambdaS853S0100000_22;
                        }

                        @Override // java.lang.Runnable
                        public final /* synthetic */ void run() {
                            this.a.invoke();
                        }
                    });
                } else {
                    aLambdaS853S0100000_22.invoke();
                }
            }
        }
    }

    public static boolean LJIJJ(ASRModelManager aSRModelManager) {
        aSRModelManager.getClass();
        C918360Ztf c918360ZtfLJIIJ = LJIIJ();
        if (!LJFF()) {
            boolean z = C911390ZiQ.LIZ;
            C911390ZiQ.LIZ("LAI-ASRModelManager", "No available zip for extraction");
        } else {
            long j = c918360ZtfLJIIJ.LIZIZ;
            String str = c918360ZtfLJIIJ.LIZJ;
            if (str != null) {
                boolean z2 = C911390ZiQ.LIZ;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("Extracting from local zip: version ");
                sb.append(j);
                C911390ZiQ.LIZ("LAI-ASRModelManager", StringBuilderCache.release(sb));
                if (LJII(Long.valueOf(j), str)) {
                    aSRModelManager.LJIIZILJ(j, str);
                    if (LJ() == IASRModelManager$ModelStatus.VALID) {
                        return true;
                    }
                }
            }
        }
        return false;
    }

    public static boolean LJIJJLI(File file) {
        File[] fileArrListFiles = file.listFiles();
        if (fileArrListFiles == null) {
            boolean z = C911390ZiQ.LIZ;
            C911390ZiQ.LIZ("LAI-ASRModelManager", "Validation failed: cannot list files in directory");
            return false;
        }
        if (fileArrListFiles.length == 0) {
            boolean z2 = C911390ZiQ.LIZ;
            C911390ZiQ.LIZ("LAI-ASRModelManager", "Validation failed: no files extracted");
            return false;
        }
        ArrayList arrayList = new ArrayList();
        for (File file2 : fileArrListFiles) {
            if (!file2.exists()) {
                arrayList.add(file2);
            }
        }
        if (!arrayList.isEmpty()) {
            boolean z3 = C911390ZiQ.LIZ;
            C911390ZiQ.LIZ("LAI-ASRModelManager", "Validation failed: invalid files found");
            return false;
        }
        boolean z4 = C911390ZiQ.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Validation passed: ");
        sb.append(fileArrListFiles.length);
        sb.append(" files are valid");
        C911390ZiQ.LIZ("LAI-ASRModelManager", StringBuilderCache.release(sb));
        return true;
    }

    @Override // X.InterfaceC911610Zim
    public final void LIZ(InferResponse inferResponse) {
        try {
            try {
            } catch (Exception e2) {
                CatcherTrace.reportThrowable(e2, "c.b.a.l.ai.im.ser.asr.ASRModelManager", "ocom21", "java/lang/Exception", ProfileManager.VERSION);
                LJIJ(IASRModelManager$ModelStatus.FAILED);
            }
            if (inferResponse.LIZ && (inferResponse instanceof C911870ZjC)) {
                LJIILJJIL((C911870ZjC) inferResponse);
                return;
            }
            boolean z = C911390ZiQ.LIZ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("Remote check failed: ");
            sb.append(inferResponse.getRawString());
            C911390ZiQ.LIZ("LAI-ASRModelManager", StringBuilderCache.release(sb));
            LJIILIIL();
        } finally {
            e.set(false);
        }
    }

    public final void LJIILJJIL(C911870ZjC c911870ZjC) {
        AsrResultStrategy asrResultStrategy = c911870ZjC.LJII;
        if (asrResultStrategy == null) {
            boolean z = C911390ZiQ.LIZ;
            C911390ZiQ.LIZ("LAI-ASRModelManager", "Strategy is null, setting status to FAILED");
            LJIJ(IASRModelManager$ModelStatus.FAILED);
            return;
        }
        final boolean needUpdateModel = asrResultStrategy.getNeedUpdateModel();
        final String modelPath = asrResultStrategy.getModelPath();
        final long modelVersion = asrResultStrategy.getModelVersion();
        boolean z2 = C911390ZiQ.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Update required: ");
        sb.append(needUpdateModel);
        sb.append(", version: ");
        sb.append(modelVersion);
        C911390ZiQ.LIZ("LAI-ASRModelManager", StringBuilderCache.release(sb));
        TTExecutors.getNormalExecutor().submit(new Runnable() { // from class: X.0Zta
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                final boolean zLJIL;
                long jLongValue;
                IASRModelManager$ModelStatus iASRModelManager$ModelStatus;
                ASRModelManager aSRModelManager = ASRModelManager.a;
                boolean z3 = needUpdateModel;
                String str = modelPath;
                long j = modelVersion;
                AtomicBoolean atomicBoolean = ASRModelManager.f;
                final boolean z4 = false;
                if (!atomicBoolean.compareAndSet(false, true)) {
                    boolean z5 = C911390ZiQ.LIZ;
                    C911390ZiQ.LIZ("LAI-ASRModelManager", "Model update already in progress");
                    return;
                }
                try {
                    try {
                        aSRModelManager.LJIJ(IASRModelManager$ModelStatus.UPDATING);
                        long jLongValue2 = ASRModelManager.LJIIJ().LIZIZ;
                        boolean z6 = C911390ZiQ.LIZ;
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("Processing model update: need=");
                        sb2.append(z3);
                        sb2.append(", remote=");
                        sb2.append(j);
                        sb2.append(", current=");
                        sb2.append(jLongValue2);
                        C911390ZiQ.LIZ("LAI-ASRModelManager", StringBuilderCache.release(sb2));
                        if (z3 && j > jLongValue2 && str != null && str.length() != 0) {
                            StringBuilder sb3 = StringBuilderCache.get();
                            sb3.append("Downloading new model: ");
                            sb3.append(jLongValue2);
                            sb3.append(" -> ");
                            sb3.append(j);
                            C911390ZiQ.LIZ("LAI-ASRModelManager", StringBuilderCache.release(sb3));
                            zLJIL = ASRModelManager.LJII(Long.valueOf(j), str);
                            if (zLJIL) {
                                aSRModelManager.LJIIZILJ(j, str);
                                ASRModelManager.LJI(j);
                            }
                        } else {
                            C911390ZiQ.LIZ("LAI-ASRModelManager", "Validating current model");
                            zLJIL = ASRModelManager.LJIL();
                            if (zLJIL && str != null) {
                                Long lLJIIJJI = ASRModelManager.LJIIJJI();
                                if (lLJIIJJI != null) {
                                    jLongValue2 = lLJIIJJI.longValue();
                                }
                                aSRModelManager.LJIIZILJ(jLongValue2, str);
                            }
                        }
                        Long lLJIIJJI2 = ASRModelManager.LJIIJJI();
                        if (lLJIIJJI2 != null) {
                            jLongValue = lLJIIJJI2.longValue();
                        } else {
                            jLongValue = 0;
                        }
                        final Long lValueOf = Long.valueOf(jLongValue);
                        String str2 = FeatureUtils.a;
                        String packageName = PluginType.AsrSo.getPackageName();
                        Intrinsics.checkNotNullExpressionValue(packageName, "getPackageName(...)");
                        final Integer numLIZ = FeatureUtils.LIZ(packageName);
                        GlobalHandler.LIZIZ().post(new Runnable() { // from class: X.0Atk
                            public CallbackRunnable _d_p;

                            @Override // java.lang.Runnable
                            public final void run() {
                                String str3;
                                long jLongValue3;
                                int iIntValue;
                                ILiveLogger iLiveLoggerLIZLLL = C2359291HGy.LIZLLL();
                                Pair[] pairArr = new Pair[3];
                                if (zLJIL) {
                                    str3 = ProfileManager.VERSION;
                                } else {
                                    str3 = "0";
                                }
                                pairArr[0] = TuplesKt.to("update", str3);
                                Long l = lValueOf;
                                if (l != null) {
                                    jLongValue3 = l.longValue();
                                } else {
                                    jLongValue3 = 0;
                                }
                                pairArr[1] = TuplesKt.to("asr_model_version", String.valueOf(jLongValue3));
                                Integer num = numLIZ;
                                if (num != null) {
                                    iIntValue = num.intValue();
                                } else {
                                    iIntValue = 0;
                                }
                                pairArr[2] = TuplesKt.to("asr_plugin_version", String.valueOf(iIntValue));
                                iLiveLoggerLIZLLL.sendLog("livesdk_liveai_asr_model_update_report", MapsKt__MapsKt.mapOf(pairArr), new Object[0]);
                            }
                        });
                        if (!zLJIL) {
                            iASRModelManager$ModelStatus = IASRModelManager$ModelStatus.FAILED;
                        } else {
                            IASRModelManager$ModelStatus iASRModelManager$ModelStatusLJ = ASRModelManager.LJ();
                            iASRModelManager$ModelStatus = IASRModelManager$ModelStatus.VALID;
                            if (iASRModelManager$ModelStatusLJ != iASRModelManager$ModelStatus) {
                                iASRModelManager$ModelStatus = IASRModelManager$ModelStatus.INVALID;
                            }
                        }
                        aSRModelManager.LJIJ(iASRModelManager$ModelStatus);
                        final C777230UUc c777230UUcLJIIIZ = aSRModelManager.LJIIIZ();
                        GlobalHandler.LIZIZ().post(new Runnable(zLJIL, c777230UUcLJIIIZ) { // from class: X.0Ztc
                            public CallbackRunnable _d_p;

                            @Override // java.lang.Runnable
                            public final void run() {
                                Iterator<InterfaceC918370Ztg> it = ASRModelManager.g.iterator();
                                while (it.hasNext()) {
                                    try {
                                        it.next().LJIIL();
                                    } catch (Exception e2) {
                                        CatcherTrace.reportThrowable(e2, "c.b.a.l.ai.im.ser.asr.ASRModelManager$notifyModelUpdateCompleted$1", "ru", "java/lang/Exception", ProfileManager.VERSION);
                                    }
                                }
                            }
                        });
                        atomicBoolean.set(false);
                    } catch (Exception e2) {
                        CatcherTrace.reportThrowable(e2, "c.b.a.l.ai.im.ser.asr.ASRModelManager", "processModelUpdate", "java/lang/Exception", ProfileManager.VERSION);
                        aSRModelManager.LJIJ(IASRModelManager$ModelStatus.FAILED);
                        final C777230UUc c777230UUcLJIIIZ2 = aSRModelManager.LJIIIZ();
                        GlobalHandler.LIZIZ().post(new Runnable(z4, c777230UUcLJIIIZ2) { // from class: X.0Ztc
                            public CallbackRunnable _d_p;

                            @Override // java.lang.Runnable
                            public final void run() {
                                Iterator<InterfaceC918370Ztg> it = ASRModelManager.g.iterator();
                                while (it.hasNext()) {
                                    try {
                                        it.next().LJIIL();
                                    } catch (Exception e22) {
                                        CatcherTrace.reportThrowable(e22, "c.b.a.l.ai.im.ser.asr.ASRModelManager$notifyModelUpdateCompleted$1", "ru", "java/lang/Exception", ProfileManager.VERSION);
                                    }
                                }
                            }
                        });
                        ASRModelManager.f.set(false);
                    }
                } catch (Throwable th) {
                    ASRModelManager.f.set(false);
                    throw th;
                }
            }
        });
    }

    /* JADX WARN: Removed duplicated region for block: B:27:0x007d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static kotlin.Pair LIZLLL(java.lang.String r11) {
        /*
            r10 = 0
            if (r11 == 0) goto L42
            java.io.File r0 = new java.io.File
            r0.<init>(r11)
            java.io.File[] r5 = r0.listFiles()
        Lc:
            r7 = 0
            if (r5 == 0) goto L7d
            int r3 = r5.length
            android.content.SharedPreferences r2 = LJIIL()
            r4 = 1
            if (r2 == 0) goto L7d
            java.lang.String r1 = "asr_model_file_count"
            r0 = -1
            int r0 = r2.getInt(r1, r0)
            if (r3 != r0) goto L7d
            java.util.ArrayList r3 = new java.util.ArrayList
            r3.<init>()
            java.util.Iterator r2 = kotlin.jvm.internal.ArrayIteratorKt.iterator(r5)
        L29:
            boolean r0 = r2.hasNext()
            if (r0 == 0) goto L44
            java.lang.Object r0 = r2.next()
            java.io.File r0 = (java.io.File) r0
            java.lang.String r1 = com.bytedance.android.live.core.utils.FileUtils.calculateMD5(r0)
            java.lang.String r0 = "calculateMD5(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r0)
            r3.add(r1)
            goto L29
        L42:
            r5 = r10
            goto Lc
        L44:
            android.content.SharedPreferences r2 = LJIIL()
            if (r2 == 0) goto L66
            java.lang.String r1 = "asr_model_files_md5"
            java.lang.String r0 = ""
            java.lang.String r5 = r2.getString(r1, r0)
            if (r5 == 0) goto L66
            java.lang.String r0 = ", "
            java.lang.String[] r6 = new java.lang.String[]{r0}
            r9 = 6
            r8 = r7
            java.util.List r0 = kotlin.text.StringsKt.split$default(r5, r6, r7, r8, r9, r10)
            if (r0 == 0) goto L66
            java.util.List r10 = kotlin.collections.CollectionsKt.sorted(r0)
        L66:
            java.lang.String r1 = java.lang.String.valueOf(r10)
            java.util.List r0 = kotlin.collections.CollectionsKt.sorted(r3)
            java.lang.String r0 = r0.toString()
            boolean r0 = android.text.TextUtils.equals(r1, r0)
            if (r0 == 0) goto L7a
            r7 = 1
            goto L7e
        L7a:
            r4 = 0
            r7 = 1
            goto L7e
        L7d:
            r4 = 0
        L7e:
            kotlin.Pair r2 = new kotlin.Pair
            java.lang.Boolean r1 = java.lang.Boolean.valueOf(r7)
            java.lang.Boolean r0 = java.lang.Boolean.valueOf(r4)
            r2.<init>(r1, r0)
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.live.ai.impl.services.asr.ASRModelManager.LIZLLL(java.lang.String):kotlin.Pair");
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x000e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static boolean LJII(java.lang.Long r9, java.lang.String r10) {
        /*
            java.lang.String r1 = "Starting extraction: version "
            r8 = 1
            r7 = 0
            if (r10 == 0) goto Le
            int r0 = r10.length()     // Catch: java.lang.Exception -> L69
            if (r0 == 0) goto Le
            r0 = 0
            goto Lf
        Le:
            r0 = 1
        Lf:
            java.lang.String r2 = "LAI-ASRModelManager"
            if (r0 != 0) goto L61
            if (r9 == 0) goto L61
            long r5 = r9.longValue()     // Catch: java.lang.Exception -> L69
            r3 = 0
            int r0 = (r5 > r3 ? 1 : (r5 == r3 ? 0 : -1))
            if (r0 <= 0) goto L61
            boolean r0 = X.C911390ZiQ.LIZ     // Catch: java.lang.Exception -> L69
            java.lang.StringBuilder r0 = new java.lang.StringBuilder     // Catch: java.lang.Exception -> L69
            r0.<init>(r1)     // Catch: java.lang.Exception -> L69
            r0.append(r9)     // Catch: java.lang.Exception -> L69
            java.lang.String r0 = r0.toString()     // Catch: java.lang.Exception -> L69
            X.C911390ZiQ.LIZ(r2, r0)     // Catch: java.lang.Exception -> L69
            long r0 = r9.longValue()     // Catch: java.lang.Exception -> L69
            java.io.File r1 = LJIIIIZZ(r0)     // Catch: java.lang.Exception -> L69
            boolean r0 = r1.exists()     // Catch: java.lang.Exception -> L69
            if (r0 == 0) goto L41
            kotlin.io.FilesKt.deleteRecursively(r1)     // Catch: java.lang.Exception -> L69
        L41:
            r1.mkdirs()     // Catch: java.lang.Exception -> L69
            java.lang.String r0 = r1.getPath()     // Catch: java.lang.Exception -> L69
            com.bytedance.android.live.core.utils.FileUtils.unZipFolder(r10, r0)     // Catch: java.lang.Exception -> L69
            boolean r0 = LJIJJLI(r1)     // Catch: java.lang.Exception -> L69
            if (r0 == 0) goto L57
            java.lang.String r0 = "Model extraction successful"
            X.C911390ZiQ.LIZ(r2, r0)     // Catch: java.lang.Exception -> L69
            return r8
        L57:
            java.lang.String r0 = "Model validation failed after extraction"
            X.C911390ZiQ.LIZ(r2, r0)     // Catch: java.lang.Exception -> L69
            kotlin.io.FilesKt.deleteRecursively(r1)     // Catch: java.lang.Exception -> L69
            r8 = 0
            return r8
        L61:
            boolean r0 = X.C911390ZiQ.LIZ     // Catch: java.lang.Exception -> L69
            java.lang.String r0 = "Extract failed: invalid parameters"
            X.C911390ZiQ.LIZ(r2, r0)     // Catch: java.lang.Exception -> L69
            return r7
        L69:
            r4 = move-exception
            java.lang.String r3 = "c.b.a.l.ai.im.ser.asr.ASRModelManager"
            java.lang.String r2 = "extractModelFromZip"
            java.lang.String r1 = "java/lang/Exception"
            java.lang.String r0 = "1"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r3, r2, r1, r0)
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.live.ai.impl.services.asr.ASRModelManager.LJII(java.lang.Long, java.lang.String):boolean");
    }

    public final void LJIIZILJ(long j, String str) {
        synchronized (this) {
            String path = LJIIIIZZ(j).getPath();
            File[] fileArrListFiles = new File(path).listFiles();
            SharedPreferences.Editor editor = (SharedPreferences.Editor) d.getValue();
            if (editor != null) {
                editor.putLong("asr_model_version", j);
                editor.putString("asr_model_zip_path", str);
                editor.putString("asr_model_path", path);
                editor.putLong("asr_model_update_time", System.currentTimeMillis());
                if (fileArrListFiles != null) {
                    ArrayList arrayList = new ArrayList(fileArrListFiles.length);
                    for (File file : fileArrListFiles) {
                        arrayList.add(FileUtils.calculateMD5(file));
                    }
                    editor.putInt("asr_model_file_count", fileArrListFiles.length);
                    editor.putString("asr_model_files_md5", CollectionsKt___CollectionsKt.joinToString$default(arrayList, ", ", null, null, 0, null, null, 62, null));
                }
                editor.apply();
            }
        }
    }
}
