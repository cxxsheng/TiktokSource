package com.bytedance.android.ec.core.monitor;

import X.C0D43;
import Y.ACallableS3S1100000_7;
import com.bytedance.android.ec.sdk.helper.ECAppInfoService;
import com.bytedance.android.ec.sdk.helper.ECLocalError;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.scene.Scene;
import io.reactivex.Single;
import io.reactivex.schedulers.Schedulers;
import java.util.HashMap;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes53.dex */
public final class ECBusinessMonitor {
    public static final ECBusinessMonitor INSTANCE = new ECBusinessMonitor();

    private final void showToast(String str) {
        ECAppInfoService eCAppInfoService = ECAppInfoService.INSTANCE;
        if (eCAppInfoService.isDebug() || eCAppInfoService.isLocalTest()) {
            ECLocalError.i$default(ECLocalError.INSTANCE, "EC_BUSINESS_MONITOR_TOAST", str, null, null, 12, null);
        }
    }

    public final void monitorEnterShcemaForProductDetail(String schema) {
        Intrinsics.checkNotNullParameter(schema, "schema");
        HashMap<String, String> map = new HashMap<>();
        map.put("schema", schema);
        postMonitorEvent("iesec_schema_product_detail", map);
    }

    private final void postMonitorEventTemp(String str, HashMap<String, String> map) {
        Single.fromCallable(new ACallableS3S1100000_7(str, map, 4)).subscribeOn(Schedulers.io()).subscribe();
    }

    public final void reportCustomMonitorEvent(String event, HashMap<String, String> params) {
        Intrinsics.checkNotNullParameter(event, "event");
        Intrinsics.checkNotNullParameter(params, "params");
        if (C0D43.LIZ() != 1) {
            return;
        }
        showToast(event);
        postMonitorEvent(event, params);
    }

    private final void postMonitorEvent(String str, HashMap<String, String> map) {
        ECAppInfoService eCAppInfoService = ECAppInfoService.INSTANCE;
        if (!eCAppInfoService.isDebug() && !eCAppInfoService.isLocalTest()) {
            Single.fromCallable(new ACallableS3S1100000_7(str, map, 3)).subscribeOn(Schedulers.io()).subscribe();
        }
    }

    public final void monitorHybridSchemaFromOuter(String schema, boolean z, boolean z2) {
        Intrinsics.checkNotNullParameter(schema, "schema");
        HashMap<String, String> map = new HashMap<>();
        map.put("schema", schema);
        map.put("isRifle", String.valueOf(z));
        map.put("fullscreen", String.valueOf(z2));
        postMonitorEventTemp("iesec_open_rifle_from_outer_event", map);
    }

    public final void monitorLynxError(String url, String errorDesc, String str, String str2) {
        String str3;
        Intrinsics.checkNotNullParameter(url, "url");
        Intrinsics.checkNotNullParameter(errorDesc, "errorDesc");
        if (C0D43.LIZ() != 1) {
            return;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("lynx容器异常");
        if (str2 == null) {
            str3 = "";
        } else {
            str3 = str2;
        }
        sb.append(str3);
        sb.append(",请排查一下问题，若误报或有任何问题可联系dingyuxun");
        showToast(StringBuilderCache.release(sb));
        HashMap<String, String> map = new HashMap<>();
        map.put("url", url);
        map.put("error_desc", errorDesc);
        if (str == null) {
            str = "";
        }
        map.put(Scene.SCENE_SERVICE, str);
        if (str2 == null) {
            str2 = "";
        }
        map.put("error", str2);
        postMonitorEvent("iesec_lynx_container_error_event", map);
    }

    /* JADX WARN: Removed duplicated region for block: B:25:0x008c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void monitorParamsErrorSimilarProduct(java.lang.String r4, java.lang.String r5, java.lang.String r6, java.util.HashMap<java.lang.String, java.lang.String> r7) {
        /*
            r3 = this;
            java.lang.String r0 = "errorKeyName"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r4, r0)
            java.lang.String r0 = "checkRule"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r5, r0)
            java.lang.String r0 = "scene"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r6, r0)
            int r1 = X.C0D43.LIZ()
            r0 = 1
            if (r1 == r0) goto L17
            return
        L17:
            int r1 = r5.hashCode()
            r0 = -1276666629(0xffffffffb3e79cfb, float:-1.078533E-7)
            if (r1 == r0) goto L81
            r0 = -907987551(0xffffffffc9e135a1, float:-1844916.1)
            if (r1 == r0) goto L76
            r0 = 96757556(0x5c46734, float:1.8469662E-35)
            if (r1 != r0) goto L8c
            java.lang.String r0 = "equal"
            boolean r0 = r5.equals(r0)
            if (r0 == 0) goto L8c
            java.lang.String r2 = "传值不一致"
        L34:
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            r1.append(r6)
            java.lang.String r0 = " 的schema中的"
            r1.append(r0)
            r1.append(r4)
            java.lang.String r0 = " 字段"
            r1.append(r0)
            r1.append(r2)
            java.lang.String r0 = "，请排查一下问题，若误报或有任何问题可联系lizheng.222"
            r1.append(r0)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            r3.showToast(r0)
            java.util.HashMap r1 = new java.util.HashMap
            r1.<init>()
            java.lang.String r0 = "error_key_name"
            r1.put(r0, r4)
            java.lang.String r0 = "validation_rule"
            r1.put(r0, r5)
            java.lang.String r0 = "error_desc"
            r1.put(r0, r2)
            if (r7 == 0) goto L70
            r1.putAll(r7)
        L70:
            java.lang.String r0 = "iesec_schema_error_event"
            r3.postMonitorEvent(r0, r1)
            return
        L76:
            java.lang.String r0 = "schema"
            boolean r0 = r5.equals(r0)
            if (r0 == 0) goto L8c
            java.lang.String r2 = "协议错误"
            goto L34
        L81:
            java.lang.String r0 = "presence"
            boolean r0 = r5.equals(r0)
            if (r0 == 0) goto L8c
            java.lang.String r2 = "缺失"
            goto L34
        L8c:
            java.lang.String r2 = "不符合校验规则"
            goto L34
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.ec.core.monitor.ECBusinessMonitor.monitorParamsErrorSimilarProduct(java.lang.String, java.lang.String, java.lang.String, java.util.HashMap):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:25:0x00a3  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void monitorSchemaErrorDetail(java.lang.String r7, java.lang.String r8, java.lang.String r9, java.lang.String r10, org.json.JSONObject r11) {
        /*
            r6 = this;
            java.lang.String r0 = "errorKeyName"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r7, r0)
            java.lang.String r0 = "checkRule"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r8, r0)
            java.lang.String r2 = "scene"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r10, r2)
            java.lang.String r1 = "context"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r11, r1)
            int r3 = X.C0D43.LIZ()
            r0 = 1
            if (r3 == r0) goto L1c
            return
        L1c:
            java.lang.String r3 = " 的schema中"
            if (r9 != 0) goto La6
            int r4 = r8.hashCode()
            r0 = -1276666629(0xffffffffb3e79cfb, float:-1.078533E-7)
            if (r4 == r0) goto L98
            r0 = -907987551(0xffffffffc9e135a1, float:-1844916.1)
            if (r4 == r0) goto L8d
            r0 = 96757556(0x5c46734, float:1.8469662E-35)
            if (r4 != r0) goto La3
            java.lang.String r0 = "equal"
            boolean r0 = r8.equals(r0)
            if (r0 == 0) goto La3
            java.lang.String r5 = "传值不一致"
        L3d:
            java.lang.StringBuilder r4 = com.bytedance.memoryx.StringBuilderCache.get()
            r4.append(r10)
            r4.append(r3)
            r4.append(r7)
            java.lang.String r0 = " 字段"
            r4.append(r0)
            r4.append(r5)
            java.lang.String r4 = com.bytedance.memoryx.StringBuilderCache.release(r4)
        L56:
            java.lang.StringBuilder r3 = com.bytedance.memoryx.StringBuilderCache.get()
            r3.append(r4)
            java.lang.String r0 = "，请保留现场，排查一下问题，有任何问题可联系zhaojunjie.passaway"
            r3.append(r0)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r3)
            r6.showToast(r0)
            java.util.HashMap r3 = new java.util.HashMap
            r3.<init>()
            java.lang.String r0 = "error_key_name"
            r3.put(r0, r7)
            java.lang.String r0 = "validation_rule"
            r3.put(r0, r8)
            java.lang.String r0 = "error_desc"
            r3.put(r0, r4)
            r3.put(r2, r10)
            java.lang.String r0 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(r11)
            r3.put(r1, r0)
            java.lang.String r0 = "iesec_schema_error_event"
            r6.postMonitorEvent(r0, r3)
            return
        L8d:
            java.lang.String r0 = "schema"
            boolean r0 = r8.equals(r0)
            if (r0 == 0) goto La3
            java.lang.String r5 = "协议错误"
            goto L3d
        L98:
            java.lang.String r0 = "presence"
            boolean r0 = r8.equals(r0)
            if (r0 == 0) goto La3
            java.lang.String r5 = "缺失"
            goto L3d
        La3:
            java.lang.String r5 = "不符合校验规则"
            goto L3d
        La6:
            java.lang.StringBuilder r0 = com.bytedance.memoryx.StringBuilderCache.get()
            r0.append(r10)
            r0.append(r3)
            r0.append(r9)
            java.lang.String r4 = com.bytedance.memoryx.StringBuilderCache.release(r0)
            goto L56
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.ec.core.monitor.ECBusinessMonitor.monitorSchemaErrorDetail(java.lang.String, java.lang.String, java.lang.String, java.lang.String, org.json.JSONObject):void");
    }

    public final void monitorDownloadResult(String url, int i, String location, long j, String scene, String str) {
        Intrinsics.checkNotNullParameter(url, "url");
        Intrinsics.checkNotNullParameter(location, "location");
        Intrinsics.checkNotNullParameter(scene, "scene");
        if (C0D43.LIZ() != 1) {
            return;
        }
        if (str != null) {
            ECBusinessMonitor eCBusinessMonitor = INSTANCE;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("资源下载异常：");
            sb.append(str);
            eCBusinessMonitor.showToast(StringBuilderCache.release(sb));
        }
        HashMap<String, String> map = new HashMap<>();
        map.put("url", url);
        map.put("status", String.valueOf(i));
        map.put("location", location);
        map.put("duration", String.valueOf(j));
        if (str == null) {
            str = "";
        }
        map.put("error_desc", str);
        map.put(Scene.SCENE_SERVICE, scene);
        postMonitorEvent("iesec_resources_download_event", map);
    }

    public final void monitorUnzipResult(String file, int i, String location, long j, String scene, String str) {
        Intrinsics.checkNotNullParameter(file, "file");
        Intrinsics.checkNotNullParameter(location, "location");
        Intrinsics.checkNotNullParameter(scene, "scene");
        if (C0D43.LIZ() != 1) {
            return;
        }
        if (str != null) {
            ECBusinessMonitor eCBusinessMonitor = INSTANCE;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("资源解压异常：");
            sb.append(str);
            eCBusinessMonitor.showToast(StringBuilderCache.release(sb));
        }
        HashMap<String, String> map = new HashMap<>();
        map.put("file", file);
        map.put("status", String.valueOf(i));
        map.put("location", location);
        map.put("duration", String.valueOf(j));
        if (str == null) {
            str = "";
        }
        map.put("error_desc", str);
        map.put(Scene.SCENE_SERVICE, scene);
        postMonitorEvent("iesec_resources_unzip_event", map);
    }

    public final void monitorApiResponseWithWrongField(String path, String logId, String errorKeyName, String checkRule, String str, HashMap<String, String> map) {
        String str2;
        Intrinsics.checkNotNullParameter(path, "path");
        Intrinsics.checkNotNullParameter(logId, "logId");
        Intrinsics.checkNotNullParameter(errorKeyName, "errorKeyName");
        Intrinsics.checkNotNullParameter(checkRule, "checkRule");
        if (C0D43.LIZ() != 1) {
            return;
        }
        if (Intrinsics.areEqual(checkRule, "presence")) {
            str2 = "缺失";
        } else {
            str2 = "不符合校验规则";
        }
        if (str != null) {
            ECBusinessMonitor eCBusinessMonitor = INSTANCE;
            StringBuilder sb = StringBuilderCache.get();
            sb.append(path);
            sb.append(" 接口中的");
            sb.append(errorKeyName);
            sb.append(" 字段");
            sb.append(str);
            sb.append("，请排查一下问题，若误报或有任何问题可联系相应的研发同学");
            eCBusinessMonitor.showToast(StringBuilderCache.release(sb));
        } else {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append(path);
            sb2.append(" 接口中的");
            sb2.append(errorKeyName);
            sb2.append(" 字段");
            sb2.append(str2);
            sb2.append("，请排查一下问题，若误报或有任何问题可联系相应的研发同学");
            showToast(StringBuilderCache.release(sb2));
        }
        HashMap<String, String> map2 = new HashMap<>();
        map2.put("api_path", path);
        map2.put("log_id", logId);
        map2.put("error_key_name", errorKeyName);
        map2.put("validation_rule", checkRule);
        if (str == null) {
            str = "";
        }
        map2.put("error_desc", str);
        if (map != null) {
            map2.putAll(map);
        }
        postMonitorEvent("iesec_api_response_error_event", map2);
    }

    /* JADX WARN: Removed duplicated region for block: B:25:0x00ab  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void monitorJsonParamError(java.lang.String r8, java.lang.String r9, java.lang.String r10, java.lang.String r11, java.lang.String r12, org.json.JSONObject r13) {
        /*
            r7 = this;
            java.lang.String r0 = "eventName"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r8, r0)
            java.lang.String r0 = "errorKeyName"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r9, r0)
            java.lang.String r0 = "checkRule"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r10, r0)
            java.lang.String r4 = "location"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r11, r4)
            java.lang.String r3 = "context"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r13, r3)
            int r1 = X.C0D43.LIZ()
            r0 = 1
            if (r1 == r0) goto L21
            return
        L21:
            java.lang.String r2 = " 中的"
            r1 = 22312(0x5728, float:3.1266E-41)
            if (r12 != 0) goto Lae
            int r5 = r10.hashCode()
            r0 = -1276666629(0xffffffffb3e79cfb, float:-1.078533E-7)
            if (r5 == r0) goto La0
            r0 = -907987551(0xffffffffc9e135a1, float:-1844916.1)
            if (r5 == r0) goto L95
            r0 = 96757556(0x5c46734, float:1.8469662E-35)
            if (r5 != r0) goto Lab
            java.lang.String r0 = "equal"
            boolean r0 = r10.equals(r0)
            if (r0 == 0) goto Lab
            java.lang.String r6 = "传值不一致"
        L44:
            java.lang.StringBuilder r5 = com.bytedance.memoryx.StringBuilderCache.get()
            r5.append(r1)
            r5.append(r11)
            r5.append(r2)
            r5.append(r9)
            java.lang.String r0 = " 字段"
            r5.append(r0)
            r5.append(r6)
            java.lang.String r2 = com.bytedance.memoryx.StringBuilderCache.release(r5)
        L60:
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            r1.append(r2)
            java.lang.String r0 = "，请保留现场，排查一下问题，有任何问题可联系zhaojunjie.passaway"
            r1.append(r0)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            r7.showToast(r0)
            java.util.HashMap r1 = new java.util.HashMap
            r1.<init>()
            java.lang.String r0 = "error_key_name"
            r1.put(r0, r9)
            java.lang.String r0 = "validation_rule"
            r1.put(r0, r10)
            java.lang.String r0 = "error_desc"
            r1.put(r0, r2)
            r1.put(r4, r11)
            java.lang.String r0 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(r13)
            r1.put(r3, r0)
            r7.postMonitorEvent(r8, r1)
            return
        L95:
            java.lang.String r0 = "schema"
            boolean r0 = r10.equals(r0)
            if (r0 == 0) goto Lab
            java.lang.String r6 = "协议错误"
            goto L44
        La0:
            java.lang.String r0 = "presence"
            boolean r0 = r10.equals(r0)
            if (r0 == 0) goto Lab
            java.lang.String r6 = "缺失"
            goto L44
        Lab:
            java.lang.String r6 = "不符合校验规则"
            goto L44
        Lae:
            java.lang.StringBuilder r0 = com.bytedance.memoryx.StringBuilderCache.get()
            r0.append(r1)
            r0.append(r11)
            r0.append(r2)
            r0.append(r12)
            java.lang.String r2 = com.bytedance.memoryx.StringBuilderCache.release(r0)
            goto L60
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.ec.core.monitor.ECBusinessMonitor.monitorJsonParamError(java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.String, org.json.JSONObject):void");
    }

    public final void monitorParamsError(String str, String str2, String errorKeyName, String checkRule, String str3, String str4) {
        String str5;
        Intrinsics.checkNotNullParameter(errorKeyName, "errorKeyName");
        Intrinsics.checkNotNullParameter(checkRule, "checkRule");
        if (C0D43.LIZ() != 1) {
            return;
        }
        if (Intrinsics.areEqual(checkRule, "presence")) {
            str5 = "缺失";
        } else {
            str5 = "不符合校验规则";
        }
        if (str4 != null) {
            ECBusinessMonitor eCBusinessMonitor = INSTANCE;
            StringBuilder sb = StringBuilderCache.get();
            sb.append(errorKeyName);
            sb.append(" 字段");
            sb.append(str4);
            sb.append("，请排查一下问题，若误报或有任何问题可联系dingyuxun");
            eCBusinessMonitor.showToast(StringBuilderCache.release(sb));
        } else {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append('$');
            sb2.append(errorKeyName);
            sb2.append(" 字段");
            sb2.append(str5);
            sb2.append("，请排查一下问题，若误报或有任何问题可联系dingyuxun");
            showToast(StringBuilderCache.release(sb2));
        }
        HashMap<String, String> map = new HashMap<>();
        if (str == null) {
            str = "";
        }
        map.put("source_page", str);
        if (str2 == null) {
            str2 = "";
        }
        map.put("dest_page", str2);
        map.put("error_key_name", errorKeyName);
        map.put("validation_rule", checkRule);
        if (str3 == null) {
            str3 = "";
        }
        map.put(Scene.SCENE_SERVICE, str3);
        if (str4 == null) {
            str4 = "";
        }
        map.put("error_desc", str4);
        postMonitorEvent("iesec_params_error_event", map);
    }

    /* JADX WARN: Removed duplicated region for block: B:32:0x00be  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void monitorSchemaError(java.lang.String r6, java.lang.String r7, java.lang.String r8, java.lang.String r9, java.lang.String r10, java.lang.String r11) {
        /*
            r5 = this;
            java.lang.String r0 = "destPage"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r7, r0)
            java.lang.String r1 = "schema"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r8, r1)
            java.lang.String r0 = "errorKeyName"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r9, r0)
            java.lang.String r0 = "checkRule"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r10, r0)
            int r2 = X.C0D43.LIZ()
            r0 = 1
            if (r2 == r0) goto L1c
            return
        L1c:
            int r2 = r10.hashCode()
            r0 = -1276666629(0xffffffffb3e79cfb, float:-1.078533E-7)
            if (r2 == r0) goto Lb2
            r0 = -907987551(0xffffffffc9e135a1, float:-1844916.1)
            if (r2 == r0) goto La9
            r0 = 96757556(0x5c46734, float:1.8469662E-35)
            if (r2 != r0) goto Lbe
            java.lang.String r0 = "equal"
            boolean r0 = r10.equals(r0)
            if (r0 == 0) goto Lbe
            java.lang.String r3 = "传值不一致"
        L39:
            java.lang.String r4 = "，请排查一下问题，若误报或有任何问题可联系相应的研发同学"
            if (r11 == 0) goto L87
            com.bytedance.android.ec.core.monitor.ECBusinessMonitor r3 = com.bytedance.android.ec.core.monitor.ECBusinessMonitor.INSTANCE
            java.lang.StringBuilder r2 = com.bytedance.memoryx.StringBuilderCache.get()
            r2.append(r7)
            java.lang.String r0 = " 的schema中"
            r2.append(r0)
            r2.append(r11)
            r2.append(r4)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r2)
            r3.showToast(r0)
        L58:
            java.util.HashMap r3 = new java.util.HashMap
            r3.<init>()
            java.lang.String r2 = ""
            if (r6 != 0) goto L62
            r6 = r2
        L62:
            java.lang.String r0 = "source_page"
            r3.put(r0, r6)
            java.lang.String r0 = "dest_page"
            r3.put(r0, r7)
            r3.put(r1, r8)
            java.lang.String r0 = "error_key_name"
            r3.put(r0, r9)
            java.lang.String r0 = "validation_rule"
            r3.put(r0, r10)
            if (r11 != 0) goto L7c
            r11 = r2
        L7c:
            java.lang.String r0 = "error_desc"
            r3.put(r0, r11)
            java.lang.String r0 = "iesec_schema_error_event"
            r5.postMonitorEvent(r0, r3)
            return
        L87:
            java.lang.StringBuilder r2 = com.bytedance.memoryx.StringBuilderCache.get()
            r2.append(r7)
            java.lang.String r0 = " 的schema中的"
            r2.append(r0)
            r2.append(r9)
            java.lang.String r0 = " 字段"
            r2.append(r0)
            r2.append(r3)
            r2.append(r4)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r2)
            r5.showToast(r0)
            goto L58
        La9:
            boolean r0 = r10.equals(r1)
            if (r0 == 0) goto Lbe
            java.lang.String r3 = "协议错误"
            goto L39
        Lb2:
            java.lang.String r0 = "presence"
            boolean r0 = r10.equals(r0)
            if (r0 == 0) goto Lbe
            java.lang.String r3 = "缺失"
            goto L39
        Lbe:
            java.lang.String r3 = "不符合校验规则"
            goto L39
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.ec.core.monitor.ECBusinessMonitor.monitorSchemaError(java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.String):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:31:0x009f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void monitorSchemaErrorExtra(java.lang.String r5, java.lang.String r6, java.lang.String r7, java.lang.String r8, java.lang.String r9, java.util.HashMap<java.lang.String, java.lang.String> r10) {
        /*
            r4 = this;
            java.lang.String r1 = "schema"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r5, r1)
            java.lang.String r0 = "errorKeyName"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r8, r0)
            java.lang.String r0 = "checkRule"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r9, r0)
            int r2 = X.C0D43.LIZ()
            r0 = 1
            if (r2 == r0) goto L17
            return
        L17:
            int r2 = r9.hashCode()
            r0 = -1276666629(0xffffffffb3e79cfb, float:-1.078533E-7)
            if (r2 == r0) goto L94
            r0 = -907987551(0xffffffffc9e135a1, float:-1844916.1)
            if (r2 == r0) goto L8b
            r0 = 96757556(0x5c46734, float:1.8469662E-35)
            if (r2 != r0) goto L9f
            java.lang.String r0 = "equal"
            boolean r0 = r9.equals(r0)
            if (r0 == 0) goto L9f
            java.lang.String r3 = "传值不一致"
        L34:
            java.lang.StringBuilder r2 = com.bytedance.memoryx.StringBuilderCache.get()
            r2.append(r7)
            java.lang.String r0 = " 的schema中的"
            r2.append(r0)
            r2.append(r8)
            java.lang.String r0 = " 字段"
            r2.append(r0)
            r2.append(r3)
            java.lang.String r0 = "，请排查一下问题，若误报或有任何问题可联系dingyuxun"
            r2.append(r0)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r2)
            r4.showToast(r0)
            java.util.HashMap r2 = new java.util.HashMap
            r2.<init>()
            r2.put(r1, r5)
            java.lang.String r1 = ""
            if (r6 != 0) goto L64
            r6 = r1
        L64:
            java.lang.String r0 = "source_page"
            r2.put(r0, r6)
            if (r7 != 0) goto L6c
            r7 = r1
        L6c:
            java.lang.String r0 = "dest_page"
            r2.put(r0, r7)
            java.lang.String r0 = "error_key_name"
            r2.put(r0, r8)
            java.lang.String r0 = "validation_rule"
            r2.put(r0, r9)
            java.lang.String r0 = "error_desc"
            r2.put(r0, r3)
            if (r10 == 0) goto L85
            r2.putAll(r10)
        L85:
            java.lang.String r0 = "iesec_schema_error_event"
            r4.postMonitorEvent(r0, r2)
            return
        L8b:
            boolean r0 = r9.equals(r1)
            if (r0 == 0) goto L9f
            java.lang.String r3 = "协议错误"
            goto L34
        L94:
            java.lang.String r0 = "presence"
            boolean r0 = r9.equals(r0)
            if (r0 == 0) goto L9f
            java.lang.String r3 = "缺失"
            goto L34
        L9f:
            java.lang.String r3 = "不符合校验规则"
            goto L34
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.ec.core.monitor.ECBusinessMonitor.monitorSchemaErrorExtra(java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.util.HashMap):void");
    }
}
