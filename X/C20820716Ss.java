package X;

import android.os.SystemClock;
import androidx.lifecycle.MutableLiveData;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.bullet.service.base.ResourceInfo;
import com.bytedance.ies.ugc.aweme.cube.api.config.CubeContext;
import com.bytedance.ies.ugc.aweme.cube.api.i.ICubeListener;
import com.bytedance.ies.ugc.aweme.cube.api.model.CubeLynxError;
import com.bytedance.ies.ugc.aweme.dito.core.BaseDitoView;
import com.bytedance.ies.ugc.aweme.dito.data.DitoNode;
import com.bytedance.ies.ugc.aweme.dito.model.BaseDitoModel;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.16Ss, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes38.dex */
public final class C20820716Ss extends ICubeListener.Base {
    public final BaseDitoView<?> a;
    public boolean b;
    public long c;

    public C20820716Ss(BaseDitoView<?> currentView) {
        Intrinsics.checkNotNullParameter(currentView, "currentView");
        this.a = currentView;
    }

    @Override // com.bytedance.ies.ugc.aweme.cube.api.i.ICubeListener.Base, com.bytedance.ies.ugc.aweme.cube.api.i.ICubeListener
    public final void onLoadSuccess(CubeContext context) {
        Intrinsics.checkNotNullParameter(context, "context");
        super.onLoadSuccess(context);
        LIZ(true, context);
    }

    @Override // com.bytedance.ies.ugc.aweme.cube.api.i.ICubeListener.Base, com.bytedance.ies.ugc.aweme.cube.api.i.ICubeListener
    public final void onReceivedError(CubeContext context, CubeLynxError cubeLynxError) {
        Intrinsics.checkNotNullParameter(context, "context");
        super.onReceivedError(context, cubeLynxError);
        if (cubeLynxError != null) {
            if (cubeLynxError.getErrorCode() == 100 || cubeLynxError.getErrorCode() == 103 || cubeLynxError.getErrorCode() == 102) {
                LIZ(false, context);
            }
        }
    }

    public final void LIZ(boolean z, CubeContext cubeContext) {
        String str;
        Object obj;
        String str2;
        int iLJIJ;
        C1910320zhb c1910320zhb;
        ResourceInfo resourceInfo;
        DitoNode ditoNode;
        Map<String, String> template;
        C1910320zhb c1910320zhb2;
        MutableLiveData mutableLiveDataLJJJJZ = this.a.getDitoViewModel().g.LJJJJZ(1, "lynx_fmp_live_data");
        JSONObject jSONObject = new JSONObject();
        BaseDitoModel model = this.a.getModel();
        if (model == null || (c1910320zhb2 = model.LIZIZ) == null || (str = c1910320zhb2.LIZIZ) == null) {
            str = "";
        }
        JSONObject jSONObjectPut = jSONObject.put("viewTag", str);
        long jElapsedRealtime = 0;
        if (this.c != 0) {
            jElapsedRealtime = SystemClock.elapsedRealtime() - this.c;
        }
        JSONObject jSONObjectPut2 = jSONObjectPut.put("duration", String.valueOf(jElapsedRealtime));
        String str3 = ProfileManager.VERSION;
        if (!z) {
            obj = "0";
        } else {
            obj = ProfileManager.VERSION;
        }
        JSONObject jSONObjectPut3 = jSONObjectPut2.put("isSuccess", obj);
        BaseDitoModel model2 = this.a.getModel();
        Long lValueOf = null;
        if (model2 != null && (ditoNode = model2.LIZIZ.LIZ) != null && (template = ditoNode.getTemplate()) != null) {
            str2 = template.get("url");
        } else {
            str2 = null;
        }
        JSONObject jSONObjectPut4 = jSONObjectPut3.put("bundle", AnonymousClass0221.LIZ(str2));
        if (cubeContext != null && (resourceInfo = cubeContext.LJIILLIIL) != null) {
            lValueOf = Long.valueOf(resourceInfo.getVersion());
        }
        JSONObject jSONObjectPut5 = jSONObjectPut4.put("geckoId", lValueOf);
        BaseDitoModel model3 = this.a.getModel();
        if (model3 != null && (c1910320zhb = model3.LIZIZ) != null) {
            iLJIJ = c1910320zhb.LJIJ();
        } else {
            iLJIJ = 0;
        }
        JSONObject jSONObjectPut6 = jSONObjectPut5.put("position", iLJIJ);
        if (!this.b) {
            str3 = "0";
        }
        mutableLiveDataLJJJJZ.setValue(jSONObjectPut6.put("fromCache", str3));
    }
}
