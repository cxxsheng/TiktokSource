package X;

import android.content.Context;
import com.bytedance.android.live.liveinteract.plantform.permission.model.LinkCheckResult;
import com.bytedance.android.live.liveinteract.plantform.permission.model.OperateType;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0CJX, reason: invalid class name */
/* loaded from: classes52.dex */
public final class C0CJX implements InterfaceC315730CJc {
    public final Context LIZ;
    public final OperateType LIZIZ;
    public final int LIZJ;
    public final int LIZLLL;
    public final IRoom LJ;
    public final String LJFF;
    public final String LJI;

    @Override // X.InterfaceC315730CJc
    public final InterfaceC315720CJb<LinkCheckResult> LIZ(InterfaceC315720CJb<LinkCheckResult> interfaceC315720CJb) {
        return new C0CJV(this, interfaceC315720CJb);
    }

    public C0CJX(Context context, OperateType operateType, int i, int i2, IRoom iRoom, String toUserId, String str, int i3) {
        toUserId = (i3 & 32) != 0 ? "0" : toUserId;
        str = (i3 & 256) != 0 ? null : str;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(operateType, "operateType");
        Intrinsics.checkNotNullParameter(toUserId, "toUserId");
        this.LIZ = context;
        this.LIZIZ = operateType;
        this.LIZJ = i;
        this.LIZLLL = i2;
        this.LJ = iRoom;
        this.LJFF = toUserId;
        this.LJI = str;
    }
}
