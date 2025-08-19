package X;

import O.O;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.services.publish.ExtensionDataRepo;
import com.ss.android.ugc.aweme.services.publish.ExtensionState;
import com.ss.ugc.aweme.poi.POIModel;
import java.util.Iterator;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.16Xl, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes38.dex */
public final class C20833016Xl {
    public static final boolean LIZ(ExtensionDataRepo extensionDataRepo) {
        Intrinsics.checkNotNullParameter(extensionDataRepo, "<this>");
        ExtensionState value = extensionDataRepo.getPoiTaskState().getValue();
        if (value == null || !value.isAvailable() || !value.isSelected()) {
            return false;
        }
        return true;
    }

    public static final void LIZIZ(POIModel pOIModel, String str, boolean z) {
        boolean z2;
        JSONObject jSONObject;
        String poiContentExtra = pOIModel.getPoiContentExtra();
        if (str == null) {
            return;
        }
        if (poiContentExtra != null && poiContentExtra.length() != 0) {
            z2 = false;
        } else {
            z2 = true;
        }
        String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = null;
        if (!z2) {
            try {
                jSONObject = new JSONObject(poiContentExtra);
            } catch (JSONException e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.p.an.p.pu.ext22", "ucon2ex", "org/json/JSONException", ProfileManager.VERSION);
                ALog.e("PoiExtension", "parse default server params failed", e);
            }
        } else {
            jSONObject = null;
        }
        if (str.length() > 0) {
            try {
                JSONObject jSONObject2 = new JSONObject(str);
                if (jSONObject != null) {
                    Iterator<String> itKeys = jSONObject2.keys();
                    Intrinsics.checkNotNullExpressionValue(itKeys, "keys(...)");
                    while (itKeys.hasNext()) {
                        String next = itKeys.next();
                        if (z) {
                            jSONObject.put(next, jSONObject2.opt(next));
                        } else if (!jSONObject.has(next)) {
                            jSONObject.put(next, jSONObject2.opt(next));
                        }
                    }
                } else {
                    jSONObject = jSONObject2;
                }
            } catch (JSONException e2) {
                CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.p.an.p.pu.ext22", "ucon2ex", "org/json/JSONException", ProfileManager.VERSION);
                ALog.e("PoiExtension", "parse default local params failed", e2);
            }
            strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject);
        } else if (jSONObject != null) {
            strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject);
        }
        pOIModel.setPoiContentExtra(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString);
        ALog.d("PoiPublishExtension", O.C("update poi content extra, origin:", poiContentExtra, ", new:", str, ", result:", pOIModel.getPoiContentExtra()));
    }
}
