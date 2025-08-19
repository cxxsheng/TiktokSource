package com.bytedance.android.livesdk.announcement;

import X.C0WW3;
import X.C1263404qD;
import X.C1408590meM;
import X.C1408730mea;
import X.C1487900oiH;
import X.C1621630sBy;
import X.C1872707Fa;
import X.C18AO;
import X.C18AU;
import X.C21244117y8;
import X.C2359291HGy;
import X.InterfaceC1774330wAG;
import X.InterfaceC1818706xa;
import Y.AConsumerS130S0100000_43;
import android.app.Activity;
import android.content.Context;
import android.net.Uri;
import com.GlobalProxyLancet;
import com.bytedance.android.live.core.setting.SettingKey;
import com.bytedance.android.live.core.utils.ToastUtil;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livehostapi.foundation.IHostApp;
import com.bytedance.android.livesdk.announcement.AudienceAnnounceCalendarUtil;
import com.bytedance.android.livesdk.config.SSettingKey;
import com.bytedance.android.livesdkapi.calendar.ICalendarManager;
import com.bytedance.android.uicomponent.modaldialog.CommonAlertDialog;
import com.bytedance.bpea.cert.token.TokenCert;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.utility.SharedPrefHelper;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.aweme.paas.AwemePaasTargetUtilsKt;
import com.ss.aweme.paas.CallScope;
import io.reactivex.Single;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.schedulers.Schedulers;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS94S1000000_43;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes39.dex */
public final class AudienceAnnounceCalendarUtil {
    public static final /* synthetic */ int LIZ = 0;

    public static String LIZJ(String str) {
        if (!C1408590meM.LIZ.getValue().booleanValue()) {
            return "announced_broadcast_event";
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("announced_broadcast_event");
        sb.append(str);
        return StringBuilderCache.release(sb);
    }

    public static void LJ(C18AU c18au, String appointmentId) {
        Single singleLIZJ;
        Single singleSubscribeOn;
        Intrinsics.checkNotNullParameter(appointmentId, "appointmentId");
        String strLIZJ = LIZJ(appointmentId);
        if (c18au != null && (singleLIZJ = c18au.LIZJ(strLIZJ)) != null && (singleSubscribeOn = singleLIZJ.subscribeOn(AndroidSchedulers.mainThread())) != null) {
            singleSubscribeOn.subscribe(new AConsumerS130S0100000_43((Function1) new ALambdaS94S1000000_43(strLIZJ, 9), 155), new AConsumerS130S0100000_43((Function1) new ALambdaS94S1000000_43(strLIZJ, 10), 155));
        }
    }

    public static long LJII(String scheduledDate, String scheduledTime) throws ParseException {
        Intrinsics.checkNotNullParameter(scheduledDate, "scheduledDate");
        Intrinsics.checkNotNullParameter(scheduledTime, "scheduledTime");
        try {
            if (scheduledTime.length() == 3) {
                scheduledTime = "0".concat(scheduledTime);
                Intrinsics.checkNotNullExpressionValue(scheduledTime, "toString(...)");
            }
            if (scheduledDate.equals("0")) {
                scheduledDate = new SimpleDateFormat("yyyyMMdd").format(new Date(System.currentTimeMillis()));
                Intrinsics.checkNotNull(scheduledDate);
            }
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append(scheduledDate);
            stringBuffer.append(scheduledTime);
            Date date = new SimpleDateFormat("yyyyMMddHHmm").parse(stringBuffer.toString());
            Intrinsics.checkNotNullExpressionValue(date, "parse(...)");
            return date.getTime() / 1000;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.li.ann3.AudienceAnnounceCalendarUtil", "ttims", "java/lang/Exception", ProfileManager.VERSION);
            return 0L;
        }
    }

    public static void LIZIZ(final C18AU c18au, final Context context, final C18AO c18ao, final List list, final String appointmentId) {
        Single singleLIZJ;
        Single singleSubscribeOn;
        Intrinsics.checkNotNullParameter(appointmentId, "appointmentId");
        String strLIZJ = LIZJ(appointmentId);
        if (c18au != null && (singleLIZJ = c18au.LIZJ(strLIZJ)) != null && (singleSubscribeOn = singleLIZJ.subscribeOn(AndroidSchedulers.mainThread())) != null) {
            singleSubscribeOn.subscribe(new AConsumerS130S0100000_43((Function1) new Function1<ICalendarManager.ErrorCode, Unit>() { // from class: com.bytedance.android.livesdk.announcement.AudienceAnnounceCalendarUtil$addCalendar$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(1);
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(ICalendarManager.ErrorCode errorCode) {
                    long j;
                    String str;
                    Single<ICalendarManager.ErrorCode> singleLIZ;
                    Single<ICalendarManager.ErrorCode> singleSubscribeOn2;
                    Single<ICalendarManager.ErrorCode> singleObserveOn;
                    ICalendarManager.ErrorCode errorCode2 = errorCode;
                    if (errorCode2 == ICalendarManager.ErrorCode.Success || errorCode2 == ICalendarManager.ErrorCode.NotFound) {
                        C18AU c18au2 = c18au;
                        C18AO c18ao2 = c18ao;
                        List<Integer> list2 = list;
                        String strLIZJ2 = AudienceAnnounceCalendarUtil.LIZJ(appointmentId);
                        ICalendarManager.EventParams eventParams = new ICalendarManager.EventParams();
                        eventParams.setEventId(strLIZJ2);
                        if (c18ao2 != null) {
                            j = c18ao2.LIZ;
                        } else {
                            j = 0;
                        }
                        eventParams.setStartTime(j);
                        eventParams.setEndTime(eventParams.getStartTime() + 3600);
                        String str2 = null;
                        if (c18ao2 != null) {
                            str = c18ao2.LIZIZ;
                        } else {
                            str = null;
                        }
                        eventParams.setTitle(str);
                        eventParams.setAlarmMinutes(15);
                        eventParams.setScheduledWeekDays(list2);
                        if (c18ao2 != null) {
                            str2 = c18ao2.LIZJ;
                        }
                        eventParams.setDescription(str2);
                        if (c18au2 != null && (singleLIZ = c18au2.LIZ(eventParams)) != null && (singleSubscribeOn2 = singleLIZ.subscribeOn(Schedulers.io())) != null && (singleObserveOn = singleSubscribeOn2.observeOn(AndroidSchedulers.mainThread())) != null) {
                            singleObserveOn.subscribe(new AConsumerS130S0100000_43((Function1) new ALambdaS94S1000000_43(strLIZJ2, 7), 155), new AConsumerS130S0100000_43((Function1) new ALambdaS94S1000000_43(strLIZJ2, 8), 155));
                        }
                    }
                    return Unit.INSTANCE;
                }
            }, 155), new AConsumerS130S0100000_43((Function1) new ALambdaS94S1000000_43(strLIZJ, 6), 155));
        }
    }

    public static void LIZLLL(Context context, int i, C18AO c18ao, List list, Map map) {
        String str;
        Activity currentActivity;
        C18AU c18au = new C18AU(context);
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        C1487900oiH.LIZ(i, linkedHashMap);
        Object obj = map.get("is_anchor");
        String str2 = "";
        if (obj == null) {
            obj = "";
        }
        linkedHashMap.put("is_anchor", obj);
        if (list != null && (!list.isEmpty())) {
            str = ProfileManager.VERSION;
        } else {
            str = "0";
        }
        linkedHashMap.put("is_cycle", str);
        Object obj2 = map.get("enter_method");
        if (obj2 == null) {
            obj2 = "";
        }
        linkedHashMap.put("enter_method", obj2);
        Object obj3 = map.get("enter_from");
        if (obj3 == null) {
            obj3 = "";
        }
        linkedHashMap.put("enter_from", obj3);
        Object obj4 = map.get("appointment_id");
        if (obj4 == null) {
            obj4 = "";
        }
        linkedHashMap.put("appointment_id", obj4);
        Object obj5 = map.get("enter_from_merge");
        if (obj5 == null) {
            obj5 = "";
        }
        linkedHashMap.put("enter_from_merge", obj5);
        if (c18au.LIZIZ()) {
            C1487900oiH.LJI("livesdk_live_announce_calendar_add_success", linkedHashMap);
            String str3 = (String) map.get("appointment_id");
            if (str3 != null) {
                str2 = str3;
            }
            LIZIZ(c18au, context, c18ao, list, str2);
            return;
        }
        IHostApp iHostApp = (IHostApp) ServiceManager.getService(IHostApp.class);
        if (iHostApp == null || (currentActivity = iHostApp.getCurrentActivity()) == null) {
            return;
        }
        String str4 = (String) map.get("appointment_id");
        if (str4 != null) {
            str2 = str4;
        }
        LJFF(currentActivity, c18au, context, true, c18ao, linkedHashMap, str2);
    }

    public static void LJFF(Activity activity, final C18AU c18au, final Context context, final boolean z, final C18AO c18ao, final Map map, final String str) {
        SettingKey<Boolean> settingKey = C0WW3.LIZ;
        new C21244117y8(activity).LIZIZ(new InterfaceC1774330wAG() { // from class: X.18AK
            @Override // X.InterfaceC1774330wAG
            public final void LIZ(String... permissions) {
                Intrinsics.checkNotNullParameter(permissions, "permissions");
                ToastUtil.centerToast(R.string.__res_0x7f118fab);
            }

            @Override // X.InterfaceC1774330wAG
            public final void LIZJ(String... permissions) {
                Intrinsics.checkNotNullParameter(permissions, "permissions");
                if (z) {
                    C1487900oiH.LJI("livesdk_live_announce_calendar_add_success", map);
                    AudienceAnnounceCalendarUtil.LIZIZ(c18au, context, c18ao, null, str);
                } else {
                    AudienceAnnounceCalendarUtil.LJ(c18au, str);
                }
            }
        }, null, TokenCert.Companion.with("bpea-live_announcement_request_calendar"), "android.permission.WRITE_CALENDAR");
    }

    public static void LJI(final Context context, final long j, final String str, final String str2, final int i, final Map map, final List list) {
        C1263404qD c1263404qD = new C1263404qD();
        c1263404qD.LIZIZ = C1621630sBy.LJJIII(R.string.__res_0x7f118fd1);
        c1263404qD.LIZJ = new InterfaceC1818706xa() { // from class: X.04UZ
            @Override // X.InterfaceC1818706xa
            public final void LIZ(CommonAlertDialog commonAlertDialog) {
                SharedPrefHelper sharedPrefHelperLIZIZ = SharedPrefHelper.LIZIZ(C1621630sBy.LJI());
                if (sharedPrefHelperLIZIZ.LJ("live.pref.PREF_ANNOUNCE_WAIT_SIGANAL", false)) {
                    sharedPrefHelperLIZIZ.LJIIIZ(Boolean.TRUE, "live.pref.PREF_ANNOUNCE_ALWAYS_NOT_ADD");
                    sharedPrefHelperLIZIZ.LIZ();
                } else {
                    long jCurrentTimeMillis = System.currentTimeMillis() / 1000;
                    int iIntValue = new SSettingKey<Integer>() { // from class: X.04UY
                    }.getValue().intValue() * 86400;
                    sharedPrefHelperLIZIZ.LJIIIZ(Boolean.TRUE, "live.pref.PREF_ANNOUNCE_WAIT_SIGANAL");
                    sharedPrefHelperLIZIZ.LJIIIZ(Long.valueOf(jCurrentTimeMillis + iIntValue), "live.pref.PREF_ANNOUNCE_WAIT_TIMESTAMP");
                    sharedPrefHelperLIZIZ.LIZ();
                }
                map.put("button_type", "cancel");
                C2359291HGy.LIZLLL().sendLog("livesdk_live_announce_calendar_click", map, new Object[0]);
            }
        };
        C1263404qD c1263404qD2 = new C1263404qD();
        c1263404qD2.LIZIZ = C1621630sBy.LJJIII(R.string.__res_0x7f118fcd);
        c1263404qD2.LIZJ = new InterfaceC1818706xa() { // from class: X.18AJ
            @Override // X.InterfaceC1818706xa
            public final void LIZ(CommonAlertDialog commonAlertDialog) {
                SharedPrefHelper sharedPrefHelperLIZIZ = SharedPrefHelper.LIZIZ(C1621630sBy.LJI());
                sharedPrefHelperLIZIZ.LJIIIZ(Boolean.TRUE, "live.pref.PREF_ANNOUNCE_ALWAYS_ADD");
                sharedPrefHelperLIZIZ.LIZ();
                AudienceAnnounceCalendarUtil.LIZLLL(context, i, new C18AO(j, str, str2), list, map);
                map.put("button_type", "submit");
                C2359291HGy.LIZLLL().sendLog("livesdk_live_announce_calendar_click", map, new Object[0]);
            }
        };
        C1872707Fa c1872707Fa = new C1872707Fa(context);
        c1872707Fa.LIZIZ = C1621630sBy.LJJIII(R.string.__res_0x7f118f8f);
        c1872707Fa.LIZJ = C1621630sBy.LJJIII(R.string.__res_0x7f118f8a);
        c1872707Fa.LJFF = CollectionsKt__CollectionsKt.listOf((Object[]) new C1263404qD[]{c1263404qD, c1263404qD2});
        c1872707Fa.LJIIJ = false;
        c1872707Fa.LJIIJJI = Integer.valueOf(R.drawable.__res_0x7f085fbb);
        c1872707Fa.LIZ();
        C2359291HGy.LIZLLL().sendLog("livesdk_live_announce_calendar_show", map, new Object[0]);
    }

    public static boolean LIZ(Context context, long j, String anchorId, String nickName, int i, Map logParams, List list) throws JSONException {
        String str;
        Uri.Builder builderBuildUpon;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(anchorId, "anchorId");
        Intrinsics.checkNotNullParameter(nickName, "nickName");
        Intrinsics.checkNotNullParameter(logParams, "logParams");
        if (!C1408730mea.LIZ.getValue().booleanValue()) {
            return false;
        }
        if (list != null) {
            str = ProfileManager.VERSION;
        } else {
            str = "0";
        }
        logParams.put("is_cycle", str);
        logParams.put("enter_from", "appointment");
        logParams.put("is_anchor", "false");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("你预约了");
        sb.append(nickName);
        sb.append("的直播");
        String strRelease = StringBuilderCache.release(sb);
        CallScope callScope = new CallScope();
        AwemePaasTargetUtilsKt.getCurrentAppTarget();
        AwemePaasTargetUtilsKt.getCurrentAppTarget();
        if (!callScope.getHasMatched()) {
            callScope.getCallResult();
            builderBuildUpon = Uri.parse("https://z.douyin.com/eeSUd").buildUpon();
            Intrinsics.checkNotNullExpressionValue(builderBuildUpon, "buildUpon(...)");
        } else {
            callScope.getCallResult();
            builderBuildUpon = Uri.parse("https://z.douyin.com/eeSUd").buildUpon();
            Intrinsics.checkNotNullExpressionValue(builderBuildUpon, "buildUpon(...)");
        }
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("user_id", anchorId);
        String string = builderBuildUpon.appendQueryParameter("schemeParams", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject)).build().toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append(string);
        sb2.append(" 点击上方url可进入直播间");
        String strRelease2 = StringBuilderCache.release(sb2);
        SharedPrefHelper sharedPrefHelperLIZIZ = SharedPrefHelper.LIZIZ(C1621630sBy.LJI());
        if (sharedPrefHelperLIZIZ.LJ("live.pref.PREF_ANNOUNCE_ALWAYS_ADD", false)) {
            LIZLLL(context, i, new C18AO(j, strRelease, strRelease2), list, logParams);
            return false;
        }
        if (sharedPrefHelperLIZIZ.LJ("live.pref.PREF_ANNOUNCE_ALWAYS_NOT_ADD", false)) {
            return false;
        }
        if (sharedPrefHelperLIZIZ.LJ("live.pref.PREF_ANNOUNCE_WAIT_SIGANAL", false)) {
            long jLJI = sharedPrefHelperLIZIZ.LJI("live.pref.PREF_ANNOUNCE_WAIT_TIMESTAMP", -1L);
            long jCurrentTimeMillis = System.currentTimeMillis() / 1000;
            if (jLJI <= 0 || jCurrentTimeMillis <= jLJI) {
                return false;
            }
            LJI(context, j, strRelease, strRelease2, i, logParams, list);
            return true;
        }
        LJI(context, j, strRelease, strRelease2, i, logParams, list);
        return true;
    }
}
