package X;

import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;
import com.bytedance.apm.util.ThreadUtils;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0t60, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes28.dex */
public final class C1656370t60 extends ViewModel implements InterfaceC2060107vQ {
    public static final /* synthetic */ int f = 0;
    public final LifecycleOwner a;
    public float b;
    public float c;
    public final MutableLiveData<Pair<C781220Udx, C781220Udx>> d;
    public final MutableLiveData<Pair<String, Boolean>> e;

    @Override // X.InterfaceC2060107vQ
    public final MutableLiveData<Pair<String, Boolean>> Zf0() {
        return this.e;
    }

    public C1656370t60(LifecycleOwner lifecycleOwner) {
        Intrinsics.checkNotNullParameter(lifecycleOwner, "lifecycleOwner");
        this.a = lifecycleOwner;
        this.d = new MutableLiveData<>();
        this.e = new MutableLiveData<>();
    }

    public final void Yk1(String str, boolean z) {
        if (ThreadUtils.isMainThread()) {
            this.e.setValue(TuplesKt.to(str, Boolean.valueOf(z)));
        } else {
            this.e.postValue(TuplesKt.to(str, Boolean.valueOf(z)));
        }
    }
}
