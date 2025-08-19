package X;

import Y.AObjectS85S0200000_30;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.ies.sdk.widgets.NextLiveData;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0nV1, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1441240nV1<T> extends NextLiveData<Integer> {
    public final InterfaceC1162704Zy<List<T>> a;
    public boolean b;
    public boolean c;
    public Throwable d;

    public final void LIZIZ(boolean z) {
        this.c = z;
        if (z) {
            setValue(1);
        }
    }

    public C1441240nV1(InterfaceC1162704Zy<List<T>> data) {
        Intrinsics.checkNotNullParameter(data, "data");
        this.a = data;
        setValue(0);
    }

    public final void LIZ(LifecycleOwner lifecycleOwner, InterfaceC1441250nV2<T> listListener) {
        Intrinsics.checkNotNullParameter(lifecycleOwner, "lifecycleOwner");
        Intrinsics.checkNotNullParameter(listListener, "listListener");
        observe(lifecycleOwner, new AObjectS85S0200000_30(listListener, this, 3));
    }
}
