package X;

import android.app.Activity;
import com.bytedance.bpea.basics.Cert;
import com.bytedance.ies.ezpermission.EzPermission;
import com.bytedance.ies.ezpermission.core.EzPermissionRequestBuilder;
import com.bytedance.ies.ezpermission.core.PermissionOnPermanentDeniedListener;
import java.util.Arrays;
import java.util.List;
import kotlin.Result;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.SafeContinuation;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.ALambdaS645S0200000_39;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.12dW, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes35.dex */
public final class C19842312dW {
    public static final /* synthetic */ int LIZ = 0;

    @JvmStatic
    public static final void LIZ(Activity activity, final C2273481Drz c2273481Drz, Cert cert, String... permissions) {
        ALambdaS645S0200000_39 aLambdaS645S0200000_39;
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(cert, "cert");
        Intrinsics.checkNotNullParameter(permissions, "permissions");
        if (EzPermission.isAllGranted(activity, (String[]) Arrays.copyOf(permissions, permissions.length))) {
            aLambdaS645S0200000_39 = new ALambdaS645S0200000_39(c2273481Drz, permissions, 5);
        } else {
            aLambdaS645S0200000_39 = new ALambdaS645S0200000_39(c2273481Drz, permissions, 6);
        }
        EzPermissionRequestBuilder ezPermissionRequestBuilderWith = EzPermission.with(activity, cert);
        ezPermissionRequestBuilderWith.permissions((String[]) Arrays.copyOf(permissions, permissions.length));
        ezPermissionRequestBuilderWith.onEachRequest(new InterfaceC2273541Ds5() { // from class: X.12dZ
            @Override // X.InterfaceC2273541Ds5
            public final void LIZ(List<String> it) {
                Intrinsics.checkNotNullParameter(it, "it");
                InterfaceC19842512dY interfaceC19842512dY = c2273481Drz;
                if (interfaceC19842512dY != null) {
                    interfaceC19842512dY.LIZIZ();
                }
            }
        });
        ezPermissionRequestBuilderWith.onExplainAfter(new C1I28() { // from class: X.12dX
            @Override // X.C1I28
            public final void LIZ(List deniedList, SafeContinuation continuation) {
                Intrinsics.checkNotNullParameter(deniedList, "deniedList");
                Intrinsics.checkNotNullParameter(continuation, "continuation");
                if (c2273481Drz != null) {
                    deniedList.toArray(new String[0]);
                    Boolean bool = Boolean.FALSE;
                    Result.m1866constructorimpl(bool);
                    continuation.resumeWith(bool);
                    return;
                }
                Boolean bool2 = Boolean.TRUE;
                Result.m1866constructorimpl(bool2);
                continuation.resumeWith(bool2);
            }
        });
        ezPermissionRequestBuilderWith.onPermanentDenied(new PermissionOnPermanentDeniedListener() { // from class: X.12dV
            @Override // com.bytedance.ies.ezpermission.core.PermissionOnPermanentDeniedListener
            public final void onPermanentDenied(List<String> deniedList, Continuation<? super Boolean> continuation) {
                Intrinsics.checkNotNullParameter(deniedList, "deniedList");
                Intrinsics.checkNotNullParameter(continuation, "continuation");
                InterfaceC19842512dY interfaceC19842512dY = c2273481Drz;
                if (interfaceC19842512dY != null) {
                    deniedList.toArray(new String[0]);
                    interfaceC19842512dY.LJ(continuation);
                }
            }
        });
        ezPermissionRequestBuilderWith.request(new C505520JlL(aLambdaS645S0200000_39));
    }
}
