package X;

import android.content.Context;
import com.bytedance.android.live.liveinteract.plantform.permission.model.LinkCheckResult;
import com.bytedance.android.live.liveinteract.plantform.permission.model.OperateType;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1I65, reason: invalid class name */
/* loaded from: classes49.dex */
public final class C1I65 implements InterfaceC315730CJc {
    public final Context LIZ;
    public final OperateType LIZIZ;
    public final int LIZJ;
    public final boolean LIZLLL;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public C1I65(Context context, OperateType operateType) {
        this(context, operateType, 2);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(operateType, "operateType");
    }

    @Override // X.InterfaceC315730CJc
    public final InterfaceC315720CJb<LinkCheckResult> LIZ(InterfaceC315720CJb<LinkCheckResult> interfaceC315720CJb) {
        return new C1I62(this, interfaceC315720CJb);
    }

    public C1I65(Context context, OperateType operateType, int i) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(operateType, "operateType");
        this.LIZ = context;
        this.LIZIZ = operateType;
        this.LIZJ = i;
        this.LIZLLL = true;
    }
}
