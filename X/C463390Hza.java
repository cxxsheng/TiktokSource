package X;

import Y.ARunnableS147S0000000_10;
import android.text.TextUtils;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.push.ActivityLifecycleObserver;
import com.bytedance.common.utility.CommonHttpException;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.scene.Scene;
import com.bytedance.user.engagement.common.service.SettingsServiceImpl;
import com.bytedance.user.engagement.common.settings.LocalSettings;
import com.bytedance.user.engagement.common.settings.OnlineSettings;
import com.bytedance.user.engagement.service.model.DonationTiming;
import com.bytedance.user.engagement.service.model.DonationType;
import com.bytedance.user.engagement.sys.suggestion.service.impl.SysSuggestionChannelManagerServiceImpl;
import com.ss.android.message.util.ToolUtils;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0Hza, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C463390Hza {
    public static final C463390Hza LIZ = new C463390Hza();

    public static boolean LIZ(C463400Hzb c463400Hzb) {
        SettingsServiceImpl settingsServiceImpl = SettingsServiceImpl.LIZ;
        if (!settingsServiceImpl.LIZIZ().LJZI().LJ() && c463400Hzb.LIZJ() == DonationType.CLOUD) {
            C463080Hz5.LJ("SysSuggestionRequestServiceImpl", "[requestDonationData non executed], enableCloudSuggestion is false}");
            return false;
        }
        if (!settingsServiceImpl.LIZIZ().LJZI().LIZJ() && c463400Hzb.LIZJ() == DonationType.CLIENT) {
            C463080Hz5.LJ("SysSuggestionRequestServiceImpl", "[requestDonationData non executed], enableClientSuggestion is false}");
            return false;
        }
        if (!settingsServiceImpl.LIZIZ().LJZI().LIZLLL()) {
            String strLIZ = C463450Hzg.LIZ();
            if (TextUtils.isEmpty(strLIZ)) {
                strLIZ = settingsServiceImpl.LIZ().LLLIIL();
            }
            if (TextUtils.isEmpty(strLIZ)) {
                C463080Hz5.LJ("SysSuggestionRequestServiceImpl", "[requestDonationData non executed], user not login}");
                return false;
            }
            return true;
        }
        return true;
    }

    public final JSONObject LIZIZ(HashMap<String, String> requestParams) {
        Intrinsics.checkNotNullParameter(requestParams, "requestParams");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.putAll(requestParams);
        linkedHashMap.put("suggestion_version", "3");
        linkedHashMap.putAll(C463100Hz7.LIZ.LIZ());
        String finalUrl = ToolUtils.LIZJ(C455970Hnc.LIZ("/cloudpush/request_sys_suggestion_donation"), linkedHashMap);
        C463080Hz5.LIZ("SysSuggestionRequestServiceImpl", "[requestDonationData]start request donation");
        try {
            C455940HnZ c455940HnZLIZLLL = C463110Hz8.LIZLLL();
            Intrinsics.checkNotNullExpressionValue(finalUrl, "finalUrl");
            String strLIZJ = c455940HnZLIZLLL.LIZJ(finalUrl, MapsKt__MapsKt.emptyMap(), null);
            if (TextUtils.isEmpty(strLIZJ)) {
                LIZJ(-1L, "response is empty");
                return null;
            }
            JSONObject jSONObject = new JSONObject(strLIZJ);
            int iOptInt = jSONObject.optInt("code");
            String strOptString = jSONObject.optString("message");
            int iOptInt2 = jSONObject.optInt("next_interval", -1);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("[requestDonationData]response code:");
            sb.append(iOptInt);
            sb.append(" resultMsg:");
            sb.append((Object) strOptString);
            sb.append(" requestIntervalInSecond:");
            sb.append(iOptInt2);
            C463080Hz5.LIZ("SysSuggestionRequestServiceImpl", StringBuilderCache.release(sb));
            if (iOptInt2 >= 0) {
                if (iOptInt == 0) {
                    JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("data");
                    if (jSONArrayOptJSONArray != null) {
                        C463080Hz5.LIZ("SysSuggestionRequestServiceImpl", Intrinsics.stringPlus("[requestDonationData]success request donation,start donate,data size is ", Integer.valueOf(jSONArrayOptJSONArray.length())));
                        C463210HzI c463210HzI = C463110Hz8.LIZIZ;
                        Intrinsics.checkNotNull(c463210HzI);
                        if (c463210HzI.LIZJ) {
                            C463080Hz5.LIZ("SysSuggestionRequestServiceImpl", Intrinsics.stringPlus("[requestDonationData]sys suggestion donation data:", jSONArrayOptJSONArray));
                        }
                        C463640Hzz.a.onSysSuggestionRequestEvent(true, "success", null);
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("[requestDonationData]post  requestDonationData task delay  ");
                        sb2.append(iOptInt2);
                        sb2.append(" second");
                        C463080Hz5.LIZ("SysSuggestionRequestServiceImpl", StringBuilderCache.release(sb2));
                        return jSONObject;
                    }
                    LIZJ(-1L, "request donation failed because response data is null");
                    return null;
                }
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append("request donation failed because response code is not success,code is ");
                sb3.append(iOptInt);
                sb3.append(" msg is ");
                sb3.append((Object) strOptString);
                LIZJ(-1L, StringBuilderCache.release(sb3));
                return null;
            }
            LIZJ(-1L, Intrinsics.stringPlus("request donation failed because response is invalid,response is ", strLIZJ));
            return null;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.us.eng1.sys6.sug.se.im.sys9", "gcarsug2dond", "java/lang/Throwable", ProfileManager.VERSION);
            if (th instanceof CommonHttpException) {
                StringBuilder sb4 = StringBuilderCache.get();
                sb4.append("network request exception:");
                CommonHttpException commonHttpException = th;
                sb4.append(commonHttpException.getResponseCode());
                sb4.append('-');
                sb4.append((Object) commonHttpException.getLocalizedMessage());
                LIZJ(-1L, StringBuilderCache.release(sb4));
                return null;
            }
            LIZJ(-1L, Intrinsics.stringPlus("network request exception:", th.getLocalizedMessage()));
            return null;
        }
    }

    public final C0I0L LIZLLL(C463400Hzb request) throws JSONException {
        Integer numValueOf;
        String value;
        String str = "";
        Intrinsics.checkNotNullParameter(request, "request");
        C463080Hz5.LIZ("SysSuggestionRequestServiceImpl", request.toString());
        HashMap map = new HashMap();
        try {
            map.put("feature_name", request.LIZLLL());
            DonationTiming donationTimingLIZIZ = request.LIZIZ();
            if (donationTimingLIZIZ == null || (value = donationTimingLIZIZ.getValue()) == null) {
                value = "";
            }
            map.put("donation_timing", value);
            JSONArray jSONArray = new JSONArray();
            List<C463430Hze> listLJ = request.LJ();
            if (listLJ != null) {
                for (C463430Hze c463430Hze : listLJ) {
                    JSONObject jSONObject = new JSONObject();
                    jSONObject.put("id", c463430Hze.LIZ);
                    jSONObject.put(Scene.SCENE_SERVICE, c463430Hze.LIZIZ);
                    jSONObject.put("scene_priority", c463430Hze.LIZIZ());
                    jSONArray.put(jSONObject);
                }
            }
            String string = jSONArray.toString();
            Intrinsics.checkNotNullExpressionValue(string, "jsonArray.toString()");
            map.put("message_data", string);
            String strLJFF = request.LJFF();
            if (strLJFF != null && !StringsKt__StringsKt.isBlank(strLJFF)) {
                map.put("suggestion_version", strLJFF);
            }
            String strLIZ = request.LIZ();
            if (strLIZ != null) {
                map.put("client_feature_info", strLIZ);
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.us.eng1.sys6.sug.se.im.sys9", "hp", "java/lang/Exception", ProfileManager.VERSION);
            C463080Hz5.LIZIZ("SysSuggestionRequestServiceImpl", Intrinsics.stringPlus("[handleParams fail]reason:", e.getMessage()));
        }
        try {
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.us.eng1.sys6.sug.se.im.sys9", "redond", "java/lang/Throwable", ProfileManager.VERSION);
            C463640Hzz c463640Hzz = C463640Hzz.a;
            String message = th.getMessage();
            if (message != null) {
                str = message;
            }
            c463640Hzz.onSysSuggestionRequestEvent(false, str, null);
        }
        if (!LIZ(request)) {
            return null;
        }
        C463460Hzh c463460HzhLIZ = C457190Hpa.LIZ(map);
        if (c463460HzhLIZ != null && c463460HzhLIZ.LIZ() == 0) {
            C463640Hzz.a.onSysSuggestionRequestEvent(true, "success", null);
            return c463460HzhLIZ.LIZIZ();
        }
        C463640Hzz c463640Hzz2 = C463640Hzz.a;
        if (c463460HzhLIZ == null) {
            numValueOf = null;
        } else {
            numValueOf = Integer.valueOf(c463460HzhLIZ.LIZ());
        }
        c463640Hzz2.onSysSuggestionRequestEvent(false, Intrinsics.stringPlus("response is null or code is not 200 ", numValueOf), null);
        if (c463460HzhLIZ != null) {
            return new C0I0L();
        }
        return null;
    }

    public final synchronized void LJ(boolean z) {
        long j;
        if (!ToolUtils.LJJIFFI(C463110Hz8.LIZIZ())) {
            C463080Hz5.LIZ("SysSuggestionRequestServiceImpl", "[requestDonationData]cur is not main process,do nothing");
            return;
        }
        C463080Hz5.LIZ("SysSuggestionRequestServiceImpl", Intrinsics.stringPlus("[requestDonationData]start requestDonationData,forceRequest is ", Boolean.valueOf(z)));
        SettingsServiceImpl settingsServiceImpl = SettingsServiceImpl.LIZ;
        LocalSettings localSettingsLIZ = settingsServiceImpl.LIZ();
        OnlineSettings onlineSettingsLIZIZ = settingsServiceImpl.LIZIZ();
        if (!onlineSettingsLIZIZ.LJZI().LIZJ()) {
            C463080Hz5.LIZ("SysSuggestionRequestServiceImpl", "[requestDonationData]not request because settings of enableSysSuggestion is false");
            return;
        }
        if (!onlineSettingsLIZIZ.LJZI().LIZLLL() && TextUtils.isEmpty(C463450Hzg.LIZ())) {
            C463080Hz5.LIZ("SysSuggestionRequestServiceImpl", "[requestDonationData]not request because user not login and enableSysSuggestionForNotLoggedUser is false");
            return;
        }
        boolean zIsBackGround = ActivityLifecycleObserver.getIns().isBackGround();
        long jLJJJIL = localSettingsLIZ.LJJJIL();
        long jLJJL = localSettingsLIZ.LJJL();
        if (onlineSettingsLIZIZ.LJZI().LJI()) {
            if (zIsBackGround && jLJJJIL > jLJJL) {
                j = jLJJJIL;
            }
            j = jLJJL;
        } else if (jLJJJIL > jLJJL) {
            j = jLJJJIL;
        } else {
            j = jLJJL;
        }
        long jLLJI = localSettingsLIZ.LLJI() * 1000;
        long jCurrentTimeMillis = System.currentTimeMillis();
        long j2 = j + jLLJI;
        if (!z && jCurrentTimeMillis < j2) {
            long j3 = j2 - jCurrentTimeMillis;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("[requestDonationData]not request because frequency, currentTime:");
            sb.append(jCurrentTimeMillis);
            sb.append(", inBackGround is ");
            sb.append(zIsBackGround);
            sb.append(" lastBackgroundDonationRequestTime is ");
            sb.append(jLJJJIL);
            sb.append(" lastForegroundDonationRequestTime is ");
            sb.append(jLJJL);
            sb.append(" lastDonationRequestTime:");
            sb.append(j);
            sb.append(", requestInterval:");
            sb.append(jLLJI);
            sb.append(" , nextRequestInterval:");
            sb.append(j3);
            C463080Hz5.LIZ("SysSuggestionRequestServiceImpl", StringBuilderCache.release(sb));
            C440780HAb.LIZIZ().LIZJ(new ARunnableS147S0000000_10(2), j3 + 1000);
            return;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("suggestion_version", "2");
        linkedHashMap.put("donation_timing", "main_launch");
        linkedHashMap.putAll(C463100Hz7.LIZ.LIZ());
        String finalUrl = ToolUtils.LIZJ(C455970Hnc.LIZ("/cloudpush/request_sys_suggestion_donation"), linkedHashMap);
        C463080Hz5.LIZ("SysSuggestionRequestServiceImpl", "[requestDonationData]start request donation");
        try {
            C455940HnZ c455940HnZLIZLLL = C463110Hz8.LIZLLL();
            Intrinsics.checkNotNullExpressionValue(finalUrl, "finalUrl");
            String strLIZJ = c455940HnZLIZLLL.LIZJ(finalUrl, MapsKt__MapsKt.emptyMap(), null);
            if (TextUtils.isEmpty(strLIZJ)) {
                LIZJ(jLLJI, "response is empty");
                return;
            }
            JSONObject jSONObject = new JSONObject(strLIZJ);
            int iOptInt = jSONObject.optInt("code");
            String strOptString = jSONObject.optString("message");
            int iOptInt2 = jSONObject.optInt("next_interval", -1);
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("[requestDonationData]response code:");
            sb2.append(iOptInt);
            sb2.append(" resultMsg:");
            sb2.append((Object) strOptString);
            sb2.append(" requestIntervalInSecond:");
            sb2.append(iOptInt2);
            C463080Hz5.LIZ("SysSuggestionRequestServiceImpl", StringBuilderCache.release(sb2));
            if (iOptInt2 > 0) {
                localSettingsLIZ.LJI(iOptInt2);
                if (zIsBackGround) {
                    localSettingsLIZ.LJLJLLL(System.currentTimeMillis());
                } else {
                    localSettingsLIZ.LLLLLL(System.currentTimeMillis());
                }
                if (iOptInt == 0) {
                    JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("data");
                    if (jSONArrayOptJSONArray != null) {
                        C463080Hz5.LIZ("SysSuggestionRequestServiceImpl", Intrinsics.stringPlus("[requestDonationData]success request donation,start donate,data size is ", Integer.valueOf(jSONArrayOptJSONArray.length())));
                        C463210HzI c463210HzI = C463110Hz8.LIZIZ;
                        Intrinsics.checkNotNull(c463210HzI);
                        if (c463210HzI.LIZJ) {
                            C463080Hz5.LIZ("SysSuggestionRequestServiceImpl", Intrinsics.stringPlus("[requestDonationData]sys suggestion donation data:", jSONArrayOptJSONArray));
                        }
                        C463640Hzz.a.onSysSuggestionRequestEvent(true, "success", null);
                        SysSuggestionChannelManagerServiceImpl.LIZ.LIZ(jSONArrayOptJSONArray);
                        StringBuilder sb3 = StringBuilderCache.get();
                        sb3.append("[requestDonationData]post  requestDonationData task delay  ");
                        sb3.append(iOptInt2);
                        sb3.append(" second");
                        C463080Hz5.LIZ("SysSuggestionRequestServiceImpl", StringBuilderCache.release(sb3));
                        C440780HAb.LIZIZ().LIZJ(new ARunnableS147S0000000_10(3), iOptInt2 * 1000);
                    } else {
                        LIZJ(jLLJI, "request donation failed because response data is null");
                        C440780HAb.LIZIZ().LIZJ(new ARunnableS147S0000000_10(4), iOptInt2 * 1000);
                    }
                } else {
                    StringBuilder sb4 = StringBuilderCache.get();
                    sb4.append("request donation failed because response code is not success,code is ");
                    sb4.append(iOptInt);
                    sb4.append(" msg is ");
                    sb4.append((Object) strOptString);
                    LIZJ(jLLJI, StringBuilderCache.release(sb4));
                    C440780HAb.LIZIZ().LIZJ(new ARunnableS147S0000000_10(5), iOptInt2 * 1000);
                }
            } else {
                localSettingsLIZ.LJI(onlineSettingsLIZIZ.LJ());
                LIZJ(jLLJI, Intrinsics.stringPlus("request donation failed because response is invalid,response is ", strLIZJ));
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.us.eng1.sys6.sug.se.im.sys9", "tridond", "java/lang/Throwable", ProfileManager.VERSION);
            if (th instanceof CommonHttpException) {
                StringBuilder sb5 = StringBuilderCache.get();
                sb5.append("network request exception:");
                sb5.append(th.getResponseCode());
                sb5.append('-');
                sb5.append((Object) th.getLocalizedMessage());
                LIZJ(jLLJI, StringBuilderCache.release(sb5));
                return;
            }
            LIZJ(jLLJI, Intrinsics.stringPlus("network request exception:", th.getLocalizedMessage()));
        }
    }

    public static void LIZJ(long j, String str) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("[onRequestFailed]reason:");
        sb.append(str);
        sb.append(" retryInterval:");
        sb.append(j);
        C463080Hz5.LIZIZ("SysSuggestionRequestServiceImpl", StringBuilderCache.release(sb));
        C463640Hzz.a.onSysSuggestionRequestEvent(false, str, null);
        if (j > 0) {
            C440780HAb.LIZIZ().LIZJ(new ARunnableS147S0000000_10(1), j);
        }
    }
}
