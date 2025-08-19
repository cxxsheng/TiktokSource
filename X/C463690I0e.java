package X;

import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import com.bytedance.android.ug.expore.UserEngagementManager;
import com.bytedance.android.ug.expore.suggestion.oppo.card.BaseCardStrategy;
import com.bytedance.android.ug.expore.suggestion.oppo.card.BaseLiveCardStrategy;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.user.engagement.service.model.ServiceCard;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.compliance.api.event.GuestModeChangeEvent;
import java.util.HashMap;
import kotlin.jvm.internal.Intrinsics;
import org.greenrobot.eventbus.Subscribe;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0I0e, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C463690I0e {
    public static final C463690I0e LIZ = new C463690I0e();
    public static final HashMap<String, BaseCardStrategy> LIZIZ = new HashMap<>();

    @Subscribe
    public final void onGuestModeChangeEvent(GuestModeChangeEvent guestModeChangeEvent) throws JSONException {
        String str;
        if (guestModeChangeEvent != null) {
            if (!guestModeChangeEvent.getStatus()) {
                str = "login";
            } else {
                str = "logout";
            }
            JSONObject jSONObject = new JSONObject();
            try {
                jSONObject.put("status", str);
                StringBuilder sb = StringBuilderCache.get();
                sb.append("report login mode change, cur status is ");
                sb.append(str);
                C463150HzC.LIZ(4, "OppoSeedlingCard", StringBuilderCache.release(sb));
                int i = UserEngagementManager.LIZ;
                C463200HzH.LIZ.LIZIZ().sendEvent(new C404620Fmz(16104, "USER_LOGINOUT_EVENT", jSONObject, 8));
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.ug.exp.sug.opp.see3", "ulogsta", "java/lang/Exception", ProfileManager.VERSION);
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("updateLoginStatus: ");
                sb2.append(e.getMessage());
                ALog.e("OppoSeedlingCard", StringBuilderCache.release(sb2));
            }
        }
    }

    public static BaseCardStrategy LIZIZ(ServiceCard serviceCard) {
        BaseCardStrategy c463730I0i;
        String strLIZ;
        Intrinsics.checkNotNullParameter(serviceCard, "serviceCard");
        HashMap<String, BaseCardStrategy> map = LIZIZ;
        BaseCardStrategy baseCardStrategy = map.get(C463700I0f.LIZ(serviceCard));
        if (baseCardStrategy != null) {
            return baseCardStrategy;
        }
        String serviceId = serviceCard.getServiceId();
        String str = "";
        if (serviceId == null) {
            serviceId = "";
        }
        C09CH c09chLIZ = C2119508By.LIZ(serviceId);
        if (c09chLIZ != null && (strLIZ = c09chLIZ.LIZ()) != null) {
            str = strLIZ;
        }
        int iHashCode = str.hashCode();
        if (iHashCode != -1853700333) {
            if (iHashCode != -1145102685) {
                if (iHashCode == 1655561476 && str.equals("followLiveBroadcast")) {
                    c463730I0i = new BaseLiveCardStrategy() { // from class: X.0I0g
                        @Override // com.bytedance.android.ug.expore.suggestion.oppo.card.BaseCardStrategy
                        public final String LIZ() {
                            return "followLiveBroadcast";
                        }

                        @Override // com.bytedance.android.ug.expore.suggestion.oppo.card.BaseLiveCardStrategy
                        public final int LJIILIIL() {
                            return 1;
                        }
                    };
                    map.put(C463700I0f.LIZ(serviceCard), c463730I0i);
                    return c463730I0i;
                }
                StringBuilder sb = StringBuilderCache.get();
                sb.append("can not get strategy for ");
                sb.append(C463700I0f.LIZ(serviceCard));
                C463150HzC.LIZ(6, "OppoSeedlingCard", StringBuilderCache.release(sb));
                return null;
            }
            if (str.equals("dailyRecommend")) {
                c463730I0i = new C463730I0i();
                map.put(C463700I0f.LIZ(serviceCard), c463730I0i);
                return c463730I0i;
            }
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("can not get strategy for ");
            sb2.append(C463700I0f.LIZ(serviceCard));
            C463150HzC.LIZ(6, "OppoSeedlingCard", StringBuilderCache.release(sb2));
            return null;
        }
        if (str.equals("liveAppointment")) {
            c463730I0i = new BaseLiveCardStrategy() { // from class: X.0I0h
                @Override // com.bytedance.android.ug.expore.suggestion.oppo.card.BaseCardStrategy
                public final String LIZ() {
                    return "liveAppointment";
                }

                @Override // com.bytedance.android.ug.expore.suggestion.oppo.card.BaseLiveCardStrategy
                public final int LJIILIIL() {
                    return 2;
                }
            };
            map.put(C463700I0f.LIZ(serviceCard), c463730I0i);
            return c463730I0i;
        }
        StringBuilder sb22 = StringBuilderCache.get();
        sb22.append("can not get strategy for ");
        sb22.append(C463700I0f.LIZ(serviceCard));
        C463150HzC.LIZ(6, "OppoSeedlingCard", StringBuilderCache.release(sb22));
        return null;
    }

    public static void LIZ(Intent intent, Uri uri) {
        Intrinsics.checkNotNullParameter(uri, "uri");
        Intrinsics.checkNotNullParameter(intent, "intent");
        String stringExtra = intent.getStringExtra("serviceId");
        Bundle bundle = new Bundle();
        bundle.putString("serviceId", stringExtra);
        int i = UserEngagementManager.LIZ;
        C463200HzH.LIZ.LIZIZ().dispatchCardClick(uri, bundle);
    }

    public static void LIZJ(ServiceCard card, JSONObject jSONObject) {
        Intrinsics.checkNotNullParameter(card, "card");
        String serviceId = card.getServiceId();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onUpdateData for  serviceId = ");
        sb.append(serviceId);
        sb.append(", indexId = ");
        sb.append(card.getIndexId());
        C463150HzC.LIZ(4, "OppoSeedlingCard", StringBuilderCache.release(sb));
        BaseCardStrategy baseCardStrategyLIZIZ = LIZIZ(card);
        if (baseCardStrategyLIZIZ != null) {
            baseCardStrategyLIZIZ.LJI(card, jSONObject);
        }
    }
}
