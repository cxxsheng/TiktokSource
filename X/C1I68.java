package X;

import android.content.Context;
import com.bytedance.android.live.liveinteract.plantform.permission.model.LinkCheckResult;
import com.bytedance.android.live.liveinteract.plantform.permission.model.OperateType;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1I68, reason: invalid class name */
/* loaded from: classes49.dex */
public final class C1I68 implements InterfaceC315730CJc {
    public final Context LIZ;
    public final OperateType LIZIZ;
    public final int LIZJ;
    public final boolean LIZLLL;

    @Override // X.InterfaceC315730CJc
    public final InterfaceC315720CJb<LinkCheckResult> LIZ(InterfaceC315720CJb<LinkCheckResult> interfaceC315720CJb) {
        return new C1I6G(this);
    }

    public C1I68(Context context, OperateType operateType, int i, boolean z) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(operateType, "operateType");
        this.LIZ = context;
        this.LIZIZ = operateType;
        this.LIZJ = i;
        this.LIZLLL = z;
    }
}
