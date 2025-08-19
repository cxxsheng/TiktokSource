package X;

import android.app.Application;
import androidx.lifecycle.AndroidViewModel;
import androidx.lifecycle.MediatorLiveData;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0VMy, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public final class C800850VMy extends AndroidViewModel {
    public final MediatorLiveData<AbstractC800750VMo> a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C800850VMy(Application application) {
        super(application);
        Intrinsics.checkNotNullParameter(application, "application");
        this.a = new MediatorLiveData<>();
    }
}
