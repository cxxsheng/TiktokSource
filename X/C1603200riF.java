package X;

import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.log.ILiveLogger;
import com.bytedance.android.livesdkapi.TTLiveService;
import com.bytedance.android.livesdkapi.bytecast.ILiveByteCastService;
import com.bytedance.android.livesdkapi.service.ILiveService;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.Arrays;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0riF, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1603200riF implements InterfaceC1645700son, C07VH {
    @Override // X.C07VH
    public final void onStart() {
    }

    @Override // X.C07VH
    public final void onStop() {
    }

    @Override // X.InterfaceC1645700son
    public final C210257179o QR() {
        return new C210257179o();
    }

    @Override // X.InterfaceC1645700son
    public final C1588170rK0 d0() {
        return new C1588170rK0();
    }

    @Override // X.InterfaceC1645700son
    public final C285310B0c eL0() {
        return new C285310B0c();
    }

    @Override // X.InterfaceC1645700son
    public final C21056617Ll rB0() {
        return new C21056617Ll();
    }

    @Override // X.InterfaceC1645700son
    public final C1611370rvQ yP0() {
        return new C1611370rvQ();
    }

    @Override // X.InterfaceC1645700son
    public final C21057217Lr zD() {
        return new C21057217Lr();
    }

    @Override // X.InterfaceC1645700son
    public final String jk() {
        C0B36 liveOntologyRecord;
        String enterFromMerge;
        ILiveService liveService = TTLiveService.getLiveService();
        if (liveService == null || (liveOntologyRecord = liveService.getLiveOntologyRecord()) == null || (enterFromMerge = liveOntologyRecord.getEnterFromMerge()) == null) {
            return "";
        }
        return enterFromMerge;
    }

    @Override // X.InterfaceC1645700son
    public final void appendCastSDKLogCommonParams(Map<String, String> params) {
        Intrinsics.checkNotNullParameter(params, "params");
        ILiveByteCastService iLiveByteCastService = (ILiveByteCastService) ServiceManager.getService(ILiveByteCastService.class);
        if (iLiveByteCastService != null) {
            iLiveByteCastService.appendCastSDKLogCommonParams(params);
        }
    }

    @Override // X.InterfaceC1645700son
    public final JSONObject VH(DataCenter dataCenter) throws JSONException {
        boolean z;
        boolean z2;
        C0B36 liveOntologyRecord;
        JSONObject jSONObject = new JSONObject();
        if (dataCenter != null) {
            try {
                JSONObject jSONObject2 = new JSONObject((String) dataCenter.get("log_enter_params", ""));
                String strOptString = jSONObject2.optString("enter_from_merge", "");
                Intrinsics.checkNotNull(strOptString);
                boolean z3 = true;
                if (strOptString.length() > 0) {
                    z = true;
                } else {
                    z = false;
                }
                if (z) {
                    jSONObject.put("enter_from_merge", strOptString);
                }
                String strOptString2 = jSONObject2.optString("enter_method", "");
                Intrinsics.checkNotNull(strOptString2);
                if (strOptString2.length() > 0) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                if (z2) {
                    jSONObject.put("enter_method", strOptString2);
                }
                String strOptString3 = jSONObject2.optString("action_type", "");
                Intrinsics.checkNotNull(strOptString3);
                if (strOptString3.length() <= 0) {
                    z3 = false;
                }
                if (z3) {
                    jSONObject.put("action_type", strOptString3);
                }
                ILiveService liveService = TTLiveService.getLiveService();
                if (liveService != null && (liveOntologyRecord = liveService.getLiveOntologyRecord()) != null) {
                    jSONObject.put("drawer_page", liveOntologyRecord.getEnterFromMerge());
                    return jSONObject;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.li.rev1.se.log.rev23", "gecomexso", "java/lang/Exception", ProfileManager.VERSION);
            }
        }
        return jSONObject;
    }

    @Override // X.InterfaceC1645700son
    public final void dp(String eventName, List filter, Map extra) {
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        Intrinsics.checkNotNullParameter(extra, "extra");
        Intrinsics.checkNotNullParameter(filter, "filter");
        ILiveLogger iLiveLoggerLIZLLL = C2359291HGy.LIZLLL();
        Object[] array = filter.toArray(new Object[0]);
        iLiveLoggerLIZLLL.sendLogWithPrefixCheck(eventName, false, extra, Arrays.copyOf(array, array.length));
    }
}
