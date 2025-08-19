package X;

import Y.ACallableS412S0100000_25;
import android.os.Bundle;
import bolts.Task;
import com.bytedance.android.ug.legacy.desktopactivitytask.incentivetask.IncentiveWidgetServiceImpl;
import com.bytedance.android.ug.legacy.undertake_frame.UGUndertakeBizServerDataFetcher;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.retrofit2.Call;
import com.bytedance.retrofit2.Callback;
import com.bytedance.retrofit2.SsResponse;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.task.core.model.UGUndertakeBizInitDataListResponse;
import com.ss.android.ugc.aweme.utils.GsonUtil;
import com.ss.android.ugc.campaign.UGCaptionHelper;
import com.ss.android.ugc.campaign.coin.task.service.CoinShareManagerServiceImpl;
import com.ss.android.ugc.quota.BDNetworkTagContextProviderAdapter;
import com.ss.android.ugc.quota.BDNetworkTagManager;
import com.ss.aweme.paas.AwemePaasTargetUtilsKt;
import com.ss.aweme.paas.CallScope;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentLinkedDeque;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;
import org.greenrobot.eventbus.Subscribe;

/* renamed from: X.0eqX, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1108620eqX {
    public static final C1108620eqX LIZ = new C1108620eqX();
    public static final AtomicBoolean LIZIZ = new AtomicBoolean(false);
    public static final Keva LIZJ;
    public static final ConcurrentLinkedDeque<InterfaceC1108690eqe> LIZLLL;

    static {
        Keva repo = Keva.getRepo("ug_undertake_frame_data_repo");
        Intrinsics.checkNotNullExpressionValue(repo, "getRepo(...)");
        LIZJ = repo;
        LIZLLL = new ConcurrentLinkedDeque<>();
    }

    public static UGUndertakeBizInitDataListResponse LIZ() {
        try {
            return (UGUndertakeBizInitDataListResponse) GsonUtil.fromJson(LIZJ.getString("ug_undertake_business_data", "{}"), UGUndertakeBizInitDataListResponse.class);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.ug.leg.und1.ugu", "getBizData$ug_legacy_release", "java/lang/Throwable", ProfileManager.VERSION);
            return null;
        }
    }

    public static void LIZLLL() {
        try {
            if (SettingsManager.getInstance().getBooleanValue("everytime_cold_start_request_undertaking", true)) {
                LIZJ();
                return;
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.ug.leg.ex.eve30", "isrewhcol3st", "java/lang/Exception", ProfileManager.VERSION);
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        Keva keva = LIZJ;
        long j = keva.getLong("ug_undertake_first_launch_time", 0L);
        if (j <= 0) {
            keva.storeLong("ug_undertake_first_launch_time", jCurrentTimeMillis);
            j = jCurrentTimeMillis;
        }
        long j2 = keva.getLong("ug_undertake_next_data_fetch_time", 0L);
        if (jCurrentTimeMillis - j <= 86400000 || jCurrentTimeMillis >= j2) {
            LIZJ();
            keva.storeLong("ug_undertake_next_data_fetch_time", jCurrentTimeMillis + 86400000);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v24, types: [T, java.lang.Boolean] */
    public static void LIZJ() {
        Integer numValueOf;
        Integer num;
        CrashlyticsWrapper.log(4, "UGUndertakeFrame", "startDataFetch() called");
        CallScope callScope = new CallScope();
        AwemePaasTargetUtilsKt.getCurrentAppTarget();
        AwemePaasTargetUtilsKt.getCurrentAppTarget();
        if (!callScope.getHasMatched()) {
            callScope.getCallResult().value = Boolean.FALSE;
        }
        if (((Boolean) callScope.getCallResult().value).booleanValue() && !ABManager.getInstance().getBooleanValue(true, "is_undertake_active", 31744, false)) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("is lite or hot, experiment is ");
            sb.append(ABManager.getInstance().getBooleanValue(true, "is_undertake_active", 31744, false));
            CrashlyticsWrapper.log(4, "UGUndertakeFrame", StringBuilderCache.release(sb));
            return;
        }
        TrackerAttributionWrapper.mobClickHelperOnEventV3("undertake_frame_event", (Map<String, String>) MapsKt__MapsKt.mapOf(TuplesKt.to("event_type", "data_fetch_start"), TuplesKt.to("msg", "")), "com.bytedance.android.ug.legacy.undertake_frame.UndertakeFrameReporter", "com.bytedance.android.ug.legacy.undertake_frame.UndertakeFrameReporter", "dataFetchStart", "()V", "0");
        Map<String, C1104770ekK> map = UGUndertakeBizServerDataFetcher.LIZ;
        Callback<UGUndertakeBizInitDataListResponse> callback = new Callback<UGUndertakeBizInitDataListResponse>() { // from class: X.0eqZ
            @Override // com.bytedance.retrofit2.Callback
            public final void onFailure(Call<UGUndertakeBizInitDataListResponse> call, Throwable t2) {
                Intrinsics.checkNotNullParameter(call, "call");
                Intrinsics.checkNotNullParameter(t2, "t");
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("onFailure() called with: call = ");
                sb2.append(call);
                sb2.append(", message： ");
                sb2.append(t2.getMessage());
                CrashlyticsWrapper.log("UGUndertakeFrame", StringBuilderCache.release(sb2));
                String message = t2.getMessage();
                if (message == null) {
                    message = "request fail";
                }
                C1108660eqb.LIZIZ(-10001, message);
            }

            @Override // com.bytedance.retrofit2.Callback
            public final void onResponse(Call<UGUndertakeBizInitDataListResponse> call, SsResponse<UGUndertakeBizInitDataListResponse> response) {
                C0XV2 c0xv2LIZ;
                Intrinsics.checkNotNullParameter(call, "call");
                Intrinsics.checkNotNullParameter(response, "response");
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("onResponse() called with: call = ");
                sb2.append(call);
                sb2.append(", response = ");
                sb2.append(response.body());
                CrashlyticsWrapper.log(4, "UGUndertakeFrame", StringBuilderCache.release(sb2));
                if (response.isSuccessful()) {
                    C1108660eqb.LIZIZ(0, "");
                    UGUndertakeBizInitDataListResponse uGUndertakeBizInitDataListResponseBody = response.body();
                    C1108620eqX c1108620eqX = C1108620eqX.LIZ;
                    Intrinsics.checkNotNull(uGUndertakeBizInitDataListResponseBody);
                    String value = uGUndertakeBizInitDataListResponseBody.toJson();
                    Intrinsics.checkNotNullParameter(value, "value");
                    C1108620eqX.LIZJ.storeString("ug_undertake_business_data", value);
                    Task.callInBackground(new ACallableS412S0100000_25(response.body().LJJLIIIJLJLI(), 2));
                    ALog.d("UGUndertakeFrame", "onUndertakeBizInitResponse");
                    List<C1104770ekK> listLJJLIIIJLJLI = uGUndertakeBizInitDataListResponseBody.LJJLIIIJLJLI();
                    if (listLJJLIIIJLJLI != null) {
                        for (C1104770ekK c1104770ekK : listLJJLIIIJLJLI) {
                            if (Intrinsics.areEqual(c1104770ekK.LIZ(), "ug_caption")) {
                                try {
                                    UGCaptionHelper uGCaptionHelper = UGCaptionHelper.LIZ;
                                    C1104750ekI c1104750ekILIZJ = c1104770ekK.LIZJ();
                                    if (c1104750ekILIZJ != null) {
                                        c0xv2LIZ = c1104750ekILIZJ.LIZ();
                                    } else {
                                        c0xv2LIZ = null;
                                    }
                                    uGCaptionHelper.getClass();
                                    UGCaptionHelper.LIZIZ(c0xv2LIZ);
                                } catch (Exception e) {
                                    CatcherTrace.reportThrowable(e, "c.b.a.ug.leg.und1.ugu", "oundbizinres1", "java/lang/Exception", ProfileManager.VERSION);
                                    ALog.d("UGUndertakeFrame", "onUndertakeBizInitResponse error:" + e.getMessage());
                                }
                            }
                        }
                    }
                    Iterator<InterfaceC1108690eqe> it = C1108620eqX.LIZLLL.iterator();
                    while (it.hasNext()) {
                        it.next().LIZ(uGUndertakeBizInitDataListResponseBody);
                    }
                    return;
                }
                C1108660eqb.LIZIZ(response.code(), "response fail");
            }
        };
        int iLJIIIZ = C0HK6.LJIIIZ();
        C1104490ejs c1104490ejsLJJIIZ = CoinShareManagerServiceImpl.LJJIJLIJ().LJJIIZ();
        String str = (String) BDNetworkTagManager.getInstance().buildBDNetworkTag(new BDNetworkTagContextProviderAdapter() { // from class: com.bytedance.android.ug.legacy.undertake_frame.UGUndertakeBizServerDataFetcher$requestInitUndertakeBizList$provider$1
            @Override // com.ss.android.ugc.quota.BDNetworkTagContextProviderAdapter, com.ss.android.ugc.quota.IBDNetworkTagContextProvider
            public final int triggerType() {
                return 0;
            }
        }).second;
        String strLJ = IncentiveWidgetServiceImpl.LJFF().LJ();
        UGUndertakeBizServerDataFetcher.API api = UGUndertakeBizServerDataFetcher.LIZIZ;
        if (api != null) {
            Intrinsics.checkNotNull(str);
            String str2 = null;
            if (c1104490ejsLJJIIZ != null) {
                str2 = c1104490ejsLJJIIZ.LIZ;
                numValueOf = Integer.valueOf(c1104490ejsLJJIIZ.LIZJ);
                num = c1104490ejsLJJIIZ.LIZIZ;
            } else {
                numValueOf = null;
                num = null;
            }
            Call<UGUndertakeBizInitDataListResponse> callRequestUndertakeBizList = api.requestUndertakeBizList(str, iLJIIIZ, str2, numValueOf, num, strLJ);
            if (callRequestUndertakeBizList != null) {
                callRequestUndertakeBizList.enqueue(callback);
            }
        }
    }

    @Subscribe
    public final void onReceiveFetchDataEvent(C1105070eko event) {
        Intrinsics.checkNotNullParameter(event, "event");
        LIZLLL();
    }

    public static void LIZIZ(Bundle data) {
        C1108610eqW c1108610eqWLIZJ;
        Intrinsics.checkNotNullParameter(data, "data");
        boolean z = LIZIZ.get();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onUserLogin() called with: data = ");
        sb.append(data);
        sb.append(", launched = ");
        sb.append(z);
        CrashlyticsWrapper.log(4, "UGUndertakeFrame", StringBuilderCache.release(sb));
        if (z) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("onUserLogin() called with: data = ");
            sb2.append(data);
            sb2.append(", listened = ");
            AtomicBoolean atomicBoolean = C1108630eqY.LIZ;
            sb2.append(atomicBoolean.get());
            CrashlyticsWrapper.log(4, "UgUndertakeTrigListener", StringBuilderCache.release(sb2));
            if (atomicBoolean.get()) {
                ConcurrentHashMap concurrentHashMap = (ConcurrentHashMap) UGUndertakeBizServerDataFetcher.LIZ();
                if (!concurrentHashMap.isEmpty()) {
                    ArrayList arrayList = new ArrayList();
                    for (C1104770ekK c1104770ekK : concurrentHashMap.values()) {
                        C1108600eqV c1108600eqVLIZLLL = c1104770ekK.LIZLLL();
                        if (c1108600eqVLIZLLL != null && (c1108610eqWLIZJ = c1108600eqVLIZLLL.LIZJ()) != null && Intrinsics.areEqual(c1108610eqWLIZJ.LIZ(), data.getString("themeId")) && C1108630eqY.LIZ(c1104770ekK)) {
                            arrayList.add(c1104770ekK);
                        }
                    }
                    C1108630eqY.LIZIZ(arrayList);
                }
            }
        }
    }
}
