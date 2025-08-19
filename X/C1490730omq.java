package X;

import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.bullet.core.model.context.ContextProviderFactory;
import com.bytedance.mt.protector.impl.JSONObjectProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.services.apm.api.EnsureManager;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.aweme.utils.GsonUtil;
import java.util.Iterator;
import java.util.LinkedHashMap;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0omq, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1490730omq extends AbstractC1506330pC0 {
    public final String a;

    @Override // X.AbstractC1506330pC0, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    @Override // com.bytedance.ies.bullet.service.base.bridge.IGenericBridgeMethod
    public final String getName() {
        return this.a;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1490730omq(ContextProviderFactory contextProviderFactory) {
        super(contextProviderFactory);
        Intrinsics.checkNotNullParameter(contextProviderFactory, "contextProviderFactory");
        this.a = "poi_choose_cps_info";
    }

    @Override // X.AbstractC1506330pC0
    public final void handle(JSONObject params, InterfaceC537170KvI iReturn) {
        JSONObject jSONObject;
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(iReturn, "iReturn");
        String strOptString = params.optString("cps_info");
        String strOptString2 = params.optString("poi_list_info");
        Object objOpt = params.opt("poi_publish_param");
        if (objOpt instanceof JSONObject) {
            jSONObject = (JSONObject) objOpt;
        } else if (objOpt instanceof String) {
            try {
                jSONObject = new JSONObject((String) objOpt);
            } catch (JSONException e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.p.br.met.sel8", "papubp", "org/json/JSONException", ProfileManager.VERSION);
                EnsureManager.ensureNotReachHere(e, "publish params failed");
                jSONObject = new JSONObject();
            }
        } else {
            jSONObject = new JSONObject();
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        Iterator<String> itKeys = jSONObject.keys();
        Intrinsics.checkNotNullExpressionValue(itKeys, "keys(...)");
        while (itKeys.hasNext()) {
            String next = itKeys.next();
            Object objOpt2 = jSONObject.opt(next);
            if (objOpt2 != null) {
                linkedHashMap.put(next, objOpt2.toString());
            }
        }
        String strOptString3 = params.optString("poi_market_cps_info");
        String strOptString4 = params.optString("poi_publish_type");
        if (C041T.LIZ(strOptString3)) {
            try {
                if (JSONObjectProtectorUtils.getBoolean(new JSONObject(strOptString3), "is_from_market")) {
                    EventBusWrapper.post(new C1490740omr(strOptString4));
                    return;
                }
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.p.br.met.sel8", "h", "java/lang/Throwable", ProfileManager.VERSION);
            }
        }
        if ((strOptString == null || strOptString.length() == 0) && (strOptString2 == null || strOptString2.length() == 0)) {
            return;
        }
        if (C041T.LIZ(strOptString)) {
            String strOptString5 = params.optString("poi_content_extra");
            Intrinsics.checkNotNull(strOptString);
            EventBusWrapper.post(new C319580CXx(strOptString, strOptString5, strOptString4, linkedHashMap));
        } else if (C041T.LIZ(strOptString2)) {
            try {
                EventBusWrapper.post(new C1492340opR((C1490100olp) GsonUtil.fromJson(strOptString2, C1490100olp.class), strOptString4, linkedHashMap));
            } catch (Throwable th2) {
                CatcherTrace.reportThrowable(th2, "c.s.a.u.aw.p.br.met.sel8", "h", "java/lang/Throwable", ProfileManager.VERSION);
            }
        }
        iReturn.onSuccess(new JSONObject());
    }
}
