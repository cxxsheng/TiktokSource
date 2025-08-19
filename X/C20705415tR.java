package X;

import com.bytedance.android.ug.OnPermissionResult;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* renamed from: X.15tR, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes38.dex */
public final class C20705415tR extends OnPermissionResult {
    public final /* synthetic */ Function0<Unit> LIZ;

    @Override // com.bytedance.android.ug.OnPermissionResult
    public final void onSuccess() {
        Function0<Unit> function0 = this.LIZ;
        if (function0 != null) {
            function0.invoke();
        }
    }

    public C20705415tR(Function0<Unit> function0) {
        this.LIZ = function0;
    }
}
