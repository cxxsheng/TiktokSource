package X;

import O.O;
import Y.ACallableS14S1100000_23;
import android.net.Uri;
import android.text.TextUtils;
import bolts.Task;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.Gson;
import com.ss.android.ugc.aweme.basic.gecko.experiment.NearbyGeckoChannelConfig;
import com.ss.android.ugc.aweme.basic.gecko.experiment.NearbyGeckoIdBlackListConfig;
import com.ss.android.ugc.aweme.feed.model.nearby.NearbyPageType;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.utils.GeckoUtils;
import java.util.HashSet;
import java.util.List;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0c2v, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C1000980c2v {
    public static final C1000980c2v LIZ = new C1000980c2v();
    public static final HashSet<String> LIZIZ = new HashSet<>();
    public static String LIZJ;
    public static C1000990c2w[] LIZLLL;

    /* JADX WARN: Removed duplicated region for block: B:23:0x004c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static java.lang.String LIZLLL() {
        /*
            java.lang.String r0 = X.C1000980c2v.LIZJ
            if (r0 == 0) goto L5
            return r0
        L5:
            java.lang.String r2 = com.ss.android.ugc.aweme.utils.GeckoUtils.getGeckoXDeployment()
            if (r2 == 0) goto L4c
            java.util.Locale r1 = java.util.Locale.ROOT
            java.lang.String r0 = "ROOT"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r0)
            java.lang.String r2 = r2.toLowerCase(r1)
            java.lang.String r0 = "toLowerCase(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r2, r0)
            int r1 = r2.hashCode()
            r0 = -1012222381(0xffffffffc3aab653, float:-341.4244)
            if (r1 == r0) goto L3b
            r0 = 97720(0x17db8, float:1.36935E-40)
            if (r1 == r0) goto L44
            r0 = 1303709926(0x4db508e6, float:3.79657408E8)
            if (r1 != r0) goto L4c
            java.lang.String r0 = "local_test"
            boolean r0 = r2.equals(r0)
            if (r0 == 0) goto L4c
            java.lang.String r1 = "inhouse"
        L38:
            X.C1000980c2v.LIZJ = r1
            return r1
        L3b:
            java.lang.String r1 = "online"
            boolean r0 = r2.equals(r1)
            if (r0 != 0) goto L38
            goto L4c
        L44:
            java.lang.String r1 = "boe"
            boolean r0 = r2.equals(r1)
            if (r0 != 0) goto L38
        L4c:
            java.lang.String r1 = "unknown"
            goto L38
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1000980c2v.LIZLLL():java.lang.String");
    }

    public static long LJ(String channelName) {
        Intrinsics.checkNotNullParameter(channelName, "channelName");
        C1532150pre c1532150pre = C1532150pre.LJ;
        c1532150pre.getClass();
        Long latestChannelVersion = GeckoUtils.getLatestChannelVersion("offlineX", c1532150pre.LIZ(), channelName);
        if (latestChannelVersion != null) {
            return latestChannelVersion.longValue();
        }
        return 0L;
    }

    public static void LJFF(String str) {
        if (TextUtils.isEmpty(str)) {
            LIZLLL = null;
            return;
        }
        try {
            LIZLLL = (C1000990c2w[]) new Gson().fromJson(str, C1000990c2w[].class);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.bas1.ge.nea14", "seblalicon", "java/lang/Exception", ProfileManager.VERSION);
            LIZLLL = null;
            CrashlyticsWrapper.log("NearbyGeckoHelper", O.C("setBlackListConfig err: ", e.getMessage()));
        }
    }

    public static boolean LIZIZ(String channelName) {
        List<Long> listLIZ;
        Intrinsics.checkNotNullParameter(channelName, "channelName");
        if (TextUtils.isEmpty(channelName)) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("checkLocalGeckoValid false: ");
            sb.append(channelName);
            sb.append(" !channelName");
            CrashlyticsWrapper.log("NearbyGeckoHelper", StringBuilderCache.release(sb));
            return false;
        }
        long jLJ = LJ(channelName);
        if (GeckoUtils.checkIsExists(channelName) && jLJ > 0) {
            C1000990c2w[] c1000990c2wArr = LIZLLL;
            if (c1000990c2wArr == null) {
                c1000990c2wArr = (C1000990c2w[]) NearbyGeckoIdBlackListConfig.LIZ.getValue();
            }
            if (c1000990c2wArr != null) {
                for (C1000990c2w c1000990c2w : c1000990c2wArr) {
                    if (Intrinsics.areEqual(c1000990c2w.LIZIZ(), channelName)) {
                        String strLIZJ = c1000990c2w.LIZJ();
                        LIZ.getClass();
                        if (Intrinsics.areEqual(strLIZJ, LIZLLL()) && !TextUtils.isEmpty(c1000990c2w.LIZJ()) && (jLJ < C547560LSt.LIZJ(0L, c1000990c2w.LIZLLL()) || ((listLIZ = c1000990c2w.LIZ()) != null && listLIZ.contains(Long.valueOf(jLJ))))) {
                            StringBuilder sb2 = StringBuilderCache.get();
                            sb2.append("checkLocalGeckoValid false: ");
                            sb2.append(channelName);
                            sb2.append(" !checkGeckoConfig");
                            CrashlyticsWrapper.log("NearbyGeckoHelper", StringBuilderCache.release(sb2));
                            return false;
                        }
                    }
                }
            }
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("checkLocalGeckoValid true: ");
            sb3.append(channelName);
            CrashlyticsWrapper.log("NearbyGeckoHelper", StringBuilderCache.release(sb3));
            return true;
        }
        StringBuilder sb4 = StringBuilderCache.get();
        sb4.append("checkLocalGeckoValid false: ");
        sb4.append(channelName);
        sb4.append(" !checkLocalGeckoExist");
        CrashlyticsWrapper.log("NearbyGeckoHelper", StringBuilderCache.release(sb4));
        return false;
    }

    public static boolean LIZJ(String schema) {
        Intrinsics.checkNotNullParameter(schema, "schema");
        String str = "";
        try {
            String queryParameter = Uri.parse(schema).getQueryParameter("channel");
            if (!TextUtils.isEmpty(queryParameter) && queryParameter != null) {
                str = queryParameter;
            }
            Result.m1866constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.bas1.ge.nea14", "chshorel2lycar", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th));
        }
        if (TextUtils.isEmpty(str) || !NearbyGeckoChannelConfig.LIZ(str)) {
            return false;
        }
        C1000990c2w[] c1000990c2wArr = LIZLLL;
        if (c1000990c2wArr != null || (c1000990c2wArr = (C1000990c2w[]) NearbyGeckoIdBlackListConfig.LIZ.getValue()) != null) {
            for (C1000990c2w c1000990c2w : c1000990c2wArr) {
                if (Intrinsics.areEqual(c1000990c2w.LIZIZ(), str)) {
                    String strLIZJ = c1000990c2w.LIZJ();
                    LIZ.getClass();
                    if (Intrinsics.areEqual(strLIZJ, LIZLLL()) && !TextUtils.isEmpty(c1000990c2w.LIZJ()) && c1000990c2w.LJ() && !LIZIZ(str)) {
                        CrashlyticsWrapper.log("NearbyGeckoHelper", "checkShouldReloadLynxCard true: ".concat(str));
                        return true;
                    }
                }
            }
        }
        return false;
    }

    public static void LJI(NearbyPageType nearbyPageType, String channelName) {
        Intrinsics.checkNotNullParameter(channelName, "channelName");
        if (!NearbyGeckoChannelConfig.LIZ(channelName)) {
            return;
        }
        HashSet<String> hashSet = LIZIZ;
        if (hashSet.contains(channelName)) {
            return;
        }
        hashSet.add(channelName);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("tryUpdateGecko : channelName ");
        sb.append(channelName);
        CrashlyticsWrapper.log("NearbyGeckoHelper", StringBuilderCache.release(sb));
        Task.call(new ACallableS14S1100000_23(nearbyPageType, channelName, 4), Task.BACKGROUND_EXECUTOR);
    }

    public static String LIZ(NearbyPageType nearbyPageType, String schema) throws JSONException {
        Intrinsics.checkNotNullParameter(schema, "schema");
        String str = "";
        try {
            String queryParameter = Uri.parse(schema).getQueryParameter("channel");
            if (!TextUtils.isEmpty(queryParameter) && queryParameter != null) {
                str = queryParameter;
            }
            Result.m1866constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.bas1.ge.nea14", "chandmod3scfogec", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th));
        }
        if (!NearbyGeckoChannelConfig.LIZ(str)) {
            return schema;
        }
        try {
            if (!LIZIZ(str)) {
                CrashlyticsWrapper.log("NearbyGeckoHelper", "checkAndModifySchemaForGecko true: " + str + " shouldUpdate");
                LJI(nearbyPageType, str);
                Uri uriBuild = Uri.parse(schema).buildUpon().appendQueryParameter("disable_gecko", ProfileManager.VERSION).appendQueryParameter("enable_memory_cache", "0").build();
                C1000950c2s.LIZ.getClass();
                JSONObject jSONObject = new JSONObject();
                C1000950c2s.LIZ(jSONObject, str, nearbyPageType);
                jSONObject.put("schema", schema);
                C1002310c54.LIZLLL("nearby_gecko_force_cdn_monitor", jSONObject);
                String string = uriBuild.toString();
                Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
                return string;
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.bas1.ge.nea14", "chandmod3scfogec", "java/lang/Exception", ProfileManager.VERSION);
            CrashlyticsWrapper.log("NearbyGeckoHelper", "checkAndModifySchemaForGecko false: " + str + " error " + e);
        }
        return schema;
    }
}
