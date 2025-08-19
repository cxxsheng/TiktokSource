package X;

import android.app.Application;
import androidx.lifecycle.AndroidViewModel;
import androidx.lifecycle.MediatorLiveData;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0VDb, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public final class C798280VDb extends AndroidViewModel {
    public final MediatorLiveData<Boolean> a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C798280VDb(Application application) {
        super(application);
        Intrinsics.checkNotNullParameter(application, "application");
        this.a = new MediatorLiveData<>();
    }
}
