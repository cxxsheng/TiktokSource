package Y;

import X.C0AG6;
import X.C1621630sBy;
import X.C20454514u4;
import X.C2359291HGy;
import X.C298060BfV;
import X.InterfaceC517820KCj;
import android.content.Context;
import android.content.SharedPreferences;
import android.graphics.Bitmap;
import android.graphics.Rect;
import android.text.TextUtils;
import com.bytedance.android.live.base.model.user.User;
import com.bytedance.android.live.liveinteract.videotalk.utils.panel.MultiLinkLynxSettingPanelActionHandler;
import com.bytedance.android.live.room.apm.IRoomEnterExtensionMonitor;
import com.bytedance.android.livesdk.share.PosterUtils;
import com.bytedance.android.livesdk.share.ShareTicketFragment;
import com.bytedance.android.livesdk.widget.crop.CustomCoverCropFragment;
import com.bytedance.android.livesdk.widget.crop.CustomEmojiCropFragment;
import com.bytedance.android.livesdk.widget.crop.CustomPortraitCropFragment;
import com.bytedance.android.livesdk.widget.crop.CustomVipGiftCropFragment;
import com.bytedance.android.livesdk.widget.crop.CustomVipGiftNPCropFragment;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.JsonObject;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.account.business.onekey.OneKeyBindAfterThirdPartyLoginFragment;
import com.ss.android.ugc.aweme.account.business.phone.smslogin.PhoneSmsBindAfterThirdPartyLoginFragment;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.im.sdk.view.IMDBErrorViewDialog;
import com.ss.android.ugc.aweme.keva.KevaSpAopHook;
import com.ss.android.ugc.aweme.shortvideo.AVMusic;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.Callable;
import kotlin.Lazy;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes52.dex */
public class ACallableS393S0100000_6 implements Callable {
    public final int $t;
    public Object l0;

    @Override // java.util.concurrent.Callable
    public final Object call() {
        switch (this.$t) {
            case 0:
                return call$0(this);
            case 1:
                return call$1(this);
            case 2:
                return call$2(this);
            case 3:
                return call$3(this);
            case 4:
                return call$4(this);
            case 5:
                return call$5(this);
            case 6:
                return call$6(this);
            case 7:
                return call$7(this);
            case 8:
                return call$8(this);
            case 9:
                return call$9(this);
            case 10:
                return call$10(this);
            case 11:
                return call$11(this);
            case 12:
                return call$12(this);
            case 13:
                return call$13(this);
            case 14:
                return call$14(this);
            case 15:
                return call$15(this);
            case 16:
                return call$16(this);
            default:
                return null;
        }
    }

    public static final Object call$13(ACallableS393S0100000_6 aCallableS393S0100000_6) {
        return (AVMusic) aCallableS393S0100000_6.l0;
    }

    public static final Object call$1(ACallableS393S0100000_6 aCallableS393S0100000_6) {
        ((IRoomEnterExtensionMonitor) aCallableS393S0100000_6.l0).recoveryMonitorUploadIfNeed();
        return "";
    }

    public static final Object call$14(ACallableS393S0100000_6 aCallableS393S0100000_6) {
        ((IRoomEnterExtensionMonitor) aCallableS393S0100000_6.l0).recoveryMonitorUploadIfNeed();
        return "";
    }

    public static final Object call$4(ACallableS393S0100000_6 aCallableS393S0100000_6) {
        return ((CustomCoverCropFragment) aCallableS393S0100000_6.l0).saveToFile();
    }

    public static final Object call$5(ACallableS393S0100000_6 aCallableS393S0100000_6) {
        return ((CustomEmojiCropFragment) aCallableS393S0100000_6.l0).saveToFile();
    }

    public static final Object call$6(ACallableS393S0100000_6 aCallableS393S0100000_6) {
        return ((CustomPortraitCropFragment) aCallableS393S0100000_6.l0).saveToFile();
    }

    public static final Object call$7(ACallableS393S0100000_6 aCallableS393S0100000_6) {
        return ((CustomVipGiftCropFragment) aCallableS393S0100000_6.l0).saveToFile();
    }

    public static final Object call$8(ACallableS393S0100000_6 aCallableS393S0100000_6) {
        return ((CustomVipGiftNPCropFragment) aCallableS393S0100000_6.l0).saveToFile();
    }

    public static final Object call$12(ACallableS393S0100000_6 aCallableS393S0100000_6) {
        Map<String, ? extends Object> map = ((C20454514u4) aCallableS393S0100000_6.l0).e;
        if (map != null) {
            IMDBErrorViewDialog.Companion.getClass();
            C298060BfV.LIZ(2, map);
        }
        return Unit.INSTANCE;
    }

    public static final Object call$15(ACallableS393S0100000_6 aCallableS393S0100000_6) {
        TrackerAttributionWrapper.appLogNewUtilsOnEventV3("search_async_render", (JSONObject) aCallableS393S0100000_6.l0, "com.ss.android.ugc.aweme.search.performance.async.SearchPreloadMonitor", "com.ss.android.ugc.aweme.search.performance.async.SearchPreloadMonitor$onBind$8", "call", "()V", "0");
        return Unit.INSTANCE;
    }

    public static final Object call$16(ACallableS393S0100000_6 aCallableS393S0100000_6) {
        try {
            return new JSONObject(((InterfaceC517820KCj) aCallableS393S0100000_6.l0).getParams());
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.mi.me.bd.se.bul.CallSpiderManMethod$minigameJSB$apiInvokeParam$1", "cal", "org/json/JSONException", ProfileManager.VERSION);
            return new JSONObject();
        }
    }

    public static final Object call$0(ACallableS393S0100000_6 aCallableS393S0100000_6) {
        JsonObject jsonObject = new JsonObject();
        Lazy lazy = MultiLinkLynxSettingPanelActionHandler.LIZ;
        JsonObject jsonObjectLIZIZ = MultiLinkLynxSettingPanelActionHandler.LIZIZ((JsonObject) aCallableS393S0100000_6.l0);
        if (jsonObjectLIZIZ != null) {
            jsonObject.add("settings", jsonObjectLIZIZ);
        }
        JsonObject jsonObjectLIZ = MultiLinkLynxSettingPanelActionHandler.LIZ((JsonObject) aCallableS393S0100000_6.l0);
        if (jsonObjectLIZ != null) {
            jsonObject.add("local_storage", jsonObjectLIZ);
        }
        return jsonObject;
    }

    public static final Object call$10(ACallableS393S0100000_6 aCallableS393S0100000_6) {
        Context activity = ((PhoneSmsBindAfterThirdPartyLoginFragment) aCallableS393S0100000_6.l0).getActivity();
        if (activity == null) {
            activity = AppContextManager.INSTANCE.getApplicationContext();
        }
        SharedPreferences sharedPreferences = KevaSpAopHook.getSharedPreferences(activity, "com.ss.spipe_bind", 0);
        Intrinsics.checkNotNullExpressionValue(sharedPreferences, "getSharedPreferences(...)");
        return Boolean.valueOf(sharedPreferences.edit().putLong("last_show_bind_dialog_time", System.currentTimeMillis()).commit());
    }

    public static final Object call$9(ACallableS393S0100000_6 aCallableS393S0100000_6) {
        Context activity = ((OneKeyBindAfterThirdPartyLoginFragment) aCallableS393S0100000_6.l0).getActivity();
        if (activity == null) {
            activity = AppContextManager.INSTANCE.getApplicationContext();
        }
        SharedPreferences sharedPreferences = KevaSpAopHook.getSharedPreferences(activity, "com.ss.spipe_bind", 0);
        Intrinsics.checkNotNullExpressionValue(sharedPreferences, "getSharedPreferences(...)");
        return Boolean.valueOf(sharedPreferences.edit().putLong("last_show_bind_dialog_time", System.currentTimeMillis()).commit());
    }

    public static final Object call$3(ACallableS393S0100000_6 aCallableS393S0100000_6) {
        String nickName;
        Bitmap cacheViewWithBg = PosterUtils.getCacheViewWithBg(((ShareTicketFragment) aCallableS393S0100000_6.l0).u, C1621630sBy.LJ(R.color.__res_0x7f062150), new Rect((int) C1621630sBy.LIZIZ(80.0f), (int) C1621630sBy.LIZIZ(96.0f), (int) C1621630sBy.LIZIZ(80.0f), (int) C1621630sBy.LIZIZ(96.0f)), 2.0f, C1621630sBy.LJIIIZ(R.dimen.__res_0x7f070ce5));
        Context context = ((ShareTicketFragment) aCallableS393S0100000_6.l0).getContext();
        User user = ((ShareTicketFragment) aCallableS393S0100000_6.l0).K;
        if (user == null || (nickName = user.getNickName()) == null) {
            nickName = "";
        }
        return PosterUtils.saveImg(context, cacheViewWithBg, nickName);
    }

    /* JADX WARN: Removed duplicated region for block: B:38:0x00d2  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x00a5 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:59:0x0083 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:66:0x0013 A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.Object call$11(Y.ACallableS393S0100000_6 r18) throws org.json.JSONException {
        /*
            org.json.JSONArray r5 = new org.json.JSONArray
            r5.<init>()
            r0 = r18
            java.lang.Object r0 = r0.l0
            com.ss.android.ugc.aweme.live.feedpage.DnsOptimizeComponent r0 = (com.ss.android.ugc.aweme.live.feedpage.DnsOptimizeComponent) r0
            java.util.List<com.ss.android.ugc.aweme.feed.model.Aweme> r0 = r0.j
            java.util.ArrayList r0 = (java.util.ArrayList) r0
            java.util.Iterator r12 = r0.iterator()
        L13:
            boolean r0 = r12.hasNext()
            java.lang.String r6 = "1"
            java.lang.String r4 = "org/json/JSONException"
            java.lang.String r3 = "cal"
            java.lang.String r2 = "c.s.a.u.aw.l.fee9.DnsOptimizeComponent$checkDnsStatus$1"
            if (r0 == 0) goto Ld4
            java.lang.Object r9 = r12.next()
            com.ss.android.ugc.aweme.feed.model.Aweme r9 = (com.ss.android.ugc.aweme.feed.model.Aweme) r9
            com.bytedance.android.livesdkapi.depend.model.live.Room r11 = com.ss.android.ugc.aweme.live.utils.AwemeUtilsKt.LIZ(r9)
            r1 = 1
            r15 = 0
            if (r11 != 0) goto L45
            com.ss.android.ugc.aweme.profile.model.User r0 = r9.getAuthor()
            if (r0 == 0) goto L13
            boolean r0 = r0.isLive()
            if (r0 != r1) goto L13
            com.ss.android.ugc.aweme.profile.model.User r0 = r9.getAuthor()
            com.bytedance.android.livesdkapi.depend.model.live.Room r11 = X.C919190Zv0.LIZ(r0)
            if (r11 == 0) goto L13
        L45:
            java.lang.String r7 = r11.getMultiStreamData()
            if (r7 == 0) goto L13
            int r0 = r7.length()
            if (r0 == 0) goto L13
            java.lang.String r0 = "\\\"SuggestFormat\\\":\\\"flv\\\""
            r1 = 2
            r13 = 0
            boolean r0 = kotlin.text.StringsKt.contains$default(r7, r0, r15, r1, r13)
            java.lang.String r10 = "flv"
            if (r0 != 0) goto Ld2
            java.lang.String r0 = "\\\"SuggestFormat\\\":\\\"lls\\\""
            boolean r0 = kotlin.text.StringsKt.contains$default(r7, r0, r15, r1, r13)
            if (r0 == 0) goto Lc7
            java.lang.String r8 = "lls"
        L67:
            boolean r0 = android.text.TextUtils.equals(r8, r10)
            if (r0 == 0) goto La5
            boolean r0 = r9.isLive()
            if (r0 == 0) goto La5
            com.bytedance.android.livesdkapi.depend.model.live.StreamUrl r0 = r11.getStreamUrl()
            if (r0 == 0) goto L7d
            java.lang.String r13 = r0.getRtmpPullUrl()
        L7d:
            boolean r0 = android.text.TextUtils.isEmpty(r13)
            if (r0 != 0) goto L13
            kotlin.jvm.internal.Intrinsics.checkNotNull(r13)
            java.lang.String r0 = "/"
            java.lang.String[] r14 = new java.lang.String[]{r0}
            r17 = 6
            r18 = 0
            r16 = r15
            java.util.List r2 = kotlin.text.StringsKt.split$default(r13, r14, r15, r16, r17, r18)
            java.lang.String[] r0 = new java.lang.String[r15]
            java.lang.Object[] r0 = r2.toArray(r0)
            java.lang.String[] r0 = (java.lang.String[]) r0
            r0 = r0[r1]
            r5.put(r0)
            goto L13
        La5:
            com.bytedance.android.live.core.utils.rxutils.StreamDataUtil r0 = com.bytedance.android.live.core.utils.rxutils.StreamDataUtil.INSTANCE     // Catch: org.json.JSONException -> Lc2
            org.json.JSONObject r7 = r0.getStreamDataObject(r7)     // Catch: org.json.JSONException -> Lc2
            java.lang.String r0 = "data"
            org.json.JSONObject r7 = com.bytedance.mt.protector.impl.JSONObjectProtectorUtils.getJSONObject(r7, r0)     // Catch: org.json.JSONException -> Lc2
            java.lang.String r0 = "origin"
            org.json.JSONObject r7 = com.bytedance.mt.protector.impl.JSONObjectProtectorUtils.getJSONObject(r7, r0)     // Catch: org.json.JSONException -> Lc2
            java.lang.String r0 = "main"
            org.json.JSONObject r0 = com.bytedance.mt.protector.impl.JSONObjectProtectorUtils.getJSONObject(r7, r0)     // Catch: org.json.JSONException -> Lc2
            java.lang.String r13 = r0.optString(r8)     // Catch: org.json.JSONException -> Lc2
            goto L7d
        Lc2:
            r0 = move-exception
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r0, r2, r3, r4, r6)
            goto L7d
        Lc7:
            java.lang.String r0 = "\\\"SuggestFormat\\\":\\\"hls\\\""
            boolean r0 = kotlin.text.StringsKt.contains$default(r7, r0, r15, r1, r13)
            if (r0 == 0) goto Ld2
            java.lang.String r8 = "hls"
            goto L67
        Ld2:
            r8 = r10
            goto L67
        Ld4:
            int r0 = r5.length()
            if (r0 <= 0) goto Lf2
            org.json.JSONObject r1 = new org.json.JSONObject     // Catch: org.json.JSONException -> Lee
            r1.<init>()     // Catch: org.json.JSONException -> Lee
            java.lang.String r0 = "hostList"
            r1.put(r0, r5)     // Catch: org.json.JSONException -> Lee
            com.bytedance.android.livesdkapi.service.ILiveService r0 = com.ss.android.ugc.aweme.live.Live.getServiceWithoutInit()     // Catch: org.json.JSONException -> Lee
            if (r0 == 0) goto Lf2
            r0.getConfigAndStrategyByKeyInt(r1)     // Catch: org.json.JSONException -> Lee
            goto Lf2
        Lee:
            r0 = move-exception
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r0, r2, r3, r4, r6)
        Lf2:
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: Y.ACallableS393S0100000_6.call$11(Y.ACallableS393S0100000_6):java.lang.Object");
    }

    public static final Object call$2(ACallableS393S0100000_6 aCallableS393S0100000_6) {
        String str;
        String str2;
        long jLongValue;
        Map<String, String> map = ((C0AG6) aCallableS393S0100000_6.l0).g;
        if (map != null) {
            str = map.get("event_src");
        } else {
            str = null;
        }
        if (TextUtils.equals(str, "subscribe_resp")) {
            str2 = "3";
        } else {
            str2 = "4";
        }
        HashMap map2 = new HashMap();
        C0AG6 c0ag6 = (C0AG6) aCallableS393S0100000_6.l0;
        map2.put("room_id", String.valueOf(c0ag6.b));
        map2.put("anchor_id", String.valueOf(c0ag6.a));
        map2.put("source", String.valueOf(c0ag6.c));
        map2.put("live_status", String.valueOf(c0ag6.e));
        map2.put("notify_type", String.valueOf(c0ag6.d));
        map2.put(MiPushMessage.KEY_MESSAGE_TYPE, str2);
        long jCurrentTimeMillis = System.currentTimeMillis();
        Long l = c0ag6.f;
        if (l != null) {
            jLongValue = l.longValue();
        } else {
            jLongValue = 0;
        }
        map2.put("event_delay_ms", String.valueOf(jCurrentTimeMillis - jLongValue));
        map2.put("enter_from_merge", "inner_feed");
        map2.put("enter_method", "inner_feed");
        C2359291HGy.LIZLLL().sendLog("livesdk_live_serve_status_result", map2, new Object[0]);
        return Unit.INSTANCE;
    }

    public ACallableS393S0100000_6(Object obj, int i) {
        this.$t = i;
        this.l0 = obj;
    }

    public ACallableS393S0100000_6(IRoomEnterExtensionMonitor iRoomEnterExtensionMonitor, int i) {
        this.$t = i;
        if (1 - i != 0) {
            this.l0 = iRoomEnterExtensionMonitor;
        } else {
            this.l0 = iRoomEnterExtensionMonitor;
        }
    }
}
