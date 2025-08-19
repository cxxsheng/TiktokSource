package X;

import android.app.Activity;
import android.view.View;
import com.bytedance.android.ad.rewarded.spi.BDAServiceManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ad.lynx.api.ILynxEventListener;
import com.ss.android.excitingvideo.jsbridge.IJsBridge;
import com.ss.android.excitingvideo.jsbridge.IJsBridgeMethod;
import com.ss.android.excitingvideo.live.ExitLiveRoomReason;
import com.ss.android.excitingvideo.live.ILiveService;
import com.ss.android.excitingvideo.live.ILiveStatusListener;
import com.ss.android.excitingvideo.model.ExcitingAdParamsModel;
import com.ss.android.excitingvideo.model.LiveAd;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.18vW, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes40.dex */
public final class C21482718vW implements ILiveStatusListener {
    public static final /* synthetic */ int LJI = 0;
    public final LiveAd LIZ;
    public final ILynxEventListener LIZIZ;
    public C21483118va LIZJ;
    public C21483118va LIZLLL;
    public final long LJ;
    public Integer LJFF;

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.ss.android.excitingvideo.live.ILiveStatusListener
    public final void onEnterLiveRoom(JSONObject jSONObject) {
        this.LIZIZ.sendGlobalEvent("onEnterLiveRoom", new JSONObject());
        if (jSONObject != null && jSONObject.optBoolean("disable_pause")) {
            Map<String, Boolean> map = C778110UXm.LIZ;
            Iterator<T> it = C778110UXm.LIZ.keySet().iterator();
            while (it.hasNext()) {
                C778110UXm.LIZ.put(it.next(), Boolean.TRUE);
            }
        }
    }

    public C21482718vW(LiveAd liveAd, ILynxEventListener lynxEventListener) {
        Intrinsics.checkNotNullParameter(liveAd, "liveAd");
        Intrinsics.checkNotNullParameter(lynxEventListener, "lynxEventListener");
        this.LIZ = liveAd;
        this.LIZIZ = lynxEventListener;
        this.LJ = TimeUnit.SECONDS.toMillis(liveAd.getInspireTime());
        StringBuilder sb = StringBuilderCache.get();
        sb.append("init: liveAd = ");
        sb.append(liveAd);
        sb.append(", lynxEventListener = ");
        sb.append(lynxEventListener);
        StringBuilderCache.release(sb);
    }

    @Override // com.ss.android.excitingvideo.live.ILiveStatusListener
    public final void onExitLiveRoom(ExitLiveRoomReason reason, JSONObject jSONObject) throws JSONException {
        C21483118va c21483118va;
        long j;
        long j2;
        Intrinsics.checkNotNullParameter(reason, "reason");
        C21483118va c21483118va2 = this.LIZLLL;
        if (c21483118va2 != null && c21483118va2.LIZJ) {
            c21483118va = c21483118va2;
        } else {
            c21483118va = this.LIZJ;
        }
        if (c21483118va != null) {
            j = c21483118va.LIZ;
        } else {
            j = 0;
        }
        if ((c21483118va2 != null && c21483118va2.LIZJ) || (c21483118va2 = this.LIZJ) != null) {
            j2 = c21483118va2.LIZIZ;
        } else {
            j2 = this.LJ;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onExitLiveRoom: exit_reason = ");
        sb.append(reason);
        sb.append(", watchedTime = ");
        sb.append(j);
        sb.append(", inspire_time = ");
        sb.append(j2);
        StringBuilderCache.release(sb);
        ILynxEventListener iLynxEventListener = this.LIZIZ;
        JSONObject jSONObject2 = new JSONObject();
        jSONObject2.put("exit_reason", reason.getReasonStr());
        jSONObject2.put("watched_time", j);
        jSONObject2.put("inspire_time", j2);
        iLynxEventListener.sendGlobalEvent("onExitLiveRoom", jSONObject2);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v8, types: [X.18vY] */
    public final boolean LIZ(Activity activity, JSONObject jSONObject, View view) {
        final JSONObject jSONObjectOptJSONObject;
        Intrinsics.checkNotNullParameter(activity, "activity");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("openLive: ");
        sb.append(jSONObject);
        StringBuilderCache.release(sb);
        if (jSONObject != null) {
            jSONObjectOptJSONObject = jSONObject.optJSONObject("extra_info");
        } else {
            jSONObjectOptJSONObject = null;
        }
        if (jSONObjectOptJSONObject != null) {
            long jOptLong = jSONObjectOptJSONObject.optLong("watched_time", 0L);
            long jOptLong2 = jSONObjectOptJSONObject.optLong("inspire_time", this.LJ);
            this.LIZJ = new C21483118va(jOptLong, jOptLong2);
            this.LIZLLL = new C21483118va(jOptLong, jOptLong2);
            this.LJFF = Integer.valueOf(jSONObjectOptJSONObject.optInt("coin", 0));
        }
        Iterator<T> it = C778110UXm.LIZ.keySet().iterator();
        while (it.hasNext()) {
            C778110UXm.LIZ.put(it.next(), Boolean.FALSE);
        }
        ILiveService iLiveService = (ILiveService) BDAServiceManager.getService(ILiveService.class, null);
        if (iLiveService == null) {
            return false;
        }
        LiveAd liveAd = this.LIZ;
        final LiveAd liveAd2 = this.LIZ;
        final LiveAd liveAd3 = this.LIZ;
        final ?? r0 = new InterfaceC21483918vi() { // from class: X.18vY
            @Override // X.InterfaceC21483918vi
            public final void LIZ(long j, long j2, String str) {
                C21483118va c21483118va = this.LIZ.LIZJ;
                if (c21483118va != null) {
                    c21483118va.LIZJ = true;
                    c21483118va.LIZ = j;
                    c21483118va.LIZIZ = j2;
                }
            }
        };
        if (!iLiveService.openLive(activity, liveAd, jSONObject, this, CollectionsKt__CollectionsKt.listOf((Object[]) new IJsBridgeMethod[]{new IJsBridgeMethod(liveAd2, jSONObjectOptJSONObject) { // from class: X.18t3
            public final LiveAd LIZ;
            public final JSONObject LIZIZ;

            @Override // com.ss.android.excitingvideo.jsbridge.IJsBridgeMethod
            public final String getName() {
                return "getLiveRewardedAdInfo";
            }

            {
                this.LIZ = liveAd2;
                this.LIZIZ = jSONObjectOptJSONObject;
            }

            @Override // com.ss.android.excitingvideo.jsbridge.IJsBridgeMethod
            public final void handle(JSONObject jSONObject2, IJsBridge jsBridge) throws JSONException {
                Long lValueOf;
                Integer numValueOf;
                String rewardInfo;
                long id;
                ExcitingAdParamsModel adParamsModel;
                ExcitingAdParamsModel adParamsModel2;
                JSONObject jsonExtra;
                C21484718vq liveRoom;
                Intrinsics.checkNotNullParameter(jsBridge, "jsBridge");
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("getLiveRewardedAdInfo: ");
                sb2.append(jSONObject2);
                StringBuilderCache.release(sb2);
                if (jSONObject2 == null) {
                    return;
                }
                String strOptString = jSONObject2.optString("room_id");
                LiveAd liveAd4 = this.LIZ;
                String logExtra = null;
                if (liveAd4 != null && (liveRoom = liveAd4.getLiveRoom()) != null) {
                    lValueOf = Long.valueOf(liveRoom.LIZJ());
                } else {
                    lValueOf = null;
                }
                if (Intrinsics.areEqual(strOptString, String.valueOf(lValueOf))) {
                    JSONObject jSONObject3 = new JSONObject();
                    jSONObject3.put("code", 1);
                    LiveAd liveAd5 = this.LIZ;
                    if (liveAd5 != null && (adParamsModel2 = liveAd5.getAdParamsModel()) != null && (jsonExtra = adParamsModel2.getJsonExtra()) != null) {
                        numValueOf = Integer.valueOf(jsonExtra.optInt("amount"));
                    } else {
                        numValueOf = null;
                    }
                    jSONObject3.put("coin_count", numValueOf);
                    LiveAd liveAd6 = this.LIZ;
                    if (liveAd6 != null && (adParamsModel = liveAd6.getAdParamsModel()) != null) {
                        rewardInfo = adParamsModel.getRewardInfo();
                    } else {
                        rewardInfo = null;
                    }
                    jSONObject3.put("reward_info", rewardInfo);
                    LiveAd liveAd7 = this.LIZ;
                    if (liveAd7 != null) {
                        id = liveAd7.getId();
                    } else {
                        id = 0;
                    }
                    jSONObject3.put("creative_id", id);
                    LiveAd liveAd8 = this.LIZ;
                    if (liveAd8 != null) {
                        logExtra = liveAd8.getLogExtra();
                    }
                    jSONObject3.put("log_extra", logExtra);
                    jSONObject3.put("extra_info", this.LIZIZ);
                    jsBridge.invokeJsCallback(jSONObject3);
                    return;
                }
                JSONObject jSONObject4 = new JSONObject();
                jSONObject4.put("code", 0);
                jsBridge.invokeJsCallback(jSONObject4);
            }
        }, new IJsBridgeMethod(liveAd3, r0) { // from class: X.18vV
            public final LiveAd LIZ;
            public final InterfaceC21483918vi LIZIZ;

            @Override // com.ss.android.excitingvideo.jsbridge.IJsBridgeMethod
            public final String getName() {
                return "notifyLiveRewardedAdStatus";
            }

            {
                this.LIZ = liveAd3;
                this.LIZIZ = r0;
            }

            @Override // com.ss.android.excitingvideo.jsbridge.IJsBridgeMethod
            public final void handle(JSONObject jSONObject2, IJsBridge jsBridge) throws JSONException {
                Long lValueOf;
                C21484718vq liveRoom;
                Intrinsics.checkNotNullParameter(jsBridge, "jsBridge");
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("notifyLiveRewardedAdStatus: ");
                sb2.append(jSONObject2);
                StringBuilderCache.release(sb2);
                if (jSONObject2 == null) {
                    return;
                }
                String strOptString = jSONObject2.optString("room_id");
                LiveAd liveAd4 = this.LIZ;
                if (liveAd4 != null && (liveRoom = liveAd4.getLiveRoom()) != null) {
                    lValueOf = Long.valueOf(liveRoom.LIZJ());
                } else {
                    lValueOf = null;
                }
                if (Intrinsics.areEqual(strOptString, String.valueOf(lValueOf))) {
                    long jOptLong3 = jSONObject2.optLong("watch_time");
                    long jOptLong4 = jSONObject2.optLong("inspire_time");
                    if (jOptLong3 > 0 && jOptLong4 > 0) {
                        InterfaceC21483918vi interfaceC21483918vi = this.LIZIZ;
                        if (interfaceC21483918vi != null) {
                            interfaceC21483918vi.LIZ(jOptLong3, jOptLong4, strOptString);
                        }
                        JSONObject jSONObject3 = new JSONObject();
                        jSONObject3.put("code", 1);
                        jsBridge.invokeJsCallback(jSONObject3);
                        return;
                    }
                    return;
                }
                JSONObject jSONObject4 = new JSONObject();
                jSONObject4.put("code", 0);
                jsBridge.invokeJsCallback(jSONObject4);
            }
        }, new C21483318vc(new InterfaceC21483218vb() { // from class: X.18vX
            @Override // X.InterfaceC21483218vb
            public final C21483418vd create(String str) {
                Long lValueOf;
                C21482718vW c21482718vW = this.LIZ;
                C21483118va c21483118va = c21482718vW.LIZLLL;
                boolean z = false;
                if (c21483118va != null && c21483118va.LIZ < c21483118va.LIZIZ) {
                    z = true;
                }
                String str2 = c21482718vW.LIZ.drawPendantComponentUrl;
                Long lValueOf2 = null;
                if (c21483118va != null) {
                    lValueOf = Long.valueOf(c21483118va.LIZIZ);
                } else {
                    lValueOf = null;
                }
                C21483118va c21483118va2 = this.LIZ.LIZLLL;
                if (c21483118va2 != null) {
                    lValueOf2 = Long.valueOf(c21483118va2.LIZ);
                }
                return new C21483418vd(z, str2, lValueOf, lValueOf2, 16);
            }
        }), new C21482518vU(new InterfaceC21483918vi() { // from class: X.18vZ
            @Override // X.InterfaceC21483918vi
            public final void LIZ(long j, long j2, String str) {
                C21483118va c21483118va = this.LIZ.LIZLLL;
                if (c21483118va != null) {
                    c21483118va.LIZJ = true;
                    c21483118va.LIZ = j;
                    c21483118va.LIZIZ = j2;
                }
            }
        }, this.LJFF)}), view)) {
            return false;
        }
        return true;
    }
}
