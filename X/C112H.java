package X;

import android.os.Looper;
import androidx.lifecycle.ViewModel;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.arch.widgets.base.NextLiveData;
import java.util.List;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.112H, reason: invalid class name */
/* loaded from: classes33.dex */
public abstract class C112H<T> extends ViewModel {
    public final NextLiveData<C194764111r<T>> a = new NextLiveData<>();

    public final C194764111r<T> Yk1() {
        C194764111r<T> value = this.a.getValue();
        if (value == null) {
            return new C194764111r<>((List) null, false, 7);
        }
        return value;
    }

    public final void Zk1(Function1<? super C194764111r<T>, C194764111r<T>> block) {
        Intrinsics.checkNotNullParameter(block, "block");
        C194764111r<T> value = this.a.getValue();
        if (value == null) {
            value = new C194764111r<>((List) null, false, 7);
        }
        if (Intrinsics.areEqual(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper(), Looper.myLooper())) {
            this.a.setValue(block.invoke(value));
        } else {
            this.a.postValue(block.invoke(value));
        }
    }
}
