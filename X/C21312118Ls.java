package X;

import com.bytedance.timon.calendar.ICalendarEventCallback;
import com.bytedance.timon.calendar.ResultCode;
import com.bytedance.ug.sdk.luckycat.api.depend.SDKResultCode;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.18Ls, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes40.dex */
public final class C21312118Ls implements ICalendarEventCallback {
    public final /* synthetic */ InterfaceC21308618Kj LIZ;

    public C21312118Ls(InterfaceC21308618Kj interfaceC21308618Kj) {
        this.LIZ = interfaceC21308618Kj;
    }

    @Override // com.bytedance.timon.calendar.ICalendarEventCallback
    public final void onResult(boolean z, ResultCode errorCode, String msg) {
        Intrinsics.checkNotNullParameter(errorCode, "errorCode");
        Intrinsics.checkNotNullParameter(msg, "msg");
        InterfaceC21308618Kj interfaceC21308618Kj = this.LIZ;
        int value = errorCode.getValue();
        SDKResultCode sDKResultCode = SDKResultCode.Success;
        if (value != sDKResultCode.getValue()) {
            sDKResultCode = SDKResultCode.NoPermission;
            if (value != sDKResultCode.getValue()) {
                sDKResultCode = SDKResultCode.ArgumentError;
                if (value != sDKResultCode.getValue()) {
                    sDKResultCode = SDKResultCode.NoAccount;
                    if (value != sDKResultCode.getValue()) {
                        sDKResultCode = SDKResultCode.NotFound;
                        if (value != sDKResultCode.getValue()) {
                            sDKResultCode = SDKResultCode.StoreError;
                            if (value != sDKResultCode.getValue()) {
                                sDKResultCode = SDKResultCode.NoRequestPermissionInvoker;
                                if (value != sDKResultCode.getValue()) {
                                    sDKResultCode = SDKResultCode.Unknown;
                                }
                            }
                        }
                    }
                }
            }
        }
        interfaceC21308618Kj.LIZ(z, sDKResultCode, msg);
    }
}
