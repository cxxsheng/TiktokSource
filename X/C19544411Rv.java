package X;

import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.net.Uri;
import android.text.TextUtils;
import com.bytedance.android.gamecp.business.download.multichannel.LaunchType;
import com.bytedance.android.gamecp.host_api.HostProxy;
import com.bytedance.android.gamecp.host_api.service.IHostContext;
import com.bytedance.android.gamecp.host_api.service.IHostService;
import com.xiaomi.mipush.sdk.Constants;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.11Rv, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes35.dex */
public final class C19544411Rv {
    public static final ConcurrentHashMap<String, String> LIZ = new ConcurrentHashMap<>();
    public static final ConcurrentHashMap<String, C19544611Rx> LIZIZ = new ConcurrentHashMap<>();

    public static void LIZ(JSONObject jSONObject) {
        String str;
        Map.Entry<String, C19544611Rx> next;
        LaunchType launchType;
        IHostContext hostContext;
        Context appContext;
        PackageManager packageManager;
        HashMap<String, String> map;
        if (LIZ.isEmpty()) {
            return;
        }
        String strOptString = jSONObject.optString(Constants.PACKAGE_NAME);
        if (TextUtils.isEmpty(strOptString)) {
            return;
        }
        Intrinsics.checkNotNull(strOptString);
        Iterator<Map.Entry<String, C19544611Rx>> it = LIZIZ.entrySet().iterator();
        do {
            str = null;
            if (it.hasNext()) {
                next = it.next();
                C19544611Rx value = next.getValue();
                if (value != null && (map = value.LIZ) != null) {
                    str = map.get("cache_package_name");
                }
            } else {
                return;
            }
        } while (!Intrinsics.areEqual(str, strOptString));
        Pair pair = new Pair(next.getKey(), strOptString);
        String strOptString2 = jSONObject.optString("deeplink_schema");
        if (jSONObject.optInt("applink_scene", 1) != 2 || TextUtils.isEmpty(strOptString2)) {
            launchType = LaunchType.NO_SCHEMA;
        } else {
            Uri uri = Uri.parse(strOptString2);
            Intent intent = new Intent();
            intent.setData(uri);
            IHostService hostService = HostProxy.getHostService();
            if (hostService != null && (hostContext = hostService.getHostContext()) != null && (appContext = hostContext.getAppContext()) != null && (packageManager = appContext.getPackageManager()) != null && packageManager.resolveActivity(intent, 0) != null) {
                launchType = LaunchType.SCHEMA_SCHEMA;
            } else {
                launchType = LaunchType.SCHEMA_PACKAGE;
            }
        }
        LIZIZ((String) pair.getFirst(), (String) pair.getSecond(), "launch", launchType);
    }

    /* JADX WARN: Removed duplicated region for block: B:36:0x0088 A[Catch: all -> 0x00b4, TryCatch #0 {all -> 0x00b4, blocks: (B:12:0x002c, B:16:0x0044, B:18:0x0049, B:20:0x0054, B:22:0x0058, B:23:0x005c, B:25:0x0062, B:27:0x0073, B:33:0x007e, B:34:0x0082, B:36:0x0088, B:38:0x0096, B:39:0x0098, B:41:0x009e, B:42:0x00a7), top: B:47:0x002c }] */
    /* JADX WARN: Removed duplicated region for block: B:38:0x0096 A[Catch: all -> 0x00b4, TryCatch #0 {all -> 0x00b4, blocks: (B:12:0x002c, B:16:0x0044, B:18:0x0049, B:20:0x0054, B:22:0x0058, B:23:0x005c, B:25:0x0062, B:27:0x0073, B:33:0x007e, B:34:0x0082, B:36:0x0088, B:38:0x0096, B:39:0x0098, B:41:0x009e, B:42:0x00a7), top: B:47:0x002c }] */
    /* JADX WARN: Removed duplicated region for block: B:41:0x009e A[Catch: all -> 0x00b4, TryCatch #0 {all -> 0x00b4, blocks: (B:12:0x002c, B:16:0x0044, B:18:0x0049, B:20:0x0054, B:22:0x0058, B:23:0x005c, B:25:0x0062, B:27:0x0073, B:33:0x007e, B:34:0x0082, B:36:0x0088, B:38:0x0096, B:39:0x0098, B:41:0x009e, B:42:0x00a7), top: B:47:0x002c }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LIZIZ(java.lang.String r7, java.lang.String r8, java.lang.String r9, com.bytedance.android.gamecp.business.download.multichannel.LaunchType r10) {
        /*
            java.util.concurrent.ConcurrentHashMap<java.lang.String, X.11Rx> r0 = X.C19544411Rv.LIZIZ
            java.util.Map r0 = kotlin.jvm.internal.TypeIntrinsics.asMutableMap(r0)
            java.lang.Object r7 = r0.remove(r7)
            X.11Rx r7 = (X.C19544611Rx) r7
            r6 = 0
            if (r7 == 0) goto L2a
            java.util.HashMap<java.lang.String, java.lang.String> r4 = r7.LIZ
            if (r4 == 0) goto L18
            java.lang.String r0 = "cache_package_name"
            r4.remove(r0)
        L18:
            java.util.HashMap r5 = new java.util.HashMap
            r5.<init>()
            if (r4 == 0) goto L22
            r5.putAll(r4)
        L22:
            java.lang.String r1 = "product_type"
            java.lang.String r0 = "download_result"
            r5.put(r1, r0)
            goto L2c
        L2a:
            r4 = r6
            goto L18
        L2c:
            java.lang.String r2 = "attr"
            org.json.JSONObject r3 = new org.json.JSONObject     // Catch: java.lang.Throwable -> Lb4
            r3.<init>()     // Catch: java.lang.Throwable -> Lb4
            java.lang.String r0 = "status"
            r3.put(r0, r9)     // Catch: java.lang.Throwable -> Lb4
            java.lang.String r0 = "package_result"
            r3.put(r0, r8)     // Catch: java.lang.Throwable -> Lb4
            java.lang.String r1 = "has_data"
            if (r4 == 0) goto L43
            r0 = 1
            goto L44
        L43:
            r0 = 0
        L44:
            r3.put(r1, r0)     // Catch: java.lang.Throwable -> Lb4
            if (r10 == 0) goto L52
            java.lang.String r1 = "launch_type"
            java.lang.String r0 = r10.getType()     // Catch: java.lang.Throwable -> Lb4
            r3.put(r1, r0)     // Catch: java.lang.Throwable -> Lb4
        L52:
            if (r7 == 0) goto L7b
            java.util.List<com.bytedance.android.gamecp.base.core.service.depend.PlatformSupportPkg> r0 = r7.LIZIZ     // Catch: java.lang.Throwable -> Lb4
            if (r0 == 0) goto L7b
            java.util.Iterator r1 = r0.iterator()     // Catch: java.lang.Throwable -> Lb4
        L5c:
            boolean r0 = r1.hasNext()     // Catch: java.lang.Throwable -> Lb4
            if (r0 == 0) goto L76
            java.lang.Object r4 = r1.next()     // Catch: java.lang.Throwable -> Lb4
            r0 = r4
            com.bytedance.android.gamecp.base.core.service.depend.PlatformSupportPkg r0 = (com.bytedance.android.gamecp.base.core.service.depend.PlatformSupportPkg) r0     // Catch: java.lang.Throwable -> Lb4
            java.lang.String r0 = r0.getName()     // Catch: java.lang.Throwable -> Lb4
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r0, r8)     // Catch: java.lang.Throwable -> Lb4
            if (r0 == 0) goto L5c
        L73:
            com.bytedance.android.gamecp.base.core.service.depend.PlatformSupportPkg r4 = (com.bytedance.android.gamecp.base.core.service.depend.PlatformSupportPkg) r4     // Catch: java.lang.Throwable -> Lb4
            goto L78
        L76:
            r4 = r6
            goto L73
        L78:
            if (r4 == 0) goto L7c
            goto L7e
        L7b:
            r4 = r6
        L7c:
            r0 = r6
            goto L82
        L7e:
            java.lang.String r0 = r4.getClickIdNature()     // Catch: java.lang.Throwable -> Lb4
        L82:
            boolean r0 = android.text.TextUtils.isEmpty(r0)     // Catch: java.lang.Throwable -> Lb4
            if (r0 != 0) goto L94
            java.lang.String r1 = "click_info"
            kotlin.jvm.internal.Intrinsics.checkNotNull(r4)     // Catch: java.lang.Throwable -> Lb4
            java.lang.String r0 = r4.getClickIdNature()     // Catch: java.lang.Throwable -> Lb4
            r3.put(r1, r0)     // Catch: java.lang.Throwable -> Lb4
        L94:
            if (r7 == 0) goto L98
            java.util.List<com.bytedance.android.gamecp.base.core.service.depend.PlatformSupportPkg> r6 = r7.LIZIZ     // Catch: java.lang.Throwable -> Lb4
        L98:
            java.lang.Integer r0 = X.C19543711Ro.LIZLLL(r6)     // Catch: java.lang.Throwable -> Lb4
            if (r0 == 0) goto La7
            java.lang.String r1 = "is_douyin_asset"
            java.lang.String r0 = r0.toString()     // Catch: java.lang.Throwable -> Lb4
            r3.put(r1, r0)     // Catch: java.lang.Throwable -> Lb4
        La7:
            java.lang.String r0 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(r3)     // Catch: java.lang.Throwable -> Lb4
            r5.put(r2, r0)     // Catch: java.lang.Throwable -> Lb4
            kotlin.Unit r0 = kotlin.Unit.INSTANCE     // Catch: java.lang.Throwable -> Lb4
            kotlin.Result.m1866constructorimpl(r0)     // Catch: java.lang.Throwable -> Lb4
            goto Lc7
        Lb4:
            r4 = move-exception
            java.lang.String r3 = "c.b.a.g.bu.do.mul5.gam1.cen1"
            java.lang.String r2 = "odyge"
            java.lang.String r1 = "java/lang/Throwable"
            java.lang.String r0 = "1"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r3, r2, r1, r0)
            java.lang.Object r0 = kotlin.ResultKt.createFailure(r4)
            kotlin.Result.m1866constructorimpl(r0)
        Lc7:
            com.bytedance.android.gamecp.host_api.service.IHostService r0 = com.bytedance.android.gamecp.host_api.HostProxy.getHostService()
            com.bytedance.android.gamecp.host_api.service.IHostLogService r1 = r0.getLogService()
            java.lang.String r0 = "dygame_result_show"
            r1.logV3(r0, r5)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C19544411Rv.LIZIZ(java.lang.String, java.lang.String, java.lang.String, com.bytedance.android.gamecp.business.download.multichannel.LaunchType):void");
    }
}
