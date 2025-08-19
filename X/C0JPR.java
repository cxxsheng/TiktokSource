package X;

import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.base.utils.NativeDimenUtil;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.tt.miniapp.component.nativeview.ParamsProvider;
import org.json.JSONObject;

/* renamed from: X.0JPR, reason: invalid class name */
/* loaded from: classes4.dex */
public final class C0JPR {
    public final String LIZ;
    public final JSONObject LIZIZ;
    public final JSONObject LIZJ;
    public final String LIZLLL;
    public boolean LJ;
    public int LJFF;
    public int LJI;
    public final int LJII;
    public final int LJIIIIZZ;
    public int LJIIIZ;
    public boolean LJIIJ;
    public boolean LJIIJJI;
    public boolean LJIIL;
    public boolean LJIILIIL;

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("LynxViewModel{unitId='");
        sb.append(this.LIZLLL);
        sb.append('\'');
        sb.append(", hasPosition=");
        sb.append(this.LJ);
        sb.append(", left=");
        sb.append(this.LJFF);
        sb.append(", top=");
        sb.append(this.LJI);
        sb.append(", width=");
        sb.append(this.LJII);
        sb.append(", height=");
        sb.append(this.LJIIIIZZ);
        sb.append(", zIndex=");
        sb.append(this.LJIIIZ);
        sb.append(", hasZIndex=");
        sb.append(this.LJIIJ);
        sb.append(", isFixed=");
        sb.append(this.LJIIJJI);
        sb.append(", hasFixed=");
        sb.append(this.LJIIL);
        sb.append('}');
        return StringBuilderCache.release(sb);
    }

    public C0JPR(ParamsProvider paramsProvider) {
        try {
            JSONObject jSONObjectAsJsonObj = paramsProvider.asJsonObj();
            this.LIZ = jSONObjectAsJsonObj.optString("schemaId");
            this.LIZIZ = jSONObjectAsJsonObj.optJSONObject("initialParams");
            this.LIZJ = jSONObjectAsJsonObj.optJSONObject("globalProps");
            jSONObjectAsJsonObj.optString("embedId");
            JSONObject jSONObjectOptJSONObject = jSONObjectAsJsonObj.optJSONObject("position");
            this.LIZLLL = jSONObjectAsJsonObj.optString("unitId");
            if (jSONObjectOptJSONObject != null) {
                this.LJ = true;
                this.LJFF = NativeDimenUtil.convertRxToPx(jSONObjectOptJSONObject.optInt("left", 0));
                this.LJI = NativeDimenUtil.convertRxToPx(jSONObjectOptJSONObject.optInt("top", 0));
                this.LJII = NativeDimenUtil.convertRxToPx(jSONObjectOptJSONObject.optInt("width", 0));
                this.LJIIIIZZ = NativeDimenUtil.convertRxToPx(jSONObjectOptJSONObject.optInt("height", 0));
            }
            if (jSONObjectAsJsonObj.has("zIndex")) {
                this.LJIIJ = true;
                this.LJIIIZ = jSONObjectAsJsonObj.optInt("zIndex");
            }
            if (jSONObjectAsJsonObj.has("fixed")) {
                this.LJIIL = true;
                this.LJIIJJI = jSONObjectAsJsonObj.optBoolean("fixed");
            }
            this.LJIILIIL = jSONObjectAsJsonObj.optBoolean("isInScrollView");
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.bd.ap.m.ann1.lyn32.lyn27", "<i", "java/lang/Exception", ProfileManager.VERSION);
            BdpLogger.e("LynxViewModel", e);
        }
    }
}
