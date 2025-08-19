package X;

import com.bytedance.android.ecom.arch.slice.action.ActionContext;
import com.bytedance.android.ecom.arch.slice.action.ActionUIContext;
import com.bytedance.android.ecom.arch.slice.action.CheckParamResult;
import com.bytedance.android.ecom.arch.slice.action.SlcCommonAction;
import com.bytedance.android.shopping.anchorv4.vm.AnchorV4VM;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0D0l, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public final class C336360D0l extends AbstractC327660Cm9<C336340D0j> {
    public final AnchorV4VM a;

    public C336360D0l(AnchorV4VM anchorV4VM) {
        Intrinsics.checkNotNullParameter(anchorV4VM, "anchorV4VM");
        this.a = anchorV4VM;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v10, types: [X.0D0j] */
    @Override // com.bytedance.android.ecom.arch.slice.action.CommonActionHandler
    public final CheckParamResult<C336340D0j> checkParam(SlcCommonAction action, Map<String, ? extends Object> map, ActionUIContext actionUIContext) {
        Map map2;
        C330710Cr4 c330710Cr4LJII;
        List list;
        Map map3;
        Intrinsics.checkNotNullParameter(action, "action");
        CheckParamResult.Companion companion = CheckParamResult.Companion;
        String c336340D0j = null;
        if (map != null) {
            Object obj = map.get("update_params");
            if (obj instanceof Map) {
                map2 = (Map) obj;
            } else {
                map2 = null;
            }
            Object obj2 = map.get("btm_fields");
            if ((obj2 instanceof Map) && (map3 = (Map) obj2) != null) {
                c330710Cr4LJII = C0D0O.LJII(map3);
            } else {
                c330710Cr4LJII = null;
            }
            Object obj3 = map.get("update_pass_through");
            if (obj3 instanceof List) {
                list = (List) obj3;
            } else {
                list = null;
            }
            Object obj4 = map.get("sku_schema");
            if (obj4 instanceof String) {
                c336340D0j = (String) obj4;
            }
            c336340D0j = new C336340D0j(map2, list, c336340D0j, c330710Cr4LJII);
        }
        return companion.normalResult(c336340D0j);
    }

    @Override // X.AbstractC327660Cm9, com.bytedance.android.ecom.arch.slice.action.CommonActionHandler
    public final void onHandle(ActionContext actionContext, SlcCommonAction action, Object obj, ActionUIContext actionUIContext) {
        Intrinsics.checkNotNullParameter(actionContext, "actionContext");
        Intrinsics.checkNotNullParameter(action, "action");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:15:0x003c A[PHI: r4
      0x003c: PHI (r4v23 java.lang.String) = (r4v0 java.lang.String), (r4v24 java.lang.String) binds: [B:14:0x003a, B:5:0x001e] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:177:0x03e4  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x0065 A[PHI: r4
      0x0065: PHI (r4v1 java.lang.String) = (r4v0 java.lang.String), (r4v23 java.lang.String) binds: [B:14:0x003a, B:16:0x0040] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Type inference failed for: r4v10, types: [X.0Cr4] */
    /* JADX WARN: Type inference failed for: r4v12, types: [X.0Cr4] */
    /* JADX WARN: Type inference failed for: r4v14 */
    /* JADX WARN: Type inference failed for: r4v6 */
    /* JADX WARN: Type inference failed for: r4v7 */
    @Override // com.bytedance.android.ecom.arch.slice.action.CommonActionHandler
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onHandle(com.bytedance.android.ecom.arch.slice.action.ActionContext r27, com.bytedance.android.ecom.arch.slice.action.SlcCommonAction r28, java.lang.Object r29, com.bytedance.android.ecom.arch.slice.action.ActionUIContext r30, com.bytedance.android.ecom.arch.slice.action.ExecuteContext r31) throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 1147
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C336360D0l.onHandle(com.bytedance.android.ecom.arch.slice.action.ActionContext, com.bytedance.android.ecom.arch.slice.action.SlcCommonAction, java.lang.Object, com.bytedance.android.ecom.arch.slice.action.ActionUIContext, com.bytedance.android.ecom.arch.slice.action.ExecuteContext):void");
    }
}
