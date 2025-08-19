package X;

import X.C1823060xQr;
import X.InterfaceC1822700xQH;
import com.bytedance.android.xr.interaction.chain.OperationManager;
import com.bytedance.android.xr.interaction.model.XRStickerMessage;
import com.ss.android.ugc.aweme.compat.nullable.Observer;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0xQz, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public final class C1823140xQz<T> implements Observer {
    public static final C1823140xQz<T> a = new C1823140xQz<>();

    @Override // androidx.lifecycle.Observer
    public final void onChanged(Object obj) {
        final C693630R2o c693630R2o = (C693630R2o) obj;
        if (c693630R2o != null) {
            c693630R2o.checkHandled(new Function1<Effect, Unit>() { // from class: com.bytedance.android.xr.business.effect.panel.view.XRStickerFragment$provideListViewModel$1$1$1$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                /* JADX WARN: Multi-variable type inference failed */
                {
                    super(1);
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(Effect effect) {
                    Effect it = effect;
                    Intrinsics.checkNotNullParameter(it, "it");
                    OperationManager operationManager = OperationManager.LIZ;
                    C1823060xQr c1823060xQr = new C1823060xQr(c693630R2o.peekContent(), XRStickerMessage.MSG_DOWNLOAD_FAIL);
                    InterfaceC1822700xQH interfaceC1822700xQHLIZJ = OperationManager.LIZJ(1);
                    if (interfaceC1822700xQHLIZJ != null) {
                        interfaceC1822700xQHLIZJ.LJ(c1823060xQr);
                    }
                    return Unit.INSTANCE;
                }
            });
        }
    }
}
