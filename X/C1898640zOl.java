package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.base.api.BaseResponse;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.ml.video.channel.abtest.MLChannelPlacerRevisitVideoExp;
import com.ss.android.ugc.aweme.ml.video.channel.experiment.CacheSetting;
import com.ss.android.ugc.aweme.ml.video.channel.network.api.MLVideoChannelApi;
import com.ss.android.ugc.aweme.ml.video.channel.network.response.MLChanEntranceStrategyResponse;
import com.ss.android.ugc.aweme.ml.video.channel.utils.MLChannelKevaHelper;
import com.ss.android.ugc.aweme.thread.ThreadPoolHelper;
import java.util.LinkedHashMap;
import java.util.concurrent.Callable;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import kotlin.Result;
import kotlin.ResultKt;

/* renamed from: X.0zOl, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes32.dex */
public final class C1898640zOl {
    public static Boolean LIZ;
    public static Integer LIZIZ = 0;
    public static long LIZJ;

    public static Integer LIZIZ() {
        try {
            LIZ = Boolean.TRUE;
            LIZJ = System.currentTimeMillis();
            MLChanEntranceStrategyResponse mLChanEntranceStrategyResponse = (MLChanEntranceStrategyResponse) ThreadPoolHelper.getIOExecutor().submit(new Callable() { // from class: X.1B3t
                @Override // java.util.concurrent.Callable
                public final Object call() {
                    MLVideoChannelApi.LIZ.getClass();
                    MLVideoChannelApi mLVideoChannelApi = MLVideoChannelApi.Companion.LIZJ;
                    LinkedHashMap linkedHashMap = new LinkedHashMap();
                    if (MLChannelPlacerRevisitVideoExp.LIZ()) {
                        if (MLChannelPlacerRevisitVideoExp.LIZIZ().LIZJ() > 0 && MLChannelPlacerRevisitVideoExp.LIZIZ().LIZIZ() > 0 && MLChannelKevaHelper.LIZIZ() >= MLChannelPlacerRevisitVideoExp.LIZIZ().LIZIZ()) {
                            linkedHashMap.put("no_need_revisit_video", ProfileManager.VERSION);
                        } else {
                            linkedHashMap.put("no_need_revisit_video", "0");
                        }
                    }
                    return mLVideoChannelApi.requestEntranceStrategy(linkedHashMap).execute().body();
                }
            }).get(CacheSetting.LIZ().LIZLLL(), TimeUnit.MILLISECONDS);
            LIZIZ = mLChanEntranceStrategyResponse.LJJLIIIJLJLI();
            Result.m1866constructorimpl(mLChanEntranceStrategyResponse);
            LIZ(mLChanEntranceStrategyResponse);
            return LIZIZ;
        } catch (Throwable th) {
            try {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.ml.vi.cha1.rep.ca.ent66", "re", "java/lang/Throwable", ProfileManager.VERSION);
                Object objCreateFailure = ResultKt.createFailure(th);
                Result.m1866constructorimpl(objCreateFailure);
                LIZ(objCreateFailure);
                LIZ = Boolean.FALSE;
                return null;
            } finally {
                LIZ = Boolean.FALSE;
            }
        }
    }

    public static void LIZ(Object obj) {
        int i;
        Object obj2;
        Integer numValueOf;
        long jCurrentTimeMillis = System.currentTimeMillis() - LIZJ;
        if (Result.m1873isSuccessimpl(obj)) {
            i = 0;
        } else if (Result.m1869exceptionOrNullimpl(obj) instanceof TimeoutException) {
            i = 2;
        } else {
            i = 1;
        }
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("duration", jCurrentTimeMillis);
        eventMapBuilderNewBuilder.appendParam("status", i);
        String str = null;
        if (Result.m1872isFailureimpl(obj)) {
            obj2 = null;
        } else {
            obj2 = obj;
        }
        BaseResponse baseResponse = (BaseResponse) obj2;
        if (baseResponse != null) {
            numValueOf = Integer.valueOf(baseResponse.status_code);
        } else {
            numValueOf = null;
        }
        eventMapBuilderNewBuilder.appendParam("error_code", numValueOf);
        if (Result.m1872isFailureimpl(obj)) {
            obj = null;
        }
        BaseResponse baseResponse2 = (BaseResponse) obj;
        if (baseResponse2 != null) {
            str = baseResponse2.status_msg;
        }
        eventMapBuilderNewBuilder.appendParam("error_desc", str);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("mid_chan_enter_strategy_net_monitor", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.ml.video.channel.repository.cache.EntranceStrategyManager", "com.ss.android.ugc.aweme.ml.video.channel.repository.cache.EntranceStrategyManager", "netEnd", "(Ljava/lang/Object;)V", "0");
    }
}
