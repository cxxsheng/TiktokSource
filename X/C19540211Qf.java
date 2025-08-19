package X;

import android.content.Context;
import android.text.TextUtils;
import com.bytedance.android.gamecp.business.download.DownloadOuterService;
import com.bytedance.android.gamecp.business.download.multichannel.DownloadActionInterceptor;
import com.bytedance.android.gamecp.common.utils.ToastUtil;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.downloadlib.DownloadComponentManager;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.xiaomi.mipush.sdk.Constants;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.11Qf, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes35.dex */
public final class C19540211Qf implements C120X, C11N4 {
    public static final /* synthetic */ int d = 0;
    public final Context a;
    public C11N4 b;
    public final C11OZ c;

    @Override // X.C120X
    public final void LJJJJLL(Object cb) {
        Intrinsics.checkNotNullParameter(cb, "cb");
        if (cb instanceof C11N4) {
            this.b = (C11N4) cb;
        }
    }

    @Override // X.C120X
    public final void LJJZZIII(JSONObject data) {
        Intrinsics.checkNotNullParameter(data, "data");
        this.c.LJII(this.a, data);
    }

    @Override // X.C120X
    public final boolean LJLIL(JSONObject data) {
        Intrinsics.checkNotNullParameter(data, "data");
        return this.c.LJFF(this.a, data);
    }

    @Override // X.C120X
    public final void cancelDownloadApp(JSONObject data) {
        Intrinsics.checkNotNullParameter(data, "data");
        this.c.LIZ(this.a, data);
    }

    public C19540211Qf(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.a = context;
        this.c = new C11OZ(this.a, this);
    }

    @Override // X.C120X
    public final void LLILLJJLI(JSONObject data) {
        Intrinsics.checkNotNullParameter(data, "data");
        C11OZ c11oz = this.c;
        Context context = this.a;
        c11oz.getClass();
        if (context != null) {
            DownloadComponentManager.getInstance().submitCPUTask(new C11N2(c11oz, context, data, null));
        }
    }

    @Override // X.C120X
    public final void LJJIIZ(JSONObject data) throws JSONException {
        Pair<Boolean, String> pair;
        Map mapLJFF;
        Intrinsics.checkNotNullParameter(data, "data");
        Context context = this.a;
        if (C19540311Qg.LIZJ(data)) {
            pair = new DownloadOuterService().LJLJJI(context, data, false);
        } else {
            pair = new Pair<>(Boolean.FALSE, null);
        }
        boolean zBooleanValue = pair.getFirst().booleanValue();
        String second = pair.getSecond();
        if (zBooleanValue) {
            try {
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("appad", data);
                jSONObject.put("message", "success");
                jSONObject.put("hit_group", data.optString("task_group"));
                jSONObject.put("status", "installed");
                JSONObject jSONObjectOptJSONObject = data.optJSONObject(MiPushMessage.KEY_EXTRA);
                if (jSONObjectOptJSONObject != null && (mapLJFF = C19543711Ro.LJFF(jSONObjectOptJSONObject.optString("unified_game_id"))) != null && !mapLJFF.isEmpty()) {
                    jSONObject.put("is_install_package", mapLJFF.get("is_install_package"));
                    jSONObject.put("installed_package_name", mapLJFF.get(Constants.PACKAGE_NAME));
                    Object obj = mapLJFF.get("is_douyin_asset");
                    if (obj != null) {
                        jSONObject.put("is_douyin_asset", obj);
                    }
                }
                LJ("app_ad_event", jSONObject);
                data.put("force", 1);
                this.c.LIZ(this.a, data);
                return;
            } catch (JSONException e) {
                CatcherTrace.reportThrowable(e, "c.b.a.g.bu.gam1.MiniAppGameCenterService", "sub1app", "org/json/JSONException", ProfileManager.VERSION);
                C1EWE.LIZIZ(6, "AbsMiniAppMethod.gsdk.subscribeApp", e.getMessage());
            }
        }
        C19540311Qg.LIZIZ(data);
        try {
            if (TextUtils.isEmpty(data.optString("open_url", ""))) {
                data.put("open_url", second);
            }
        } catch (Exception e2) {
            CatcherTrace.reportThrowable(e2, "c.b.a.g.bu.gam1.MiniAppGameCenterService", "sub1app", "java/lang/Exception", ProfileManager.VERSION);
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("build extra");
        sb.append(data);
        C1EWE.LIZIZ(3, "GameCenterMini", StringBuilderCache.release(sb));
        this.c.LJI(this.a, data, null, false);
    }

    @Override // X.C120X
    public final void LLIILZL(final JSONObject data) throws JSONException {
        Pair<Boolean, String> pair;
        Intrinsics.checkNotNullParameter(data, "data");
        Context context = this.a;
        String strOptString = null;
        if (C19540311Qg.LIZJ(data)) {
            pair = new DownloadOuterService().LJLJJI(context, data, true);
        } else {
            pair = new Pair<>(Boolean.FALSE, null);
        }
        boolean zBooleanValue = pair.getFirst().booleanValue();
        String second = pair.getSecond();
        if (zBooleanValue) {
            try {
                new DownloadOuterService().openInstalledApp(this.a, data);
                return;
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.g.bu.gam1.MiniAppGameCenterService", "dowapp", "java/lang/Exception", ProfileManager.VERSION);
            }
        }
        C19540311Qg.LIZIZ(data);
        try {
            if (TextUtils.isEmpty(data.optString("open_url", ""))) {
                data.put("open_url", second);
            }
            data.put("enable_new_activity", false);
        } catch (Exception e2) {
            CatcherTrace.reportThrowable(e2, "c.b.a.g.bu.gam1.MiniAppGameCenterService", "dowapp", "java/lang/Exception", ProfileManager.VERSION);
        }
        C1EWE.LIZIZ(3, "GameCenterMini", "build extra" + data);
        Context context2 = this.a;
        Runnable runnable = new Runnable() { // from class: X.11Qh
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                C19540211Qf c19540211Qf = this.a;
                c19540211Qf.c.LIZIZ(c19540211Qf.a, data);
            }
        };
        Intrinsics.checkNotNullParameter(context2, "context");
        String strOptString2 = data.optString("task_group");
        if (TextUtils.isEmpty(strOptString2)) {
            runnable.run();
            return;
        }
        JSONObject jSONObjectOptJSONObject = data.optJSONObject(MiPushMessage.KEY_EXTRA);
        if (jSONObjectOptJSONObject != null) {
            strOptString = jSONObjectOptJSONObject.optString("unified_game_id");
        }
        if (TextUtils.isEmpty(strOptString)) {
            runnable.run();
            return;
        }
        C19545211Sd c19545211Sd = (C19545211Sd) ((LinkedHashMap) C19543711Ro.LIZ).get(strOptString);
        if (c19545211Sd != null && Intrinsics.areEqual(strOptString2, c19545211Sd.LJJLIIIJLLLLLLLZ)) {
            if (!DownloadActionInterceptor.LIZLLL(c19545211Sd, true)) {
                runnable.run();
                return;
            }
            runnable.run();
            String str = C19540511Qi.LIZ.get(strOptString2);
            if (str == null) {
                return;
            }
            switch (str.hashCode()) {
                case -859291063:
                    if (!str.equals("download_finished")) {
                        return;
                    }
                    break;
                case -838846263:
                    if (!str.equals("update")) {
                        return;
                    }
                    break;
                case 3227604:
                    if (!str.equals("idle")) {
                        return;
                    }
                    break;
                case 29046650:
                    if (!str.equals("installed")) {
                        return;
                    }
                    break;
                default:
                    return;
            }
            ToastUtil.LIZIZ("游戏服务升级，请在新包体内关联原抖音账号后登录", 1);
            return;
        }
        runnable.run();
    }

    @Override // X.C11N4
    public final void LJ(String key, JSONObject value) {
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(value, "value");
        if (Intrinsics.areEqual("app_ad_event", key)) {
            try {
                new DownloadOuterService();
                DownloadOuterService.LIZ(value);
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.g.bu.gam1.MiniAppGameCenterService", "sencal1", "java/lang/Exception", ProfileManager.VERSION);
            }
            String strOptString = value.optString("status");
            if (!Intrinsics.areEqual("download_start", strOptString) && !Intrinsics.areEqual("jump_install", strOptString)) {
                if (value.has("appad")) {
                    C19540311Qg.LIZ(value.optJSONObject("appad"));
                } else {
                    C19540311Qg.LIZ(value);
                }
                C1EWE.LIZIZ(3, "GameCenterMini", "sendCallback:" + value);
            } else {
                return;
            }
        }
        C11N4 c11n4 = this.b;
        if (c11n4 != null) {
            c11n4.LJ(key, value);
        }
    }
}
