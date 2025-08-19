package X;

import X.C1260090imq;
import X.C1260100imr;
import Y.ACallableS414S0100000_27;
import Y.AConsumerS114S0100000_27;
import android.os.SystemClock;
import bolts.Continuation;
import bolts.Task;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.feeback.IFeedbackUploadApi;
import com.ss.android.ugc.aweme.lego.experiment.PageSessionHandleDelay;
import com.tt.miniapp.audio.background.BgAudioManagerClient;
import io.reactivex.schedulers.Schedulers;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.ALambdaS21S1100100_27;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Charsets;
import org.json.JSONObject;

/* renamed from: X.0imq, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1260090imq {
    public static volatile String LIZ = "";
    public static volatile long LIZIZ = -1;

    public static void LIZ(String str, byte[] bArr) {
        if (str != null && str.length() != 0 && bArr.length != 0) {
            try {
                final String strOptString = new JSONObject(new String(bArr, Charsets.UTF_8)).optString("kefu_ticket_id_signed");
                if (strOptString != null && strOptString.length() != 0 && !Intrinsics.areEqual(LIZ, strOptString)) {
                    LIZ = strOptString;
                    TrackerAttributionWrapper.mobClickHelperOnEventV3("kefu_feedback_upload_log_command", (Map<String, String>) MapsKt__MapsKt.mapOf(TuplesKt.to("ticket", strOptString), TuplesKt.to("action_type", "receive_cmd")), "com.ss.android.ugc.aweme.feeback.FeedbackUploadHelper", "com.ss.android.ugc.aweme.feeback.FeedbackUploadHelper", "mobReceiveCmdEvent", "(Ljava/lang/String;)V", "0");
                    final long jElapsedRealtime = SystemClock.elapsedRealtime();
                    Task.callInBackground(new ACallableS414S0100000_27(new Function1<JSONObject, Unit>() { // from class: com.ss.android.ugc.aweme.feeback.FeedbackUploadHelper$doHandleFeedbackSyncData$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(1);
                        }

                        @Override // kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ Unit invoke(JSONObject jSONObject) {
                            JSONObject jsonResult = jSONObject;
                            Intrinsics.checkNotNullParameter(jsonResult, "jsonResult");
                            IFeedbackUploadApi.LIZ.getClass();
                            IFeedbackUploadApi value = IFeedbackUploadApi.Companion.LIZIZ.getValue();
                            Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
                            value.reportUploadResult(new C1260100imr(strOptString, null, Boolean.TRUE, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jsonResult))).subscribeOn(Schedulers.io()).subscribe(new AConsumerS114S0100000_27((Function1) new ALambdaS21S1100100_27(jsonResult, jElapsedRealtime, strOptString, 0), 41), new AConsumerS114S0100000_27((Function1) new ALambdaS21S1100100_27(jsonResult, jElapsedRealtime, strOptString, 1), 41));
                            return Unit.INSTANCE;
                        }
                    }, 10));
                    long jCurrentTimeMillis = System.currentTimeMillis();
                    if (LIZIZ > 0 && jCurrentTimeMillis - LIZIZ < PageSessionHandleDelay.DEFAULT) {
                        return;
                    }
                    LIZIZ = jCurrentTimeMillis;
                    final long jElapsedRealtime2 = SystemClock.elapsedRealtime();
                    final Function2<Boolean, Object, Unit> function2 = new Function2<Boolean, Object, Unit>() { // from class: com.ss.android.ugc.aweme.feeback.FeedbackUploadHelper$doHandleFeedbackSyncData$2
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(2);
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Unit invoke(Boolean bool, Object obj) {
                            String strOptString2;
                            boolean zBooleanValue = bool.booleanValue();
                            LinkedHashMap linkedHashMap = new LinkedHashMap();
                            boolean z = obj instanceof JSONObject;
                            if (z) {
                                JSONObject jSONObject = (JSONObject) obj;
                                if (jSONObject.has("zip_cost")) {
                                    linkedHashMap.put("zip_cost", jSONObject.optString("zip_cost"));
                                }
                                if (jSONObject.has("upload_cost")) {
                                    linkedHashMap.put("upload_cost", jSONObject.optString("upload_cost"));
                                }
                            }
                            if (zBooleanValue) {
                                IFeedbackUploadApi.LIZ.getClass();
                                IFeedbackUploadApi value = IFeedbackUploadApi.Companion.LIZIZ.getValue();
                                Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
                                value.reportUploadResult(new C1260100imr(strOptString, Boolean.TRUE, null, null)).subscribeOn(Schedulers.io()).subscribe(new AConsumerS114S0100000_27((Function1) new ALambdaS21S1100100_27(jElapsedRealtime2, (long) strOptString, (String) linkedHashMap, (Map<String, String>) 2), 41), new AConsumerS114S0100000_27((Function1) new ALambdaS21S1100100_27(jElapsedRealtime2, (long) strOptString, (String) linkedHashMap, (Map<String, String>) 3), 41));
                            } else {
                                if (obj instanceof Exception) {
                                    strOptString2 = BgAudioManagerClient.API_CALLBACK_EXCEPTION;
                                } else if (z) {
                                    strOptString2 = ((JSONObject) obj).optString("code", "no_code");
                                } else if (obj instanceof String) {
                                    strOptString2 = (String) obj;
                                } else {
                                    strOptString2 = "unknown";
                                }
                                long jElapsedRealtime3 = SystemClock.elapsedRealtime() - jElapsedRealtime2;
                                String str2 = strOptString;
                                Intrinsics.checkNotNull(strOptString2);
                                C1260090imq.LIZIZ(0, jElapsedRealtime3, str2, strOptString2, linkedHashMap, false);
                            }
                            return Unit.INSTANCE;
                        }
                    };
                    if (ALog.isInitSuccess()) {
                        C664002bj.LJ(function2);
                    } else {
                        Task.delay(5000L).continueWith(new Continuation() { // from class: X.02ds
                            @Override // bolts.Continuation
                            public final Object then(Task task) {
                                ArrayList<String> arrayList = C664002bj.LIZ;
                                C664002bj.LJ(function2);
                                return Unit.INSTANCE;
                            }
                        });
                    }
                }
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.fee24.fee26", "dohfeesyd", "java/lang/Throwable", ProfileManager.VERSION);
            }
        }
    }

    public static void LIZJ(int i, long j, String str, String str2) {
        Pair[] pairArr = new Pair[5];
        pairArr[0] = TuplesKt.to("ticket", str);
        pairArr[1] = TuplesKt.to("action_type", "upload_config");
        pairArr[2] = TuplesKt.to("status", String.valueOf(i));
        if (str2 == null) {
            str2 = "";
        }
        pairArr[3] = TuplesKt.to("abclone", str2);
        pairArr[4] = TuplesKt.to("cost", String.valueOf(j));
        TrackerAttributionWrapper.mobClickHelperOnEventV3("kefu_feedback_upload_log_command", (Map<String, String>) MapsKt__MapsKt.mutableMapOf(pairArr), "com.ss.android.ugc.aweme.feeback.FeedbackUploadHelper", "com.ss.android.ugc.aweme.feeback.FeedbackUploadHelper", "mobUploadConfigEvent", "(Ljava/lang/String;ILjava/lang/String;J)V", "0");
    }

    public static void LIZIZ(int i, long j, String str, String str2, Map map, boolean z) {
        String str3;
        Pair[] pairArr = new Pair[6];
        pairArr[0] = TuplesKt.to("ticket", str);
        pairArr[1] = TuplesKt.to("action_type", "upload_alog");
        pairArr[2] = TuplesKt.to("status", String.valueOf(i));
        if (z) {
            str3 = ProfileManager.VERSION;
        } else {
            str3 = "0";
        }
        pairArr[3] = TuplesKt.to("uploaded", str3);
        pairArr[4] = TuplesKt.to("upload_code", str2);
        pairArr[5] = TuplesKt.to("cost", String.valueOf(j));
        Map mapMutableMapOf = MapsKt__MapsKt.mutableMapOf(pairArr);
        for (Map.Entry entry : map.entrySet()) {
            mapMutableMapOf.put(entry.getKey(), entry.getValue());
        }
        TrackerAttributionWrapper.mobClickHelperOnEventV3("kefu_feedback_upload_log_command", (Map<String, String>) mapMutableMapOf, "com.ss.android.ugc.aweme.feeback.FeedbackUploadHelper", "com.ss.android.ugc.aweme.feeback.FeedbackUploadHelper", "mobUploadALogEvent", "(Ljava/lang/String;IZLjava/lang/String;JLjava/util/Map;)V", "0");
    }
}
