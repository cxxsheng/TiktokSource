package X;

import android.content.Context;
import com.bytedance.android.live.liveinteract.plantform.permission.model.LinkCheckResult;
import com.bytedance.android.live.liveinteract.plantform.permission.model.OperateType;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1I66, reason: invalid class name */
/* loaded from: classes49.dex */
public final class C1I66 implements InterfaceC315730CJc {
    public final Context LIZ;
    public final OperateType LIZIZ;
    public final int LIZJ;

    @Override // X.InterfaceC315730CJc
    public final InterfaceC315720CJb<LinkCheckResult> LIZ(InterfaceC315720CJb<LinkCheckResult> interfaceC315720CJb) {
        return new C1I6C(this, interfaceC315720CJb);
    }

    public C1I66(Context context, OperateType operateType, int i) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(operateType, "operateType");
        this.LIZ = context;
        this.LIZIZ = operateType;
        this.LIZJ = i;
    }
}
