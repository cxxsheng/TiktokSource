package X;

import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.chain.Chain;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.appbase.netapi.base.ReqParamError;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.minigame.merge.netapi.apt.miniapp.service.AbsAnnouncementRequester;
import com.bytedance.mt.protector.impl.JSONArrayProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.ArrayList;
import java.util.HashMap;
import kotlin.jvm.internal.ALambdaS972S0100000_35;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0wOX, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes30.dex */
public final class C1783180wOX extends AbsAnnouncementRequester {
    @Override // com.bytedance.minigame.merge.netapi.apt.miniapp.service.AbsAnnouncementRequester
    public final <T> T parseAgree(JSONObject jSONObject) {
        return (T) Boolean.TRUE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1783180wOX(BdpAppContext context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX WARN: Type inference failed for: r6v0, types: [T, java.util.HashMap] */
    @Override // com.bytedance.minigame.merge.netapi.apt.miniapp.service.AbsAnnouncementRequester
    public final <T> T parseAncModelList(JSONObject jSONObject) {
        if (jSONObject == null) {
            return null;
        }
        JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("items");
        String md5 = jSONObject.optString("md5", "");
        ?? r6 = (T) new HashMap();
        Intrinsics.checkNotNullExpressionValue(md5, "md5");
        r6.put("md5", md5);
        if (jSONArrayOptJSONArray != null && jSONArrayOptJSONArray.length() != 0) {
            ArrayList arrayList = new ArrayList();
            int length = jSONArrayOptJSONArray.length();
            for (int i = 0; i < length; i++) {
                try {
                    JSONObject jsonObject = JSONArrayProtectorUtils.getJSONObject(jSONArrayOptJSONArray, i);
                    Intrinsics.checkNotNullExpressionValue(jsonObject, "jsonObject");
                    C1808600x3X c1808600x3XLIZ = C1808610x3Y.LIZ(jsonObject);
                    if (c1808600x3XLIZ != null) {
                        arrayList.add(c1808600x3XLIZ);
                    }
                } catch (JSONException e) {
                    CatcherTrace.reportThrowable(e, "c.mi.me.m.gam.ann3.ne.ann56", "paanc4modli", "org/json/JSONException", ProfileManager.VERSION);
                    BdpLogger.e("AnnouncementInfoRequester", "parseAncModelList error");
                    return r6;
                }
            }
            r6.put("items", arrayList);
        }
        return r6;
    }

    public final void LIZ(String id, C1783190wOY requestDataInterface) throws ReqParamError {
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(requestDataInterface, "requestDataInterface");
        Chain chainAgreeAnnouncementAgree = agreeAnnouncementAgree(id);
        chainAgreeAnnouncementAgree.runOnMain();
        chainAgreeAnnouncementAgree.map(new ALambdaS972S0100000_35(requestDataInterface, (InterfaceC1783200wOZ<Object>) 36)).start();
    }
}
