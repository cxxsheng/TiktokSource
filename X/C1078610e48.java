package X;

import androidx.appcompat.app.AppCompatActivity;
import androidx.lifecycle.ViewModelProvider;
import androidx.lifecycle.ViewModelStore;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0e48, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1078610e48 {
    public static final InterfaceC868560XvX LIZ(AppCompatActivity storeOwner) {
        Intrinsics.checkNotNullParameter(storeOwner, "storeOwner");
        ViewModelStore viewModelStore = storeOwner.getViewModelStore();
        Intrinsics.checkNotNullExpressionValue(viewModelStore, "<get-viewModelStore>(...)");
        return (InterfaceC868560XvX) new ViewModelProvider(viewModelStore, new ViewModelProvider.NewInstanceFactory(), C389440F8p.LIZIZ).get(C869300Xwj.class);
    }
}
