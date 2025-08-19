package X;

import com.bytedance.android.gamecp.common.utils.Sp;
import com.bytedance.gamecp.cloudgame_impl.jsb.CgUpdateDebugResidentShowStateResultModel;
import com.bytedance.gamecp.cloudgame_impl.providerv2.CGRuntimeProvider;
import com.bytedance.ies.web.jsbridge2.CallContext;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

/* renamed from: X.0PKT, reason: invalid class name */
/* loaded from: classes8.dex */
public final class C0PKT extends AbstractC667560Q0h<C0PKU, CgUpdateDebugResidentShowStateResultModel> {
    public final WeakReference<C19758012Bz> a;

    public C0PKT(WeakReference<C19758012Bz> runtime) {
        Intrinsics.checkNotNullParameter(runtime, "runtime");
        this.a = runtime;
    }

    @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod
    public final void invoke(Object obj, CallContext context) {
        CGRuntimeProvider cGRuntimeProvider;
        AnonymousClass1258 anonymousClass1258LJJIJL;
        C197406125h c197406125h;
        boolean zBooleanValue;
        C0PKU params = (C0PKU) obj;
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(context, "context");
        C19758012Bz c19758012Bz = this.a.get();
        if (c19758012Bz != null && (cGRuntimeProvider = (CGRuntimeProvider) c19758012Bz.LIZIZ(Reflection.getOrCreateKotlinClass(CGRuntimeProvider.class))) != null && (anonymousClass1258LJJIJL = cGRuntimeProvider.LJJIJL()) != null && (c197406125h = anonymousClass1258LJJIJL.LIZLLL) != null) {
            String strLIZ = params.LIZ();
            Boolean boolLIZIZ = params.LIZIZ();
            if (boolLIZIZ != null) {
                zBooleanValue = boolLIZIZ.booleanValue();
            } else {
                zBooleanValue = false;
            }
            if (C197406125h.p && strLIZ != null) {
                if (zBooleanValue) {
                    ArrayList<String> arrayList = C197406125h.r;
                    if (!arrayList.contains(strLIZ)) {
                        arrayList.add(strLIZ);
                    }
                } else {
                    ArrayList<String> arrayList2 = C197406125h.r;
                    if (arrayList2.contains(strLIZ)) {
                        arrayList2.remove(strLIZ);
                    }
                }
                C1791230wbW.LJII(Sp.LIZIZ(), "key_debug_panel_show_list", C197406125h.LJIIJJI());
                c197406125h.LJIIL();
            }
        }
        CgUpdateDebugResidentShowStateResultModel cgUpdateDebugResidentShowStateResultModel = new CgUpdateDebugResidentShowStateResultModel();
        cgUpdateDebugResidentShowStateResultModel.LIZ(CgUpdateDebugResidentShowStateResultModel.Code.Success);
        finishWithResult(cgUpdateDebugResidentShowStateResultModel);
    }
}
