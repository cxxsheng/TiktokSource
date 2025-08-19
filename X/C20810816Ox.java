package X;

import com.bytedance.locallife.dito.core.AbsDitoPlugin;
import com.bytedance.locallife.pdp.action.GoodsDetailBizContainerActionProvider;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.16Ox, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes38.dex */
public class C20810816Ox implements C16PT {
    @Override // X.C16PT
    public final void LIZ(InterfaceC1916910zsE context) {
        Intrinsics.checkNotNullParameter(context, "context");
    }

    @Override // X.C16PT
    public List<AbsDitoPlugin> LIZIZ(InterfaceC1916910zsE context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return null;
    }

    @Override // X.C16PT
    public final GoodsDetailBizContainerActionProvider LIZJ(InterfaceC1916910zsE context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return new GoodsDetailBizContainerActionProvider(context.i(), context);
    }
}
