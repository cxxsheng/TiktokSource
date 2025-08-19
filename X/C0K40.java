package X;

import com.bytedance.ies.ugc.aweme.plugin.v2.abs.ServiceLoadSuccessCallback;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0K40, reason: invalid class name */
/* loaded from: classes5.dex */
public final class C0K40 implements ServiceLoadSuccessCallback {
    public final /* synthetic */ Function2 LIZ;

    public C0K40(Function2 function) {
        Intrinsics.checkNotNullParameter(function, "function");
        this.LIZ = function;
    }

    @Override // com.bytedance.ies.ugc.aweme.plugin.v2.abs.ServiceLoadSuccessCallback
    public final /* synthetic */ void onSuccess(Object obj, String str) {
        this.LIZ.invoke(obj, str);
    }
}
