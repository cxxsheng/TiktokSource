package X;

import com.bytedance.frameworks.baselib.network.http.BaseHttpRequestInfo;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;

/* renamed from: X.0gNb, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final /* synthetic */ class C1167560gNb {
    public static C1167510gNW LIZ(InterfaceC1167540gNZ interfaceC1167540gNZ) {
        BaseHttpRequestInfo requestInfo = interfaceC1167540gNZ.getRequestInfo();
        if (requestInfo == null) {
            return null;
        }
        return (C1167510gNW) GsonProtectorUtils.fromJson(InterfaceC1167540gNZ.LLZIL, requestInfo.requestLog, C1167510gNW.class);
    }
}
