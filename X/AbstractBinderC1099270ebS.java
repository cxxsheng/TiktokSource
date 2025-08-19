package X;

import android.os.Binder;
import android.os.IBinder;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0ebS, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public abstract class AbstractBinderC1099270ebS extends Binder implements InterfaceC1113720eyl {
    @Override // android.os.IInterface
    public final IBinder asBinder() {
        return this;
    }

    public void LLJILJILJ(int i, int i2) {
        Intrinsics.checkNotNullParameter(this, "this");
    }

    public void LJLIIIL(int i, int i2, String aspectRatio) {
        Intrinsics.checkNotNullParameter(this, "this");
        Intrinsics.checkNotNullParameter(aspectRatio, "aspectRatio");
    }
}
