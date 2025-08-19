package X;

import android.content.Context;
import com.bytedance.android.live.liveinteract.plantform.permission.model.BaseCheckException;
import com.bytedance.android.live.liveinteract.plantform.permission.model.OperateType;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0BiT, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes52.dex */
public final class C299900BiT extends AbstractC299700Bi9 implements InterfaceC299710BiA {
    public final C299930BiW LIZIZ = new C299930BiW();

    @Override // X.InterfaceC299710BiA
    public final void LJIILLIIL(Context context, OperateType operateType, int i, final InterfaceC299770BiG interfaceC299770BiG) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(operateType, "operateType");
        this.LIZIZ.LJI(context, operateType, i, new InterfaceC299950BiY() { // from class: X.0BiU
            @Override // X.InterfaceC299950BiY
            public final void LLLLLLLLL(long j, OperateType operationType) {
                Intrinsics.checkNotNullParameter(operationType, "operationType");
                InterfaceC299770BiG interfaceC299770BiG2 = interfaceC299770BiG;
                if (interfaceC299770BiG2 != null) {
                    interfaceC299770BiG2.LLLLLLLLL(j, operationType);
                }
            }

            @Override // X.InterfaceC299950BiY
            public final void LLLLL(long j, OperateType operationType, BaseCheckException exception) {
                Intrinsics.checkNotNullParameter(operationType, "operationType");
                Intrinsics.checkNotNullParameter(exception, "exception");
                C299920BiV.LIZ(operationType, exception);
                InterfaceC299770BiG interfaceC299770BiG2 = interfaceC299770BiG;
                if (interfaceC299770BiG2 != null) {
                    interfaceC299770BiG2.LLLLL(j, operationType, exception);
                }
            }
        });
    }
}
