package X;

import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.feature.ab.OneSmartDataTrackConfig;
import com.ss.android.ugc.aweme.feature.api.ISmartDataTrackerService;
import com.ss.android.ugc.aweme.feature.api.SmartDataTrackerService;
import com.ss.android.ugc.aweme.ml.impl.crowd_recognition.SmartCrowdRecognitionConfig;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.ugc.clientai.core.api.SmartInputData;
import com.ss.ugc.clientai.core.api.SmartOutputData;
import com.ss.ugc.clientai.core.api.SmartService;
import com.xiaomi.mipush.sdk.Constants;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import org.json.JSONObject;

/* renamed from: X.12yu, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes36.dex */
public final class C19974912yu extends SmartService implements InterfaceC19936012sd, InterfaceC19961812wn {
    public static final /* synthetic */ int p = 0;
    public boolean e;
    public SmartCrowdRecognitionConfig f;
    public SmartService g;
    public long h;
    public int i;
    public long j;
    public int k;
    public long l;

    /* renamed from: m, reason: collision with root package name */
    public JSONObject f4028m;
    public ScheduledFuture<?> n;
    public final RunnableC19975112yw o;

    @Override // X.InterfaceC19961812wn
    public final boolean LIZ(C131V monitorData, C19948512ue realExtData) {
        Intrinsics.checkNotNullParameter(monitorData, "monitorData");
        Intrinsics.checkNotNullParameter(realExtData, "realExtData");
        return false;
    }

    @Override // com.ss.ugc.clientai.core.api.SmartService
    public final SmartOutputData LJII() {
        SmartService smartService = this.g;
        if (smartService != null) {
            return smartService.LJII();
        }
        return null;
    }

    @Override // com.ss.ugc.clientai.core.api.SmartService
    public final boolean enable() {
        SmartService smartService = this.g;
        if (smartService != null) {
            return smartService.enable();
        }
        return false;
    }

    /* JADX WARN: Type inference failed for: r0v3, types: [X.12yw] */
    public C19974912yu() {
        super("smart_crowd_recognition_service");
        this.h = Constants.ASSEMBLE_PUSH_NETWORK_INTERVAL;
        this.j = 500L;
        this.o = new Runnable() { // from class: X.12yw
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                this.a.LJIILJJIL();
            }
        };
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v0, types: [T, com.ss.ugc.clientai.core.api.SmartInputData] */
    public final void LJIILJJIL() {
        final Ref.ObjectRef objectRef = new Ref.ObjectRef();
        objectRef.element = new SmartInputData(0, 1, null);
        final long jCurrentTimeMillis = System.currentTimeMillis();
        if (this.f4028m != null) {
            Map<String, Object> mapImportantMap = ((SmartInputData) objectRef.element).importantMap();
            mapImportantMap.put("accelerometer_values", C199930134j.LIZ("accelerometer", this.f4028m));
            mapImportantMap.put("gyroscope_values", C199930134j.LIZ("gyroscope", this.f4028m));
            mapImportantMap.put("linear_acceleration_values", C199930134j.LIZ("linear_acceleration", this.f4028m));
        }
        SmartService smartService = this.g;
        if (smartService != null) {
            smartService.LJIIJJI(this.j, (SmartInputData) objectRef.element, new SmartService.Callback() { // from class: X.12yt
                @Override // com.ss.ugc.clientai.core.api.SmartService.Callback
                public final void onSmartResult(SmartOutputData smartOutputData) {
                    int errorCode;
                    boolean zSuccess;
                    String label;
                    OneSmartDataTrackConfig track;
                    long jCurrentTimeMillis2 = System.currentTimeMillis() - jCurrentTimeMillis;
                    if (smartOutputData != null) {
                        errorCode = smartOutputData.getErrorCode();
                        zSuccess = smartOutputData.success();
                    } else {
                        errorCode = -4;
                        zSuccess = false;
                    }
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("runAsync duration:");
                    sb.append(jCurrentTimeMillis2);
                    sb.append(", errCode:");
                    sb.append(errorCode);
                    sb.append(", success:");
                    sb.append(zSuccess);
                    sb.append(", label:");
                    if (smartOutputData != null) {
                        label = smartOutputData.getLabel();
                    } else {
                        label = null;
                    }
                    sb.append(label);
                    StringBuilderCache.release(sb);
                    this.LJIIIIZZ(smartOutputData);
                    SmartCrowdRecognitionConfig smartCrowdRecognitionConfig = this.f;
                    if (smartCrowdRecognitionConfig != null && (track = smartCrowdRecognitionConfig.getTrack()) != null) {
                        Ref.ObjectRef<SmartInputData> objectRef2 = objectRef;
                        C199864131v c199864131v = SmartDataTrackerService.Companion;
                        c199864131v.getClass();
                        ISmartDataTrackerService iSmartDataTrackerService = C131S.LIZ;
                        if (iSmartDataTrackerService.enable(track.getScene())) {
                            c199864131v.getClass();
                            iSmartDataTrackerService.onSceneRealCheckAndReport(track.getScene(), objectRef2.element);
                        }
                    }
                }
            });
        }
    }

    @Override // X.InterfaceC19936012sd
    public void onSmartCommonEvent(String event, C19948512ue c19948512ue) {
        List<String> triggerEventType;
        SmartCrowdRecognitionConfig smartCrowdRecognitionConfig;
        int i;
        Intrinsics.checkNotNullParameter(event, "event");
        if (Intrinsics.areEqual(event, "play_first_frame")) {
            SmartCrowdRecognitionConfig smartCrowdRecognitionConfig2 = this.f;
            if (smartCrowdRecognitionConfig2 != null && (triggerEventType = smartCrowdRecognitionConfig2.getTriggerEventType()) != null && c19948512ue != null && c19948512ue.LJIIIZ("enterType") != null) {
                if (CollectionsKt___CollectionsKt.contains(triggerEventType, c19948512ue.LJIIIZ("enterType")) || triggerEventType.contains("all")) {
                    C199875132g.LJFF(C19947612uV.LIZ(c19948512ue), c19948512ue.LJIIIZ("enterType"));
                    if (enable() && (smartCrowdRecognitionConfig = this.f) != null) {
                        int i2 = smartCrowdRecognitionConfig.skipCount;
                        if (i2 > 0 && (i = this.k) < i2) {
                            this.k = i + 1;
                            return;
                        }
                        if (smartCrowdRecognitionConfig.runTimeGap > 0) {
                            long jCurrentTimeMillis = System.currentTimeMillis();
                            if (jCurrentTimeMillis - this.l < smartCrowdRecognitionConfig.runTimeGap) {
                                return;
                            } else {
                                this.l = jCurrentTimeMillis;
                            }
                        }
                        LJIILJJIL();
                        return;
                    }
                    return;
                }
                return;
            }
            return;
        }
        if (!Intrinsics.areEqual(event, "app_background")) {
            return;
        }
        if (AppMonitor.INSTANCE.isAppBackground()) {
            ScheduledFuture<?> scheduledFuture = this.n;
            if (scheduledFuture == null) {
                return;
            }
            scheduledFuture.cancel(false);
            return;
        }
        if (this.i != 0) {
            return;
        }
        this.n = C20010613Bd.LIZ().scheduleWithFixedDelay(this.o, this.j, this.h, TimeUnit.MILLISECONDS);
    }
}
