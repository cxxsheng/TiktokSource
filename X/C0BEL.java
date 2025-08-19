package X;

import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.MutableLiveData;
import com.ss.android.ugc.aweme.compat.nullable.Observer;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0BEL, reason: invalid class name */
/* loaded from: classes52.dex */
public final class C0BEL<T> {
    public final MutableLiveData<T> LIZ = new MutableLiveData<>();

    public final void LIZ(LifecycleOwner owner, final Function1<? super T, Unit> block) {
        Intrinsics.checkNotNullParameter(owner, "owner");
        Intrinsics.checkNotNullParameter(block, "block");
        this.LIZ.observe(owner, new Observer() { // from class: X.0226
            @Override // androidx.lifecycle.Observer
            public final void onChanged(T t2) {
                block.invoke(t2);
            }
        });
    }
}
