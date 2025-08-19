package X;

import com.ss.android.ugc.aweme.search.optimize.ResponseStatus;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Z7m, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes15.dex */
public abstract class AbstractC898750Z7m<T> implements C0Z8B {
    public final InterfaceC898670Z7e<T> LIZ;

    @Override // X.InterfaceC898840Z7v
    public void LIZ(ResponseStatus responseStatus, C898710Z7i c898710Z7i) {
        Intrinsics.checkNotNullParameter(responseStatus, "responseStatus");
    }

    @Override // X.InterfaceC898840Z7v
    public void LIZIZ(String scene) {
        Intrinsics.checkNotNullParameter(scene, "scene");
    }

    @Override // X.InterfaceC898840Z7v
    public void LIZJ(boolean z, C898760Z7n c898760Z7n) {
    }

    @Override // X.InterfaceC898840Z7v
    public void LJJJIL(Object model, C898760Z7n c898760Z7n) {
        Intrinsics.checkNotNullParameter(model, "model");
    }

    public AbstractC898750Z7m(InterfaceC898670Z7e<T> core) {
        Intrinsics.checkNotNullParameter(core, "core");
        this.LIZ = core;
    }
}
