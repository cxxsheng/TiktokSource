package X;

import android.content.Context;
import com.bytedance.android.live.liveinteract.plantform.permission.checker.KtvCameraServerChecker;
import com.bytedance.android.live.liveinteract.plantform.permission.model.LinkCheckResult;
import com.bytedance.android.live.liveinteract.plantform.permission.model.OperateType;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0CJZ, reason: invalid class name */
/* loaded from: classes52.dex */
public final class C0CJZ implements InterfaceC315730CJc {
    public final Context LIZ;
    public final OperateType LIZIZ;
    public final int LIZJ;
    public final IRoom LIZLLL;
    public final String LJ;
    public final boolean LJFF;

    @Override // X.InterfaceC315730CJc
    public final InterfaceC315720CJb<LinkCheckResult> LIZ(InterfaceC315720CJb<LinkCheckResult> interfaceC315720CJb) {
        return new KtvCameraServerChecker(this, interfaceC315720CJb);
    }

    public C0CJZ(Context context, OperateType operateType, int i, IRoom room, String toUserId, boolean z) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(operateType, "operateType");
        Intrinsics.checkNotNullParameter(room, "room");
        Intrinsics.checkNotNullParameter(toUserId, "toUserId");
        this.LIZ = context;
        this.LIZIZ = operateType;
        this.LIZJ = i;
        this.LIZLLL = room;
        this.LJ = toUserId;
        this.LJFF = z;
    }
}
