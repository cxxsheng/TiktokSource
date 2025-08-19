package X;

import android.app.Activity;
import com.bytedance.android.live.browser.jsbridge.newmethods.RequestPermissionResultModel;
import com.bytedance.ies.web.jsbridge2.CallContext;
import java.util.List;
import java.util.Map;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0n8K, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1427170n8K extends AbstractC1411460miz<C1427200n8N, RequestPermissionResultModel> {
    public static RequestPermissionResultModel LJIIIIZZ(String str) {
        RequestPermissionResultModel requestPermissionResultModel = new RequestPermissionResultModel();
        requestPermissionResultModel.LIZ(RequestPermissionResultModel.Code.Success);
        requestPermissionResultModel.LIZIZ("SUCCESS");
        requestPermissionResultModel.LIZJ(str);
        return requestPermissionResultModel;
    }

    @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod
    public final void invoke(Object obj, CallContext context) {
        C1427200n8N params = (C1427200n8N) obj;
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
                C2273301Drh.LIZ(activityLIZ, new InterfaceC2273311Dri() { // from class: X.0n8L
                    @Override // X.InterfaceC2273311Dri
                    public final void LIZ(String... permissions) {
                        Intrinsics.checkNotNullParameter(permissions, "permissions");
                        C1427170n8K c1427170n8K = this.LIZ;
                        String str = C1483650obQ.LIZLLL;
                        c1427170n8K.getClass();
                        c1427170n8K.finishWithResult(C1427170n8K.LJIIIIZZ(str));
                    }

                    @Override // X.InterfaceC2273311Dri
                    public final void LIZJ(String... permissions) {
                        Intrinsics.checkNotNullParameter(permissions, "permissions");
                        C1427170n8K c1427170n8K = this.LIZ;
                        String str = C1483650obQ.LIZIZ;
                        c1427170n8K.getClass();
                        c1427170n8K.finishWithResult(C1427170n8K.LJIIIIZZ(str));
                    }

                    @Override // X.InterfaceC2273311Dri
                    public final void LIZLLL(String... permissions) {
                        Intrinsics.checkNotNullParameter(permissions, "permissions");
                        C1427170n8K c1427170n8K = this.LIZ;
                        String str = C1483650obQ.LIZJ;
                        c1427170n8K.getClass();
                        c1427170n8K.finishWithResult(C1427170n8K.LJIIIIZZ(str));
                    }
                }, new String[]{"notification"});
                return;
            }
        }
        Map<String, List<String>> map = C1483650obQ.LIZ;
        if (CollectionsKt___CollectionsKt.contains(map.keySet(), strLIZ)) {
            InterfaceC2273311Dri interfaceC2273311Dri = new InterfaceC2273311Dri() { // from class: X.0n8M
                @Override // X.InterfaceC2273311Dri
                public final void LIZ(String... permissions) {
                    Intrinsics.checkNotNullParameter(permissions, "permissions");
                    C1427170n8K c1427170n8K = this.LIZ;
                    String str = C1483650obQ.LIZLLL;
                    c1427170n8K.getClass();
                    c1427170n8K.finishWithResult(C1427170n8K.LJIIIIZZ(str));
                }

                @Override // X.InterfaceC2273311Dri
                public final void LIZJ(String... permissions) {
                    Intrinsics.checkNotNullParameter(permissions, "permissions");
                    C1427170n8K c1427170n8K = this.LIZ;
                    String str = C1483650obQ.LIZIZ;
                    c1427170n8K.getClass();
                    c1427170n8K.finishWithResult(C1427170n8K.LJIIIIZZ(str));
                }

                @Override // X.InterfaceC2273311Dri
                public final void LIZLLL(String... permissions) {
                    Intrinsics.checkNotNullParameter(permissions, "permissions");
                    C1427170n8K c1427170n8K = this.LIZ;
                    String str = C1483650obQ.LIZJ;
                    c1427170n8K.getClass();
                    c1427170n8K.finishWithResult(C1427170n8K.LJIIIIZZ(str));
                }
            };
            List<String> list = map.get(params.LIZ());
            Intrinsics.checkNotNull(list);
            C2273301Drh.LIZIZ(activityLIZ, interfaceC2273311Dri, (String[]) list.toArray(new String[0]));
            return;
        }
        throw new IllegalArgumentException("Unsupported permission operation");
    }
}
