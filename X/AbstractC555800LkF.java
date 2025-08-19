package X;

import android.content.Context;
import android.view.View;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.im.picker.ChangeType;
import com.ss.android.ugc.aweme.im.service.utils.IMLog2;
import com.ss.android.ugc.aweme.im.service.utils.IMModuleTag;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0LkF, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes6.dex */
public abstract class AbstractC555800LkF extends AbstractC549520La7 {
    @Override // X.C0MRD
    public InterfaceC1838620xpx LIZ() {
        return null;
    }

    @Override // X.C0MRD
    public InterfaceC1838610xpw LIZIZ() {
        return null;
    }

    @Override // X.C0MRD
    public final void LIZLLL() {
    }

    @Override // X.C0MRD
    public final InterfaceC1838620xpx LJ() {
        return null;
    }

    @Override // X.C0MRD
    public final InterfaceC1749210vVk LJFF() {
        return null;
    }

    public void LJIILIIL(C1842120xvb model) {
        InterfaceC555920LkR interfaceC555920LkRLIZ;
        Intrinsics.checkNotNullParameter(model, "model");
        IMModuleTag iMModuleTag = IMModuleTag.PICKER;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("changeSelectedState isChecked = ");
        sb.append(model.LJ);
        IMLog2.LJIIJ(iMModuleTag, StringBuilderCache.release(sb), null);
        InterfaceC1838040xp1 interfaceC1838040xp1 = this.LIZ;
        if (interfaceC1838040xp1 != null && (interfaceC555920LkRLIZ = interfaceC1838040xp1.LIZ()) != null) {
            interfaceC555920LkRLIZ.LIZIZ(CollectionsKt__CollectionsJVMKt.listOf(new C0MQ6(C1842120xvb.LIZ(model, !model.LJ, 111), "DefaultMultiSelectCellRender", ChangeType.CHECK_STATE)));
        }
    }

    @Override // X.C0MR9
    public final void LJIIJ(View view, C1842120xvb model) {
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(model, "model");
        LJIILIIL(model);
    }

    @Override // X.AbstractC549510La6
    public final void LJIIL(Context context, C1842120xvb model) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(model, "model");
        LJIILIIL(model);
    }
}
