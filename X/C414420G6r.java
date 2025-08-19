package X;

import Y.AObjectS69S0200000_9;
import androidx.lifecycle.LifecycleOwner;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0G6r, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C414420G6r<T> extends C09B7<Integer> {
    public final C09B7<List<T>> d;
    public boolean e;
    public Throwable f;

    public C414420G6r(C09B7<List<T>> data) {
        Intrinsics.checkNotNullParameter(data, "data");
        this.d = data;
        setValue(0);
    }

    public final void LIZ(LifecycleOwner lifecycleOwner, C0G5H<T> listListener) {
        Intrinsics.checkNotNullParameter(lifecycleOwner, "lifecycleOwner");
        Intrinsics.checkNotNullParameter(listListener, "listListener");
        observe(lifecycleOwner, new AObjectS69S0200000_9(this, listListener, 1));
    }
}
