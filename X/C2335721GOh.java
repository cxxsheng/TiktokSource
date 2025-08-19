package X;

import android.content.Context;
import android.os.Build;
import android.os.SystemClock;
import android.text.TextUtils;
import android.util.Pair;
import android.view.View;
import com.bytedance.android.ad.adtracker.AdTrackerSDK;
import com.bytedance.android.ad.adtracker.model.C2STrackEvent;
import com.bytedance.android.ad.sdk.api.IAdEventDepend;
import com.bytedance.android.ad.sdk.spi.BaseSdkServiceManager;
import com.bytedance.android.ad.tracker_c2s.storage.IC2SEventStore;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.xiaomi.mipush.sdk.Constants;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.1GOh, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes48.dex */
public final class C2335721GOh extends AdTrackerSDK {
    public static volatile C2335721GOh LJIIIIZZ;
    public boolean LIZ;
    public Context LIZIZ;
    public C20317814Vh LIZJ;
    public C2335771GOm LJFF;
    public AbstractC2335701GOf LJI;
    public final List<Pair<View, AbstractC2335681GOd>> LJII = Collections.synchronizedList(new ArrayList());
    public final C2335741GOj LIZLLL = new C2335741GOj();
    public final C2335841GOt LJ = new Object() { // from class: X.1GOt
    };

    @Override // com.bytedance.android.ad.adtracker.AdTrackerSDK
    public final void LJII(InterfaceC2335861GOv interfaceC2335861GOv) {
    }

    @Override // com.bytedance.android.ad.adtracker.AdTrackerSDK
    public final void LJIIIZ() {
    }

    @Override // com.bytedance.android.ad.adtracker.AdTrackerSDK
    public final boolean LIZJ() {
        return this.LIZ;
    }

    @Override // com.bytedance.android.ad.adtracker.AdTrackerSDK
    public final boolean LIZIZ() {
        if (this.LIZ && this.LIZJ.LIZ) {
            return true;
        }
        return false;
    }

    @Override // com.bytedance.android.ad.adtracker.AdTrackerSDK
    public final void LJIIIIZZ() {
        ExecutorC2015207oB executorC2015207oB = C21720219sj.LIZ;
        synchronized (C21720219sj.class) {
            C21720219sj.LIZJ = null;
        }
    }

    public static C2335721GOh LJIIJJI() {
        if (LJIIIIZZ == null) {
            synchronized (C2335721GOh.class) {
                if (LJIIIIZZ == null) {
                    LJIIIIZZ = new C2335721GOh();
                }
            }
        }
        return LJIIIIZZ;
    }

    @Override // com.bytedance.android.ad.adtracker.AdTrackerSDK
    public final void LIZLLL() throws JSONException {
        Object obj;
        List<Pair<View, AbstractC2335681GOd>> list = this.LJII;
        if (list != null && !list.isEmpty()) {
            for (Pair<View, AbstractC2335681GOd> pair : this.LJII) {
                C2335841GOt c2335841GOt = this.LJ;
                View view = (View) pair.first;
                AbstractC2335681GOd abstractC2335681GOd = (AbstractC2335681GOd) pair.second;
                c2335841GOt.getClass();
                if (LJIIJJI().LIZIZ()) {
                    C21720219sj.LIZ(new C2335731GOi(SystemClock.uptimeMillis(), view, abstractC2335681GOd));
                }
            }
            this.LJII.clear();
        }
        if (C2236431CYk.LIZ.compareAndSet(false, true)) {
            C2335721GOh c2335721GOhLJIIJJI = LJIIJJI();
            Intrinsics.checkExpressionValueIsNotNull(c2335721GOhLJIIJJI, "AdTrackerSDKImpl.getInstance()");
            AbstractC2335701GOf abstractC2335701GOf = c2335721GOhLJIIJJI.LJI;
            JSONObject jSONObjectPutOpt = new JSONObject().putOpt("sdk_aid", 2705).putOpt("sdk_version", "1.7.3-rc.6");
            String str = "";
            if (abstractC2335701GOf != null) {
                obj = "";
            } else {
                obj = null;
            }
            JSONObject jSONObjectPutOpt2 = jSONObjectPutOpt.putOpt(Constants.EXTRA_KEY_APP_VERSION, obj);
            if (abstractC2335701GOf == null) {
                str = null;
            }
            JSONObject jSONObjectPutOpt3 = jSONObjectPutOpt2.putOpt("update_version_code", str).putOpt("os_version", Build.VERSION.RELEASE);
            IAdEventDepend iAdEventDepend = (IAdEventDepend) BaseSdkServiceManager.getService$default(C21377018eT.a, IAdEventDepend.class, null, 2, null);
            if (iAdEventDepend != null) {
                iAdEventDepend.onEventV3("sdk_session_launch", jSONObjectPutOpt3);
            }
        }
    }

    @Override // com.bytedance.android.ad.adtracker.AdTrackerSDK
    public final void LJFF(AbstractC2335701GOf abstractC2335701GOf) {
        this.LJI = abstractC2335701GOf;
    }

    @Override // com.bytedance.android.ad.adtracker.tracker.IC2SMethod
    public void onC2SEvent(C2STrackEvent c2STrackEvent) {
        if (c2STrackEvent == null) {
            return;
        }
        LJIIJ(null, c2STrackEvent);
    }

    @Override // com.bytedance.android.ad.adtracker.AdTrackerSDK
    public final void LJ(final AbstractC2335801GOp abstractC2335801GOp) {
        if (!this.LIZ) {
            return;
        }
        getClass();
        if (abstractC2335801GOp != null) {
            abstractC2335801GOp.LIZIZ();
            if (!TextUtils.isEmpty("c2s")) {
                C21720219sj.LIZ(new C02K2() { // from class: X.1GOk
                    public CallbackRunnable _d_p;

                    @Override // X.C02K1
                    public final void LIZ() {
                        IC2SEventStore c2335761GOl;
                        C2335741GOj c2335741GOj = C2335721GOh.LJIIJJI().LIZLLL;
                        AbstractC2335801GOp abstractC2335801GOp2 = abstractC2335801GOp;
                        c2335741GOj.getClass();
                        abstractC2335801GOp2.LIZIZ();
                        AbstractC2335801GOp abstractC2335801GOp3 = (AbstractC2335801GOp) ((ConcurrentHashMap) c2335741GOj.LIZ).get("c2s");
                        if (abstractC2335801GOp3 != null) {
                            if (abstractC2335801GOp3 != abstractC2335801GOp2) {
                                StringBuilder sb = StringBuilderCache.get();
                                sb.append("existing tracker with key:");
                                sb.append("c2s");
                                sb.append("found, replace it");
                                StringBuilderCache.release(sb);
                                abstractC2335801GOp3.LJFF();
                            } else {
                                return;
                            }
                        }
                        ((ConcurrentHashMap) c2335741GOj.LIZ).put("c2s", abstractC2335801GOp2);
                        abstractC2335801GOp2.LJ();
                        C2335661GOb c2335661GOb = (C2335661GOb) abstractC2335801GOp2;
                        C20317814Vh c20317814Vh = C2335721GOh.LJIIJJI().LIZJ;
                        List<C2STrackEvent> listLIZIZ = null;
                        if (c20317814Vh != null && !TextUtils.isEmpty("c2s")) {
                            if (c20317814Vh.LIZLLL == null) {
                                c20317814Vh.LIZLLL = new HashMap();
                            }
                            JSONObject jSONObject = (JSONObject) ((HashMap) c20317814Vh.LIZLLL).get("c2s");
                            if (jSONObject != null) {
                                c2335661GOb.LIZIZ.LIZ(jSONObject);
                                C2335781GOn c2335781GOn = c2335661GOb.LIZJ;
                                int i = c2335661GOb.LIZIZ.LIZJ;
                                if (i != c2335781GOn.LIZ || c2335781GOn.LIZIZ == null) {
                                    if (i != 0) {
                                        if (i != 1) {
                                            if (i == 2) {
                                                c2335761GOl = new C2335821GOr();
                                            }
                                        } else {
                                            c2335761GOl = new C2335811GOq();
                                        }
                                    } else {
                                        c2335761GOl = new C2335761GOl();
                                    }
                                    IC2SEventStore iC2SEventStore = c2335781GOn.LIZIZ;
                                    if (iC2SEventStore != null) {
                                        listLIZIZ = iC2SEventStore.LIZIZ();
                                        iC2SEventStore.LIZJ();
                                        iC2SEventStore.release();
                                    }
                                    c2335781GOn.LIZIZ = c2335761GOl;
                                    if (listLIZIZ != null) {
                                        c2335761GOl.LJI(listLIZIZ);
                                    }
                                }
                            }
                        }
                        abstractC2335801GOp2.LIZJ();
                    }
                });
            }
        }
    }

    @Override // com.bytedance.android.ad.adtracker.AdTrackerSDK
    public final void LJI(final InterfaceC21297318Ga interfaceC21297318Ga) {
        C21377018eT c21377018eT = C21377018eT.a;
        c21377018eT.getClass();
        C2335721GOh c2335721GOhLJIIJJI = LJIIJJI();
        Intrinsics.checkExpressionValueIsNotNull(c2335721GOhLJIIJJI, "AdTrackerSDKImpl.getInstance()");
        AbstractC2335801GOp abstractC2335801GOp = (AbstractC2335801GOp) ((ConcurrentHashMap) c2335721GOhLJIIJJI.LIZLLL.LIZ).get("c2s");
        if (abstractC2335801GOp != null) {
            abstractC2335801GOp.LIZIZ();
            if ("c2s".hashCode() == 96804 && "c2s".equals("c2s") && abstractC2335801GOp.LIZ()) {
                return;
            }
        }
        c21377018eT.registerService(IAdEventDepend.class, new IAdEventDepend(interfaceC21297318Ga) { // from class: X.18Gb
            public final InterfaceC21297318Ga LIZ;

            @Override // com.bytedance.android.ad.sdk.api.IAdEventDepend
            public void onAdEvent(String str, String str2, long j, long j2, JSONObject jSONObject, String str3) {
            }

            {
                this.LIZ = interfaceC21297318Ga;
            }

            @Override // com.bytedance.android.ad.sdk.api.IAdEventDepend
            public final void onEventV3(String str, JSONObject jSONObject) {
                InterfaceC21297318Ga interfaceC21297318Ga2;
                if (jSONObject != null && (interfaceC21297318Ga2 = this.LIZ) != null) {
                    interfaceC21297318Ga2.onEventV3(str, jSONObject);
                }
            }
        });
    }

    @Override // com.bytedance.android.ad.adtracker.AdTrackerSDK
    public final void LIZ(Context context, C20317814Vh c20317814Vh) {
        if (!this.LIZ && context != null && c20317814Vh != null) {
            this.LIZIZ = context.getApplicationContext();
            this.LJFF = new C2335771GOm(context, "byte_ad_tracker_preferences");
            this.LIZJ = c20317814Vh;
            this.LIZ = true;
        }
    }

    public final void LJIIJ(View view, C2STrackEvent c2STrackEvent) {
        int size;
        C2335831GOs c2335831GOsLIZIZ = C2335831GOs.LIZIZ();
        c2STrackEvent.LJIIJ.getClass();
        List<String> list = c2STrackEvent.LJFF;
        c2335831GOsLIZIZ.getClass();
        int size2 = 0;
        if (list != null) {
            size = list.size();
        } else {
            size = 0;
        }
        try {
            new JSONObject().putOpt("url_count", Integer.valueOf(size));
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.ad.adtracker.AdTrackerMonitor", "monitorC2STrackTrigger", "java/lang/Throwable", ProfileManager.VERSION);
        }
        C1GOZ.LIZ();
        List<String> list2 = c2STrackEvent.LJFF;
        if (list2 != null && !list2.isEmpty()) {
            JSONObject jSONObject = new JSONObject();
            List<String> list3 = c2STrackEvent.LJFF;
            if (list3 != null) {
                size2 = list3.size();
            }
            C2335691GOe.LIZIZ("track_url_size", Integer.valueOf(size2), jSONObject);
            C2335691GOe.LIZ("start_track", c2STrackEvent, jSONObject);
            onCustomEvent(view, c2STrackEvent);
        }
    }

    @Override // com.bytedance.android.ad.adtracker.AdTrackerSDK
    public void onCustomEvent(View view, AbstractC2335681GOd abstractC2335681GOd) {
        if (abstractC2335681GOd == null) {
            return;
        }
        if (this.LIZ) {
            getClass();
            if (LJIIJJI().LIZIZ()) {
                C21720219sj.LIZ(new C2335731GOi(SystemClock.uptimeMillis(), view, abstractC2335681GOd));
                return;
            }
            return;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("pending event:");
        sb.append(abstractC2335681GOd.LIZIZ);
        sb.append(Constants.ACCEPT_TIME_SEPARATOR_SERVER);
        sb.append(abstractC2335681GOd.LIZ());
        StringBuilderCache.release(sb);
        this.LJII.add(Pair.create(view, abstractC2335681GOd));
    }

    @Override // com.bytedance.android.ad.adtracker.AdTrackerSDK, com.bytedance.android.ad.adtracker.tracker.IC2SMethod
    public void onC2SEvent(View view, String str, long j, List<String> list, boolean z, long j2, String str2, JSONObject jSONObject) {
        LJIIJ(view, new C2STrackEvent(j, list, str, z, j2, str2, jSONObject, null));
    }
}
