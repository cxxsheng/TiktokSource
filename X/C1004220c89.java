package X;

import Y.ARunnableS359S0100000_23;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.apm.ApmAgent;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.locallife.aweme.groupon.bizmodule.undertake.manager.NewNearbyUndertakeManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.scene.Scene;
import com.bytedance.ttnet.TTNetInit;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.basic.interceptor.NearbyConnectMonitorInterceptor;
import com.ss.android.ugc.aweme.basic.interceptor.NearbyFullFeedNetRetryInterceptor;
import com.ss.android.ugc.aweme.basic.monitor.NearbyFeedFMPManager;
import com.ss.android.ugc.aweme.basic.monitor.NearbyMonitorParameterType;
import com.ss.android.ugc.aweme.basic.utils.NearbyEnterStatusHelper;
import com.ss.android.ugc.aweme.bizmodule.c2feed.feed.opt.cache.NearbyFeedColdCacheManager;
import com.ss.android.ugc.aweme.bizmodule.fullfeed.api.NearbyFeedApi;
import com.ss.android.ugc.aweme.common.presenter.BaseListPresenter;
import com.ss.android.ugc.aweme.feed.model.NearbyCities;
import com.ss.android.ugc.aweme.feed.model.nearby.NearbyPageType;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.lego.Lego;
import com.ss.android.ugc.aweme.location.SimpleLocationHelper;
import com.ss.android.ugc.aweme.nearby.NearbyFeedStyle;
import com.ss.android.ugc.aweme.service.MainPageExperimentServiceImpl;
import com.ss.android.ugc.aweme.setting.CameraPositionSearchWaitTime;
import com.ss.android.ugc.aweme.thread.ThreadPoolHelper;
import com.ss.android.ugc.aweme.ug.report.FrameTabReporter;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.xiaomi.mipush.sdk.MiPushCommandMessage;
import io.reactivex.android.schedulers.AndroidSchedulers;
import java.util.List;
import java.util.Map;
import kotlin.jvm.functions.Function0;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0c89, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C1004220c89 extends BaseListPresenter<C1008340cEn> {
    public static boolean p = true;
    public boolean a;
    public C0Z31 b;
    public boolean c;
    public boolean d;
    public boolean e;
    public final String f;
    public String g;
    public C976500bPR h;
    public boolean i;
    public long j;
    public boolean k;
    public boolean l;

    /* renamed from: m, reason: collision with root package name */
    public C994460bsP f2784m;
    public final C20060513Ui n;
    public InterfaceC1002270c50 o;

    public C1004220c89() {
        this.f = "unknown_scene";
        this.g = "";
        this.i = true;
        this.n = new C20060513Ui();
    }

    public final void LJJJLL() {
        if (this.f2784m != null) {
            CrashlyticsWrapper.log(4, "FeedFetchPresenter", "mStoredNearbyTabRefreshEvent is not null");
            AndroidSchedulers.mainThread().scheduleDirect(new ARunnableS359S0100000_23(this.f2784m, 8));
            this.f2784m = null;
            return;
        }
        NearbyPageType nearbyPageType = NearbyPageType.TAB_NEARBY;
        C972830bJW<NearbyFeedColdCacheManager> c972830bJW = NearbyFeedColdCacheManager.LJIIJJI;
        NearbyFeedColdCacheManager nearbyFeedColdCacheManagerLIZ = C976530bPU.LIZ(nearbyPageType);
        if (nearbyFeedColdCacheManagerLIZ == null) {
            return;
        }
        nearbyFeedColdCacheManagerLIZ.LIZIZ(NearbyFeedStyle.FULL, new Function0() { // from class: X.0c8A
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                C1004220c89 c1004220c89 = this.a;
                c1004220c89.getClass();
                AndroidSchedulers.mainThread().scheduleDirect(new ARunnableS359S0100000_23(c1004220c89, 9));
                return null;
            }
        });
    }

    public final void LJJJJZI() {
        if (this.a) {
            this.a = false;
            ((C1008340cEn) this.mModel).c = false;
        }
        if (MainPageExperimentServiceImpl.LJI().LJFF()) {
            EventBusWrapper.post(new C20222813xn());
        } else {
            EventBusWrapper.post(new C20222813xn("NEARBY"));
        }
        EventBusWrapper.post(new C20222813xn("CHANNELS"));
        if (((AbstractC1023460cdB) this.mModel).getListQueryType() == 1) {
            EventBusWrapper.post(new Object() { // from class: X.0c8B
            });
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:50:0x00fc A[PHI: r3
      0x00fc: PHI (r3v8 com.ss.android.ugc.aweme.feed.model.NearbyCities$CityBean) = 
      (r3v9 com.ss.android.ugc.aweme.feed.model.NearbyCities$CityBean)
      (r3v10 com.ss.android.ugc.aweme.feed.model.NearbyCities$CityBean)
     binds: [B:49:0x00fa, B:47:0x00f1] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:65:0x0146 A[PHI: r2
      0x0146: PHI (r2v2 com.ss.android.ugc.aweme.feed.model.NearbyCities$CityBean) = 
      (r2v3 com.ss.android.ugc.aweme.feed.model.NearbyCities$CityBean)
      (r2v4 com.ss.android.ugc.aweme.feed.model.NearbyCities$CityBean)
     binds: [B:64:0x0144, B:62:0x013b] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Type inference failed for: r0v73, types: [X.0G80] */
    @Override // com.ss.android.ugc.aweme.common.presenter.BaseListPresenter, X.C2244551CmQ, X.InterfaceC410620Fwf
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onSuccess() {
        /*
            Method dump skipped, instructions count: 440
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1004220c89.onSuccess():void");
    }

    public C1004220c89(String str) {
        this.f = "unknown_scene";
        this.g = "";
        this.i = true;
        this.f = str;
        this.n = new C20060513Ui();
    }

    public final void LJJJLIIL(String str) {
        if (!ApmAgent.getServiceSwitch(str)) {
            return;
        }
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("network_speed", Double.valueOf(C13Q2.LIZ().LIZ));
        eventMapBuilderNewBuilder.appendParam("network_speed_timestamp", C13Q2.LIZ().LIZIZ);
        eventMapBuilderNewBuilder.appendParam("network_status", TTNetInit.getEffectiveConnectionType());
        eventMapBuilderNewBuilder.appendParam("enter_from", "homepage_fresh");
        C1002310c54.LIZJ(str, eventMapBuilderNewBuilder.builder());
    }

    @Override // com.ss.android.ugc.aweme.common.presenter.BaseListPresenter, X.C2244551CmQ, X.InterfaceC410620Fwf
    public final void onFailed(final Exception exc) {
        String message;
        boolean z;
        if (exc != null) {
            CrashlyticsWrapper.logException(new RuntimeException("feed fetch fail", exc));
            message = exc.getMessage();
        } else {
            CrashlyticsWrapper.log(6, "FeedFetchPresenter", "feed fetch fail,don't know why!");
            message = "";
        }
        Map<String, Boolean> map = FrameTabReporter.LIZ;
        FrameTabReporter.LJIIJ(0, "homepage_nearby", "failed", message);
        C20060513Ui c20060513Ui = this.n;
        if (c20060513Ui != null) {
            c20060513Ui.LIZ(0, this.g, null, exc);
        }
        LJJJJZI();
        C0Z31 c0z31 = this.b;
        if (c0z31 != null) {
            if (this.c && !this.d) {
                z = false;
            } else {
                z = true;
            }
            c0z31.Sn(z);
        }
        this.c = false;
        this.d = false;
        long jCurrentTimeMillis = System.currentTimeMillis();
        final long j = jCurrentTimeMillis - this.j;
        NearbyFeedFMPManager nearbyFeedFMPManager = NearbyFeedFMPManager.LIZ;
        if (NearbyFeedFMPManager.LJIJI <= 0) {
            NearbyFeedFMPManager.LJIJI = jCurrentTimeMillis;
        }
        super.onFailed(exc);
        Lego.INSTANCE.bootFinish();
        ThreadPoolHelper.getIOExecutor().execute(new Runnable() { // from class: X.0c7z
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() throws JSONException {
                String strLJIIJJI;
                boolean z2;
                C1004220c89 c1004220c89 = this.c;
                Exception exc2 = exc;
                long j2 = j;
                c1004220c89.getClass();
                if (TextUtils.isEmpty(C1006140cBF.LJIIJJI())) {
                    strLJIIJJI = C1006140cBF.LIZJ();
                } else {
                    strLJIIJJI = C1006140cBF.LJIIJJI();
                }
                JSONObject jSONObject = new JSONObject();
                try {
                    jSONObject.put("type", "server_empty");
                    jSONObject.put(MiPushCommandMessage.KEY_REASON, "network_error");
                    jSONObject.put("city_code", strLJIIJJI);
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.bi.fu.pre6.nea8", "mfai", "java/lang/Exception", ProfileManager.VERSION);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                }
                C976500bPR c976500bPR = c1004220c89.h;
                if (c976500bPR != null) {
                    NearbyFullFeedNetRetryInterceptor nearbyFullFeedNetRetryInterceptor = NearbyFeedApi.LJI;
                    if (nearbyFullFeedNetRetryInterceptor != null) {
                        z2 = nearbyFullFeedNetRetryInterceptor.a;
                    } else {
                        z2 = false;
                    }
                    C1000550c2E.LIZ = false;
                    String string = Long.toString(j2);
                    NearbyMonitorParameterType nearbyMonitorParameterType = NearbyMonitorParameterType.CATEGORY;
                    c976500bPR.LIZJ("total_request_time", string, nearbyMonitorParameterType);
                    NearbyConnectMonitorInterceptor nearbyConnectMonitorInterceptor = NearbyFeedApi.LJII;
                    nearbyConnectMonitorInterceptor.getClass();
                    c1004220c89.h.LIZLLL(nearbyConnectMonitorInterceptor.a, nearbyMonitorParameterType);
                    C976500bPR c976500bPR2 = c1004220c89.h;
                    C993780brJ c993780brJLIZIZ = C997770bxk.LIZIZ(exc2);
                    c976500bPR2.getClass();
                    c976500bPR2.LJ("", "0", c993780brJLIZIZ, z2, null);
                    C976500bPR c976500bPR3 = c1004220c89.h;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append(C1004150c82.LIZIZ - C1004150c82.LIZ);
                    sb.append("");
                    c976500bPR3.LIZJ("prep_request_param", StringBuilderCache.release(sb), nearbyMonitorParameterType);
                    NearbyPageType nearbyPageType = NearbyPageType.TAB_NEARBY;
                    boolean z3 = NearbyEnterStatusHelper.LIZLLL;
                    NearbyEnterStatusHelper nearbyEnterStatusHelperLIZ = C975750bOE.LIZ(nearbyPageType);
                    if (nearbyEnterStatusHelperLIZ != null) {
                        c1004220c89.h.LIZJ("enter_from", nearbyEnterStatusHelperLIZ.LIZ().LIZ(), nearbyMonitorParameterType);
                    }
                }
                ApmAgent.monitorEvent("nearby_feed_abnormal_monitor", null, null, jSONObject);
                this.c.LJJJLL();
            }
        });
    }

    @Override // X.C2244551CmQ
    public final boolean sendRequest(Object... objArr) {
        String str;
        String str2;
        String str3;
        List<String> feedTansInfoType;
        T t2 = this.mModel;
        if (t2 != 0 && ((AbstractC1023460cdB) t2).isDataEmpty() && !this.k) {
            LJJJLIIL("no_data_refresh_page");
            this.k = true;
        }
        C1004150c82.LIZ = System.currentTimeMillis();
        C1004280c8F c1004280c8F = (C1004280c8F) objArr[1];
        int i = c1004280c8F.LIZ;
        String name = "";
        if (i == 1) {
            str = "refresh";
        } else if (i != 2) {
            if (i != 4) {
                str = "";
            } else {
                str = "load_more";
            }
        } else {
            str = "load_latest";
        }
        this.g = str;
        C20060513Ui c20060513Ui = this.n;
        if (c20060513Ui != null) {
            c20060513Ui.LIZIZ(str);
        }
        if (this.mModel != 0 && !isLoading()) {
            Map<String, Boolean> map = FrameTabReporter.LIZ;
            FrameTabReporter.LJIIJ(Integer.valueOf(c1004280c8F.LIZ), "homepage_nearby", "start", null);
        }
        if (TextUtils.equals(this.g, "refresh")) {
            C1006630cC2 c1006630cC2 = C1006620cC1.LIZ;
            long jCurrentTimeMillis = System.currentTimeMillis();
            if (C1006620cC1.LIZ == null) {
                C1006620cC1.LIZ = new C1006630cC2(false, 0L, null, 1022);
            }
            C1006630cC2 c1006630cC22 = C1006620cC1.LIZ;
            if (c1006630cC22 != null) {
                c1006630cC22.LIZLLL = jCurrentTimeMillis;
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append("network start time = ");
            sb.append(jCurrentTimeMillis);
            StringBuilderCache.release(sb);
        }
        C0Z31 c0z31 = this.b;
        if (c0z31 != null) {
            c0z31.Sn(this.d);
        }
        long jCurrentTimeMillis2 = System.currentTimeMillis();
        this.c = super.sendRequest(objArr);
        if (TextUtils.equals(this.g, "refresh") && !p && this.c) {
            this.e = false;
        }
        if (this.c) {
            this.j = jCurrentTimeMillis2;
            int i2 = c1004280c8F.LIZ;
            NearbyFeedFMPManager nearbyFeedFMPManager = NearbyFeedFMPManager.LIZ;
            if (NearbyFeedFMPManager.LJIJJ <= 0) {
                NearbyFeedFMPManager.LJIJJ = jCurrentTimeMillis2;
            }
            this.h = new C976500bPR("nearby_feed_request_monitor");
            if (i2 != 1) {
                str2 = "3";
            } else {
                str2 = "2";
            }
            boolean z = p;
            String str4 = ProfileManager.VERSION;
            if (z) {
                p = false;
                if (C990170blU.LIZIZ && !C994500bsT.LIZ()) {
                    this.h.LIZJ("degradation_time", String.valueOf(C990170blU.LIZ * CameraPositionSearchWaitTime.DEFAULT), NearbyMonitorParameterType.CATEGORY);
                }
                str2 = ProfileManager.VERSION;
            }
            String strLIZLLL = NearbyFeedApi.LIZLLL();
            NearbyCities.CityBean cityBeanLJIIIZ = C1006140cBF.LJIIIZ();
            if (cityBeanLJIIIZ != null) {
                name = cityBeanLJIIIZ.getName();
            }
            C976500bPR c976500bPR = this.h;
            String strLIZ = C994340bsD.LIZ();
            c976500bPR.getClass();
            c976500bPR.LIZIZ("display", strLIZ, NearbyMonitorParameterType.METRIC);
            C976500bPR c976500bPR2 = this.h;
            NearbyMonitorParameterType nearbyMonitorParameterType = NearbyMonitorParameterType.CATEGORY;
            c976500bPR2.LIZJ("city_code", strLIZLLL, nearbyMonitorParameterType);
            c976500bPR2.LIZJ("roam_city_name", name, nearbyMonitorParameterType);
            C976500bPR c976500bPR3 = this.h;
            c976500bPR3.getClass();
            c976500bPR3.LIZIZ("type", str2, NearbyMonitorParameterType.METRIC);
            this.h.LIZJ(Scene.SCENE_SERVICE, this.f, nearbyMonitorParameterType);
            C976500bPR c976500bPR4 = this.h;
            if (!((C1008340cEn) this.mModel).p) {
                str3 = "0";
            } else {
                str3 = ProfileManager.VERSION;
            }
            c976500bPR4.LIZJ("is_cold_start_cache", str3, nearbyMonitorParameterType);
            this.h.LIZJ("life_exp_params", NearbyFeedApi.LIZLLL, nearbyMonitorParameterType);
            C976500bPR c976500bPR5 = this.h;
            if (!SimpleLocationHelper.isLocationEnabled()) {
                str4 = "0";
            }
            c976500bPR5.LIZJ("location_permission", str4, nearbyMonitorParameterType);
            NewNearbyUndertakeManager newNearbyUndertakeManager = NewNearbyUndertakeManager.getInstance(NearbyPageType.TAB_NEARBY);
            if (newNearbyUndertakeManager != null && newNearbyUndertakeManager.isUndertakeState() && (feedTansInfoType = newNearbyUndertakeManager.getFeedTansInfoType()) != null) {
                this.h.LIZJ("nearby_guide_tans_info_type", feedTansInfoType.toString(), nearbyMonitorParameterType);
            }
        }
        return this.c;
    }

    @Override // com.ss.android.ugc.aweme.common.presenter.BaseListPresenter, X.InterfaceC1023640cdT
    public final void onItemDeletedNew(int i, String str) {
        InterfaceC1023630cdS interfaceC1023630cdS = this.mItemDeletedView;
        if (interfaceC1023630cdS != null) {
            interfaceC1023630cdS.onItemDeletedNew(i, str);
        }
    }

    public C1004220c89(String str, int i) {
        this.f = "unknown_scene";
        this.g = "";
        this.i = true;
        this.f = str;
        this.n = new C20060513Ui();
    }
}
