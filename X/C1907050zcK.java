package X;

import android.text.TextUtils;
import androidx.lifecycle.MutableLiveData;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.locallife.biz.common.utils.HostServiceUtilsKt;
import com.bytedance.locallife.dito.core.BaseDitoView;
import com.bytedance.locallife.dito.core.viewmodel.DitoDataCenter;
import com.bytedance.locallife.poi.fragment.PoiDetailBizContainerFragment;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0zcK, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes32.dex */
public final class C1907050zcK {
    public static final void LIZ(BaseDitoView<?> baseDitoView, String eventName, Map<String, String> params) {
        InterfaceC1913920znP interfaceC1913920znP;
        C1907340zcn c1907340zcnLIZIZ;
        Intrinsics.checkNotNullParameter(baseDitoView, "<this>");
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        Intrinsics.checkNotNullParameter(params, "params");
        Object obj = baseDitoView.getDitoViewModel().A.get("ability_provider");
        if ((obj instanceof InterfaceC1913920znP) && (interfaceC1913920znP = (InterfaceC1913920znP) obj) != null && (c1907340zcnLIZIZ = interfaceC1913920znP.LIZIZ()) != null) {
            c1907340zcnLIZIZ.LIZIZ(eventName, params);
        }
    }

    public static final void LIZIZ(PoiDetailBizContainerFragment poiDetailBizContainerFragment, String type, Map<String, String> params) {
        InterfaceC1913920znP interfaceC1913920znP;
        C1907340zcn c1907340zcnLIZIZ;
        Intrinsics.checkNotNullParameter(poiDetailBizContainerFragment, "<this>");
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(params, "params");
        Object obj = poiDetailBizContainerFragment.eW().A.get("ability_provider");
        if ((obj instanceof InterfaceC1913920znP) && (interfaceC1913920znP = (InterfaceC1913920znP) obj) != null && (c1907340zcnLIZIZ = interfaceC1913920znP.LIZIZ()) != null) {
            c1907340zcnLIZIZ.LIZJ(type, params);
        }
    }

    public static final void LIZJ(DitoDataCenter ditoDataCenter, String key, String str) {
        Intrinsics.checkNotNullParameter(ditoDataCenter, "<this>");
        Intrinsics.checkNotNullParameter(key, "key");
        if (!TextUtils.isEmpty(str)) {
            MutableLiveData mutableLiveDataLJJJJZI = ditoDataCenter.LJJJJZI(1, "dito_fps_update_property");
            JSONObject jSONObject = new JSONObject();
            try {
                jSONObject.put("key", key);
                jSONObject.put("value", str);
            } catch (JSONException e) {
                CatcherTrace.reportThrowable(e, "c.b.lo.p.poi.con.ext1.poi138", "ufppro1", "org/json/JSONException", ProfileManager.VERSION);
                HostServiceUtilsKt.LIZ().LIZ(e);
            }
            mutableLiveDataLJJJJZI.setValue(jSONObject);
        }
    }
}
