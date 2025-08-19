package X;

import io.reactivex.functions.Consumer;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.12sQ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes36.dex */
public final class C19934712sQ<T> implements Consumer {
    public static final C19934712sQ<T> a = new C19934712sQ<>();

    @Override // io.reactivex.functions.Consumer
    public final void accept(Object obj) {
        Boolean bool = (Boolean) obj;
        if (!C236000ot.LIZ) {
            Intrinsics.checkNotNull(bool);
            C19934412sN.LIZIZ(bool.booleanValue());
        } else {
            if (C19934412sN.LJIIJJI != null) {
                return;
            }
            Intrinsics.checkNotNull(bool);
            C19934412sN.LIZIZ(bool.booleanValue());
            C19934412sN.LIZ();
        }
    }
}
