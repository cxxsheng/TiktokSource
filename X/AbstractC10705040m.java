package X;

import com.bytedance.ies.ugc.aweme.dito.core.viewmodel.DitoViewModel;
import com.bytedance.ies.ugc.aweme.dito.model.BaseDitoModel;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.040m, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes12.dex */
public abstract class AbstractC10705040m implements InterfaceC944803fv {
    @Override // X.InterfaceC944803fv
    public final BaseDitoModel<?> LIZIZ(DitoViewModel viewModel, C1910320zhb treeNode) {
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        Intrinsics.checkNotNullParameter(treeNode, "treeNode");
        BaseDitoModel<?> baseDitoModelLIZ = C1908950zfO.LIZ(viewModel, treeNode, this);
        if (baseDitoModelLIZ == null) {
            return null;
        }
        return baseDitoModelLIZ;
    }

    /* JADX WARN: Code restructure failed: missing block: B:19:0x0055, code lost:
    
        if (r2 != null) goto L17;
     */
    @Override // X.InterfaceC944803fv
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final com.bytedance.ies.ugc.aweme.dito.core.BaseDitoView<?> LIZJ(android.content.Context r5, X.C1910320zhb r6, com.bytedance.ies.ugc.aweme.dito.core.viewmodel.DitoViewModel r7, com.bytedance.ies.ugc.aweme.dito.model.BaseDitoModel<?> r8) {
        /*
            r4 = this;
            java.lang.String r0 = "context"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r5, r0)
            java.lang.String r0 = "treeNode"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r6, r0)
            java.lang.String r0 = "viewModel"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r7, r0)
            java.lang.String r0 = "model"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r8, r0)
            java.util.Map r1 = r4.LIZ()
            com.bytedance.ies.ugc.aweme.dito.data.DitoNode r0 = r6.LIZ
            r3 = 0
            if (r0 == 0) goto L5a
            java.lang.String r0 = r0.getSubType()
        L21:
            java.lang.Object r0 = r1.get(r0)
            X.040n r0 = (X.InterfaceC10706040n) r0
            if (r0 == 0) goto L58
            kotlin.jvm.functions.Function2 r0 = r0.LIZ()
            if (r0 == 0) goto L58
            java.lang.Object r2 = r0.invoke(r5, r6)
            com.bytedance.ies.ugc.aweme.dito.core.BaseDitoView r2 = (com.bytedance.ies.ugc.aweme.dito.core.BaseDitoView) r2
        L35:
            java.util.Map<java.lang.String, java.lang.Object> r1 = r8.LIZLLL
            java.lang.String r0 = "fmp_invalid_tag"
            java.util.LinkedHashMap r1 = (java.util.LinkedHashMap) r1
            java.lang.Object r1 = r1.get(r0)
            boolean r0 = r1 instanceof java.lang.Boolean
            if (r0 != 0) goto L44
            r1 = r3
        L44:
            java.lang.Boolean r0 = java.lang.Boolean.TRUE
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
            if (r0 == 0) goto L55
            if (r2 == 0) goto L5c
            X.C2320308wI.LIZIZ(r2)
        L51:
            r2.LJJJJLL(r7, r8)
            return r2
        L55:
            if (r2 == 0) goto L5c
            goto L51
        L58:
            r2 = r3
            goto L35
        L5a:
            r0 = r3
            goto L21
        L5c:
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: X.AbstractC10705040m.LIZJ(android.content.Context, X.0zhb, com.bytedance.ies.ugc.aweme.dito.core.viewmodel.DitoViewModel, com.bytedance.ies.ugc.aweme.dito.model.BaseDitoModel):com.bytedance.ies.ugc.aweme.dito.core.BaseDitoView");
    }
}
