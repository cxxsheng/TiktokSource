package X;

import com.bytedance.ies.im.core.exp.ImSdkSlowDbOpCostLimitSettings;
import java.util.Collection;
import java.util.LinkedHashSet;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;
import org.json.JSONArray;
import org.json.JSONObject;

/* renamed from: X.1Gxc, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes48.dex */
public final class C2353411Gxc extends AbstractC2353461Gxh {
    public static final /* synthetic */ KProperty[] LIZ;
    public static volatile JSONObject LIZIZ;
    public static final C0IIS LIZJ;
    public static final C2353441Gxf LIZLLL;
    public static final C0IIR LJ;
    public static final C0IIP LJFF;
    public static final C0IIP LJI;
    public static final C0IIP LJII;
    public static final C0IIS LJIIIIZZ;
    public static final C0IIP LJIIIZ;
    public static final C0IIQ LJIIJ;
    public static final C0IIQ LJIIJJI;
    public static final C2353411Gxc LJIIL;

    public static boolean LIZ() {
        C0IIS c0iis = LIZJ;
        KProperty[] kPropertyArr = LIZ;
        return ((Boolean) c0iis.LIZ()).booleanValue();
    }

    /* JADX WARN: Type inference failed for: r0v32, types: [X.1Gxf] */
    /* JADX WARN: Type inference failed for: r0v33, types: [X.0IIR] */
    /* JADX WARN: Type inference failed for: r1v10, types: [X.0IIS] */
    /* JADX WARN: Type inference failed for: r1v11, types: [X.0IIS] */
    /* JADX WARN: Type inference failed for: r1v12, types: [X.0IIQ] */
    /* JADX WARN: Type inference failed for: r1v13, types: [X.0IIQ] */
    /* JADX WARN: Type inference failed for: r4v1, types: [X.0IIP] */
    /* JADX WARN: Type inference failed for: r4v2, types: [X.0IIP] */
    /* JADX WARN: Type inference failed for: r4v3, types: [X.0IIP] */
    /* JADX WARN: Type inference failed for: r4v4, types: [X.0IIP] */
    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(Reflection.getOrCreateKotlinClass(C2353411Gxc.class), "enableBadger", "getEnableBadger()Z");
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(Reflection.getOrCreateKotlinClass(C2353411Gxc.class), "configVersion", "getConfigVersion()Ljava/lang/String;");
        Reflection.property1(propertyReference1Impl2);
        PropertyReference1Impl propertyReference1Impl3 = new PropertyReference1Impl(Reflection.getOrCreateKotlinClass(C2353411Gxc.class), "detectorFullCollectTimeout", "getDetectorFullCollectTimeout()I");
        Reflection.property1(propertyReference1Impl3);
        PropertyReference1Impl propertyReference1Impl4 = new PropertyReference1Impl(Reflection.getOrCreateKotlinClass(C2353411Gxc.class), "startupCompensateTimeout", "getStartupCompensateTimeout()J");
        Reflection.property1(propertyReference1Impl4);
        PropertyReference1Impl propertyReference1Impl5 = new PropertyReference1Impl(Reflection.getOrCreateKotlinClass(C2353411Gxc.class), "compensateExpireTimeSeconds", "getCompensateExpireTimeSeconds()J");
        Reflection.property1(propertyReference1Impl5);
        PropertyReference1Impl propertyReference1Impl6 = new PropertyReference1Impl(Reflection.getOrCreateKotlinClass(C2353411Gxc.class), "reportMinIntervalSeconds", "getReportMinIntervalSeconds()J");
        Reflection.property1(propertyReference1Impl6);
        PropertyReference1Impl propertyReference1Impl7 = new PropertyReference1Impl(Reflection.getOrCreateKotlinClass(C2353411Gxc.class), "enableReportIfLoginFailed", "getEnableReportIfLoginFailed()Z");
        Reflection.property1(propertyReference1Impl7);
        PropertyReference1Impl propertyReference1Impl8 = new PropertyReference1Impl(Reflection.getOrCreateKotlinClass(C2353411Gxc.class), "soterBindTimeout", "getSoterBindTimeout()J");
        Reflection.property1(propertyReference1Impl8);
        PropertyReference1Impl propertyReference1Impl9 = new PropertyReference1Impl(Reflection.getOrCreateKotlinClass(C2353411Gxc.class), "realTimeReportPaths", "getRealTimeReportPaths()Ljava/util/Collection;");
        Reflection.property1(propertyReference1Impl9);
        PropertyReference1Impl propertyReference1Impl10 = new PropertyReference1Impl(Reflection.getOrCreateKotlinClass(C2353411Gxc.class), "disabledFeatures", "getDisabledFeatures()Ljava/util/Collection;");
        Reflection.property1(propertyReference1Impl10);
        LIZ = new KProperty[]{propertyReference1Impl, propertyReference1Impl2, propertyReference1Impl3, propertyReference1Impl4, propertyReference1Impl5, propertyReference1Impl6, propertyReference1Impl7, propertyReference1Impl8, propertyReference1Impl9, propertyReference1Impl10};
        final C2353411Gxc c2353411Gxc = new C2353411Gxc();
        LJIIL = c2353411Gxc;
        final String str = "enable_badger_detector";
        LIZJ = new AbstractC2353451Gxg(c2353411Gxc, str) { // from class: X.0IIS
            {
                Boolean bool = Boolean.FALSE;
            }

            @Override // X.AbstractC2353451Gxg
            public final Object LIZIZ(String str2, Object obj, JSONObject jSONObject) {
                return Boolean.valueOf(jSONObject.optBoolean(str2, ((Boolean) obj).booleanValue()));
            }
        };
        LIZLLL = new AbstractC2353451Gxg(c2353411Gxc) { // from class: X.1Gxf
            {
                super(c2353411Gxc, "config_version", "<default>");
            }

            @Override // X.AbstractC2353451Gxg
            public final Object LIZIZ(String str2, Object obj, JSONObject jSONObject) {
                String strOptString = jSONObject.optString(str2, (String) obj);
                Intrinsics.checkExpressionValueIsNotNull(strOptString, "optString(key, defaultValue)");
                return strOptString;
            }
        };
        LJ = new AbstractC2353451Gxg(c2353411Gxc) { // from class: X.0IIR
            {
                super(c2353411Gxc, "detector_full_collect_timeout", 30000);
            }

            @Override // X.AbstractC2353451Gxg
            public final Object LIZIZ(String str2, Object obj, JSONObject jSONObject) {
                return Integer.valueOf(jSONObject.optInt(str2, ((Number) obj).intValue()));
            }
        };
        final String str2 = "startup_compensate_timeout";
        final long j = ImSdkSlowDbOpCostLimitSettings.DEFAULT;
        LJFF = new AbstractC2353451Gxg(c2353411Gxc, str2, j) { // from class: X.0IIP
            {
                Long lValueOf = Long.valueOf(j);
            }

            @Override // X.AbstractC2353451Gxg
            public final Object LIZIZ(String str3, Object obj, JSONObject jSONObject) {
                return Long.valueOf(jSONObject.optLong(str3, ((Number) obj).longValue()));
            }
        };
        final String str3 = "compensate_expire_time_seconds";
        final long j2 = 3600;
        LJI = new AbstractC2353451Gxg(c2353411Gxc, str3, j2) { // from class: X.0IIP
            {
                Long lValueOf = Long.valueOf(j2);
            }

            @Override // X.AbstractC2353451Gxg
            public final Object LIZIZ(String str32, Object obj, JSONObject jSONObject) {
                return Long.valueOf(jSONObject.optLong(str32, ((Number) obj).longValue()));
            }
        };
        final String str4 = "report_main_interval_seconds";
        final long j3 = 10;
        LJII = new AbstractC2353451Gxg(c2353411Gxc, str4, j3) { // from class: X.0IIP
            {
                Long lValueOf = Long.valueOf(j3);
            }

            @Override // X.AbstractC2353451Gxg
            public final Object LIZIZ(String str32, Object obj, JSONObject jSONObject) {
                return Long.valueOf(jSONObject.optLong(str32, ((Number) obj).longValue()));
            }
        };
        final String str5 = "enable_report_if_login_failed";
        LJIIIIZZ = new AbstractC2353451Gxg(c2353411Gxc, str5) { // from class: X.0IIS
            {
                Boolean bool = Boolean.FALSE;
            }

            @Override // X.AbstractC2353451Gxg
            public final Object LIZIZ(String str22, Object obj, JSONObject jSONObject) {
                return Boolean.valueOf(jSONObject.optBoolean(str22, ((Boolean) obj).booleanValue()));
            }
        };
        final String str6 = "soter_bind_timeout";
        final long j4 = 15000;
        LJIIIZ = new AbstractC2353451Gxg(c2353411Gxc, str6, j4) { // from class: X.0IIP
            {
                Long lValueOf = Long.valueOf(j4);
            }

            @Override // X.AbstractC2353451Gxg
            public final Object LIZIZ(String str32, Object obj, JSONObject jSONObject) {
                return Long.valueOf(jSONObject.optLong(str32, ((Number) obj).longValue()));
            }
        };
        final List listListOf = CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{"/passport/mobile/login/", "/passport/mobile/sms_login/", "/passport/auth/login/", "/passport/user/recall_login/", "/passport/password/reset_by_ticket/", "/passport/auth/one_login_with_mask_mobile/", "/passport/auth/one_login/", "/passport/auth/share_login/"});
        final String str7 = "detector_report_paths";
        LJIIJ = new AbstractC2353451Gxg(c2353411Gxc, str7, listListOf) { // from class: X.0IIQ
            @Override // X.AbstractC2353451Gxg
            public final Object LIZIZ(String str8, Object obj, JSONObject jSONObject) {
                Collection collection = (Collection) obj;
                JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray(str8);
                if (jSONArrayOptJSONArray != null) {
                    LinkedHashSet linkedHashSet = new LinkedHashSet();
                    int length = jSONArrayOptJSONArray.length();
                    for (int i = 0; i < length; i++) {
                        linkedHashSet.add(jSONArrayOptJSONArray.optString(i));
                    }
                    return linkedHashSet;
                }
                return new LinkedHashSet(collection);
            }
        };
        final List listEmptyList = CollectionsKt__CollectionsKt.emptyList();
        final String str8 = "disabled_features";
        LJIIJJI = new AbstractC2353451Gxg(c2353411Gxc, str8, listEmptyList) { // from class: X.0IIQ
            @Override // X.AbstractC2353451Gxg
            public final Object LIZIZ(String str82, Object obj, JSONObject jSONObject) {
                Collection collection = (Collection) obj;
                JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray(str82);
                if (jSONArrayOptJSONArray != null) {
                    LinkedHashSet linkedHashSet = new LinkedHashSet();
                    int length = jSONArrayOptJSONArray.length();
                    for (int i = 0; i < length; i++) {
                        linkedHashSet.add(jSONArrayOptJSONArray.optString(i));
                    }
                    return linkedHashSet;
                }
                return new LinkedHashSet(collection);
            }
        };
    }
}
