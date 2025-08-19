package X;

import androidx.lifecycle.Observer;
import com.bytedance.ies.sdk.widgets.KVData;
import kotlin.Function;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionAdapter;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.17Mo, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public /* synthetic */ class C21059517Mo implements Observer, FunctionAdapter {
    public final /* synthetic */ Function1<Boolean, Unit> a;

    /* JADX WARN: Multi-variable type inference failed */
    public C21059517Mo(Function1<? super Boolean, Unit> function1) {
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
        return new FunctionReferenceImpl(1, Intrinsics.Kotlin.class, "observerCallback", "onVisible$observerCallback$2(Lkotlin/jvm/functions/Function1;Lcom/bytedance/ies/sdk/widgets/KVData;)V", 0);
    }

    public final int hashCode() {
        return getFunctionDelegate().hashCode();
    }

    @Override // androidx.lifecycle.Observer
    public final void onChanged(Object obj) {
        boolean zBooleanValue;
        Boolean bool;
        KVData kVData = (KVData) obj;
        Function1<Boolean, Unit> function1 = this.a;
        if (kVData != null && (bool = (Boolean) kVData.getData(Boolean.FALSE)) != null) {
            zBooleanValue = bool.booleanValue();
        } else {
            zBooleanValue = false;
        }
        function1.invoke(Boolean.valueOf(zBooleanValue));
    }
}
