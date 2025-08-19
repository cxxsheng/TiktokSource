package X;

import com.bytedance.ies.ezpermission.core.PermissionResultListener;
import java.util.List;
import kotlin.Function;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.FunctionAdapter;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0JlL, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C505520JlL implements PermissionResultListener, FunctionAdapter {
    public final /* synthetic */ Function3 a;

    public C505520JlL(Function3 function) {
        Intrinsics.checkNotNullParameter(function, "function");
        this.a = function;
    }

    public final boolean equals(Object obj) {
        if ((obj instanceof PermissionResultListener) && (obj instanceof FunctionAdapter)) {
            return Intrinsics.areEqual(getFunctionDelegate(), ((FunctionAdapter) obj).getFunctionDelegate());
        }
        return false;
    }

    @Override // kotlin.jvm.internal.FunctionAdapter
    public final Function<?> getFunctionDelegate() {
        return this.a;
    }

    public final int hashCode() {
        return getFunctionDelegate().hashCode();
    }

    @Override // com.bytedance.ies.ezpermission.core.PermissionResultListener
    public final /* synthetic */ void onResult(boolean z, List list, List list2) {
        this.a.invoke(Boolean.valueOf(z), list, list2);
    }
}
