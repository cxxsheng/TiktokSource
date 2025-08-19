package X;

import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.base.utils.NativeDimenUtil;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.tt.miniapp.component.nativeview.ParamsProvider;
import org.json.JSONObject;

/* renamed from: X.0JSK, reason: invalid class name */
/* loaded from: classes4.dex */
public final class C0JSK {
    public final String LIZ;
    public final boolean LIZIZ;
    public final int LIZJ;
    public final int LIZLLL;
    public final int LJ;
    public final int LJFF;
    public final int LJI;
    public final boolean LJII;
    public final boolean LJIIIIZZ;
    public final boolean LJIIIZ;
    public final boolean LJIIJ;

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ReaderViewModel{unitId='");
        sb.append(this.LIZ);
        sb.append('\'');
        sb.append(", hasPosition=");
        sb.append(this.LIZIZ);
        sb.append(", left=");
        sb.append(this.LIZJ);
        sb.append(", top=");
        sb.append(this.LIZLLL);
        sb.append(", width=");
        sb.append(this.LJ);
        sb.append(", height=");
        sb.append(this.LJFF);
        sb.append(", zIndex=");
        sb.append(this.LJI);
        sb.append(", hasZIndex=");
        sb.append(this.LJII);
        sb.append(", isFixed=");
        sb.append(this.LJIIIIZZ);
        sb.append(", hasFixed=");
        sb.append(this.LJIIIZ);
        sb.append('}');
        return StringBuilderCache.release(sb);
    }

    public C0JSK(ParamsProvider paramsProvider) {
        try {
            JSONObject jSONObjectAsJsonObj = paramsProvider.asJsonObj();
            jSONObjectAsJsonObj.optString("schemaId");
            jSONObjectAsJsonObj.optJSONObject("initialParams");
            jSONObjectAsJsonObj.optJSONObject("globalProps");
            jSONObjectAsJsonObj.optString("embedId");
            JSONObject jSONObjectOptJSONObject = jSONObjectAsJsonObj.optJSONObject("position");
            this.LIZ = jSONObjectAsJsonObj.optString("unitId");
            if (jSONObjectOptJSONObject != null) {
                this.LIZIZ = true;
                this.LIZJ = NativeDimenUtil.convertRxToPx(jSONObjectOptJSONObject.optInt("left", 0));
                this.LIZLLL = NativeDimenUtil.convertRxToPx(jSONObjectOptJSONObject.optInt("top", 0));
                this.LJ = NativeDimenUtil.convertRxToPx(jSONObjectOptJSONObject.optInt("width", 0));
                this.LJFF = NativeDimenUtil.convertRxToPx(jSONObjectOptJSONObject.optInt("height", 0));
            }
            if (jSONObjectAsJsonObj.has("zIndex")) {
                this.LJII = true;
                this.LJI = jSONObjectAsJsonObj.optInt("zIndex");
            }
            if (jSONObjectAsJsonObj.has("fixed")) {
                this.LJIIIZ = true;
                this.LJIIIIZZ = jSONObjectAsJsonObj.optBoolean("fixed");
            }
            this.LJIIJ = jSONObjectAsJsonObj.optBoolean("isInScrollView");
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.bd.ap.m.rea1.dom.mo.ReaderViewModel", "<i", "java/lang/Exception", ProfileManager.VERSION);
            BdpLogger.e("ReaderViewModel", e);
        }
    }
}
