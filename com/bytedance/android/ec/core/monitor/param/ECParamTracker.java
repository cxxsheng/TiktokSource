package com.bytedance.android.ec.core.monitor.param;

import X.C0D86;
import X.C280700Asb;
import X.InterfaceC335580Cyv;
import android.net.Uri;
import com.android.ttcjpaysdk.base.ktextension.KtSafeMethodExtensionKt;
import com.bytedance.android.ec.core.apt.APTNodeType;
import com.bytedance.android.ec.core.event.EventActionImpl;
import com.bytedance.android.ec.core.monitor.ECProcessMonitor;
import com.bytedance.android.ec.core.utils.ThreadUtilKt;
import com.bytedance.android.ec.local.api.IECLocalService;
import com.bytedance.android.ec.sdk.helper.ECAppInfoService;
import com.bytedance.android.ec.sdk.helper.ECLocalService;
import com.bytedance.android.ec.sdk.helper.ECUserService;
import com.bytedance.android.ec.sdk.log.ECLogService;
import com.bytedance.memoryx.StringBuilderCache;
import com.xiaomi.mipush.sdk.Constants;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS136S1200000_7;
import kotlin.jvm.internal.ALambdaS183S1100000_7;
import kotlin.jvm.internal.ALambdaS532S0200000_7;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes53.dex */
public final class ECParamTracker extends EventActionImpl implements InterfaceC335580Cyv {
    public final String a;
    public final String b;
    public final ParamReportConfigSetting c;
    public final Map<String, JSONObject> d;
    public List<C0D86> e;

    @Override // X.InterfaceC335580Cyv
    public final JSONObject LIZIZ() {
        return (JSONObject) ((ConcurrentHashMap) this.d).get("enter_page");
    }

    @Override // X.InterfaceC335580Cyv
    public final void LJFF(Function0<? extends JSONObject> dataBuilder) {
        Intrinsics.checkNotNullParameter(dataBuilder, "dataBuilder");
        LJIIIZ("enter_page", dataBuilder);
    }

    @Override // X.InterfaceC335580Cyv
    public final void LIZ(Uri schema) {
        Intrinsics.checkNotNullParameter(schema, "schema");
        schema.buildUpon().toString();
        LJIIIZ("enter_page", new ALambdaS532S0200000_7(this, schema, 9));
    }

    @Override // X.InterfaceC335580Cyv
    public final void LIZJ(String schema) {
        Intrinsics.checkNotNullParameter(schema, "schema");
        LJIIIZ("enter_page", new ALambdaS183S1100000_7(this, schema, 0));
    }

    @Override // X.InterfaceC335580Cyv
    public final void LJII(Function0 dataBuilder) {
        Intrinsics.checkNotNullParameter(dataBuilder, "dataBuilder");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("outer_");
        sb.append("buyNow");
        LJIIIZ(StringBuilderCache.release(sb), dataBuilder);
    }

    public final JSONObject LJIIIIZZ(Uri uri) {
        JSONObject jSONObjectLIZJ = C280700Asb.LIZJ(uri);
        KtSafeMethodExtensionKt.safePut(jSONObjectLIZJ, "schema_host", uri.getHost());
        List<String> filterKeys = this.c.getFilterKeys();
        if (filterKeys != null) {
            Iterator<T> it = filterKeys.iterator();
            while (it.hasNext()) {
                jSONObjectLIZJ.remove((String) it.next());
            }
        }
        return jSONObjectLIZJ;
    }

    public final void LJIIIZ(String str, Function0<? extends JSONObject> function0) {
        ThreadUtilKt.LIZIZ(new ALambdaS136S1200000_7((Function0) function0, (Function0<? extends JSONObject>) this, (ECParamTracker) str, (String) 0));
    }

    @Override // X.InterfaceC335580Cyv
    public final void LIZLLL(Uri schema, String page) {
        Intrinsics.checkNotNullParameter(page, "page");
        Intrinsics.checkNotNullParameter(schema, "schema");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("outer_");
        sb.append(page);
        LJIIIZ(StringBuilderCache.release(sb), new ALambdaS532S0200000_7(this, schema, 10));
    }

    @Override // X.InterfaceC335580Cyv
    public final void LJI(String page, String schema) {
        Intrinsics.checkNotNullParameter(page, "page");
        Intrinsics.checkNotNullParameter(schema, "schema");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("outer_");
        sb.append(page);
        LJIIIZ(StringBuilderCache.release(sb), new ALambdaS183S1100000_7(this, schema, 1));
    }

    @Override // X.InterfaceC335580Cyv
    public final void LJ(String path, Function0<? extends JSONObject> dataBuilder) {
        String strReplace$default;
        Intrinsics.checkNotNullParameter(path, "path");
        Intrinsics.checkNotNullParameter(dataBuilder, "dataBuilder");
        if (StringsKt__StringsJVMKt.startsWith$default(path, "/", false, 2, null)) {
            strReplace$default = StringsKt__StringsJVMKt.replace$default(StringsKt__StringsKt.removePrefix(path, (CharSequence) "/"), "/", "_", false, 4, (Object) null);
        } else {
            strReplace$default = StringsKt__StringsJVMKt.replace$default(path, "/", "_", false, 4, (Object) null);
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("request_");
        sb.append(strReplace$default);
        LJIIIZ(StringBuilderCache.release(sb), dataBuilder);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ECParamTracker(final String pageName, final String sessionId, ParamReportConfigSetting sampleConfig) {
        super(null, 1, null);
        Intrinsics.checkNotNullParameter(pageName, "pageName");
        Intrinsics.checkNotNullParameter(sessionId, "sessionId");
        Intrinsics.checkNotNullParameter(sampleConfig, "sampleConfig");
        this.a = pageName;
        this.b = sessionId;
        this.c = sampleConfig;
        this.d = new ConcurrentHashMap();
        this.e = new ArrayList();
        initEventContext(TuplesKt.to("page_name", pageName), TuplesKt.to("session_id", sessionId), TuplesKt.to("init_time", String.valueOf(System.currentTimeMillis())));
        ((ArrayList) this.e).add(new C0D86(pageName, sessionId) { // from class: X.0D1B
            public final String LIZ;
            public final String LIZIZ;

            @Override // X.C0D86
            public final boolean match(String curKey) {
                Intrinsics.checkNotNullParameter(curKey, "curKey");
                return true;
            }

            {
                Intrinsics.checkNotNullParameter(pageName, "pageName");
                Intrinsics.checkNotNullParameter(sessionId, "sessionId");
                this.LIZ = pageName;
                this.LIZIZ = sessionId;
            }

            @Override // X.C0D86
            public final void LIZ(String curKey, Map pageParams, JSONObject jSONObject) throws JSONException {
                int value;
                Intrinsics.checkNotNullParameter(curKey, "curKey");
                Intrinsics.checkNotNullParameter(pageParams, "pageParams");
                IECLocalService eCLocalService = ECLocalService.INSTANCE.getInstance();
                if (eCLocalService != null) {
                    JSONObject jSONObject2 = new JSONObject();
                    jSONObject2.put("user_id", ECUserService.INSTANCE.getCurrentUserId());
                    ECAppInfoService eCAppInfoService = ECAppInfoService.INSTANCE;
                    jSONObject2.put("did", eCAppInfoService.getServerDeviceId());
                    jSONObject2.put(Constants.APP_ID, eCAppInfoService.getAppId());
                    JSONObject jSONObject3 = new JSONObject();
                    jSONObject3.put("info", jSONObject);
                    if (Intrinsics.areEqual(curKey, "enter_page")) {
                        value = APTNodeType.ENTER_PAGE.getValue();
                    } else if (StringsKt__StringsJVMKt.startsWith$default(curKey, "request", false, 2, null)) {
                        value = APTNodeType.NETWORK.getValue();
                    } else if (StringsKt__StringsJVMKt.startsWith$default(curKey, "outer", false, 2, null)) {
                        value = APTNodeType.OUTER_SCHEMA.getValue();
                    } else if (Intrinsics.areEqual(curKey, "quit_page")) {
                        value = APTNodeType.QUIT_PAGE.getValue();
                    } else {
                        value = 0;
                    }
                    jSONObject3.put("type", value);
                    jSONObject3.put("page_name", this.LIZ);
                    jSONObject2.put("node", jSONObject3);
                    jSONObject2.put("path_id", this.LIZIZ);
                    jSONObject2.put("timestamp", System.currentTimeMillis());
                    eCLocalService.insertAptInfo(2, jSONObject2);
                }
                ECProcessMonitor.LIZ.getClass();
                if (ECProcessMonitor.LIZ()) {
                    Map mapMapOf = MapsKt__MapsKt.mapOf(TuplesKt.to("type", curKey), TuplesKt.to("info", jSONObject));
                    ECLogService eCLogService = ECLogService.INSTANCE;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append(this.LIZ);
                    sb.append(".APT");
                    eCLogService.tag(StringBuilderCache.release(sb)).i(mapMapOf.toString());
                }
            }
        });
    }
}
