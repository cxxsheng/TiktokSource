package X;

import com.bytedance.locallife.dito.core.viewmodel.DitoViewModel;
import com.bytedance.locallife.dito.model.BaseDitoModel;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0zfG, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes32.dex */
public abstract class AbstractC1908870zfG implements InterfaceC1908820zfB {
    public boolean LIZ;

    @Override // X.InterfaceC1908820zfB
    public final BaseDitoModel<?> LIZJ(DitoViewModel viewModel, C1910330zhc treeNode) {
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        Intrinsics.checkNotNullParameter(treeNode, "treeNode");
        BaseDitoModel<?> baseDitoModelLIZ = C1908930zfM.LIZ(viewModel, treeNode, this);
        if (baseDitoModelLIZ != null) {
            if (this.LIZ) {
                baseDitoModelLIZ.LJ.put("fmp_invalid_tag", Boolean.TRUE);
            }
            return baseDitoModelLIZ;
        }
        return null;
    }

    /* JADX WARN: Code restructure failed: missing block: B:19:0x0055, code lost:
    
        if (r2 != null) goto L17;
     */
    @Override // X.InterfaceC1908820zfB
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final com.bytedance.locallife.dito.core.BaseDitoView<?> LIZIZ(android.content.Context r5, X.C1910330zhc r6, com.bytedance.locallife.dito.core.viewmodel.DitoViewModel r7, com.bytedance.locallife.dito.model.BaseDitoModel<?> r8) {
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
            com.bytedance.locallife.dito.data.DitoNode r0 = r6.LIZ
            r3 = 0
            if (r0 == 0) goto L5a
            java.lang.String r0 = r0.getSubType()
        L21:
            java.lang.Object r0 = r1.get(r0)
            X.0zb6 r0 = (X.InterfaceC1906290zb6) r0
            if (r0 == 0) goto L58
            kotlin.jvm.functions.Function2 r0 = r0.LIZ()
            if (r0 == 0) goto L58
            java.lang.Object r2 = r0.invoke(r5, r6)
            com.bytedance.locallife.dito.core.BaseDitoView r2 = (com.bytedance.locallife.dito.core.BaseDitoView) r2
        L35:
            java.util.Map<java.lang.String, java.lang.Object> r1 = r8.LJ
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
            X.C096Q.LIZIZ(r2)
        L51:
            r2.LJJJJI(r7, r8)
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
        throw new UnsupportedOperationException("Method not decompiled: X.AbstractC1908870zfG.LIZIZ(android.content.Context, X.0zhc, com.bytedance.locallife.dito.core.viewmodel.DitoViewModel, com.bytedance.locallife.dito.model.BaseDitoModel):com.bytedance.locallife.dito.core.BaseDitoView");
    }
}
