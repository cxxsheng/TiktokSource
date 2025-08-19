package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.feature.ab.OneSmartDataTrackConfig;
import com.ss.android.ugc.aweme.feature.api.ISmartDataTrackerService;
import com.ss.android.ugc.aweme.feature.api.SmartDataTrackerService;
import com.ss.android.ugc.aweme.ml.impl.profile.SmartProfileBehaviorPredictConfig;
import com.ss.android.ugc.aweme.ml.infra.PortraitFilterConfig;
import com.ss.android.ugc.aweme.setting.CameraPositionSearchWaitTime;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import com.ss.ugc.clientai.core.api.SmartInputData;
import com.ss.ugc.clientai.core.api.SmartOutputData;
import com.ss.ugc.clientai.core.api.SmartService;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.12zU, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes36.dex */
public final class C19978512zU extends SmartService implements InterfaceC19936012sd, InterfaceC19961812wn {
    public static final /* synthetic */ int u = 0;
    public boolean e;
    public SmartProfileBehaviorPredictConfig f;
    public SmartService g;
    public C131T h;
    public int i;
    public boolean j;
    public long k;
    public long l;

    /* renamed from: m, reason: collision with root package name */
    public boolean f4030m;
    public boolean n;
    public boolean o;
    public boolean p;
    public boolean q;
    public boolean r;
    public boolean s;

    /* renamed from: t, reason: collision with root package name */
    public boolean f4031t;

    @Override // com.ss.ugc.clientai.core.api.SmartService
    public final void LJIIIZ() {
        SmartService smartService = this.g;
        if (smartService != null) {
            smartService.LJIIIZ();
        }
    }

    public C19978512zU() {
        super("smart_profile_behavior_predict");
        final LinkedHashMap linkedHashMap = new LinkedHashMap();
        new Object(linkedHashMap) { // from class: X.01VR
            public final String LIZ;
            public final Map<String, String> LIZIZ;

            public final Object[] LIZ() {
                return new Object[]{this.LIZ, this.LIZIZ};
            }

            public final boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                if (obj instanceof C01VR) {
                    return CheckNpe.checkEqual(((C01VR) obj).LIZ(), LIZ());
                }
                return false;
            }

            public final int hashCode() {
                return Objects.hash(LIZ());
            }

            public final String toString() {
                return CheckNpe.toStringFormat("RealState:%s,%s", LIZ());
            }

            {
                Intrinsics.checkNotNullParameter(linkedHashMap, "state");
                this.LIZ = "";
                this.LIZIZ = linkedHashMap;
            }
        };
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

    public final boolean LJIILJJIL(SmartInputData smartInputData) {
        SmartProfileBehaviorPredictConfig smartProfileBehaviorPredictConfig;
        int i;
        if (!enable() || (smartProfileBehaviorPredictConfig = this.f) == null) {
            return true;
        }
        int i2 = smartProfileBehaviorPredictConfig.skipCount;
        if (i2 > 0 && (i = this.i) < i2) {
            this.i = i + 1;
            return true;
        }
        if (smartProfileBehaviorPredictConfig.runTimeGap > 0) {
            long jCurrentTimeMillis = System.currentTimeMillis();
            if (jCurrentTimeMillis - this.k < smartProfileBehaviorPredictConfig.runTimeGap) {
                return true;
            }
            this.k = jCurrentTimeMillis;
        }
        PortraitFilterConfig filters = smartProfileBehaviorPredictConfig.getFilters();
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
        Intrinsics.checkNotNullParameter(monitorData, "monitorData");
        Intrinsics.checkNotNullParameter(realExtData, "realExtData");
        monitorData.getClass();
        if (!realExtData.LIZJ("click_favorite")) {
            return true;
        }
        String strLJIIJ = realExtData.LJIIJ("click_favorite");
        String strLJIIJ2 = realExtData.LJIIJ("click_collect");
        String strLJIIJ3 = realExtData.LJIIJ("click_privacy");
        String strLJIIJ4 = realExtData.LJIIJ("click_recommend");
        String strLJIIJ5 = realExtData.LJIIJ("play_output");
        String strLJIIJ6 = realExtData.LJIIJ("click_ecom");
        String strLJIIJ7 = realExtData.LJIIJ("click_history");
        String strLJIIJ8 = realExtData.LJIIJ("click_usually");
        try {
            JSONObject jSONObject = monitorData.LJFF;
            jSONObject.put("click_favorite", strLJIIJ);
            jSONObject.put("click_collect", strLJIIJ2);
            jSONObject.put("click_privacy", strLJIIJ3);
            jSONObject.put("click_recommend", strLJIIJ4);
            jSONObject.put("play_output", strLJIIJ5);
            jSONObject.put("click_ecom", strLJIIJ6);
            jSONObject.put("click_history", strLJIIJ7);
            jSONObject.put("click_usually", strLJIIJ8);
            return false;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ml.im.pr.sma28", "obttruorig", "java/lang/Exception", ProfileManager.VERSION);
            return false;
        }
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    @Override // X.InterfaceC19936012sd
    public void onSmartCommonEvent(String type, C19948512ue c19948512ue) {
        String strLJIIIZ;
        String strLJIIIZ2;
        String strLJIIIZ3;
        String strLJIIIZ4;
        String strLJIIIZ5;
        String strLJIIIZ6;
        OneSmartDataTrackConfig track;
        Intrinsics.checkNotNullParameter(type, "type");
        switch (type.hashCode()) {
            case -1122634653:
                if (type.equals("exit_my_detail")) {
                    C131T c131t = this.h;
                    if (c131t != null) {
                        C19948512ue c19948512ue2 = new C19948512ue();
                        try {
                            c19948512ue2.LJIIJJI(Boolean.valueOf(this.f4030m), "click_favorite");
                            c19948512ue2.LJIIJJI(Boolean.valueOf(this.n), "click_collect");
                            c19948512ue2.LJIIJJI(Boolean.valueOf(this.o), "click_privacy");
                            c19948512ue2.LJIIJJI(Boolean.valueOf(this.p), "click_recommend");
                            c19948512ue2.LJIIJJI(Boolean.valueOf(this.q), "play_output");
                            c19948512ue2.LJIIJJI(Boolean.valueOf(this.r), "click_ecom");
                            c19948512ue2.LJIIJJI(Boolean.valueOf(this.s), "click_history");
                            c19948512ue2.LJIIJJI(Boolean.valueOf(this.f4031t), "click_usually");
                        } catch (Exception e) {
                            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ml.im.pr.sma28", "osmacome", "java/lang/Exception", ProfileManager.VERSION);
                        }
                        c131t.LJ(CameraPositionSearchWaitTime.DEFAULT, c19948512ue2);
                    }
                    SmartProfileBehaviorPredictConfig smartProfileBehaviorPredictConfig = this.f;
                    if (smartProfileBehaviorPredictConfig != null && (track = smartProfileBehaviorPredictConfig.getTrack()) != null) {
                        SmartDataTrackerService.Companion.getClass();
                        ISmartDataTrackerService iSmartDataTrackerService = C131S.LIZ;
                        if (iSmartDataTrackerService.enable(track.getScene())) {
                            SmartInputData smartInputData = new SmartInputData(0, 1, null);
                            Map<String, Object> mapImportantMap = smartInputData.importantMap();
                            mapImportantMap.put("real_cur_time_ms", Long.valueOf(System.currentTimeMillis()));
                            mapImportantMap.put("click_favorite", Boolean.valueOf(this.f4030m));
                            mapImportantMap.put("click_collect", Boolean.valueOf(this.n));
                            mapImportantMap.put("click_privacy", Boolean.valueOf(this.o));
                            mapImportantMap.put("click_recommend", Boolean.valueOf(this.p));
                            mapImportantMap.put("play_output", Boolean.valueOf(this.q));
                            mapImportantMap.put("click_ecom", Boolean.valueOf(this.r));
                            mapImportantMap.put("click_history", Boolean.valueOf(this.s));
                            mapImportantMap.put("click_usually", Boolean.valueOf(this.f4031t));
                            iSmartDataTrackerService.onSceneRealCheckAndReport(track.getScene(), smartInputData);
                            break;
                        }
                    }
                }
                break;
            case -668050999:
                if (type.equals("enter_my_tab")) {
                    this.f4030m = false;
                    this.n = false;
                    this.o = false;
                    this.p = false;
                    this.q = false;
                    this.r = false;
                    this.s = false;
                    this.f4031t = false;
                    break;
                }
                break;
            case -399362275:
                if (type.equals("enter_personal_tab")) {
                    if (c19948512ue != null) {
                        strLJIIIZ5 = c19948512ue.LJIIIZ("enter_from");
                    } else {
                        strLJIIIZ5 = null;
                    }
                    if (Intrinsics.areEqual(strLJIIIZ5, "personal_homepage") && (strLJIIIZ6 = c19948512ue.LJIIIZ("tab_id")) != null) {
                        int iHashCode = strLJIIIZ6.hashCode();
                        if (iHashCode != 50) {
                            if (iHashCode != 1567) {
                                if (iHashCode != 1573) {
                                    if (iHashCode == 1632 && strLJIIIZ6.equals("33")) {
                                        this.p = true;
                                        break;
                                    }
                                } else if (strLJIIIZ6.equals("16")) {
                                    this.n = true;
                                    break;
                                }
                            } else if (strLJIIIZ6.equals("10")) {
                                this.o = true;
                                break;
                            }
                        } else if (strLJIIIZ6.equals("2")) {
                            this.f4030m = true;
                            break;
                        }
                    }
                }
                break;
            case 505976441:
                if (type.equals("click_homepage_video_cover")) {
                    if (c19948512ue != null) {
                        strLJIIIZ3 = c19948512ue.LJIIIZ("enter_from");
                    } else {
                        strLJIIIZ3 = null;
                    }
                    if (Intrinsics.areEqual(strLJIIIZ3, "personal_homepage")) {
                        if (c19948512ue != null) {
                            strLJIIIZ4 = c19948512ue.LJIIIZ("tab_name");
                        } else {
                            strLJIIIZ4 = null;
                        }
                        if (Intrinsics.areEqual(strLJIIIZ4, "output")) {
                            this.q = true;
                            break;
                        }
                    }
                }
                break;
            case 1257266898:
                if (type.equals("homepage_function_click")) {
                    if (c19948512ue != null) {
                        strLJIIIZ = c19948512ue.LJIIIZ("enter_from");
                    } else {
                        strLJIIIZ = null;
                    }
                    if (Intrinsics.areEqual(strLJIIIZ, "personal_homepage") && (strLJIIIZ2 = c19948512ue.LJIIIZ("function_id")) != null) {
                        int iHashCode2 = strLJIIIZ2.hashCode();
                        if (iHashCode2 != 56) {
                            if (iHashCode2 != 1661) {
                                if (iHashCode2 == 1667 && strLJIIIZ2.equals("47")) {
                                    this.s = true;
                                    break;
                                }
                            } else if (strLJIIIZ2.equals("41")) {
                                this.f4031t = true;
                                break;
                            }
                        } else if (strLJIIIZ2.equals("8")) {
                            this.r = true;
                            break;
                        }
                    }
                }
                break;
        }
    }

    @Override // com.ss.ugc.clientai.core.api.SmartService
    public final void LJIIJJI(long j, final SmartInputData smartInputData, final SmartService.Callback callback) {
        if (smartInputData != null && !LJIILJJIL(smartInputData)) {
            long j2 = this.l;
            final long jCurrentTimeMillis = 0;
            if (j2 > 0) {
                j = j2;
            }
            if (C20011013Bh.LIZ) {
                jCurrentTimeMillis = System.currentTimeMillis();
            }
            SmartService smartService = this.g;
            if (smartService != null) {
                smartService.LJIIJJI(j, smartInputData, new SmartService.Callback() { // from class: X.12yP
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
