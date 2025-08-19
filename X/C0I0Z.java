package X;

import android.content.Context;
import android.os.Bundle;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.user.engagement.common.utils.GsonUtils;
import com.bytedance.user.engagement.service.model.ServiceCard;
import com.bytedance.user.engagement.service.model.ServiceCardLifecycle;
import com.oplus.pantanal.seedling.bean.SeedlingCard;
import java.util.ArrayList;
import java.util.List;
import kotlin.Triple;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0I0Z, reason: invalid class name */
/* loaded from: classes3.dex */
public final class C0I0Z {
    public static C0I0D LIZ;
    public static final List<Triple<ServiceCardLifecycle, ServiceCard, JSONObject>> LIZIZ = new ArrayList();
    public static final Object LIZJ = new Object();

    public static JSONObject LIZ(Bundle bundle) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        if (bundle != null) {
            for (String str : bundle.keySet()) {
                try {
                    jSONObject.put(str, JSONObject.wrap(bundle.get(str)));
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.b.us.eng1.sys6.sug.opp.car.SeedingCardLifeCycleProxy", "bundleToJsonObject", "java/lang/Exception", ProfileManager.VERSION);
                    C463080Hz5.LIZIZ("OppoSuggestionAdapter", "bundleToJsonObject exception");
                }
            }
        }
        return jSONObject;
    }

    public static boolean LIZIZ(String str) {
        if (!C457210Hpc.LIZLLL()) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("SeedingCardLifeCycleProxy ");
            sb.append(str);
            sb.append("， isSettingsEnable: false, do nothing");
            C463080Hz5.LIZ("OppoSuggestionAdapter", StringBuilderCache.release(sb));
            return true;
        }
        return false;
    }

    public static ServiceCard LIZJ(SeedlingCard seedlingCard) {
        String strName;
        String serviceId = seedlingCard.getServiceId();
        int cardId = seedlingCard.getCardId();
        int cardIndex = seedlingCard.getCardIndex();
        String seedlingCardId = seedlingCard.getSeedlingCardId();
        if (seedlingCard.getHost() == null) {
            strName = "";
        } else {
            strName = seedlingCard.getHost().name();
        }
        return new ServiceCard(serviceId, "", Integer.valueOf(cardId), Integer.valueOf(cardIndex), seedlingCardId, strName);
    }

    public static void LIZLLL(Context context, SeedlingCard card, Bundle data) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(card, "card");
        Intrinsics.checkNotNullParameter(data, "data");
        if (LIZIZ("onCardClick")) {
            return;
        }
        C463080Hz5.LIZ("OppoSuggestionAdapter", Intrinsics.stringPlus("SeedingCardLifeCycleProxy onCardClick， SeedlingCard: ", GsonUtils.LIZIZ(card)));
        synchronized (LIZJ) {
            C0I0D c0i0d = LIZ;
            if (c0i0d != null) {
                c0i0d.onLifecycleEvent(ServiceCardLifecycle.CLICK, LIZJ(card), LIZ(data));
            } else {
                ((ArrayList) LIZIZ).add(new Triple(ServiceCardLifecycle.CLICK, LIZJ(card), LIZ(data)));
            }
        }
    }
}
