package X;

import com.bytedance.gamecp.cloudgame_impl.jsb.CgGetDebugResidentShowListResultModel;
import com.bytedance.gamecp.cloudgame_impl.providerv2.CGRuntimeProvider;
import com.bytedance.ies.web.jsbridge2.CallContext;
import com.google.gson.JsonObject;
import com.google.gson.annotations.SerializedName;
import java.lang.ref.WeakReference;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

/* renamed from: X.0PHk, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C646530PHk extends AbstractC667490Q0a<JsonObject, CgGetDebugResidentShowListResultModel> {
    public final WeakReference<C19758012Bz> a;

    public C646530PHk(WeakReference<C19758012Bz> runtime) {
        Intrinsics.checkNotNullParameter(runtime, "runtime");
        this.a = runtime;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v2, types: [X.0PFu] */
    @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod
    public final void invoke(Object params, CallContext context) {
        AnonymousClass1258 anonymousClass1258LJJIJL;
        String strLJIIJJI;
        CGRuntimeProvider cGRuntimeProvider;
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(context, "context");
        C19758012Bz c19758012Bz = this.a.get();
        if (c19758012Bz != null && (cGRuntimeProvider = (CGRuntimeProvider) c19758012Bz.LIZIZ(Reflection.getOrCreateKotlinClass(CGRuntimeProvider.class))) != null) {
            anonymousClass1258LJJIJL = cGRuntimeProvider.LJJIJL();
        } else {
            anonymousClass1258LJJIJL = null;
        }
        CgGetDebugResidentShowListResultModel cgGetDebugResidentShowListResultModel = new CgGetDebugResidentShowListResultModel();
        cgGetDebugResidentShowListResultModel.LIZ(CgGetDebugResidentShowListResultModel.Code.Success);
        ?? r1 = new Object() { // from class: X.0PFu

            @SerializedName("showFunctionList")
            public String LIZ;

            public final void LIZ(String str) {
                this.LIZ = str;
            }
        };
        if (anonymousClass1258LJJIJL == null || anonymousClass1258LJJIJL.LIZLLL == null || (strLJIIJJI = C197406125h.LJIIJJI()) == null) {
            strLJIIJJI = "";
        }
        r1.LIZ(strLJIIJJI);
        cgGetDebugResidentShowListResultModel.LIZIZ(r1);
        finishWithResult(cgGetDebugResidentShowListResultModel);
    }
}
