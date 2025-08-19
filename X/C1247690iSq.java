package X;

import com.bytedance.helios.api.config.ApiSampleRateConfig;
import com.bytedance.helios.api.config.DefaultSampleRateConfig;
import com.bytedance.helios.api.config.ResourceSampleRateConfig;
import com.bytedance.helios.api.consumer.PrivacyEventLegacy;
import com.bytedance.helios.sdk.HeliosEnvImpl;
import com.bytedance.helios.sdk.utils.GsonUtils;
import com.bytedance.ies.im.core.exp.ImSdkSlowDbOpCostLimitSettings;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.random.Random;
import kotlin.text.Charsets;
import kotlin.text.StringsKt__StringsJVMKt;

/* renamed from: X.0iSq, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1247690iSq implements InterfaceC1248070iTS {
    public static final Calendar LIZ;
    public static C1247330iSG LIZIZ;
    public static final Map<String, C1247320iSF> LIZJ;
    public static final Map<Integer, C1247320iSF> LIZLLL;
    public static final C1247690iSq LJ = new C1247690iSq();

    static {
        Calendar calendar = Calendar.getInstance();
        Intrinsics.checkExpressionValueIsNotNull(calendar, "Calendar.getInstance()");
        LIZ = calendar;
        LIZJ = new LinkedHashMap();
        LIZLLL = new LinkedHashMap();
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x003b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.String LIZJ() {
        /*
            r4 = this;
            com.bytedance.helios.sdk.HeliosEnvImpl r1 = com.bytedance.helios.sdk.HeliosEnvImpl.get()
            java.lang.String r0 = "HeliosEnvImpl.get()"
            kotlin.jvm.internal.Intrinsics.checkExpressionValueIsNotNull(r1, r0)
            X.0iT9 r0 = r1.LIZIZ
            java.lang.String r3 = ""
            if (r0 != 0) goto L4e
            r1 = r3
        L10:
            boolean r0 = kotlin.text.StringsKt.isBlank(r1)
            if (r0 != 0) goto L26
            java.lang.String r0 = "0"
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
            if (r0 != 0) goto L26
            java.lang.String r0 = "-1"
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
            if (r0 == 0) goto L55
        L26:
            X.0iTA r0 = X.C1248000iTL.LIZ
            X.0iTA r2 = X.C1248000iTL.LIZ
            java.lang.String r1 = "random_device_id"
            if (r2 == 0) goto L35
            java.lang.String r0 = r2.getString(r1, r3)
            if (r0 == 0) goto L35
            r3 = r0
        L35:
            boolean r0 = kotlin.text.StringsKt.isBlank(r3)
            if (r0 == 0) goto L4d
            java.util.UUID r0 = java.util.UUID.randomUUID()
            java.lang.String r3 = r0.toString()
            java.lang.String r0 = "UUID.randomUUID().toString()"
            kotlin.jvm.internal.Intrinsics.checkExpressionValueIsNotNull(r3, r0)
            if (r2 == 0) goto L4d
            r2.putString(r1, r3)
        L4d:
            return r3
        L4e:
            java.lang.String r1 = r0.getDeviceId()
            if (r1 == 0) goto L26
            goto L10
        L55:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1247690iSq.LIZJ():java.lang.String");
    }

    public static boolean LJ(double d) {
        if (d <= 0) {
            return false;
        }
        if (d < 1 && Random.Default.nextDouble(0.0d, 1.0d) >= d) {
            return false;
        }
        return true;
    }

    public final boolean LIZLLL(double d) {
        byte[] bytes;
        String strLIZJ = LIZJ();
        if (strLIZJ != null && (bytes = strLIZJ.getBytes(Charsets.UTF_8)) != null) {
            return LIZ(d, Math.abs(C1248110iTW.LIZ(bytes)));
        }
        return false;
    }

    @Override // X.InterfaceC1248070iTS
    public final void onNewSettings(C1248410iU0 c1248410iU0) {
        byte[] bytes;
        Boolean boolValueOf;
        Boolean boolValueOf2;
        Boolean boolValueOf3;
        Boolean boolValueOf4;
        Boolean boolValueOf5;
        Boolean boolValueOf6;
        C1247320iSF c1247320iSF;
        C1247320iSF c1247320iSF2;
        C1247320iSF c1247320iSF3;
        C1247320iSF c1247320iSF4;
        String string;
        final C1247730iSu c1247730iSuLJJIFFI = c1248410iU0.LJJIFFI();
        final String strLIZJ = LIZJ();
        StringBuilder sb = StringBuilderCache.get();
        Calendar calendar = LIZ;
        sb.append(calendar.get(1));
        sb.append('-');
        sb.append(calendar.get(2) + 1);
        sb.append('-');
        sb.append(calendar.get(5));
        final String strRelease = StringBuilderCache.release(sb);
        InterfaceC1247890iTA interfaceC1247890iTA = C1248000iTL.LIZ;
        InterfaceC1247890iTA interfaceC1247890iTA2 = C1248000iTL.LIZ;
        String str = "";
        if (interfaceC1247890iTA2 != null && (string = interfaceC1247890iTA2.getString("sample_rate_date", "")) != null) {
            str = string;
        }
        if (strLIZJ != null && (bytes = strLIZJ.getBytes(Charsets.UTF_8)) != null) {
            final long jAbs = Math.abs(C1248110iTW.LIZ(bytes));
            DefaultSampleRateConfig defaultSampleRateConfigLJ = c1247730iSuLJJIFFI.LJ();
            LIZIZ = new C1247330iSG(LIZ(c1247730iSuLJJIFFI.LIZJ(), jAbs), LIZ(c1247730iSuLJJIFFI.LIZLLL(), jAbs), LIZ(c1247730iSuLJJIFFI.LJII(), jAbs), LIZ(c1247730iSuLJJIFFI.LJI(), jAbs), LIZ(c1247730iSuLJJIFFI.LIZIZ(), jAbs), LIZ(c1247730iSuLJJIFFI.LJIIJJI(), jAbs), new C1247320iSF(defaultSampleRateConfigLJ.getLocalSampleRate(), LIZ(defaultSampleRateConfigLJ.getMonitorNormal(), jAbs), LIZ(defaultSampleRateConfigLJ.getMonitorError(), jAbs), LIZ(defaultSampleRateConfigLJ.getInterceptError(), jAbs), LIZ(defaultSampleRateConfigLJ.getNormalRate(), jAbs)));
            ((LinkedHashMap) LIZJ).clear();
            List<ResourceSampleRateConfig> listLJIIJ = c1247730iSuLJJIFFI.LJIIJ();
            ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(listLJIIJ, 10));
            for (ResourceSampleRateConfig resourceSampleRateConfig : listLJIIJ) {
                LIZJ.put(resourceSampleRateConfig.getResourceId(), new C1247320iSF(resourceSampleRateConfig.getLocalSampleRate(), LIZ(resourceSampleRateConfig.getMonitorNormal(), jAbs), LIZ(resourceSampleRateConfig.getMonitorError(), jAbs), LIZ(resourceSampleRateConfig.getInterceptError(), jAbs), LIZ(resourceSampleRateConfig.getNormalRate(), jAbs)));
                arrayList.add(Unit.INSTANCE);
            }
            ((LinkedHashMap) LIZLLL).clear();
            List<ApiSampleRateConfig> listLIZ = c1247730iSuLJJIFFI.LIZ();
            ArrayList arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(listLIZ, 10));
            for (ApiSampleRateConfig apiSampleRateConfig : listLIZ) {
                C1247320iSF c1247320iSF5 = new C1247320iSF(apiSampleRateConfig.getLocalSampleRate(), LIZ(apiSampleRateConfig.getMonitorNormal(), jAbs), LIZ(apiSampleRateConfig.getMonitorError(), jAbs), LIZ(apiSampleRateConfig.getInterceptError(), jAbs), LIZ(apiSampleRateConfig.getNormalRate(), jAbs));
                Iterator<T> it = apiSampleRateConfig.getApiIds().iterator();
                while (it.hasNext()) {
                    LIZLLL.put(Integer.valueOf(((Number) it.next()).intValue()), c1247320iSF5);
                }
                arrayList2.add(Unit.INSTANCE);
            }
            if (c1247730iSuLJJIFFI.LJFF() && (!Intrinsics.areEqual(strRelease, str))) {
                InterfaceC1247890iTA interfaceC1247890iTA3 = C1248000iTL.LIZ;
                InterfaceC1247890iTA interfaceC1247890iTA4 = C1248000iTL.LIZ;
                if (interfaceC1247890iTA4 != null) {
                    interfaceC1247890iTA4.putString("sample_rate_date", strRelease);
                }
                C1247720iSt c1247720iSt = new C1247720iSt("helios_sample_rate");
                c1247720iSt.LIZ(strRelease, "date");
                C1247330iSG c1247330iSG = LIZIZ;
                if (c1247330iSG != null) {
                    boolValueOf = Boolean.valueOf(c1247330iSG.LIZ);
                } else {
                    boolValueOf = null;
                }
                c1247720iSt.LIZ(boolValueOf, "app_ops_config");
                C1247330iSG c1247330iSG2 = LIZIZ;
                if (c1247330iSG2 != null) {
                    boolValueOf2 = Boolean.valueOf(c1247330iSG2.LIZIZ);
                } else {
                    boolValueOf2 = null;
                }
                c1247720iSt.LIZ(boolValueOf2, "auto_start_config");
                C1247330iSG c1247330iSG3 = LIZIZ;
                if (c1247330iSG3 != null && (c1247320iSF4 = c1247330iSG3.LJI) != null) {
                    boolValueOf3 = Boolean.valueOf(c1247320iSF4.LIZ);
                } else {
                    boolValueOf3 = null;
                }
                c1247720iSt.LIZ(boolValueOf3, "default_monitor_normal");
                C1247330iSG c1247330iSG4 = LIZIZ;
                if (c1247330iSG4 != null && (c1247320iSF3 = c1247330iSG4.LJI) != null) {
                    boolValueOf4 = Boolean.valueOf(c1247320iSF3.LIZIZ);
                } else {
                    boolValueOf4 = null;
                }
                c1247720iSt.LIZ(boolValueOf4, "default_monitor_error");
                C1247330iSG c1247330iSG5 = LIZIZ;
                if (c1247330iSG5 != null && (c1247320iSF2 = c1247330iSG5.LJI) != null) {
                    boolValueOf5 = Boolean.valueOf(c1247320iSF2.LIZJ);
                } else {
                    boolValueOf5 = null;
                }
                c1247720iSt.LIZ(boolValueOf5, "default_intercept_error");
                C1247330iSG c1247330iSG6 = LIZIZ;
                if (c1247330iSG6 != null && (c1247320iSF = c1247330iSG6.LJI) != null) {
                    boolValueOf6 = Boolean.valueOf(c1247320iSF.LIZLLL);
                } else {
                    boolValueOf6 = null;
                }
                c1247720iSt.LIZ(boolValueOf6, "default_normal_rate");
                for (Map.Entry entry : ((LinkedHashMap) LIZJ).entrySet()) {
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append((String) entry.getKey());
                    sb2.append("_monitor_normal");
                    c1247720iSt.LIZ(Boolean.valueOf(((C1247320iSF) entry.getValue()).LIZ), StringBuilderCache.release(sb2));
                    StringBuilder sb3 = StringBuilderCache.get();
                    sb3.append((String) entry.getKey());
                    sb3.append("_monitor_error");
                    c1247720iSt.LIZ(Boolean.valueOf(((C1247320iSF) entry.getValue()).LIZIZ), StringBuilderCache.release(sb3));
                    StringBuilder sb4 = StringBuilderCache.get();
                    sb4.append((String) entry.getKey());
                    sb4.append("_intercept_error");
                    c1247720iSt.LIZ(Boolean.valueOf(((C1247320iSF) entry.getValue()).LIZJ), StringBuilderCache.release(sb4));
                    StringBuilder sb5 = StringBuilderCache.get();
                    sb5.append((String) entry.getKey());
                    sb5.append("_normal_rate");
                    c1247720iSt.LIZ(Boolean.valueOf(((C1247320iSF) entry.getValue()).LIZLLL), StringBuilderCache.release(sb5));
                }
                for (Map.Entry entry2 : ((LinkedHashMap) LIZLLL).entrySet()) {
                    StringBuilder sb6 = StringBuilderCache.get();
                    sb6.append(((Number) entry2.getKey()).intValue());
                    sb6.append("_monitor_normal");
                    c1247720iSt.LIZ(Boolean.valueOf(((C1247320iSF) entry2.getValue()).LIZ), StringBuilderCache.release(sb6));
                    StringBuilder sb7 = StringBuilderCache.get();
                    sb7.append(((Number) entry2.getKey()).intValue());
                    sb7.append("_monitor_error");
                    c1247720iSt.LIZ(Boolean.valueOf(((C1247320iSF) entry2.getValue()).LIZIZ), StringBuilderCache.release(sb7));
                    StringBuilder sb8 = StringBuilderCache.get();
                    sb8.append(((Number) entry2.getKey()).intValue());
                    sb8.append("_intercept_error");
                    c1247720iSt.LIZ(Boolean.valueOf(((C1247320iSF) entry2.getValue()).LIZJ), StringBuilderCache.release(sb8));
                    StringBuilder sb9 = StringBuilderCache.get();
                    sb9.append(((Number) entry2.getKey()).intValue());
                    sb9.append("_normal_rate");
                    c1247720iSt.LIZ(Boolean.valueOf(((C1247320iSF) entry2.getValue()).LIZLLL), StringBuilderCache.release(sb9));
                }
                c1247720iSt.d.put("device_id", strLIZJ);
                c1247720iSt.d.put("hash_code", Long.valueOf(jAbs));
                C1247580iSf.LIZIZ(c1247720iSt);
            }
            final String str2 = str;
            HandlerThreadC1247410iSO.LJ().postDelayed(new Runnable() { // from class: X.0iSw
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    StringBuilder sb10 = StringBuilderCache.get();
                    sb10.append("generateSampleRateResults deviceId=");
                    sb10.append(strLIZJ);
                    sb10.append(" hashCode=");
                    sb10.append(jAbs);
                    sb10.append(" date=");
                    sb10.append(strRelease);
                    sb10.append(" originalDate=");
                    sb10.append(str2);
                    C1247770iSy.LJ("Helios-Common-Env", StringBuilderCache.release(sb10));
                    StringBuilder sb11 = StringBuilderCache.get();
                    sb11.append("generateSampleRateResults\n");
                    sb11.append(GsonUtils.LIZJ(c1247730iSuLJJIFFI));
                    C1247770iSy.LJ("Helios-Common-Env", StringBuilderCache.release(sb11));
                    StringBuilder sb12 = StringBuilderCache.get();
                    sb12.append("generateSampleRateResults\n");
                    sb12.append(C1247690iSq.LIZIZ);
                    sb12.append('\n');
                    sb12.append(C1247690iSq.LIZJ);
                    sb12.append('\n');
                    sb12.append(C1247690iSq.LIZLLL);
                    C1247770iSy.LJ("Helios-Common-Env", StringBuilderCache.release(sb12));
                }
            }, ImSdkSlowDbOpCostLimitSettings.DEFAULT);
        }
    }

    public static boolean LIZ(double d, long j) throws NumberFormatException {
        if (d <= 0) {
            return false;
        }
        if (d >= 1) {
            return true;
        }
        String plainString = new BigDecimal(String.valueOf(d)).toPlainString();
        Intrinsics.checkExpressionValueIsNotNull(plainString, "BigDecimal(sampleRateVal…String()).toPlainString()");
        String strReplace$default = StringsKt__StringsJVMKt.replace$default(plainString, "0.", "", false, 4, (Object) null);
        long j2 = Long.parseLong(strReplace$default);
        long j3 = 1;
        for (int i = 0; i < strReplace$default.length(); i++) {
            j3 *= 10;
        }
        long j4 = j2;
        long j5 = j3;
        while (j5 != 0) {
            long j6 = j5;
            j5 = j4 % j5;
            j4 = j6;
        }
        long j7 = j2 / j4;
        long j8 = j3 / j4;
        long j9 = j % j8;
        int i2 = LIZ.get(6);
        long j10 = (i2 % (j8 / j7)) * j7;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("generateSampleRate hashCode=");
        sb.append(j);
        sb.append(" sampleRateValue=");
        sb.append(j7);
        sb.append('/');
        sb.append(j8);
        sb.append('(');
        sb.append(d);
        sb.append(") dayOfYear=");
        sb.append(i2);
        sb.append(" range=");
        sb.append(j10);
        sb.append('-');
        long j11 = j7 + j10;
        sb.append(j11);
        C1247770iSy.LJ("Helios-Common-Env", StringBuilderCache.release(sb));
        if (j9 >= j10 && j9 < j11) {
            return true;
        }
        return false;
    }

    public static boolean LJI(PrivacyEventLegacy privacyEventLegacy, C1247320iSF c1247320iSF) {
        if (!LJ(c1247320iSF.LJ)) {
            String str = privacyEventLegacy.W;
            StringBuilder sb = StringBuilderCache.get();
            sb.append(str);
            sb.append("local_sample_rate");
            privacyEventLegacy.W = StringBuilderCache.release(sb);
            return false;
        }
        if (Intrinsics.areEqual(privacyEventLegacy.f7556X, "SensitiveApiInterceptException")) {
            privacyEventLegacy.P0.remove("api_call");
            String str2 = privacyEventLegacy.W;
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append(str2);
            sb2.append("intercept_error");
            privacyEventLegacy.W = StringBuilderCache.release(sb2);
            return c1247320iSF.LIZJ;
        }
        if (!(!privacyEventLegacy.u1.getHitControlConfigs().isEmpty()) && !(!privacyEventLegacy.u1.getRuleModels().isEmpty())) {
            Intrinsics.checkExpressionValueIsNotNull(HeliosEnvImpl.get(), "HeliosEnvImpl.get()");
            if (!(!CollectionsKt___CollectionsKt.intersect(r1.LJIIL.LJIILLIIL(), privacyEventLegacy.P0).isEmpty())) {
                String str3 = privacyEventLegacy.W;
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append(str3);
                sb3.append("monitor_normal");
                privacyEventLegacy.W = StringBuilderCache.release(sb3);
                privacyEventLegacy.P0.add("api_call");
                return c1247320iSF.LIZ;
            }
        }
        privacyEventLegacy.P0.remove("api_call");
        String str4 = privacyEventLegacy.W;
        StringBuilder sb4 = StringBuilderCache.get();
        sb4.append(str4);
        sb4.append("monitor_error");
        privacyEventLegacy.W = StringBuilderCache.release(sb4);
        return c1247320iSF.LIZIZ;
    }

    public static boolean LJFF(String str, StringBuilder sb, Set set, boolean z, C1247320iSF c1247320iSF) {
        if (!LJ(c1247320iSF.LJ)) {
            sb.append("local_sample_rate");
            return false;
        }
        if (Intrinsics.areEqual(str, "SensitiveApiInterceptException")) {
            set.remove("api_call");
            sb.append("intercept_error");
            return c1247320iSF.LIZJ;
        }
        if (!z) {
            Intrinsics.checkExpressionValueIsNotNull(HeliosEnvImpl.get(), "HeliosEnvImpl.get()");
            if (!(!CollectionsKt___CollectionsKt.intersect(r1.LJIIL.LJIILLIIL(), set).isEmpty())) {
                sb.append("monitor_normal");
                set.add("api_call");
                return c1247320iSF.LIZ;
            }
        }
        set.remove("api_call");
        sb.append("monitor_error");
        return c1247320iSF.LIZIZ;
    }
}
