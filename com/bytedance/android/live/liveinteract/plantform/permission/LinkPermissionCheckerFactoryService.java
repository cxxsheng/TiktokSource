package com.bytedance.android.live.liveinteract.plantform.permission;

import X.C1GKE;
import X.InterfaceC315730CJc;
import com.bytedance.android.live.liveinteract.plantform.permission.model.OperateType;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes47.dex */
public class LinkPermissionCheckerFactoryService implements ILinkPermissionCheckerFactoryService {
    @Override // com.bytedance.android.live.liveinteract.plantform.permission.ILinkPermissionCheckerFactoryService
    public InterfaceC315730CJc createDyliteChecker(OperateType operateType, int i) {
        Intrinsics.checkNotNullParameter(operateType, "operateType");
        return new C1GKE(operateType, i);
    }
}
