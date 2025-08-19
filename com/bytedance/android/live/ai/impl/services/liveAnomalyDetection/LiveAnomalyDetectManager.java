package com.bytedance.android.live.ai.impl.services.liveAnomalyDetection;

import X.C04YG;
import X.C1637570sbg;
import X.C274780Aj3;
import X.C279740Ar3;
import X.C911390ZiQ;
import X.C911560Zih;
import X.C912200Zjj;
import X.C941030aUE;
import X.C945080aal;
import X.InterfaceC1162204Zt;
import X.InterfaceC911610Zim;
import X.InterfaceC912220Zjl;
import X.RunnableC911360ZiN;
import android.os.Looper;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.android.live.ai.api.InferResponse;
import com.bytedance.android.live.ai.api.engine.AlgorithmPackageInfo;
import com.bytedance.android.live.ai.config.LiveDetectionConfig;
import com.bytedance.android.live.ai.impl.services.liveAnomalyDetection.LiveAnomalyDetectManager;
import com.bytedance.android.live.core.utils.rxutils.RxUtil;
import com.bytedance.android.live.network.LiveClient;
import com.bytedance.android.livesdk.chatroom.RoomContext;
import com.bytedance.android.livesdk.log.MiddlewareLiveLogger;
import com.bytedance.android.livesdkapi.depend.model.live.LiveMode;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.concurrent.TTExecutors;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.ttm.player.MediaPlayer;
import io.reactivex.Observable;
import io.reactivex.disposables.Disposable;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.concurrent.ScheduledFuture;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.AFLambdaS320S0000000_22;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes16.dex */
public final class LiveAnomalyDetectManager implements InterfaceC911610Zim, InterfaceC912220Zjl {
    public static ScheduledFuture<?> c;
    public static long f;
    public static Disposable h;
    public static final LiveAnomalyDetectManager a = new LiveAnomalyDetectManager();
    public static final Lazy b = LazyKt__LazyJVMKt.lazy(AFLambdaS320S0000000_22.get$arr$(146));
    public static final Lazy d = LazyKt__LazyJVMKt.lazy(AFLambdaS320S0000000_22.get$arr$(148));
    public static final String e = "live_custom_display_chat_message";
    public static final Map<String, String> g = new LinkedHashMap();
    public static final Lazy i = LazyKt__LazyJVMKt.lazy(AFLambdaS320S0000000_22.get$arr$(MediaPlayer.MEDIA_PLAYER_OPTION_ABR_STREAM_INFO));
    public static final RunnableC911360ZiN j = RunnableC911360ZiN.a;

    @Override // X.InterfaceC911610Zim
    public final void LIZ(InferResponse inferResponse) {
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* loaded from: classes6.dex */
    public static final class ReportType {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ ReportType[] $VALUES;
        public static final ReportType ANOMALY;
        public static final ReportType ERROR;
        public static final ReportType NONE;

        public static EnumEntries<ReportType> getEntries() {
            return $ENTRIES;
        }

        public static ReportType[] values() {
            return (ReportType[]) $VALUES.clone();
        }

        static {
            ReportType reportType = new ReportType("NONE", 0);
            NONE = reportType;
            ReportType reportType2 = new ReportType("ERROR", 1);
            ERROR = reportType2;
            ReportType reportType3 = new ReportType("ANOMALY", 2);
            ANOMALY = reportType3;
            ReportType[] reportTypeArr = {reportType, reportType2, reportType3};
            $VALUES = reportTypeArr;
            $ENTRIES = EnumEntriesKt.enumEntries(reportTypeArr);
        }

        public static ReportType valueOf(String str) {
            return (ReportType) Enum.valueOf(ReportType.class, str);
        }

        public ReportType(String str, int i) {
        }
    }

    @Override // X.InterfaceC912220Zjl
    public final JSONObject onMessage(JSONObject jSONObject) {
        return onMessage("", jSONObject);
    }

    @Override // X.InterfaceC912220Zjl
    public final JSONObject onMessage(String methodName, JSONObject jSONObject) throws JSONException {
        Room value;
        Long lValueOf;
        Integer numValueOf;
        String title;
        Long lValueOf2;
        Long lValueOf3;
        String str;
        LiveMode streamType;
        InterfaceC1162204Zt<Room> room;
        Intrinsics.checkNotNullParameter(methodName, "methodName");
        if (jSONObject == null) {
            return null;
        }
        try {
            JSONObject jSONObject2 = new JSONObject();
            if (Intrinsics.areEqual(jSONObject.optString("action"), "roomInfo")) {
                RoomContext roomContextLIZLLL = C04YG.LIZLLL(RoomContext.R9, null, 0L, 3);
                if (roomContextLIZLLL != null && (room = roomContextLIZLLL.getRoom()) != null) {
                    value = room.getValue();
                } else {
                    value = null;
                }
                if (value != null) {
                    lValueOf = Long.valueOf(value.getId());
                } else {
                    lValueOf = null;
                }
                jSONObject2.putOpt("room_id", lValueOf);
                if (value != null) {
                    numValueOf = Integer.valueOf(value.getStatus());
                } else {
                    numValueOf = null;
                }
                jSONObject2.putOpt("room_status", numValueOf);
                if (value != null) {
                    title = value.getTitle();
                } else {
                    title = null;
                }
                jSONObject2.putOpt("room_title", title);
                if (value != null) {
                    lValueOf2 = Long.valueOf(value.getCreateTime());
                } else {
                    lValueOf2 = null;
                }
                jSONObject2.putOpt("create_time", lValueOf2);
                if (value != null) {
                    lValueOf3 = Long.valueOf(value.getStreamId());
                } else {
                    lValueOf3 = null;
                }
                jSONObject2.putOpt("stream_id", lValueOf3);
                if (value != null && (streamType = value.getStreamType()) != null) {
                    str = streamType.sceneName;
                } else {
                    str = null;
                }
                jSONObject2.putOpt("room_type", str);
                jSONObject2.putOpt("room_user_count", Long.valueOf(f));
            }
            boolean z = C911390ZiQ.LIZ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("onMessage, result: ");
            sb.append(jSONObject2);
            C911390ZiQ.LIZ("LiveAnomalyDetect", StringBuilderCache.release(sb));
            return jSONObject2;
        } catch (Exception e2) {
            CatcherTrace.reportThrowable(e2, "c.b.a.l.ai.im.ser.liveAnomalyDetection.LiveAnomalyDetectManager", "ome", "java/lang/Exception", ProfileManager.VERSION);
            boolean z2 = C911390ZiQ.LIZ;
            C911390ZiQ.LIZIZ("LiveAnomalyDetect", "onMessage exception:");
            return null;
        }
    }

    public final void LIZJ(final JSONObject result, final AlgorithmPackageInfo algorithmPackageInfo, final C912200Zjj c912200Zjj) {
        Intrinsics.checkNotNullParameter(result, "result");
        if (((LiveDetectionConfig) b.getValue()).getEnableSync() && Intrinsics.areEqual(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper(), Looper.myLooper())) {
            TTExecutors.getNormalExecutor().submit(new Runnable() { // from class: X.0Zii
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() throws JSONException {
                    LiveAnomalyDetectManager.a.LIZIZ(result, algorithmPackageInfo, c912200Zjj);
                }
            });
        } else {
            LIZIZ(result, algorithmPackageInfo, c912200Zjj);
        }
    }

    public final void LIZIZ(JSONObject jSONObject, AlgorithmPackageInfo algorithmPackageInfo, C912200Zjj c912200Zjj) throws JSONException {
        Room value;
        String anchorId;
        Long lValueOf;
        String str;
        Object obj;
        ReportType reportType;
        Observable<C941030aUE<Object>> observableAnchorExceptionReportRequest;
        Disposable disposable;
        LiveMode streamType;
        InterfaceC1162204Zt<Room> room;
        int reportLevel = C911560Zih.LIZ.getValue().getReportLevel();
        Disposable disposableSubscribe = null;
        RoomContext roomContextLIZLLL = C04YG.LIZLLL(RoomContext.R9, null, 0L, 3);
        if (roomContextLIZLLL != null && (room = roomContextLIZLLL.getRoom()) != null) {
            value = room.getValue();
        } else {
            value = null;
        }
        Map<String, String> map = g;
        Pair[] pairArr = new Pair[6];
        if (value != null) {
            anchorId = value.getAnchorId();
        } else {
            anchorId = null;
        }
        pairArr[0] = TuplesKt.to("is_anchor", C279740Ar3.LIZIZ(TextUtils.equals(anchorId, (String) d.getValue())));
        if (value != null) {
            lValueOf = Long.valueOf(value.getId());
        } else {
            lValueOf = null;
        }
        pairArr[1] = TuplesKt.to("room_id", String.valueOf(lValueOf));
        if (value != null && (streamType = value.getStreamType()) != null) {
            str = streamType.sceneName;
        } else {
            str = null;
        }
        pairArr[2] = TuplesKt.to("room_type", String.valueOf(str));
        if (algorithmPackageInfo == null || (obj = algorithmPackageInfo.LIZIZ) == null) {
            obj = 0;
        }
        pairArr[3] = TuplesKt.to("detection_package_version", obj.toString());
        pairArr[4] = TuplesKt.to("audience_count", String.valueOf(f));
        pairArr[5] = TuplesKt.to("local_time_ms", String.valueOf(System.currentTimeMillis()));
        map.putAll(MapsKt__MapsKt.mutableMapOf(pairArr));
        if (c912200Zjj != null) {
            map.put("err_code", String.valueOf(c912200Zjj.LIZ));
            map.put("err_msg", String.valueOf(c912200Zjj.LIZJ));
            map.put("success", "0");
            reportType = ReportType.ERROR;
        } else if (jSONObject.optInt("e_level", reportLevel) < reportLevel) {
            map.put("success", ProfileManager.VERSION);
            Iterator<String> itKeys = jSONObject.keys();
            while (itKeys.hasNext()) {
                String next = itKeys.next();
                String string = jSONObject.get(next).toString();
                Map<String, String> map2 = g;
                Intrinsics.checkNotNull(next);
                map2.put(next, string);
            }
            reportType = ReportType.ANOMALY;
        } else {
            reportType = ReportType.NONE;
        }
        boolean z = C911390ZiQ.LIZ;
        C911390ZiQ.LIZ("LiveAnomalyDetect", "handleResult: " + reportType + ", error: " + c912200Zjj + ", result: " + jSONObject);
        if (reportType != ReportType.NONE) {
            MiddlewareLiveLogger middlewareLiveLoggerInst = MiddlewareLiveLogger.inst();
            Map<String, String> map3 = g;
            middlewareLiveLoggerInst.sendLog("livesdk_anomaly_detection", map3, Room.class, C274780Aj3.class);
            if (reportType == ReportType.ANOMALY) {
                for (Map.Entry entry : ((LinkedHashMap) map3).entrySet()) {
                    ((JSONObject) i.getValue()).putOpt((String) entry.getKey(), entry.getValue());
                }
                Lazy lazy = i;
                ((JSONObject) lazy.getValue()).putOpt("local_time_ms", Long.valueOf(System.currentTimeMillis()));
                Disposable disposable2 = h;
                if (disposable2 != null && !disposable2.isDisposed() && (disposable = h) != null) {
                    disposable.dispose();
                }
                LiveAnomalyDetectApi liveAnomalyDetectApi = (LiveAnomalyDetectApi) LiveClient.get().getService(LiveAnomalyDetectApi.class);
                if (liveAnomalyDetectApi != null && (observableAnchorExceptionReportRequest = liveAnomalyDetectApi.anchorExceptionReportRequest(new AnchorAnomalyRequestBody("client_abnormal", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString((JSONObject) lazy.getValue()), System.currentTimeMillis()))) != null) {
                    C1637570sbg c1637570sbg = RxUtil.LIZ;
                    Observable<R> observableCompose = observableAnchorExceptionReportRequest.compose(new C945080aal());
                    if (observableCompose != 0) {
                        disposableSubscribe = observableCompose.subscribe();
                    }
                }
                h = disposableSubscribe;
            }
        }
        ((LinkedHashMap) g).clear();
    }
}
