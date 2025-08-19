package X;

import android.animation.AnimatorSet;
import android.content.Context;
import android.view.View;
import com.bytedance.android.ec.common.api.IECCommonService;
import com.bytedance.android.ec.sdk.ECSdk;
import com.bytedance.android.livesdk.livecommerce.dynamiccontext.LiveDynamicContext;
import kotlin.Lazy;
import kotlin.Unit;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONArray;
import org.json.JSONObject;

/* renamed from: X.1Gk3, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes48.dex */
public final class C2345001Gk3 {
    public static final /* synthetic */ int LIZ = 0;

    public static boolean LIZ(Context context, float[] fArr, float[] fArr2, View view, View view2, long j, View view3, Float f, Float f2, boolean z, AnimatorSet animatorSet, final Function0 function0) {
        Intrinsics.checkNotNullParameter(context, "context");
        if (fArr != null && fArr2 != null && fArr.length == 2 && fArr2.length == 2) {
            Lazy<LiveDynamicContext> lazy = LiveDynamicContext.LIZJ;
            InterfaceC624920OWh interfaceC624920OWhLIZ = C623880OSh.LIZ().LIZ();
            JSONObject jSONObject = new JSONObject();
            jSONObject.putOpt("source_loc_x", ArraysKt___ArraysKt.getOrNull(fArr, 0));
            jSONObject.putOpt("source_loc_y", ArraysKt___ArraysKt.getOrNull(fArr, 1));
            jSONObject.putOpt("destination_loc_x", ArraysKt___ArraysKt.getOrNull(fArr2, 0));
            jSONObject.putOpt("destination_loc_y", ArraysKt___ArraysKt.getOrNull(fArr2, 1));
            jSONObject.put("delay", j);
            jSONObject.putOpt("anim_layout_width", f);
            jSONObject.putOpt("anim_layout_height", f2);
            if (z) {
                JSONArray jSONArray = new JSONArray();
                jSONArray.put(0, 1.0d);
                jSONArray.put(1, 0.3d);
                jSONObject.put("scale_x", jSONArray);
                JSONArray jSONArray2 = new JSONArray();
                jSONArray2.put(0, 1.0d);
                jSONArray2.put(1, 0.3d);
                jSONObject.put("scale_y", jSONArray2);
            }
            interfaceC624920OWhLIZ.LIZ(context, new C0OSP("LiveList", "live_list_show_add_cart_motion", jSONObject), view3, null, new InterfaceC2346711Gmo() { // from class: X.1Gk4
                @Override // X.InterfaceC2346711Gmo
                public final void onFail(int i, String str) {
                }

                @Override // X.InterfaceC2346711Gmo
                public final void onSuccess() {
                    Function0<Unit> function02 = function0;
                    if (function02 != null) {
                        function02.invoke();
                    }
                }
            });
            return true;
        }
        if (view == null || view2 == null) {
            return false;
        }
        IECCommonService iECCommonService = (IECCommonService) ECSdk.INSTANCE.getService(IECCommonService.class);
        if (iECCommonService != null) {
            iECCommonService.addCartMotion(view, view2, j, null, Boolean.TRUE, view3, f, f2, animatorSet, function0);
        }
        return true;
    }
}
