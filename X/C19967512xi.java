package X;

import Y.ACallableS133S0200000_40;
import bolts.Task;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.feature.ab.OneSmartDataTrackConfig;
import com.ss.android.ugc.aweme.feature.api.ISmartDataTrackerService;
import com.ss.android.ugc.aweme.feature.api.SmartDataTrackerService;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAd;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAdExtensions;
import com.ss.android.ugc.aweme.ml.api.IMLCommonService;
import com.ss.android.ugc.aweme.ml.api.MLCommonService;
import com.ss.android.ugc.aweme.ml.impl.profile.SmartFollowRedDotConfig;
import com.ss.android.ugc.aweme.ml.infra.PortraitFilterConfig;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.setting.CameraPositionSearchWaitTime;
import com.ss.android.ugc.aweme.setting.LivePhotoEditExperiments;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.ugc.aweme.EcoSystemSurveyInfo;
import com.ss.ugc.clientai.core.api.SmartInputData;
import com.ss.ugc.clientai.core.api.SmartOutputData;
import com.ss.ugc.clientai.core.api.SmartService;
import com.ss.ugc.clientai.core.api.SmartServiceManager;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.TimeUnit;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.12xi, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes36.dex */
public final class C19967512xi extends SmartService implements InterfaceC19936012sd, InterfaceC19961812wn {
    public static final /* synthetic */ int z = 0;
    public final C19901412n3[] e;
    public boolean f;
    public SmartFollowRedDotConfig g;
    public SmartService h;
    public boolean i;
    public C131T j;
    public int k;
    public int l;

    /* renamed from: m, reason: collision with root package name */
    public boolean f4021m;
    public List<String> n;
    public int o;
    public long p;
    public Long q;
    public long r;
    public Long s;

    /* renamed from: t, reason: collision with root package name */
    public boolean f4022t;
    public boolean u;
    public boolean v;
    public float w;
    public String x;
    public ConcurrentHashMap<String, Object> y;

    @Override // com.ss.ugc.clientai.core.api.SmartService
    public final void LJIIIZ() {
        SmartService smartService = this.h;
        if (smartService != null) {
            smartService.LJIIIZ();
        }
    }

    @Override // com.ss.ugc.clientai.core.api.SmartService
    public final SmartOutputData LJII() {
        SmartService smartService;
        if (this.i || (smartService = this.h) == null) {
            return null;
        }
        return smartService.LJII();
    }

    @Override // com.ss.ugc.clientai.core.api.SmartService
    public final boolean enable() {
        LJIILJJIL();
        SmartService smartService = this.h;
        if (smartService != null) {
            return smartService.enable();
        }
        return false;
    }

    public C19967512xi() {
        super("smart_follow_tab_red_dot_show");
        this.e = new C19901412n3[]{new C19901412n3("PlayTime", 1, "play_first_frame"), new C19901412n3("Skip", 2, "play_skip"), new C19901412n3("DisLike", 3, "play_dislike"), new C19901412n3("Like", 4, "play_like"), new C19901412n3("Collect", 5, "play_favourite")};
        this.o = LivePhotoEditExperiments.DEFAULT;
        this.p = 1000L;
        this.r = 1000L;
        this.w = 1.0f;
    }

    public final void LJIILJJIL() {
        if (this.f) {
            return;
        }
        this.f = true;
        if (!C19967812xl.LIZIZ) {
            C19967812xl.LIZ = (SmartFollowRedDotConfig) ABManager.getInstance().getValueSafely(true, "smart_follow_tab_red_dot_show", 31744, SmartFollowRedDotConfig.class, null);
            C19967812xl.LIZIZ = true;
        }
        SmartFollowRedDotConfig smartFollowRedDotConfig = C19967812xl.LIZ;
        if (smartFollowRedDotConfig == null) {
            return;
        }
        this.g = smartFollowRedDotConfig;
        this.n = smartFollowRedDotConfig.getTriggers();
        this.o = smartFollowRedDotConfig.getNotifyDelay();
        this.p = smartFollowRedDotConfig.getClickTimeDelay();
        this.r = smartFollowRedDotConfig.getNotifyLimit();
        this.w = smartFollowRedDotConfig.threshold;
        String scene = smartFollowRedDotConfig.getScene();
        if (scene == null) {
            scene = "smart_follow_tab_red_dot_show";
        }
        SmartService smartServiceLIZIZ = SmartServiceManager.Companion.instance().LIZIZ(scene);
        if (smartServiceLIZIZ == null) {
            return;
        }
        this.h = smartServiceLIZIZ;
        smartServiceLIZIZ.LJFF(smartFollowRedDotConfig.toSmartServiceConfig(scene));
        if (enable()) {
            MLCommonService.Companion.getClass();
            IMLCommonService iMLCommonService = C03W1.LIZ;
            iMLCommonService.addCommonEventListener("homepage_follow_notice", this);
            iMLCommonService.addCommonEventListener("app_enter_background", this);
            iMLCommonService.addCommonEventListener("enter_homepage_followtab", this);
            List<String> list = this.n;
            if (list != null) {
                for (Object obj : list) {
                    C19901412n3[] c19901412n3Arr = this.e;
                    int length = c19901412n3Arr.length;
                    int i = 0;
                    while (true) {
                        if (i < length) {
                            C19901412n3 c19901412n3 = c19901412n3Arr[i];
                            if (Intrinsics.areEqual(obj, c19901412n3.LIZ)) {
                                MLCommonService.Companion.getClass();
                                C03W1.LIZ.addCommonEventListener(c19901412n3.LIZJ, this);
                                break;
                            }
                            i++;
                        }
                    }
                }
            }
            C131T c131tLIZ = C19951012v3.LIZ(scene);
            if (c131tLIZ != null) {
                this.j = c131tLIZ;
                c131tLIZ.LJIIIIZZ(smartFollowRedDotConfig, this);
            }
        }
    }

    public final void LJIIZILJ(boolean z2) {
        C19948512ue c19948512ue = new C19948512ue();
        if (this.f4022t) {
            if (z2) {
                Boolean bool = Boolean.TRUE;
                c19948512ue.LJIIJJI(bool, "ss_result");
                c19948512ue.LJIIJJI(bool, "s_result");
                C131T c131t = this.j;
                if (c131t != null) {
                    c131t.LJ(CameraPositionSearchWaitTime.DEFAULT, c19948512ue);
                }
                this.u = true;
                return;
            }
            return;
        }
        if (z2 || this.u) {
            return;
        }
        c19948512ue.LJIIJJI(Boolean.FALSE, "ss_result");
        c19948512ue.LJIIJJI(Boolean.TRUE, "s_result");
        C131T c131t2 = this.j;
        if (c131t2 == null) {
            return;
        }
        c131t2.LJ(CameraPositionSearchWaitTime.DEFAULT, c19948512ue);
    }

    public final ConcurrentHashMap<String, Object> LJIILL(String str) throws JSONException {
        boolean zIsHardAd;
        if (!Intrinsics.areEqual(this.x, str)) {
            ConcurrentHashMap<String, Object> concurrentHashMap = new ConcurrentHashMap<>();
            Aweme awemeLIZ = C19948912ui.LIZ(str);
            if (awemeLIZ != null) {
                EcoSystemSurveyInfo ecoSystemSurveyInfo = awemeLIZ.ecoSystemSurveyInfo;
                if (ecoSystemSurveyInfo != null) {
                    JSONObject jSONObject = new JSONObject();
                    jSONObject.putOpt("insert_tag_list", ecoSystemSurveyInfo.insertTagList);
                    jSONObject.putOpt("sati_score", ecoSystemSurveyInfo.satiScore);
                    jSONObject.putOpt(MiPushMessage.KEY_EXTRA, ecoSystemSurveyInfo.extra);
                    concurrentHashMap.put("eco_system_survey_info", jSONObject);
                }
                concurrentHashMap.put("awemeType", Integer.valueOf(awemeLIZ.getAwemeType()));
                concurrentHashMap.put("isAd", Boolean.valueOf(awemeLIZ.isAd()));
                AwemeRawAd awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(awemeLIZ);
                boolean enableSimilarAd = false;
                if (awemeRawAdLIZIZ != null) {
                    zIsHardAd = awemeRawAdLIZIZ.isHardAd();
                } else {
                    zIsHardAd = false;
                }
                concurrentHashMap.put("isHardAd", Boolean.valueOf(zIsHardAd));
                concurrentHashMap.put("isEcomAweme", Boolean.valueOf(awemeLIZ.isEcomAweme()));
                concurrentHashMap.put("isVr", Boolean.valueOf(awemeLIZ.isVr()));
                AwemeRawAd awemeRawAdLIZIZ2 = AwemeRawAdExtensions.LIZIZ(awemeLIZ);
                if (awemeRawAdLIZIZ2 != null) {
                    enableSimilarAd = awemeRawAdLIZIZ2.getEnableSimilarAd();
                }
                concurrentHashMap.put("isSimilarAd", Boolean.valueOf(enableSimilarAd));
            }
            this.x = str;
            this.y = concurrentHashMap;
        }
        return this.y;
    }

    @Override // X.InterfaceC19961812wn
    public final boolean LIZ(C131V monitorData, C19948512ue realExtData) throws JSONException {
        String strLJIIIZ;
        String strLJIIIZ2;
        Intrinsics.checkNotNullParameter(monitorData, "monitorData");
        Intrinsics.checkNotNullParameter(realExtData, "realExtData");
        JSONObject jSONObject = monitorData.LIZJ;
        Object objOpt = monitorData.LJFF.opt("showFollowTabRedDot");
        if (objOpt == null || Intrinsics.areEqual(objOpt, "false") || (strLJIIIZ = realExtData.LJIIIZ("s_result")) == null || (strLJIIIZ2 = realExtData.LJIIIZ("ss_result")) == null) {
            return true;
        }
        jSONObject.putOpt("ss_result", strLJIIIZ2);
        jSONObject.putOpt("s_result", strLJIIIZ);
        return false;
    }

    public final void LJIILLIIL(String str, C19948512ue c19948512ue) {
        OneSmartDataTrackConfig track;
        String strLJIIIZ;
        User author;
        SmartFollowRedDotConfig smartFollowRedDotConfig = this.g;
        if (smartFollowRedDotConfig != null && (track = smartFollowRedDotConfig.getTrack()) != null) {
            SmartDataTrackerService.Companion.getClass();
            ISmartDataTrackerService iSmartDataTrackerService = C131S.LIZ;
            if (iSmartDataTrackerService.enable(track.getScene())) {
                String nickname = null;
                SmartInputData smartInputData = new SmartInputData(0, 1, null);
                Map<String, Object> mapImportantMap = smartInputData.importantMap();
                if (Intrinsics.areEqual(str, "enter_homepage_followtab")) {
                    if (c19948512ue != null && (strLJIIIZ = c19948512ue.LJIIIZ("group_id")) != null) {
                        String strLJIIIZ2 = c19948512ue.LJIIIZ("notice_type");
                        Aweme awemeLIZ = C19948912ui.LIZ(strLJIIIZ);
                        if (awemeLIZ != null && (author = awemeLIZ.getAuthor()) != null) {
                            nickname = author.getNickname();
                        }
                        mapImportantMap.put("predict_nick_name", nickname);
                        mapImportantMap.put("notice_type", strLJIIIZ2);
                    } else {
                        return;
                    }
                }
                mapImportantMap.put("track_type", str);
                mapImportantMap.put("real_cur_time_ms", Long.valueOf(System.currentTimeMillis()));
                iSmartDataTrackerService.onSceneRealCheckAndReport(track.getScene(), smartInputData);
                StringBuilder sb = StringBuilderCache.get();
                sb.append("action_real_track, track real in feed on event ");
                sb.append(str);
                sb.append(", real_inputData = ");
                sb.append(smartInputData);
                StringBuilderCache.release(sb);
            }
        }
    }

    @Override // X.InterfaceC19936012sd
    public void onSmartCommonEvent(String type, C19948512ue c19948512ue) {
        String strLJIIIZ;
        Object objLIZIZ;
        boolean z2;
        boolean z3;
        SmartFollowRedDotConfig smartFollowRedDotConfig;
        final String strLJIIIZ2;
        int i;
        Intrinsics.checkNotNullParameter(type, "type");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onEvent type:");
        sb.append(type);
        sb.append(" enterType:");
        String strLJIIIZ3 = null;
        if (c19948512ue != null) {
            strLJIIIZ = c19948512ue.LJIIIZ("enterType");
        } else {
            strLJIIIZ = null;
        }
        sb.append(strLJIIIZ);
        sb.append(" extraParams:");
        sb.append(c19948512ue);
        StringBuilderCache.release(sb);
        int iHashCode = type.hashCode();
        if (iHashCode != -1408751467) {
            if (iHashCode != -485772294) {
                if (iHashCode == 424721235 && type.equals("app_enter_background")) {
                    LJIILLIIL(type, c19948512ue);
                }
            } else if (type.equals("enter_homepage_followtab")) {
                LJIILLIIL(type, c19948512ue);
            }
        } else if (type.equals("homepage_follow_notice")) {
            if (c19948512ue != null) {
                objLIZIZ = c19948512ue.LIZIZ("action_type");
            } else {
                objLIZIZ = null;
            }
            if (!(objLIZIZ instanceof String)) {
                objLIZIZ = null;
            }
            if (Intrinsics.areEqual(objLIZIZ, "show")) {
                Long l = this.q;
                if (l != null) {
                    long jLongValue = l.longValue();
                    if (System.currentTimeMillis() - jLongValue < this.o) {
                        C20010613Bd.LIZ().schedule(new Runnable() { // from class: X.12xk
                            public CallbackRunnable _d_p;
                            public boolean a;

                            @Override // java.lang.Runnable
                            public final void run() {
                                if (this.a) {
                                    return;
                                }
                                this.a = true;
                                C19967512xi c19967512xi = this.b;
                                c19967512xi.f4022t = false;
                                c19967512xi.LJIIZILJ(false);
                            }
                        }, this.p, TimeUnit.MILLISECONDS);
                        this.f4022t = true;
                        this.u = false;
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("Monitor followRedDotUpdate，in time, delayTime = ");
                        if (System.currentTimeMillis() - jLongValue < this.o) {
                            z3 = true;
                        } else {
                            z3 = false;
                        }
                        sb2.append(z3);
                        sb2.append(", notifyDelay=");
                        sb2.append(this.o);
                        StringBuilderCache.release(sb2);
                    } else {
                        StringBuilder sb3 = StringBuilderCache.get();
                        sb3.append("Monitor followRedDotUpdate，out time, delayTime = ");
                        if (System.currentTimeMillis() - jLongValue < this.o) {
                            z2 = true;
                        } else {
                            z2 = false;
                        }
                        sb3.append(z2);
                        sb3.append(", notifyDelay=");
                        sb3.append(this.o);
                        StringBuilderCache.release(sb3);
                    }
                }
            } else if (Intrinsics.areEqual(objLIZIZ, "click")) {
                System.currentTimeMillis();
                LJIIZILJ(true);
            }
        }
        if (c19948512ue != null) {
            strLJIIIZ3 = c19948512ue.LJIIIZ("enterType");
        }
        if (!Intrinsics.areEqual(strLJIIIZ3, "homepage_hot")) {
            return;
        }
        if (Intrinsics.areEqual(type, "play_dislike") && !Intrinsics.areEqual(c19948512ue.LIZIZ("enter_method"), "long_press")) {
            return;
        }
        for (C19901412n3 c19901412n3 : this.e) {
            if (Intrinsics.areEqual(type, c19901412n3.LIZJ)) {
                String str = c19901412n3.LIZ;
                try {
                    if (!this.f4021m && !this.a.isEmpty() && (smartFollowRedDotConfig = this.g) != null) {
                        Aweme awemeLIZ = C19947612uV.LIZ(c19948512ue);
                        if (((awemeLIZ != null && (strLJIIIZ2 = awemeLIZ.getAid()) != null) || (strLJIIIZ2 = c19948512ue.LJIIIZ("awemeId")) != null) && enable()) {
                            PortraitFilterConfig filters = smartFollowRedDotConfig.getFilters();
                            if (filters != null) {
                                PortraitFilterConfig.Companion.getClass();
                                if (!C1760140vnN.LIZ(filters)) {
                                    this.i = true;
                                    return;
                                }
                                this.i = false;
                            }
                            int i2 = smartFollowRedDotConfig.skipCount;
                            if (i2 > 0 && (i = this.k) < i2) {
                                this.k = i + 1;
                                return;
                            }
                            SmartInputData smartInputDataLJFF = C199875132g.LJFF(C19948912ui.LIZ(strLJIIIZ2), null);
                            Map<String, Object> mapImportantMap = smartInputDataLJFF.importantMap();
                            Long l2 = this.s;
                            if (l2 != null) {
                                mapImportantMap.put("play_duration", Long.valueOf(System.currentTimeMillis() - l2.longValue()));
                                this.s = Long.valueOf(System.currentTimeMillis());
                            }
                            if (this.s == null) {
                                this.s = Long.valueOf(System.currentTimeMillis());
                                return;
                            }
                            mapImportantMap.put("trigger_aweme_id", strLJIIIZ2);
                            mapImportantMap.put("trigger_type", str);
                            mapImportantMap.put("predict_cur_time_ms", Long.valueOf(System.currentTimeMillis()));
                            ConcurrentHashMap<String, Object> concurrentHashMapLJIILL = LJIILL(strLJIIIZ2);
                            if (concurrentHashMapLJIILL != null) {
                                mapImportantMap.putAll(concurrentHashMapLJIILL);
                            }
                            runAsync(smartInputDataLJFF, new SmartService.Callback() { // from class: X.12vx
                                @Override // com.ss.ugc.clientai.core.api.SmartService.Callback
                                public final void onSmartResult(SmartOutputData smartOutputData) {
                                    String nickname;
                                    Boolean bool;
                                    boolean z4;
                                    User author;
                                    StringBuilder sb4 = StringBuilderCache.get();
                                    sb4.append("triggerCheck ");
                                    Aweme awemeLIZ2 = C19948912ui.LIZ(strLJIIIZ2);
                                    ConcurrentHashMap<String, Object> concurrentHashMapLIZLLL = null;
                                    if (awemeLIZ2 != null && (author = awemeLIZ2.getAuthor()) != null) {
                                        nickname = author.getNickname();
                                    } else {
                                        nickname = null;
                                    }
                                    sb4.append(nickname);
                                    sb4.append('-');
                                    sb4.append(strLJIIIZ2);
                                    sb4.append(" onSmartResult result:");
                                    sb4.append(smartOutputData);
                                    StringBuilderCache.release(sb4);
                                    if (smartOutputData != null && smartOutputData.success()) {
                                        if (smartOutputData.getExtData("showFollowTabRedDot") == null) {
                                            Float value = smartOutputData.getValue();
                                            if (value != null) {
                                                C19967512xi c19967512xi = this;
                                                if (value.floatValue() > c19967512xi.w) {
                                                    z4 = true;
                                                } else {
                                                    z4 = false;
                                                }
                                                c19967512xi.v = z4;
                                                smartOutputData.LIZ = String.valueOf(z4);
                                                smartOutputData.LIZJ().put("showFollowTabRedDot", Boolean.valueOf(c19967512xi.v));
                                            }
                                            StringBuilder sb5 = StringBuilderCache.get();
                                            sb5.append("smart mode，reslt = ");
                                            sb5.append(smartOutputData);
                                            StringBuilderCache.release(sb5);
                                        } else {
                                            C19967512xi c19967512xi2 = this;
                                            Object extData = smartOutputData.getExtData("showFollowTabRedDot");
                                            if (!(extData instanceof Boolean) || (bool = (Boolean) extData) == null) {
                                                return;
                                            }
                                            c19967512xi2.v = bool.booleanValue();
                                            smartOutputData.LIZ = String.valueOf(this.v);
                                            StringBuilder sb6 = StringBuilderCache.get();
                                            sb6.append("rules mode，reslt = ");
                                            sb6.append(smartOutputData);
                                            StringBuilderCache.release(sb6);
                                        }
                                        C131T c131t = this.j;
                                        if (c131t != null) {
                                            concurrentHashMapLIZLLL = c131t.LIZLLL();
                                        }
                                        C19967512xi c19967512xi3 = this;
                                        if (c19967512xi3.v) {
                                            long jCurrentTimeMillis = System.currentTimeMillis();
                                            Long l3 = c19967512xi3.q;
                                            if (l3 == null || jCurrentTimeMillis - l3.longValue() >= c19967512xi3.r) {
                                                this.q = Long.valueOf(System.currentTimeMillis());
                                                if (concurrentHashMapLIZLLL != null) {
                                                    concurrentHashMapLIZLLL.put("showFollowTabRedDot", "true");
                                                }
                                                Task.callInBackground(new ACallableS133S0200000_40(smartOutputData, this, 8));
                                                return;
                                            }
                                        }
                                        if (concurrentHashMapLIZLLL == null) {
                                            return;
                                        }
                                        concurrentHashMapLIZLLL.put("showFollowTabRedDot", "false");
                                    }
                                }
                            });
                            return;
                        }
                        return;
                    }
                    return;
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.s.a.u.aw.ml.im.pr.sma67", "trich", "java/lang/Throwable", ProfileManager.VERSION);
                    int i3 = this.l + 1;
                    this.l = i3;
                    if (i3 > 8 && !this.f4021m) {
                        this.f4021m = true;
                        C20010613Bd.LIZIZ(new Runnable() { // from class: X.12sM
                            public CallbackRunnable _d_p;

                            @Override // java.lang.Runnable
                            public final void run() {
                                C19967512xi c19967512xi = this.a;
                                List<String> list = c19967512xi.n;
                                if (list != null) {
                                    for (Object obj : list) {
                                        C19901412n3[] c19901412n3Arr = c19967512xi.e;
                                        int length = c19901412n3Arr.length;
                                        int i4 = 0;
                                        while (true) {
                                            if (i4 < length) {
                                                C19901412n3 c19901412n32 = c19901412n3Arr[i4];
                                                if (Intrinsics.areEqual(obj, c19901412n32.LIZ)) {
                                                    MLCommonService.Companion.getClass();
                                                    C03W1.LIZ.removeCommonEventListener(c19901412n32.LIZJ, c19967512xi);
                                                    break;
                                                }
                                                i4++;
                                            }
                                        }
                                    }
                                }
                            }
                        });
                        return;
                    }
                    return;
                }
            }
        }
    }

    @Override // com.ss.ugc.clientai.core.api.SmartService
    public final void LJIIJJI(long j, final SmartInputData smartInputData, final SmartService.Callback callback) {
        SmartService smartService = this.h;
        if (smartService != null) {
            smartService.LJIIJJI(j, smartInputData, new SmartService.Callback() { // from class: X.12xj
                @Override // com.ss.ugc.clientai.core.api.SmartService.Callback
                public final void onSmartResult(SmartOutputData smartOutputData) {
                    String strLJIIJ;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("runAsyncDelay result:");
                    sb.append(smartOutputData);
                    sb.append(" extInputs:");
                    SmartInputData smartInputData2 = smartInputData;
                    if (smartInputData2 != null) {
                        strLJIIJ = C199875132g.LJIIJ(smartInputData2);
                    } else {
                        strLJIIJ = null;
                    }
                    sb.append(strLJIIJ);
                    StringBuilderCache.release(sb);
                    SmartService.Callback callback2 = callback;
                    if (callback2 != null) {
                        callback2.onSmartResult(smartOutputData);
                    }
                }
            });
        }
    }
}
