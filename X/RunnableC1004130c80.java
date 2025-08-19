package X;

import Y.ARunnableS359S0100000_23;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.apm.ApmAgent;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.collection.CollectionUtils;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.basic.interceptor.NearbyConnectMonitorInterceptor;
import com.ss.android.ugc.aweme.basic.interceptor.NearbyFullFeedNetRetryInterceptor;
import com.ss.android.ugc.aweme.basic.monitor.NearbyMonitorParameterType;
import com.ss.android.ugc.aweme.basic.utils.NearbyEnterStatusHelper;
import com.ss.android.ugc.aweme.bizmodule.fullfeed.api.NearbyFeedApi;
import com.ss.android.ugc.aweme.bizmodule.fullfeed.api.NearbyFeedItemList;
import com.ss.android.ugc.aweme.experiment.LiveAudienceAvatarConfig;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.FeedItemList;
import com.ss.android.ugc.aweme.feed.model.LogPbBean;
import com.ss.android.ugc.aweme.feed.model.nearby.NearbyPageType;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.xiaomi.mipush.sdk.MiPushCommandMessage;
import io.reactivex.android.schedulers.AndroidSchedulers;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0c80, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public class RunnableC1004130c80 implements Runnable {
    public CallbackRunnable _d_p;
    public final /* synthetic */ long a;
    public final /* synthetic */ long b;
    public final /* synthetic */ C1004220c89 c;

    @Override // java.lang.Runnable
    public final void run() throws JSONException {
        String imprId;
        boolean z;
        String serverLatency;
        String strLJIIJJI;
        int i;
        String strLJIIJJI2;
        long j;
        long j2;
        long j3;
        LogPbBean logPb;
        C1004220c89 c1004220c89 = this.c;
        T t2 = c1004220c89.mModel;
        if (t2 != 0) {
            FeedItemList feedItemList = ((C1008340cEn) t2).d;
            long j4 = this.a;
            long j5 = this.b;
            if (feedItemList == null || (logPb = feedItemList.getLogPb()) == null || logPb.getImprId() == null) {
                imprId = "";
            } else {
                imprId = logPb.getImprId();
            }
            C976500bPR c976500bPR = c1004220c89.h;
            if (c976500bPR != null) {
                NearbyFullFeedNetRetryInterceptor nearbyFullFeedNetRetryInterceptor = NearbyFeedApi.LJI;
                if (nearbyFullFeedNetRetryInterceptor != null) {
                    z = nearbyFullFeedNetRetryInterceptor.a;
                } else {
                    z = false;
                }
                long j6 = NearbyFeedApi.LJ;
                if (j6 != 0) {
                    j = j5 - j6;
                } else {
                    j = 0;
                }
                String string = Long.toString(j4);
                NearbyMonitorParameterType nearbyMonitorParameterType = NearbyMonitorParameterType.CATEGORY;
                c976500bPR.LIZJ("total_request_time", string, nearbyMonitorParameterType);
                NearbyConnectMonitorInterceptor nearbyConnectMonitorInterceptor = NearbyFeedApi.LJII;
                nearbyConnectMonitorInterceptor.getClass();
                c1004220c89.h.LIZLLL(nearbyConnectMonitorInterceptor.a, nearbyMonitorParameterType);
                c1004220c89.h.LIZJ("response_operation_time", Long.toString(j), nearbyMonitorParameterType);
                C976500bPR c976500bPR2 = c1004220c89.h;
                StringBuilder sb = StringBuilderCache.get();
                sb.append(C1004150c82.LIZIZ - C1004150c82.LIZ);
                sb.append("");
                c976500bPR2.LIZJ("prep_request_param", StringBuilderCache.release(sb), nearbyMonitorParameterType);
                C976500bPR c976500bPR3 = c1004220c89.h;
                StringBuilder sb2 = StringBuilderCache.get();
                long j7 = C1004140c81.LIZIZ;
                long j8 = C1004140c81.LIZ;
                if (j7 > j8) {
                    j2 = j7 - j8;
                } else {
                    j2 = 0;
                }
                C1004140c81.LIZ = 0L;
                C1004140c81.LIZIZ = 0L;
                sb2.append(j2);
                sb2.append("");
                c976500bPR3.LIZJ("dur_nearby_card_insert", StringBuilderCache.release(sb2), nearbyMonitorParameterType);
                C976500bPR c976500bPR4 = c1004220c89.h;
                StringBuilder sb3 = StringBuilderCache.get();
                int i2 = C1004140c81.LIZJ;
                C1004140c81.LIZJ = 0;
                sb3.append(i2);
                sb3.append("");
                c976500bPR4.LIZJ("nearby_card_insert_count", StringBuilderCache.release(sb3), nearbyMonitorParameterType);
                C976500bPR c976500bPR5 = c1004220c89.h;
                StringBuilder sb4 = StringBuilderCache.get();
                long j9 = C1004140c81.LJ;
                long j10 = C1004140c81.LIZLLL;
                if (j9 > j10) {
                    j3 = j9 - j10;
                } else {
                    j3 = 0;
                }
                C1004140c81.LIZLLL = 0L;
                C1004140c81.LJ = 0L;
                sb4.append(j3);
                sb4.append("");
                c976500bPR5.LIZJ("dur_switch_thread", StringBuilderCache.release(sb4), nearbyMonitorParameterType);
                try {
                    C976500bPR c976500bPR6 = c1004220c89.h;
                    StringBuilder sb5 = StringBuilderCache.get();
                    sb5.append(((C1008340cEn) c1004220c89.mModel).o);
                    sb5.append("");
                    c976500bPR6.LIZJ("rsp_feed_count", StringBuilderCache.release(sb5), nearbyMonitorParameterType);
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.bi.fu.pre6.nea8", "msu", "java/lang/Exception", ProfileManager.VERSION);
                }
                NearbyPageType nearbyPageType = NearbyPageType.TAB_NEARBY;
                boolean z2 = NearbyEnterStatusHelper.LIZLLL;
                NearbyEnterStatusHelper nearbyEnterStatusHelperLIZ = C975750bOE.LIZ(nearbyPageType);
                if (nearbyEnterStatusHelperLIZ != null) {
                    c1004220c89.h.LIZJ("enter_from", nearbyEnterStatusHelperLIZ.LIZ().LIZ(), NearbyMonitorParameterType.CATEGORY);
                }
            } else {
                z = false;
            }
            if (feedItemList instanceof NearbyFeedItemList) {
                serverLatency = ((NearbyFeedItemList) feedItemList).getServerLatency();
            } else {
                serverLatency = null;
            }
            if (feedItemList != null && !CollectionUtils.isEmpty(feedItemList.getItems())) {
                C976500bPR c976500bPR7 = c1004220c89.h;
                if (c976500bPR7 != null) {
                    i = 0;
                    C1000550c2E.LIZ = false;
                    imprId = imprId;
                    c976500bPR7.LJ(imprId, ProfileManager.VERSION, null, z, serverLatency);
                } else {
                    i = 0;
                }
                int i3 = 0;
                for (Aweme aweme : feedItemList.getItems()) {
                    if (aweme.isLive()) {
                        i++;
                    } else if (aweme.getVideo() != null) {
                        i3++;
                    }
                }
                if (TextUtils.isEmpty(C1006140cBF.LJIIJJI())) {
                    strLJIIJJI2 = C1006140cBF.LIZJ();
                } else {
                    strLJIIJJI2 = C1006140cBF.LJIIJJI();
                }
                JSONObject jSONObject = new JSONObject();
                try {
                    jSONObject.put("type", LiveAudienceAvatarConfig.DEFAULT);
                    jSONObject.put("video_count", i3);
                    jSONObject.put("live_count", i);
                    jSONObject.put("request_id", imprId);
                    jSONObject.put("city_code", strLJIIJJI2);
                } catch (Exception e2) {
                    CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.bi.fu.pre6.nea8", "msu", "java/lang/Exception", ProfileManager.VERSION);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e2);
                }
                ApmAgent.monitorEvent("nearby_feed_abnormal_monitor", new JSONObject(), jSONObject, new JSONObject());
            } else {
                C1000550c2E.LIZ = true;
                C976500bPR c976500bPR8 = c1004220c89.h;
                if (c976500bPR8 != null) {
                    c976500bPR8.LJ(imprId, "2", null, z, serverLatency);
                }
                if (TextUtils.isEmpty(C1006140cBF.LJIIJJI())) {
                    strLJIIJJI = C1006140cBF.LIZJ();
                } else {
                    strLJIIJJI = C1006140cBF.LJIIJJI();
                }
                JSONObject jSONObject2 = new JSONObject();
                try {
                    jSONObject2.put("type", "server_empty");
                    jSONObject2.put(MiPushCommandMessage.KEY_REASON, "server_empty");
                    jSONObject2.put("city_code", strLJIIJJI);
                } catch (Exception e3) {
                    CatcherTrace.reportThrowable(e3, "c.s.a.u.aw.bi.fu.pre6.nea8", "memp", "java/lang/Exception", ProfileManager.VERSION);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e3);
                }
                ApmAgent.monitorEvent("nearby_feed_abnormal_monitor", null, null, jSONObject2);
            }
        }
        if (this.c.i) {
            AndroidSchedulers.mainThread().scheduleDirect(new ARunnableS359S0100000_23(this, 10));
        }
        this.c.LJJJLL();
    }

    public RunnableC1004130c80(C1004220c89 c1004220c89, long j, long j2) {
        this.c = c1004220c89;
        this.a = j;
        this.b = j2;
    }
}
