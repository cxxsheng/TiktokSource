package X;

import Y.ARunnableS371S0100000_35;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.unbridge.UNBridgeContext;
import com.minigame.merge.miniapphost.ubasicbase.stark.starksdk.modules.ShareModule;
import com.xiaomi.mipush.sdk.Constants;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0woN, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes30.dex */
public class C1799200woN implements InterfaceC1799230woQ {
    public final /* synthetic */ UNBridgeContext LIZ;
    public final /* synthetic */ String LIZIZ;
    public final /* synthetic */ String LIZJ;
    public final /* synthetic */ String LIZLLL;
    public final /* synthetic */ String LJ;
    public final /* synthetic */ String LJFF;
    public final /* synthetic */ JSONObject LJI;
    public final /* synthetic */ ShareModule LJII;

    @Override // X.InterfaceC1799230woQ
    public final void onSuccess(JSONObject jSONObject) throws JSONException, NumberFormatException {
        StringBuilder sb = StringBuilderCache.get();
        sb.append(" getGameUserInfo --> onSuccess-->");
        sb.append(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject));
        BdpLogger.d("ShareModule", StringBuilderCache.release(sb));
        if (jSONObject.optBoolean("is_frequency_control", false)) {
            C0J9U.LIZLLL(new ARunnableS371S0100000_35(this, 12), true);
            this.LIZ.callBackFailed(-1, "今天TA接受到的邀请太多啦，明天再试试吧");
            return;
        }
        BdpAppContext bdpAppContext = this.LJII.LIZIZ;
        String appId = this.LIZIZ;
        String did = this.LIZJ;
        String templateId = this.LIZLLL;
        String hostId = this.LJ;
        String session = this.LJFF;
        final C1799190woM c1799190woM = new C1799190woM(this, jSONObject);
        Intrinsics.checkNotNullParameter(appId, "appId");
        Intrinsics.checkNotNullParameter(did, "did");
        Intrinsics.checkNotNullParameter(templateId, "templateId");
        Intrinsics.checkNotNullParameter(hostId, "hostId");
        Intrinsics.checkNotNullParameter(session, "session");
        JSONObject jSONObject2 = new JSONObject();
        jSONObject2.put(Constants.APP_ID, appId);
        jSONObject2.put("os", "android");
        jSONObject2.put("did", did);
        jSONObject2.put("device_id", did);
        jSONObject2.put("template_id", templateId);
        Integer numValueOf = Integer.valueOf(hostId);
        Intrinsics.checkNotNullExpressionValue(numValueOf, "valueOf(hostId)");
        jSONObject2.put("host_id", numValueOf.intValue());
        jSONObject2.put("session", session);
        jSONObject2.put("share_channel", "chat_share_message_direct");
        JSONObject jSONObject3 = new JSONObject();
        jSONObject3.put("content-type", "application/json");
        jSONObject3.put("open-session", session);
        C2228691C4q.LIZIZ(bdpAppContext, "https://minigame.zijieapi.com/mgplatform/api/apps/share/share_message", "POST", jSONObject3, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject2), new InterfaceC1799260woT() { // from class: X.0woO
            @Override // X.InterfaceC1799260woT
            public final void LIZ(String state, String str, String str2) {
                int iOptInt;
                Intrinsics.checkNotNullParameter(state, "state");
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("getShareInfo-->resp-->state-->");
                sb2.append(state);
                sb2.append(",errMsg-->");
                sb2.append(str);
                sb2.append(",data-->");
                sb2.append(str2);
                BdpLogger.e("ShareModule", StringBuilderCache.release(sb2));
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append("http request error, state->");
                sb3.append(state);
                sb3.append(", errMsg->");
                sb3.append(str);
                String strRelease = StringBuilderCache.release(sb3);
                if (TextUtils.equals(state, "success") && str2 != null) {
                    JSONObject jSONObject4 = new JSONObject(str2);
                    JSONObject dataJsonObj = jSONObject4.optJSONObject("data");
                    strRelease = jSONObject4.optString("message");
                    Intrinsics.checkNotNullExpressionValue(strRelease, "jsonResp.optString(\"message\")");
                    iOptInt = jSONObject4.optInt("err_no");
                    if (iOptInt == 0) {
                        InterfaceC1799230woQ interfaceC1799230woQ = c1799190woM;
                        Intrinsics.checkNotNullExpressionValue(dataJsonObj, "dataJsonObj");
                        interfaceC1799230woQ.onSuccess(dataJsonObj);
                        return;
                    }
                } else {
                    iOptInt = -1;
                }
                c1799190woM.onFailed(iOptInt, strRelease);
            }
        });
    }

    @Override // X.InterfaceC1799230woQ
    public final void onFailed(int i, String str) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("getGameUserInfo onFailed-->");
        sb.append(i);
        sb.append("，");
        sb.append(str);
        BdpLogger.e("ShareModule", StringBuilderCache.release(sb));
        this.LIZ.callBackFailed(i, str);
    }

    public C1799200woN(ShareModule shareModule, UNBridgeContext uNBridgeContext, String str, String str2, String str3, String str4, String str5, JSONObject jSONObject) {
        this.LJII = shareModule;
        this.LIZ = uNBridgeContext;
        this.LIZIZ = str;
        this.LIZJ = str2;
        this.LIZLLL = str3;
        this.LJ = str4;
        this.LJFF = str5;
        this.LJI = jSONObject;
    }
}
