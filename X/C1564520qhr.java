package X;

import io.reactivex.functions.Consumer;

/* renamed from: X.0qhr, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1564520qhr<T> implements Consumer {
    public static final C1564520qhr<T> a = new C1564520qhr<>();

    @Override // io.reactivex.functions.Consumer
    public final void accept(Object obj) {
        Boolean bool = (Boolean) obj;
        if (bool != null) {
            if (bool.booleanValue()) {
                C1564510qhq.LIZ = true;
            }
            C1564510qhq.LIZIZ.onNext(bool);
        }
    }
}
