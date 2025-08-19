package X;

import android.app.Activity;
import android.text.TextUtils;
import com.byted.mgl.merge.service.api.host.IMglHostAppService;
import com.bytedance.bdp.appbase.base.bdptask.BdpPool;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.base.thread.BdpThreadUtil;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.appbase.network.BdpFromSource;
import com.bytedance.bdp.appbase.network.BdpNetworkManager;
import com.bytedance.bdp.bdpbase.manager.BdpManager;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.minigame.merge.app.miniapp.business.apipermission.contextservice.ApiPermissionManager;
import com.bytedance.minigame.merge.app.miniapp.business.launch.contextservice.LoadStateManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.minigame.merge.miniapp.manager.UserInfoManager;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.tt.miniapp.settings.util.SettingsUtil;
import com.tt.miniapphost.AppBrandLogger;
import com.xiaomi.mipush.sdk.Constants;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.0JMJ, reason: invalid class name */
/* loaded from: classes4.dex */
public final class C0JMJ {
    public boolean LIZ;

    public static int LIZ(BdpAppContext bdpAppContext, long j, C0JMQ c0jmq) {
        if (c0jmq == null) {
            BdpLogger.i("ReenterHelper", "entity is null, error");
            return -1;
        }
        JSONObject jsonHostFirst = SettingsUtil.getJsonHostFirst("bdp_reenter_config");
        if (jsonHostFirst != null && jsonHostFirst.has("is_open") && jsonHostFirst.optInt("is_open") == 1) {
            ApiPermissionManager apiPermissionManager = (ApiPermissionManager) bdpAppContext.getService(ApiPermissionManager.class);
            if (jsonHostFirst.optInt("open_white_api", 1) == 1 && !apiPermissionManager.hasWhiteListApiPermission("__reenterDialogShow")) {
                BdpLogger.i("ReenterHelper", "white api check fail");
                return -1;
            }
            if (TextUtils.isEmpty(c0jmq.LIZIZ)) {
                if (((LoadStateManager) bdpAppContext.getService(LoadStateManager.class)).getDuration() < Constants.ASSEMBLE_PUSH_NETWORK_INTERVAL) {
                    return -1;
                }
                return 1;
            }
            long j2 = c0jmq.LIZJ;
            if (C0JMO.LIZIZ(j) != C0JMO.LIZIZ(j2)) {
                c0jmq.LIZ = (short) 0;
                return -1;
            }
            if (c0jmq.LIZ == 1) {
                BdpLogger.i("ReenterHelper", "this week show one time");
                return -1;
            }
            if (C0JMO.LIZ(j) == C0JMO.LIZ(j2) || Integer.bitCount(c0jmq.LIZLLL) != 2) {
                return -1;
            }
            return 2;
        }
        BdpLogger.i("ReenterHelper", "setting close");
        return -1;
    }

    public final void LIZIZ(final BdpAppContext bdpAppContext, Activity activity, final int i, final String str, final String str2, C0JML c0jml) {
        final C0JMC c0jmc = new C0JMC(this, c0jml, bdpAppContext, activity, i);
        Intrinsics.checkNotNullParameter(bdpAppContext, "bdpAppContext");
        BdpThreadUtil.runOnWorkThread(new Runnable() { // from class: X.0JMB
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() throws InterruptedException, NumberFormatException {
                String str3;
                int i2 = i;
                if (i2 == 1) {
                    str3 = "https://developer.toutiao.com/api/apps/game_replay/get_new_user_info";
                } else if (i2 == 2) {
                    str3 = "https://developer.toutiao.com/api/apps/game_replay/get_retention_user_info";
                } else {
                    str3 = null;
                }
                String strRequestOpenId = ((UserInfoManager) bdpAppContext.getService(UserInfoManager.class)).requestOpenId();
                if (!TextUtils.isEmpty(str3) && !TextUtils.isEmpty(str) && !TextUtils.isEmpty(str2) && !TextUtils.isEmpty(strRequestOpenId)) {
                    String appId = ((IMglHostAppService) BdpManager.getInst().getService(IMglHostAppService.class)).getHostInfo().getAppId();
                    Intrinsics.checkNotNullExpressionValue(appId, "getAppId(...)");
                    int i3 = Integer.parseInt(appId);
                    Intrinsics.checkNotNull(str3);
                    String str4 = str3 + "?aid=" + i3 + "&app_id=" + str + "&open_id=" + strRequestOpenId + "&session_id=" + str2;
                    Intrinsics.checkNotNullExpressionValue(str4, "toString(...)");
                    String strStringBody = BdpNetworkManager.Companion.with(bdpAppContext.getApplicationContext()).get(bdpAppContext, str4, BdpFromSource.merge).stringBody();
                    if (TextUtils.isEmpty(strStringBody)) {
                        BdpLogger.i("ReenterRequestHelper", "requestReenterDialogInfo response error");
                        C0JMF c0jmf = c0jmc;
                        if (c0jmf != null) {
                            ((C0JML) ((C0JMC) c0jmf).LIZ).LIZ(null, -1);
                            return;
                        }
                        return;
                    }
                    try {
                        JSONObject jSONObject = new JSONObject(strStringBody);
                        int iOptInt = jSONObject.optInt("errcode", -1);
                        String strOptString = jSONObject.optString("errmsg", "err");
                        if (iOptInt != 0) {
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append("requestReenterDialogInfo error:");
                            sb.append(strOptString);
                            BdpLogger.i("ReenterRequestHelper", StringBuilderCache.release(sb));
                            C0JMF c0jmf2 = c0jmc;
                            if (c0jmf2 != null) {
                                ((C0JML) ((C0JMC) c0jmf2).LIZ).LIZ(null, -1);
                                return;
                            }
                            return;
                        }
                        JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("data");
                        boolean zOptBoolean = jSONObjectOptJSONObject.optBoolean("is_display", false);
                        boolean zOptBoolean2 = jSONObjectOptJSONObject.optBoolean("need_subscribe", false);
                        String strOptString2 = jSONObjectOptJSONObject.optString("need_follow_user", "");
                        String strOptString3 = jSONObjectOptJSONObject.optString("need_follow_uid", "");
                        String strOptString4 = jSONObjectOptJSONObject.optString("msg_id", "");
                        int iOptInt2 = jSONObjectOptJSONObject.optInt("action", 1);
                        C0JMF c0jmf3 = c0jmc;
                        if (c0jmf3 != null) {
                            ((C0JMC) c0jmf3).LIZ(iOptInt2, strOptString2, strOptString3, zOptBoolean, zOptBoolean2, strOptString4);
                            return;
                        }
                        return;
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.s.a.u.aw.mi.me.ree1.ReenterRequestHelper$requestReenterDialogInfo$1", "ru", "java/lang/Exception", ProfileManager.VERSION);
                        BdpLogger.i("ReenterRequestHelper", e.getMessage());
                        C0JMF c0jmf4 = c0jmc;
                        if (c0jmf4 != null) {
                            ((C0JML) ((C0JMC) c0jmf4).LIZ).LIZ(null, -1);
                            return;
                        }
                        return;
                    }
                }
                C0JMF c0jmf5 = c0jmc;
                if (c0jmf5 != null) {
                    ((C0JML) ((C0JMC) c0jmf5).LIZ).LIZ(null, -1);
                }
            }
        });
    }

    public static void LIZJ(String str, long j, long j2, int i, short s, int i2) {
        final C0JMQ c0jmq = new C0JMQ();
        c0jmq.LIZIZ = str;
        c0jmq.LIZJ = j;
        c0jmq.LIZ = s;
        if (C0JMO.LIZIZ(j) != C0JMO.LIZIZ(j2)) {
            i = 0;
            c0jmq.LIZ = (short) 0;
        }
        if (i2 != -1) {
            c0jmq.LIZ = (short) 1;
        }
        c0jmq.LIZLLL = ((int) Math.pow(2.0d, C0JMO.LIZ(j) - 1)) | i;
        BdpPool.execute(new Runnable() { // from class: X.0JMI
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                try {
                    C491160J7v c491160J7v = C491150J7u.LIZ;
                    c491160J7v.LIZIZ.LJFF(c0jmq);
                    c491160J7v.LIZIZ.LIZLLL();
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.s.a.u.aw.mi.me.ree1.ReenterHelper$3", "ru", "java/lang/Throwable", ProfileManager.VERSION);
                    AppBrandLogger.e("ReenterHelper", th);
                }
            }
        });
    }
}
