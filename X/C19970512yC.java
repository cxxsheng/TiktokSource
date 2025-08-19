package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.ml.impl.BehaviorPredict.SmartBehaviorPredictConfig;
import com.ss.android.ugc.aweme.ml.infra.PortraitFilterConfig;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.setting.CameraPositionSearchWaitTime;
import com.ss.ugc.clientai.core.api.SmartInputData;
import com.ss.ugc.clientai.core.api.SmartOutputData;
import com.ss.ugc.clientai.core.api.SmartService;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.12yC, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes36.dex */
public final class C19970512yC extends SmartService implements InterfaceC19936012sd, InterfaceC19961812wn {
    public static final /* synthetic */ int o = 0;
    public boolean e;
    public SmartBehaviorPredictConfig f;
    public SmartService g;
    public C131T h;
    public int i;
    public boolean j;
    public long k;
    public Object l;

    /* renamed from: m, reason: collision with root package name */
    public long f4024m;
    public C01VS n;

    @Override // com.ss.ugc.clientai.core.api.SmartService
    public final void LJIIIZ() {
        SmartService smartService = this.g;
        if (smartService != null) {
            smartService.LJIIIZ();
        }
    }

    @Override // com.ss.ugc.clientai.core.api.SmartService
    public final SmartOutputData LJII() {
        SmartService smartService;
        if (this.j || (smartService = this.g) == null) {
            return null;
        }
        return smartService.LJII();
    }

    @Override // com.ss.ugc.clientai.core.api.SmartService
    public final boolean enable() {
        SmartService smartService = this.g;
        if (smartService != null) {
            return smartService.enable();
        }
        return false;
    }

    public C19970512yC() {
        super("smart_behavior_predict_service");
        this.l = 0;
        this.n = new C01VS(new LinkedHashMap());
    }

    public final boolean LJIILJJIL(SmartInputData smartInputData) {
        SmartBehaviorPredictConfig smartBehaviorPredictConfig;
        int i;
        if (!enable() || (smartBehaviorPredictConfig = this.f) == null) {
            return true;
        }
        int i2 = smartBehaviorPredictConfig.skipCount;
        if (i2 > 0 && (i = this.i) < i2) {
            this.i = i + 1;
            return true;
        }
        if (smartBehaviorPredictConfig.runTimeGap > 0) {
            long jCurrentTimeMillis = System.currentTimeMillis();
            if (jCurrentTimeMillis - this.k < smartBehaviorPredictConfig.runTimeGap) {
                return true;
            }
            this.k = jCurrentTimeMillis;
        }
        PortraitFilterConfig filters = smartBehaviorPredictConfig.getFilters();
        if (filters != null) {
            PortraitFilterConfig.Companion.getClass();
            if (!C1760140vnN.LIZ(filters)) {
                this.j = true;
                return true;
            }
            this.j = false;
        }
        return false;
    }

    @Override // com.ss.ugc.clientai.core.api.SmartService
    public final SmartOutputData runSync(SmartInputData smartInputData) {
        long jCurrentTimeMillis;
        SmartOutputData smartOutputDataRunSync = null;
        if (smartInputData != null && !LJIILJJIL(smartInputData)) {
            boolean z = C20011013Bh.LIZ;
            if (z) {
                jCurrentTimeMillis = System.currentTimeMillis();
            } else {
                jCurrentTimeMillis = 0;
            }
            SmartService smartService = this.g;
            if (smartService != null) {
                smartOutputDataRunSync = smartService.runSync(smartInputData);
            }
            if (z) {
                long jCurrentTimeMillis2 = System.currentTimeMillis() - jCurrentTimeMillis;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("runSync end cost:");
                sb.append(jCurrentTimeMillis2);
                sb.append(" result:");
                sb.append(smartOutputDataRunSync);
                sb.append(" extInputs:");
                sb.append(C199875132g.LJIIJ(smartInputData));
                StringBuilderCache.release(sb);
            }
        }
        return smartOutputDataRunSync;
    }

    @Override // X.InterfaceC19961812wn
    public final boolean LIZ(C131V monitorData, C19948512ue realExtData) throws JSONException {
        String aid;
        Intrinsics.checkNotNullParameter(monitorData, "monitorData");
        Intrinsics.checkNotNullParameter(realExtData, "realExtData");
        SmartInputData smartInputData = monitorData.LIZIZ;
        JSONObject jSONObject = monitorData.LIZJ;
        Aweme awemeLIZ = C199875132g.LIZ(smartInputData);
        if (awemeLIZ != null && (aid = awemeLIZ.getAid()) != null) {
            if (Intrinsics.areEqual(aid, this.n.LIZ)) {
                for (Map.Entry<String, String> entry : this.n.LIZIZ.entrySet()) {
                    Intrinsics.checkNotNullExpressionValue(entry, "next(...)");
                    Map.Entry<String, String> entry2 = entry;
                    String key = entry2.getKey();
                    Intrinsics.checkNotNullExpressionValue(key, "component1(...)");
                    String str = key;
                    String value = entry2.getValue();
                    Intrinsics.checkNotNullExpressionValue(value, "component2(...)");
                    try {
                        jSONObject.put(str, value);
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ml.im.beh2.sma65", "obttruorig", "java/lang/Exception", ProfileManager.VERSION);
                    }
                }
                this.n = new C01VS(new LinkedHashMap());
                return false;
            }
            return false;
        }
        return true;
    }

    @Override // X.InterfaceC19936012sd
    public void onSmartCommonEvent(String type, C19948512ue c19948512ue) {
        String aid;
        String nickname;
        Aweme awemeLIZ;
        User author;
        Aweme awemeLIZ2;
        List<String> realMonitorEvents;
        List<String> triggerEventType;
        SmartBehaviorPredictConfig smartBehaviorPredictConfig;
        SmartBehaviorPredictConfig smartBehaviorPredictConfig2;
        Intrinsics.checkNotNullParameter(type, "type");
        String aid2 = null;
        if (Intrinsics.areEqual(type, "play_first_frame")) {
            SmartBehaviorPredictConfig smartBehaviorPredictConfig3 = this.f;
            if (smartBehaviorPredictConfig3 != null && (triggerEventType = smartBehaviorPredictConfig3.getTriggerEventType()) != null && c19948512ue != null && c19948512ue.LJIIIZ("enterType") != null && ((CollectionsKt___CollectionsKt.contains(triggerEventType, c19948512ue.LJIIIZ("enterType")) || triggerEventType.contains("all")) && (((smartBehaviorPredictConfig = this.f) != null && smartBehaviorPredictConfig.getOpenForTrack()) || ((smartBehaviorPredictConfig2 = this.f) != null && smartBehaviorPredictConfig2.getTriggerByDefault())))) {
                runAsync(C199875132g.LJFF(C19947612uV.LIZ(c19948512ue), c19948512ue.LJIIIZ("enterType")), new SmartService.Callback() { // from class: X.12w0
                    @Override // com.ss.ugc.clientai.core.api.SmartService.Callback
                    public final void onSmartResult(SmartOutputData smartOutputData) {
                        C19970512yC c19970512yC = this.LIZ;
                        synchronized (c19970512yC.a) {
                            Iterator<InterfaceC19956812vz> it = c19970512yC.a.iterator();
                            Intrinsics.checkNotNullExpressionValue(it, "iterator(...)");
                            while (it.hasNext()) {
                                InterfaceC19956812vz next = it.next();
                                Intrinsics.checkNotNullExpressionValue(next, "next(...)");
                                next.LJIIZILJ(smartOutputData);
                            }
                        }
                    }
                });
                C131T c131t = this.h;
                if (c131t != null) {
                    ConcurrentHashMap<String, Object> concurrentHashMapLIZLLL = c131t.LIZLLL();
                    Aweme awemeLIZ3 = C19947612uV.LIZ(c19948512ue);
                    if (awemeLIZ3 != null) {
                        aid2 = awemeLIZ3.getAid();
                    }
                    concurrentHashMapLIZLLL.put("predict_aid", aid2);
                }
            }
        } else if (Intrinsics.areEqual(type, "play_stop")) {
            if (c19948512ue != null && (awemeLIZ2 = C19947612uV.LIZ(c19948512ue)) != null) {
                aid = awemeLIZ2.getAid();
            } else {
                aid = null;
            }
            this.l = aid;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("curAid: ");
            sb.append(this.l);
            sb.append(" authorname:");
            if (c19948512ue != null && (awemeLIZ = C19947612uV.LIZ(c19948512ue)) != null && (author = awemeLIZ.getAuthor()) != null) {
                nickname = author.getNickname();
            } else {
                nickname = null;
            }
            sb.append(nickname);
            StringBuilderCache.release(sb);
            C131T c131t2 = this.h;
            if (c131t2 != null) {
                c131t2.LJ(CameraPositionSearchWaitTime.DEFAULT, null);
            }
        }
        SmartBehaviorPredictConfig smartBehaviorPredictConfig4 = this.f;
        if (smartBehaviorPredictConfig4 != null && (realMonitorEvents = smartBehaviorPredictConfig4.getRealMonitorEvents()) != null) {
            realMonitorEvents.contains(type);
        }
        if (c19948512ue != null) {
            String strLJIIIZ = c19948512ue.LJIIIZ("awemeId");
            if (strLJIIIZ == null && (strLJIIIZ = c19948512ue.LJIIIZ("group_id")) == null) {
                return;
            }
            if (Intrinsics.areEqual(this.n.LIZ, "")) {
                C01VS c01vs = this.n;
                c01vs.getClass();
                c01vs.LIZ = strLJIIIZ;
                this.n.LIZIZ.put(type, "true");
                return;
            }
            if (Intrinsics.areEqual(this.n.LIZ, strLJIIIZ)) {
                this.n.LIZIZ.put(type, "true");
                return;
            }
            C01VS c01vs2 = new C01VS(new LinkedHashMap());
            this.n = c01vs2;
            c01vs2.LIZ = strLJIIIZ;
            this.n.LIZIZ.put(type, "true");
        }
    }

    @Override // com.ss.ugc.clientai.core.api.SmartService
    public final void LJIIJJI(long j, final SmartInputData smartInputData, final SmartService.Callback callback) {
        if (smartInputData != null && !LJIILJJIL(smartInputData)) {
            long j2 = this.f4024m;
            final long jCurrentTimeMillis = 0;
            if (j2 > 0) {
                j = j2;
            }
            if (C20011013Bh.LIZ) {
                jCurrentTimeMillis = System.currentTimeMillis();
            }
            SmartService smartService = this.g;
            if (smartService != null) {
                smartService.LJIIJJI(j, smartInputData, new SmartService.Callback() { // from class: X.12yB
                    @Override // com.ss.ugc.clientai.core.api.SmartService.Callback
                    public final void onSmartResult(SmartOutputData smartOutputData) {
                        SmartService.Callback callback2 = callback;
                        if (callback2 != null) {
                            callback2.onSmartResult(smartOutputData);
                        }
                        if (C20011013Bh.LIZ) {
                            long jCurrentTimeMillis2 = System.currentTimeMillis() - jCurrentTimeMillis;
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append("runAsyncDelay end cost:");
                            sb.append(jCurrentTimeMillis2);
                            sb.append(" result:");
                            sb.append(smartOutputData);
                            sb.append(" extInputs:");
                            sb.append(C199875132g.LJIIJ(smartInputData));
                            StringBuilderCache.release(sb);
                        }
                    }
                });
                return;
            }
            return;
        }
        if (callback != null) {
            callback.onSmartResult(null);
        }
    }
}
