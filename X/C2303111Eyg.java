package X;

import com.bytedance.android.bcm.api.model.BcmRawChain;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.xiaomi.mipush.sdk.MiPushMessage;
import org.json.JSONObject;

/* renamed from: X.1Eyg, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes47.dex */
public final class C2303111Eyg extends BcmRawChain.Item {
    public static final /* synthetic */ int LJII = 0;
    public JSONObject LJFF;
    public JSONObject LJI;

    @Override // com.bytedance.android.bcm.api.model.BcmRawChain.Item
    public final JSONObject LIZ() {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("btm", getBtm());
            jSONObject.put("btm_show_id", getBtmShowId());
            if (this.LJFF != null || this.LJI != null) {
                JSONObject jSONObject2 = new JSONObject();
                try {
                    jSONObject2.put("page", this.LJFF);
                    jSONObject2.put("unit", this.LJI);
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.b.a.bc.im.cha5.DomainStandardItem", "tjson", "java/lang/Throwable", ProfileManager.VERSION);
                }
                jSONObject.put(MiPushMessage.KEY_CONTENT, jSONObject2);
            }
            jSONObject.put("jump_with_token", this.LIZLLL);
            return jSONObject;
        } catch (Throwable th2) {
            CatcherTrace.reportThrowable(th2, "c.b.a.bc.im.cha5.DomainStandardItem", "tjson", "java/lang/Throwable", ProfileManager.VERSION);
            return jSONObject;
        }
    }
}
