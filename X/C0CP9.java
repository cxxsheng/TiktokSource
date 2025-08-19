package X;

import com.bytedance.android.live.liveinteract.plantform.permission.ILinkPermissionCheckerFactoryService;
import com.bytedance.android.live.liveinteract.plantform.permission.model.OperateType;
import com.bytedance.android.live.utility.ServiceManager;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0CP9, reason: invalid class name */
/* loaded from: classes52.dex */
public final class C0CP9 {
    public static final InterfaceC315730CJc LIZ(OperateType operateType, int i) {
        Intrinsics.checkNotNullParameter(operateType, "operateType");
        return ((ILinkPermissionCheckerFactoryService) ServiceManager.LJIIJ(ILinkPermissionCheckerFactoryService.class)).createDyliteChecker(operateType, i);
    }
}
