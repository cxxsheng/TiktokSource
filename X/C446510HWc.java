package X;

import android.content.Context;
import android.content.Intent;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.alliance.utils.Utils;
import com.bytedance.android.service.manager.PushServiceManager;
import com.bytedance.android.service.manager.pull.PullConfiguration;
import com.bytedance.common.model.PushCommonConfiguration;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.support.PushCommonSupport;
import com.bytedance.common.utility.concurrent.ThreadPlus;
import com.bytedance.forest.chain.fetchers.GeckoXAdapter;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.push.settings.PushOnlineSettings;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.xiaomi.mipush.sdk.MiPushMessage;
import org.json.JSONObject;

/* renamed from: X.0HWc, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C446510HWc {
    public static boolean LIZIZ(String str, String str2, int i, JSONObject jSONObject, String str3) {
        PushCommonConfiguration pushCommonConfiguration = PushCommonSupport.getInstance().getPushConfigurationService().getPushCommonConfiguration();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("compose data for pull , apiStrategy is ");
        sb.append(i);
        sb.append(" redBadgeStrategy is ");
        sb.append(str);
        C0HTH.LIZ("BDAlliance", StringBuilderCache.release(sb));
        String strLIZJ = Utils.LIZJ(pushCommonConfiguration.mApplication);
        boolean z = !TextUtils.isEmpty(strLIZJ);
        PullConfiguration pullConfiguration = new PullConfiguration("smp", 2, strLIZJ);
        pullConfiguration.setFromAid(str2);
        pullConfiguration.setFromDid(str3);
        pullConfiguration.setIsActive(z);
        pullConfiguration.setSettingsFromCompose(jSONObject);
        PushServiceManager.get().getPullExternalService().start(pullConfiguration);
        return PushServiceManager.get().getPullExternalService().isNeedRequestOldComposeApi(i);
    }

    public static void LIZ(Context context, String str, String str2, String str3, boolean z) {
        String str4;
        String str5;
        String str6;
        if (context == null) {
            C0HTH.LIZIZ("BDAlliance", "DeliverUtil deliverComposeData context is null");
            return;
        }
        if (TextUtils.isEmpty(str3)) {
            C0HTH.LIZIZ("BDAlliance", "DeliverUtil deliverComposeData plainData is null or empty");
            C0HWO.LIZ(context, "failed", "deliver content empty", z);
            return;
        }
        try {
            JSONObject jSONObject = new JSONObject(str3);
            boolean z2 = !TextUtils.isEmpty(Utils.LIZJ(context));
            if (z2) {
                str4 = "local_push";
            } else {
                str4 = "inactive_local_push";
            }
            JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject(str4);
            if (z2) {
                str5 = "red_badge";
            } else {
                str5 = "inactive_red_badge";
            }
            JSONObject jSONObjectOptJSONObject2 = jSONObject.optJSONObject(str5);
            if (z2) {
                str6 = "icon_change";
            } else {
                str6 = "inactive_icon_change";
            }
            JSONObject jSONObjectOptJSONObject3 = jSONObject.optJSONObject(str6);
            JSONObject jSONObjectOptJSONObject4 = jSONObject.optJSONObject("account_retry_config");
            C0HWX c0hwx = C443700HLh.LIZ;
            C0HXE c0hxe = (C0HXE) c0hwx.LIZ();
            c0hxe.getClass();
            StringBuilder sb = StringBuilderCache.get();
            sb.append("[updateDepthsServerAccountDepthsConfig]accountDepthsConfig:");
            sb.append(jSONObjectOptJSONObject4);
            C0HTH.LIZ("AccountDepthsServiceImpl", StringBuilderCache.release(sb));
            String str7 = "";
            if (jSONObjectOptJSONObject4 != null) {
                c0hxe.b.LJIILJJIL(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObjectOptJSONObject4));
                C0HY9 c0hy9 = (C0HY9) C0HW1.LIZ(C0HY9.class, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObjectOptJSONObject4));
                if (c0hy9 != null && c0hy9.LIZ != 0) {
                    c0hxe.LJJIIZ(c0hy9);
                } else {
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("[updateDepthsServerAccountDepthsConfig]set mRunningAccountRetryConfig=null because accountDepthsConfig is ");
                    sb2.append(jSONObjectOptJSONObject4);
                    C0HTH.LIZ("AccountDepthsServiceImpl", StringBuilderCache.release(sb2));
                    c0hxe.b.LJIILJJIL("");
                    c0hxe.a = null;
                }
            } else {
                c0hxe.b.LJIILJJIL("");
                C0HTH.LIZ("AccountDepthsServiceImpl", "[updateDepthsServerAccountDepthsConfig]set mRunningAccountRetryConfig=null because accountDepthsConfig is null");
                c0hxe.a = null;
            }
            JSONObject jSONObjectOptJSONObject5 = jSONObject.optJSONObject("passthrough_data");
            PushOnlineSettings pushOnlineSettings = (PushOnlineSettings) C0HTK.LIZ(context, PushOnlineSettings.class);
            if (jSONObjectOptJSONObject5 != null) {
                int iOptInt = jSONObjectOptJSONObject5.optInt("api_strategy", -1);
                if (iOptInt == -1) {
                    iOptInt = -1;
                }
                String strOptString = jSONObjectOptJSONObject5.optString("red_badge_strategy");
                if (!TextUtils.isEmpty(strOptString)) {
                    str7 = strOptString;
                }
                if (iOptInt != -1) {
                    pushOnlineSettings.LJJJJI(iOptInt);
                }
                if (TextUtils.isEmpty(str7)) {
                    pushOnlineSettings.LJJJJZI(str7);
                }
                if (PushServiceManager.get().getPullExternalService().isUseNewApi(iOptInt) && LIZIZ(str7, str, iOptInt, jSONObjectOptJSONObject5, str2)) {
                    ((C446500HWb) c0hwx.LJ()).LIZ(false);
                    C0HTH.LIZ("BDAlliance", "need request old compose!");
                }
            }
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("use compose data,pushJson:");
            sb3.append(jSONObjectOptJSONObject);
            C0HTH.LIZ("BDAlliance", StringBuilderCache.release(sb3));
            ((C446500HWb) c0hwx.LJ()).LIZ(true);
            if (jSONObjectOptJSONObject != null) {
                try {
                    JSONObject jSONObjectOptJSONObject6 = jSONObjectOptJSONObject.optJSONObject("ttpush_event_extra");
                    if (jSONObjectOptJSONObject6 == null) {
                        jSONObjectOptJSONObject6 = new JSONObject();
                    }
                    if (!TextUtils.isEmpty(str) && !TextUtils.isEmpty(str2)) {
                        JSONObject jSONObject2 = new JSONObject();
                        jSONObject2.put(str, str2);
                        if (!jSONObjectOptJSONObject6.has("keep_partner_aid_and_did")) {
                            jSONObjectOptJSONObject6.put("keep_partner_aid_and_did", jSONObject2);
                        }
                    }
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.b.all.ut.DeliverUtil", "deliverComposeData", "java/lang/Throwable", ProfileManager.VERSION);
                    C0HTH.LIZJ("BDAlliance", "parse map error", th);
                }
                ThreadPlus.submitRunnable(new C0HLM(context, jSONObjectOptJSONObject, z));
            }
            String strOptString2 = GeckoXAdapter.INVALID_BUCKET_ID;
            if (jSONObjectOptJSONObject2 != null) {
                if (jSONObjectOptJSONObject2.optInt("show", 0) > 0) {
                    int iOptInt2 = jSONObjectOptJSONObject2.optInt(MiPushMessage.KEY_CONTENT, 0);
                    try {
                        C0HTH.LIZ("BDAlliance", "show red badge:" + iOptInt2);
                        PushServiceManager.get().getPushExternalService().getPushSdkMonitorService().onContentShow("get_compose", "badge", 2);
                        PushServiceManager.get().getIRedBadgeExternalService().applyCount(context, iOptInt2);
                        C0HWO.LJ(context, "success", "success", z);
                    } catch (Throwable th2) {
                        CatcherTrace.reportThrowable(th2, "c.b.all.h.AllianceDataHelper", "handleRedbadge", "java/lang/Throwable", ProfileManager.VERSION);
                        C0HWO.LJ(context, "failed", th2.getClass().getName(), z);
                        C0HTH.LIZJ("BDAlliance", "handleRedbadge", th2);
                    }
                } else {
                    C0HWO.LJ(context, "failed", "red_badge not show", z);
                    C0HTH.LIZ("BDAlliance", "handleRedbadge not show redbadge");
                }
                String strOptString3 = jSONObjectOptJSONObject2.optString("ab_version", GeckoXAdapter.INVALID_BUCKET_ID);
                C0HWX c0hwx2 = C443700HLh.LIZ;
                c0hwx2.LJIILL(context);
                ((C0HWL) c0hwx2.LJII()).LJJ(strOptString3, z);
            }
            if (jSONObjectOptJSONObject3 != null) {
                String strOptString4 = jSONObjectOptJSONObject3.optString("ab_version");
                JSONObject jSONObjectOptJSONObject7 = jSONObjectOptJSONObject3.optJSONObject("data");
                if (jSONObjectOptJSONObject7 != null) {
                    strOptString2 = jSONObjectOptJSONObject7.optString("icon", GeckoXAdapter.INVALID_BUCKET_ID);
                    C0HWX c0hwx3 = C443700HLh.LIZ;
                    c0hwx3.LJIILL(context);
                    ((C0HWL) c0hwx3.LJII()).LJIIJJI("success", "success", z);
                    if (!Utils.LJIIL()) {
                        try {
                            Intent intent = new Intent("change.desktop.icon.action");
                            intent.putExtra("change.desktop.icon.data", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObjectOptJSONObject7));
                            intent.setPackage(context.getPackageName());
                            if (context.getPackageManager().resolveService(intent, 131072) != null) {
                                Utils.LJIJ(context, intent);
                            }
                        } catch (Throwable th3) {
                            CatcherTrace.reportThrowable(th3, "c.b.all.h.AllianceDataHelper", "handleIconChange", "java/lang/Throwable", ProfileManager.VERSION);
                            C0HTH.LIZJ("BDAlliance", "icon change error", th3);
                        }
                    }
                } else {
                    C0HWX c0hwx4 = C443700HLh.LIZ;
                    c0hwx4.LJIILL(context);
                    ((C0HWL) c0hwx4.LJII()).LJIIJJI("failed", "icon change is null", z);
                }
                C0HWX c0hwx5 = C443700HLh.LIZ;
                c0hwx5.LJIILL(context);
                ((C0HWL) c0hwx5.LJII()).LJIIJ(strOptString4, strOptString2, z);
            }
            C0HWO.LIZ(context, "success", "success", z);
        } catch (Throwable th4) {
            CatcherTrace.reportThrowable(th4, "c.b.all.ut.DeliverUtil", "deliverComposeData", "java/lang/Throwable", ProfileManager.VERSION);
            C0HTH.LIZIZ("BDAlliance", "doDeliver plainData is not json format");
            C0HWO.LIZ(context, "failed", "deliver plain data not json", z);
        }
    }
}
