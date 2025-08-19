package X;

import android.app.Application;
import android.media.MediaRoute2Info;
import android.media.MediaRouter2;
import android.media.RouteDiscoveryPreference;
import android.os.Build;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.alliance.bean.PassData;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.JSONObjectProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import org.json.JSONObject;

/* renamed from: X.0HVv, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C446440HVv implements InterfaceC446430HVu {
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r11v0, types: [X.0HVw, android.media.MediaRouter2$RouteCallback] */
    public final void LIZ(JSONObject jSONObject, JSONObject jSONObject2) {
        C0HTH.LIZLLL("MRServiceImpl", "[doStart]");
        if (Build.VERSION.SDK_INT < 30) {
            C0HTH.LJ("MRServiceImpl", "[doStart]do nothing because device_api too low");
            return;
        }
        if (jSONObject == null) {
            C0HTH.LJ("MRServiceImpl", "[doStart]do nothing because installedPartnerListInfo is null");
            return;
        }
        JSONObject jSONObjectOptJSONObject = jSONObject2.optJSONObject("mr_config");
        if (jSONObjectOptJSONObject == null) {
            C0HTH.LJ("MRServiceImpl", "[doStart]do nothing because mediaRouteConfig is null");
            return;
        }
        C446460HVx c446460HVx = (C446460HVx) C0HW1.LIZ(C446460HVx.class, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObjectOptJSONObject));
        if (c446460HVx == null) {
            C0HTH.LJ("MRServiceImpl", "[doStart]do nothing because mrDepthsConfig is null");
            return;
        }
        PassData passDataLIZ = C446420HVt.LIZ(c446460HVx.LIZ);
        c446460HVx.LIZLLL = passDataLIZ;
        if (passDataLIZ != null) {
            Iterator<String> itKeys = jSONObject.keys();
            ArrayList arrayList = new ArrayList();
            while (itKeys.hasNext()) {
                try {
                    String next = itKeys.next();
                    if (TextUtils.equals("true", new JSONObject(JSONObjectProtectorUtils.getString(jSONObject, next)).optString("support_mr"))) {
                        arrayList.add(next);
                    }
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.b.all.ser.im.MediaRouteServiceImpl", "doStartWakeup", "java/lang/Throwable", ProfileManager.VERSION);
                    C0HTH.LIZJ("MRServiceImpl", "exception when init supoortMRAppList ", th);
                }
            }
            if (arrayList.isEmpty()) {
                C0HTH.LJ("MRServiceImpl", "[doStart]do nothing because supportMRAppList is empty");
                return;
            }
            Application application = C0HAY.LIZ;
            try {
                boolean z = ((C0HWM) C443700HLh.LIZ.LJIIJJI()).LIZLLL(C0HAY.LIZ).LJJIII().LJ;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("[callMrInternal]allowMrInBackground:");
                sb.append(z);
                C0HTH.LIZ("MRServiceImpl", StringBuilderCache.release(sb));
                if (!z && C0HBG.LIZLLL()) {
                    C0HTH.LJ("MRServiceImpl", "[callMrInternal]mr failed because cur is in background");
                    LIZIZ(false, c446460HVx, "background mr");
                    return;
                }
                final MediaRouter2 mediaRouter2 = MediaRouter2.getInstance(application);
                final ?? r11 = new MediaRouter2.RouteCallback() { // from class: X.0HVw
                    @Override // android.media.MediaRouter2.RouteCallback
                    public final void onRoutesAdded(List<MediaRoute2Info> list) {
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("[onRoutesAdded]routes:");
                        sb2.append(list.size());
                        C0HTH.LIZ("MRServiceImpl", StringBuilderCache.release(sb2));
                        super.onRoutesAdded(list);
                    }

                    @Override // android.media.MediaRouter2.RouteCallback
                    public final void onRoutesChanged(List<MediaRoute2Info> list) {
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("[onRoutesChanged]routes:");
                        sb2.append(list.size());
                        C0HTH.LIZ("MRServiceImpl", StringBuilderCache.release(sb2));
                        super.onRoutesChanged(list);
                    }

                    @Override // android.media.MediaRouter2.RouteCallback
                    public final void onRoutesRemoved(List<MediaRoute2Info> list) {
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("[onRoutesRemoved]routes:");
                        sb2.append(list.size());
                        C0HTH.LIZ("MRServiceImpl", StringBuilderCache.release(sb2));
                        super.onRoutesRemoved(list);
                    }
                };
                mediaRouter2.registerRouteCallback(application.getMainExecutor(), r11, new RouteDiscoveryPreference.Builder(c446460HVx.LIZ, false).build());
                List<MediaRoute2Info> routes = mediaRouter2.getRoutes();
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("[callMrInternal]mediaRoute2Infos");
                sb2.append(routes.size());
                C0HTH.LIZ("MRServiceImpl", StringBuilderCache.release(sb2));
                for (MediaRoute2Info mediaRoute2Info : routes) {
                    StringBuilder sb3 = StringBuilderCache.get();
                    sb3.append("[callMrInternal]mediaRoute2Info:");
                    sb3.append(mediaRoute2Info);
                    C0HTH.LIZ("MRServiceImpl", StringBuilderCache.release(sb3));
                }
                if (c446460HVx.LIZJ) {
                    long j = ((C0HWM) C443700HLh.LIZ.LJIIJJI()).LIZLLL(C0HAY.LIZ).LJJIII().LIZLLL;
                    StringBuilder sb4 = StringBuilderCache.get();
                    sb4.append("[callMrInternal]unregisterDelayTimeInMill:");
                    sb4.append(j);
                    C0HTH.LIZ("MRServiceImpl", StringBuilderCache.release(sb4));
                    C440770HAa.LIZJ().LJ(new Runnable() { // from class: X.0HVy
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public final void run() {
                            C0HTH.LIZ("MRServiceImpl", "[callMrInternal]unregisterRouteCallback");
                            mediaRouter2.unregisterRouteCallback(r11);
                        }
                    }, j);
                }
                LIZIZ(true, c446460HVx, "success");
                return;
            } catch (Throwable th2) {
                CatcherTrace.reportThrowable(th2, "c.b.all.ser.im.MediaRouteServiceImpl", "callMrInternal", "java/lang/Throwable", ProfileManager.VERSION);
                StringBuilder sb5 = StringBuilderCache.get();
                sb5.append("[callMrInternal]exception:");
                sb5.append(th2.getLocalizedMessage());
                C0HTH.LIZIZ("MRServiceImpl", StringBuilderCache.release(sb5));
                StringBuilder sb6 = StringBuilderCache.get();
                sb6.append("exception:");
                sb6.append(th2.getLocalizedMessage());
                LIZIZ(false, c446460HVx, StringBuilderCache.release(sb6));
                return;
            }
        }
        C0HTH.LJ("MRServiceImpl", "[doStart]do nothing because mrDepthsConfig is invalid");
    }

    public static void LIZIZ(boolean z, C446460HVx c446460HVx, String str) {
        String str2 = c446460HVx.LIZLLL.c;
        for (C446480HVz c446480HVz : c446460HVx.LIZIZ) {
            ((C0HWL) C443700HLh.LIZ.LJII()).LJIILLIIL(C0HWN.LIZIZ(c446480HVz.LIZ, c446480HVz.LIZIZ, "mr_service", null, str2, str, z));
        }
    }
}
