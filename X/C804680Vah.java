package X;

import android.net.Uri;
import android.text.TextUtils;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.collection.CollectionUtils;
import com.bytedance.framwork.core.monitor.MonitorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.tt.miniapphost.AppbrandHostConstants;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONObject;

/* renamed from: X.0Vah, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public final class C804680Vah {
    /* JADX WARN: Removed duplicated region for block: B:11:0x0021 A[Catch: all -> 0x0042, TryCatch #0 {all -> 0x0042, blocks: (B:3:0x0006, B:5:0x000a, B:7:0x0012, B:9:0x0019, B:12:0x003b, B:14:0x003f, B:11:0x0021), top: B:50:0x0006 }] */
    /* JADX WARN: Removed duplicated region for block: B:29:0x009b  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x00d4  */
    @kotlin.jvm.JvmStatic
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static X.C804660Vaf LIZ() {
        /*
            com.bytedance.ies.ugc.appcontext.AppContextManager r0 = com.bytedance.ies.ugc.appcontext.AppContextManager.INSTANCE
            java.lang.String r3 = r0.getChannel()
            X.0Vag r0 = X.C804700Vaj.LIZJ     // Catch: java.lang.Throwable -> L42
            if (r0 == 0) goto L21
            long r4 = java.lang.System.currentTimeMillis()     // Catch: java.lang.Throwable -> L42
            java.lang.Long r0 = X.C804700Vaj.LIZIZ     // Catch: java.lang.Throwable -> L42
            if (r0 == 0) goto L17
            long r0 = r0.longValue()     // Catch: java.lang.Throwable -> L42
            goto L19
        L17:
            r0 = 0
        L19:
            long r4 = r4 - r0
            r1 = 60000(0xea60, double:2.9644E-319)
            int r0 = (r4 > r1 ? 1 : (r4 == r1 ? 0 : -1))
            if (r0 <= 0) goto L3b
        L21:
            com.bytedance.ies.abmock.SettingsManager r2 = com.bytedance.ies.abmock.SettingsManager.getInstance()     // Catch: java.lang.Throwable -> L42
            java.lang.String r1 = "header_param_config"
            java.lang.Class<X.0Vag> r0 = X.C804670Vag.class
            java.lang.Object r0 = r2.getValue(r1, r0)     // Catch: java.lang.Throwable -> L42
            X.0Vag r0 = (X.C804670Vag) r0     // Catch: java.lang.Throwable -> L42
            X.C804700Vaj.LIZJ = r0     // Catch: java.lang.Throwable -> L42
            long r0 = java.lang.System.currentTimeMillis()     // Catch: java.lang.Throwable -> L42
            java.lang.Long r0 = java.lang.Long.valueOf(r0)     // Catch: java.lang.Throwable -> L42
            X.C804700Vaj.LIZIZ = r0     // Catch: java.lang.Throwable -> L42
        L3b:
            X.0Vag r0 = X.C804700Vaj.LIZJ     // Catch: java.lang.Throwable -> L42
            if (r0 != 0) goto L54
            X.0Vag r0 = X.C804700Vaj.LIZ     // Catch: java.lang.Throwable -> L42
            goto L54
        L42:
            r5 = move-exception
            java.lang.String r4 = "java/lang/Throwable"
            java.lang.String r2 = "1"
            java.lang.String r1 = "c.s.a.u.aw.ne.set1.hea20"
            java.lang.String r0 = "g"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r5, r1, r0, r4, r2)
            X.0Vag r0 = X.C804700Vaj.LIZJ
            if (r0 != 0) goto L54
            X.0Vag r0 = X.C804700Vaj.LIZ
        L54:
            X.0Vaf r2 = r0.LIZ()
            java.util.List r1 = r0.LIZIZ()
            boolean r0 = com.bytedance.common.utility.collection.CollectionUtils.isEmpty(r1)
            r4 = 0
            if (r0 != 0) goto La9
            kotlin.jvm.internal.Intrinsics.checkNotNull(r1)
            java.util.Iterator r1 = r1.iterator()
            boolean r0 = r1.hasNext()
            if (r0 == 0) goto La9
            java.lang.Object r2 = r1.next()
            X.0Vaf r2 = (X.C804660Vaf) r2
            java.lang.Boolean r1 = r2.LIZJ()
            java.lang.Boolean r0 = java.lang.Boolean.TRUE
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
            if (r0 == 0) goto La8
            java.lang.Integer r0 = r2.LIZLLL()
            if (r0 == 0) goto L9b
            X.1I5C r1 = com.ss.android.ugc.aweme.net.model.ScopeEnum.Companion
            java.lang.Integer r0 = r2.LIZLLL()
            int r0 = r0.intValue()
            r1.getClass()
            boolean r0 = X.C1I5C.LIZ(r3, r0)
            if (r0 == 0) goto La8
        L9b:
            java.util.Set r0 = r2.LIZIZ()
            if (r0 == 0) goto La8
            boolean r0 = r0.isEmpty()
            if (r0 != 0) goto La8
            return r2
        La8:
            return r4
        La9:
            if (r2 == 0) goto Le0
            java.lang.Boolean r0 = r2.LIZJ()
            if (r0 == 0) goto Le0
            java.lang.Boolean r0 = r2.LIZJ()
            boolean r0 = r0.booleanValue()
            if (r0 == 0) goto Le0
            java.lang.Integer r0 = r2.LIZLLL()
            if (r0 == 0) goto Ld4
            X.1I5C r1 = com.ss.android.ugc.aweme.net.model.ScopeEnum.Companion
            java.lang.Integer r0 = r2.LIZLLL()
            int r0 = r0.intValue()
            r1.getClass()
            boolean r0 = X.C1I5C.LIZ(r3, r0)
            if (r0 == 0) goto Le0
        Ld4:
            java.util.Set r0 = r2.LIZIZ()
            if (r0 == 0) goto Le0
            boolean r0 = r0.isEmpty()
            if (r0 == 0) goto Le1
        Le0:
            return r4
        Le1:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C804680Vah.LIZ():X.0Vaf");
    }

    @JvmStatic
    public static void LIZJ(C804690Vai interceptResult) {
        Intrinsics.checkNotNullParameter(interceptResult, "interceptResult");
        try {
            JSONObject jSONObject = new JSONObject();
            String str = interceptResult.LIZLLL;
            if (str == null) {
                str = interceptResult.LIZJ;
            }
            Uri uri = Uri.parse(str);
            jSONObject.put("host", uri.getHost());
            jSONObject.put(AppbrandHostConstants.Schema_RESERVED_FIELD.PATH, uri.getPath());
            jSONObject.put("url", str);
            String str2 = interceptResult.LIZIZ;
            if (str2 != null && !StringsKt__StringsKt.isBlank(str2)) {
                jSONObject.put("net_type", interceptResult.LIZIZ);
            }
            if (!interceptResult.LJ.isEmpty()) {
                jSONObject.put("header_list", interceptResult.LJ);
            }
            if (!interceptResult.LJFF.isEmpty()) {
                jSONObject.put("header", interceptResult.LJFF);
            }
            if (!interceptResult.LJI.isEmpty()) {
                jSONObject.put("cookie_list", interceptResult.LJI);
            }
            if (!interceptResult.LJII.isEmpty()) {
                jSONObject.put("cookie", interceptResult.LJII);
            }
            if (!interceptResult.LJIIIZ.isEmpty()) {
                jSONObject.put("url_query", interceptResult.LJIIIZ);
            }
            if (!interceptResult.LJIIIIZZ.isEmpty()) {
                jSONObject.put("url_query_list", interceptResult.LJIIIIZZ);
            }
            MonitorUtils.monitorCommonLog("http_cookie_token_log", jSONObject);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ne.mon.hea15", "rmo", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    @JvmStatic
    public static boolean LIZIZ(C804660Vaf c804660Vaf, String str) {
        if (c804660Vaf != null && !TextUtils.isEmpty(str) && !CollectionUtils.isEmpty(c804660Vaf.LIZ())) {
            List<C635402Td> listLIZ = c804660Vaf.LIZ();
            try {
                Uri uri = Uri.parse(str);
                String host = uri.getHost();
                String path = uri.getPath();
                if (host != null && !StringsKt__StringsKt.isBlank(host)) {
                    Intrinsics.checkNotNull(listLIZ);
                    Iterator<C635402Td> it = listLIZ.iterator();
                    if (it.hasNext()) {
                        C635402Td next = it.next();
                        Set<String> setLIZ = next.LIZ();
                        Set<String> setLIZIZ = next.LIZIZ();
                        if (setLIZ != null && !setLIZ.isEmpty()) {
                            if (!setLIZ.contains(host)) {
                                return false;
                            }
                            if (!TextUtils.isEmpty(path) && !CollectionUtils.isEmpty(setLIZIZ)) {
                                Intrinsics.checkNotNull(setLIZIZ);
                                if (!CollectionsKt___CollectionsKt.contains(setLIZIZ, path)) {
                                    return false;
                                }
                            }
                            return true;
                        }
                        if (setLIZIZ == null || setLIZIZ.isEmpty() || path == null || StringsKt__StringsKt.isBlank(path)) {
                            return false;
                        }
                        return setLIZIZ.contains(path);
                    }
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ne.mon.hea15", "isinallapi2", "java/lang/Exception", ProfileManager.VERSION);
            }
        }
        return false;
    }
}
