package X;

import android.app.Application;
import androidx.lifecycle.ViewModelProvider;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0XDA, reason: invalid class name */
/* loaded from: classes14.dex */
public final class C0XDA {
    @JvmStatic
    public static ViewModelProvider.AndroidViewModelFactory LIZ(Application application) {
        Intrinsics.checkNotNullParameter(application, "application");
        if (ViewModelProvider.AndroidViewModelFactory.b == null) {
            ViewModelProvider.AndroidViewModelFactory.b = new ViewModelProvider.AndroidViewModelFactory(application);
        }
        ViewModelProvider.AndroidViewModelFactory androidViewModelFactory = ViewModelProvider.AndroidViewModelFactory.b;
        Intrinsics.checkNotNull(androidViewModelFactory);
        return androidViewModelFactory;
    }
}
