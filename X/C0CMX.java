package X;

import android.content.Context;
import com.bytedance.android.live.browser.jsbridge.base.UpdateLinkmicStatusResultModel;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.liveinteract.plantform.permission.model.BaseCheckException;
import com.bytedance.android.live.liveinteract.plantform.permission.model.LinkCheckResult;
import com.bytedance.android.live.liveinteract.plantform.permission.model.OperateType;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0CMX, reason: invalid class name */
/* loaded from: classes52.dex */
public final class C0CMX {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZ(Context context, final C0Q39 updateCallback) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(updateCallback, "updateCallback");
        ALogger.i("PermissionUtils", "checkPermission");
        OperateType operateType = OperateType.APPLY;
        InterfaceC315710CJa<LinkCheckResult> interfaceC315710CJa = new InterfaceC315710CJa<LinkCheckResult>() { // from class: X.0CMd
            @Override // X.InterfaceC315710CJa
            public final void onResult(LinkCheckResult linkCheckResult) {
                ALogger.i("PermissionUtils", "checkPermission onResult");
                updateCallback.LIZ(UpdateLinkmicStatusResultModel.Code.Success, "checkPermission success", null);
            }

            @Override // X.InterfaceC315710CJa
            public final void LIZ(BaseCheckException exception) {
                Intrinsics.checkNotNullParameter(exception, "exception");
                StringBuilder sb = StringBuilderCache.get();
                sb.append("checkPermission onFailure, ");
                sb.append(exception);
                ALogger.i("PermissionUtils", StringBuilderCache.release(sb));
                updateCallback.LIZ(UpdateLinkmicStatusResultModel.Code.Failed, "", null);
            }
        };
        ArrayList arrayList = new ArrayList();
        arrayList.add(C0CP9.LIZ(operateType, 2));
        arrayList.add(new C1GK9(context, operateType, 2));
        arrayList.add(new C1I66(context, operateType, 2));
        arrayList.add(new C1GKM(context));
        arrayList.add(new C1GK3(context, operateType, 2));
        arrayList.add(new C1I65(context, operateType, 2));
        arrayList.add(new C0CP7(context, operateType));
        C0CJY.LIZ(arrayList).LIZIZ(interfaceC315710CJa);
    }
}
