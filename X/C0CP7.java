package X;

import android.content.Context;
import com.bytedance.android.live.liveinteract.plantform.permission.model.LinkCheckResult;
import com.bytedance.android.live.liveinteract.plantform.permission.model.OperateType;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0CP7, reason: invalid class name */
/* loaded from: classes52.dex */
public final class C0CP7 implements InterfaceC315730CJc {
    @Override // X.InterfaceC315730CJc
    public final InterfaceC315720CJb<LinkCheckResult> LIZ(InterfaceC315720CJb<LinkCheckResult> interfaceC315720CJb) {
        return new C0CP8(this, interfaceC315720CJb);
    }

    public C0CP7(Context context, OperateType operateType) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(operateType, "operateType");
    }
}
