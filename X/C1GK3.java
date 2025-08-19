package X;

import android.content.Context;
import com.bytedance.android.live.liveinteract.plantform.permission.model.LinkCheckResult;
import com.bytedance.android.live.liveinteract.plantform.permission.model.OperateType;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1GK3, reason: invalid class name */
/* loaded from: classes47.dex */
public final class C1GK3 implements InterfaceC315730CJc {
    public final OperateType LIZ;
    public final int LIZIZ;

    @Override // X.InterfaceC315730CJc
    public final InterfaceC315720CJb<LinkCheckResult> LIZ(InterfaceC315720CJb<LinkCheckResult> interfaceC315720CJb) {
        return new C1GK1(this, interfaceC315720CJb);
    }

    public C1GK3(Context context, OperateType operateType, int i) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(operateType, "operateType");
        this.LIZ = operateType;
        this.LIZIZ = i;
    }
}
