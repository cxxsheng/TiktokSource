package X;

import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;
import androidx.lifecycle.ViewModelProvider;
import androidx.lifecycle.ViewModelStoreOwner;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.compat.nullable.Observer;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS526S0200000_1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0XUE, reason: invalid class name */
/* loaded from: classes14.dex */
public final class C0XUE {
    public static final <VM extends ViewModel> VM LIZIZ(ViewModelStoreOwner viewModelStoreOwner, Class<VM> viewModelClass) {
        Intrinsics.checkNotNullParameter(viewModelClass, "viewModelClass");
        if (viewModelStoreOwner != null) {
            try {
                return (VM) new ViewModelProvider(viewModelStoreOwner).get(viewModelClass);
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.te.ba.ut.je", "safgvmod", "java/lang/Exception", ProfileManager.VERSION);
                return null;
            }
        }
        return null;
    }

    public static final Lazy LIZJ(Class viewModelClass, Function0 function0) {
        Intrinsics.checkNotNullParameter(function0, "<this>");
        Intrinsics.checkNotNullParameter(viewModelClass, "viewModelClass");
        return LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.NONE, (Function0) new ALambdaS526S0200000_1(function0, viewModelClass, (Class<Object>) 48));
    }

    public static final void LIZ(LifecycleOwner lifecycleOwner, MutableLiveData mutableLiveData, final Function1 block) {
        Intrinsics.checkNotNullParameter(lifecycleOwner, "<this>");
        Intrinsics.checkNotNullParameter(block, "block");
        if (mutableLiveData != null) {
            mutableLiveData.observe(lifecycleOwner, new Observer() { // from class: X.0228
                @Override // androidx.lifecycle.Observer
                public final void onChanged(T t2) {
                    if (t2 != null) {
                        block.invoke(t2);
                    }
                }
            });
        }
    }
}
