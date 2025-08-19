package X;

import com.bytedance.im.core.client.callback.IRequestListener;
import com.bytedance.im.core.model.IMError;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* renamed from: X.0vPS, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public final class C1745310vPS implements IRequestListener<Object> {
    public final /* synthetic */ Function1<Object, Unit> a;
    public final /* synthetic */ Function1<IMError, Unit> b;

    @Override // com.bytedance.im.core.client.callback.IRequestListener
    public final void onFailure(IMError iMError) {
        Function1<IMError, Unit> function1 = this.b;
        if (function1 != null) {
            function1.invoke(iMError);
        }
    }

    @Override // com.bytedance.im.core.client.callback.IRequestListener
    public final void onSuccess(Object obj) {
        Function1<Object, Unit> function1 = this.a;
        if (function1 != null) {
            function1.invoke(obj);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C1745310vPS(Function1<Object, Unit> function1, Function1<? super IMError, Unit> function12) {
        this.a = function1;
        this.b = function12;
    }
}
