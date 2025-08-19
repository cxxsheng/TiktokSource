package X;

import android.os.SystemClock;
import androidx.lifecycle.MutableLiveData;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.bullet.service.base.ResourceInfo;
import com.bytedance.ies.ugc.aweme.cube.api.config.CubeContext;
import com.bytedance.ies.ugc.aweme.cube.api.i.ICubeListener;
import com.bytedance.ies.ugc.aweme.cube.api.model.CubeLynxError;
import com.bytedance.ies.ugc.aweme.dito.core.viewmodel.DitoViewModel;
import com.bytedance.ies.ugc.aweme.dito.data.DitoNode;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.16Sn, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes38.dex */
public final class C20820216Sn extends ICubeListener.Base {
    public final DitoViewModel a;
    public final String b;
    public final DitoNode c;
    public final int d;
    public long e;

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
        String str2;
        ResourceInfo resourceInfo;
        Map<String, String> template;
        MutableLiveData mutableLiveDataLJJJJZ = this.a.g.LJJJJZ(1, "lynx_fmp_live_data");
        JSONObject jSONObjectPut = new JSONObject().put("viewTag", this.b);
        long jElapsedRealtime = 0;
        if (this.e != 0) {
            jElapsedRealtime = SystemClock.elapsedRealtime() - this.e;
        }
        JSONObject jSONObjectPut2 = jSONObjectPut.put("duration", String.valueOf(jElapsedRealtime));
        if (!z) {
            str = "0";
        } else {
            str = ProfileManager.VERSION;
        }
        JSONObject jSONObjectPut3 = jSONObjectPut2.put("isSuccess", str);
        DitoNode ditoNode = this.c;
        Long lValueOf = null;
        if (ditoNode != null && (template = ditoNode.getTemplate()) != null) {
            str2 = template.get("url");
        } else {
            str2 = null;
        }
        JSONObject jSONObjectPut4 = jSONObjectPut3.put("bundle", AnonymousClass0221.LIZ(str2));
        if (cubeContext != null && (resourceInfo = cubeContext.LJIILLIIL) != null) {
            lValueOf = Long.valueOf(resourceInfo.getVersion());
        }
        mutableLiveDataLJJJJZ.setValue(jSONObjectPut4.put("geckoId", lValueOf).put("position", this.d).put("fromCache", "0"));
    }

    public C20820216Sn(DitoViewModel ditoViewModel, String viewTag, DitoNode ditoNode, int i) {
        Intrinsics.checkNotNullParameter(ditoViewModel, "ditoViewModel");
        Intrinsics.checkNotNullParameter(viewTag, "viewTag");
        Intrinsics.checkNotNullParameter(ditoNode, "ditoNode");
        this.a = ditoViewModel;
        this.b = viewTag;
        this.c = ditoNode;
        this.d = i;
    }
}
