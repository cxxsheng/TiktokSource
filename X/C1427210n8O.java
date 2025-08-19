package X;

import android.app.Activity;
import com.bytedance.android.live.browser.jsbridge.newmethods.CheckPermissionResultModel;
import com.bytedance.ies.web.jsbridge2.CallContext;
import java.util.List;
import java.util.Map;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0n8O, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1427210n8O extends AbstractC1411360mip<C1427230n8Q, CheckPermissionResultModel> {
    public static CheckPermissionResultModel LJIIIIZZ(String str) {
        CheckPermissionResultModel checkPermissionResultModel = new CheckPermissionResultModel();
        checkPermissionResultModel.LIZ(CheckPermissionResultModel.Code.Success);
        checkPermissionResultModel.LIZJ(str);
        checkPermissionResultModel.LIZIZ("SUCCESS");
        return checkPermissionResultModel;
    }

    @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod
    public final void invoke(Object obj, CallContext context) {
        C1427230n8Q params = (C1427230n8Q) obj;
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(context, "context");
        Activity activityLIZ = C1295704vQ.LIZ(context.getContext());
        if (activityLIZ == null) {
            finishWithFailure();
            return;
        }
        String strLIZ = params.LIZ();
        if (Intrinsics.areEqual(strLIZ, "notification")) {
            if (C0HDE.LIZIZ(activityLIZ)) {
                finishWithResult(LJIIIIZZ(C1483650obQ.LIZIZ));
                return;
            } else {
                finishWithResult(LJIIIIZZ(C1483650obQ.LIZJ));
                return;
            }
        }
        Map<String, List<String>> map = C1483650obQ.LIZ;
        if (CollectionsKt___CollectionsKt.contains(map.keySet(), strLIZ)) {
            InterfaceC2273311Dri interfaceC2273311Dri = new InterfaceC2273311Dri() { // from class: X.0n8P
                @Override // X.InterfaceC2273311Dri
                public final void LIZ(String... permissions) {
                    Intrinsics.checkNotNullParameter(permissions, "permissions");
                    C1427210n8O c1427210n8O = this.LIZ;
                    String str = C1483650obQ.LIZLLL;
                    c1427210n8O.getClass();
                    c1427210n8O.finishWithResult(C1427210n8O.LJIIIIZZ(str));
                }

                @Override // X.InterfaceC2273311Dri
                public final void LIZJ(String... permissions) {
                    Intrinsics.checkNotNullParameter(permissions, "permissions");
                    C1427210n8O c1427210n8O = this.LIZ;
                    String str = C1483650obQ.LIZIZ;
                    c1427210n8O.getClass();
                    c1427210n8O.finishWithResult(C1427210n8O.LJIIIIZZ(str));
                }

                @Override // X.InterfaceC2273311Dri
                public final void LIZLLL(String... permissions) {
                    Intrinsics.checkNotNullParameter(permissions, "permissions");
                    C1427210n8O c1427210n8O = this.LIZ;
                    String str = C1483650obQ.LIZJ;
                    c1427210n8O.getClass();
                    c1427210n8O.finishWithResult(C1427210n8O.LJIIIIZZ(str));
                }
            };
            List<String> list = map.get(params.LIZ());
            Intrinsics.checkNotNull(list);
            String[] strArr = (String[]) list.toArray(new String[0]);
            if (strArr == null) {
                interfaceC2273311Dri.LIZJ(strArr);
            }
            Map<String, InterfaceC454930Hlw> map2 = C454900Hlt.LIZIZ;
            if (!C454940Hlx.LIZ.LIZIZ()) {
                if (C19591211e7.LIZ(activityLIZ, strArr)) {
                    interfaceC2273311Dri.LIZJ(strArr);
                    return;
                } else if (C197309121o.LJFF(activityLIZ, strArr)) {
                    interfaceC2273311Dri.LIZLLL(strArr);
                    return;
                } else {
                    interfaceC2273311Dri.LIZ(strArr);
                    return;
                }
            }
            C1776980wEX c1776980wEX = C1427240n8R.LIZ;
            c1776980wEX.getClass();
            for (String str : strArr) {
                if (!c1776980wEX.LIZ(activityLIZ, str)) {
                    if (C197309121o.LJFF(activityLIZ, strArr)) {
                        interfaceC2273311Dri.LIZLLL(strArr);
                        return;
                    } else {
                        interfaceC2273311Dri.LIZ(strArr);
                        return;
                    }
                }
            }
            interfaceC2273311Dri.LIZJ(strArr);
            return;
        }
        throw new IllegalArgumentException("Unsupported permission operation");
    }
}
