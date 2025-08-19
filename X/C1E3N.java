package X;

import com.bytedance.android.live.core.monitor.SafetyGuard;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.JSONArrayProtectorUtils;
import com.bytedance.mt.protector.impl.JSONObjectProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.text.Charsets;
import org.json.JSONArray;
import org.json.JSONObject;

/* renamed from: X.1E3N, reason: invalid class name */
/* loaded from: classes46.dex */
public final class C1E3N extends C1E3Q<C1E3T> {
    public volatile boolean LJI;

    public final void LJ() {
        LIZJ("finishTalking come");
        if (LIZIZ()) {
            int iSendDirective = this.LIZLLL.sendDirective(1100, "");
            if (iSendDirective == 0) {
                this.LIZIZ.compareAndSet(3, 4);
                return;
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append("finish talking failed. ret=");
            sb.append(iSendDirective);
            LIZLLL(StringBuilderCache.release(sb));
        }
    }

    public static Pair LJFF(byte[] bArr) {
        String string;
        JSONObject jSONObject;
        try {
            JSONObject jSONObject2 = new JSONObject(new String(bArr, Charsets.UTF_8));
            String strOptString = jSONObject2.optString("reqid");
            JSONArray jSONArrayOptJSONArray = jSONObject2.optJSONArray("result");
            if (jSONArrayOptJSONArray == null || (jSONObject = JSONArrayProtectorUtils.getJSONObject(jSONArrayOptJSONArray, 0)) == null || (string = JSONObjectProtectorUtils.getString(jSONObject, "text")) == null) {
                string = "";
            }
            return TuplesKt.to(strOptString, string);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.l.liv1.voi1.rad.asr.MultiLinkAsrEngine", "gasrres", "java/lang/Exception", ProfileManager.VERSION);
            SafetyGuard.ensureNotReachHere("AnchorAsr get asr result failed", null, e);
            return null;
        }
    }
}
