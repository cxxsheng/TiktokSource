package X;

import android.content.ComponentCallbacks2;
import android.content.res.Configuration;
import io.reactivex.functions.Consumer;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0UxT, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public final class ComponentCallbacks2C793320UxT implements ComponentCallbacks2 {
    public static final ComponentCallbacks2C793320UxT a = new ComponentCallbacks2C793320UxT();
    public static Consumer<Integer> b;

    @Override // android.content.ComponentCallbacks
    public final void onConfigurationChanged(Configuration newConfig) {
        Intrinsics.checkNotNullParameter(newConfig, "newConfig");
    }

    @Override // android.content.ComponentCallbacks
    public final void onLowMemory() {
        Consumer<Integer> consumer = b;
        if (consumer != null) {
            consumer.accept(0);
        }
    }

    @Override // android.content.ComponentCallbacks2
    public final void onTrimMemory(int i) {
        Consumer<Integer> consumer;
        if ((i != 10 && i != 15) || (consumer = b) == null) {
            return;
        }
        consumer.accept(Integer.valueOf(i));
    }
}
