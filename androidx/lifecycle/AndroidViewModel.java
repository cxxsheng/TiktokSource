package androidx.lifecycle;

import android.app.Application;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes11.dex */
public class AndroidViewModel extends ViewModel {
    public final Application application;

    public <T extends Application> T getApplication() {
        T t2 = (T) this.application;
        Intrinsics.checkNotNull(t2, "null cannot be cast to non-null type T of androidx.lifecycle.AndroidViewModel.getApplication");
        return t2;
    }

    public AndroidViewModel(Application application) {
        Intrinsics.checkNotNullParameter(application, "application");
        this.application = application;
    }
}
