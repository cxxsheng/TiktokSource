package X;

import androidx.lifecycle.ViewModel;
import java.lang.ref.WeakReference;
import java.util.LinkedHashSet;
import java.util.Set;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Yra, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes15.dex */
public final class C891590Yra extends ViewModel {
    public static final /* synthetic */ int b = 0;
    public final Set<WeakReference<InterfaceC891270Yr4>> a = new LinkedHashSet();

    public final void Yk1(InterfaceC891270Yr4 themeChangeListener) {
        Intrinsics.checkNotNullParameter(themeChangeListener, "themeChangeListener");
        this.a.add(new WeakReference<>(themeChangeListener));
    }
}
