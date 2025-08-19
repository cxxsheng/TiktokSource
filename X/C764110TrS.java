package X;

import X.InterfaceC760420TlV;
import androidx.lifecycle.LiveData;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0TrS, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C764110TrS<T extends InterfaceC760420TlV> {
    public final LiveData<T> LIZ;
    public final Function0<T> LIZIZ;
    public final Function1<T, Unit> LIZJ;

    /* JADX WARN: Multi-variable type inference failed */
    public C764110TrS(LiveData<T> liveData, Function0<? extends T> getter, Function1<? super T, Unit> setter) {
        Intrinsics.checkNotNullParameter(liveData, "liveData");
        Intrinsics.checkNotNullParameter(getter, "getter");
        Intrinsics.checkNotNullParameter(setter, "setter");
        this.LIZ = liveData;
        this.LIZIZ = getter;
        this.LIZJ = setter;
    }
}
