package X;

import androidx.lifecycle.Observer;
import com.bytedance.ies.sdk.widgets.KVData;
import kotlin.Function;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionAdapter;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.17Mq, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public /* synthetic */ class C21059717Mq implements Observer, FunctionAdapter {
    public final /* synthetic */ Function1<C947200aeB, Unit> a;

    /* JADX WARN: Multi-variable type inference failed */
    public C21059717Mq(Function1<? super C947200aeB, Unit> function1) {
        this.a = function1;
    }

    public final boolean equals(Object obj) {
        if ((obj instanceof Observer) && (obj instanceof FunctionAdapter)) {
            return Intrinsics.areEqual(getFunctionDelegate(), ((FunctionAdapter) obj).getFunctionDelegate());
        }
        return false;
    }

    @Override // kotlin.jvm.internal.FunctionAdapter
    public final Function<?> getFunctionDelegate() {
        return new FunctionReferenceImpl(1, Intrinsics.Kotlin.class, "observerCallback", "onFetchResponse$observerCallback(Lkotlin/jvm/functions/Function1;Lcom/bytedance/ies/sdk/widgets/KVData;)V", 0);
    }

    public final int hashCode() {
        return getFunctionDelegate().hashCode();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // androidx.lifecycle.Observer
    public final void onChanged(Object obj) {
        Object data;
        KVData kVData = (KVData) obj;
        Function1<C947200aeB, Unit> function1 = this.a;
        if (kVData != null && (data = kVData.getData()) != null) {
            function1.invoke(data);
        }
    }
}
