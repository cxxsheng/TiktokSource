package X;

import android.text.TextUtils;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.utils.ToastUtil;
import com.bytedance.android.livesdk.rxbus.RxBus;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.web.jsbridge2.BaseStatelessMethod;
import com.bytedance.ies.web.jsbridge2.CallContext;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import java.util.Iterator;
import java.util.LinkedHashMap;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.0AaV, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes51.dex */
public final class C269480AaV extends BaseStatelessMethod<JSONObject, JSONObject> {
    @Override // com.bytedance.ies.web.jsbridge2.BaseStatelessMethod
    public final JSONObject invoke(JSONObject jSONObject, CallContext context) {
        JSONObject params = jSONObject;
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(context, "context");
        String strOptString = params.optString("sourceParams");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        ALogger.i("BindStarGraphMethod", String.valueOf(strOptString));
        if (TextUtils.isEmpty(strOptString)) {
            RxBus.LIZJ().LIZ(new C084K(linkedHashMap));
            return new JSONObject();
        }
        ToastUtil.centerToast(C1621630sBy.LJJIII(R.string.__res_0x7f11afcb));
        try {
            JSONObject jSONObject2 = new JSONObject(strOptString);
            Iterator<String> itKeys = jSONObject2.keys();
            if (itKeys != null) {
                while (itKeys.hasNext()) {
                    String next = itKeys.next();
                    linkedHashMap.put(next, jSONObject2.optString(next, ""));
                }
            }
            RxBus.LIZJ().LIZ(new C084K(linkedHashMap));
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.l.bro1.j.new.bin9", "inv1", "java/lang/Throwable", ProfileManager.VERSION);
            ALogger.e("BindStarGraphMethod", "error: " + th);
        }
        return new JSONObject();
    }
}
