package X;

import android.app.Application;
import android.os.Bundle;
import androidx.lifecycle.AndroidViewModel;
import androidx.lifecycle.MediatorLiveData;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0V5P, reason: invalid class name */
/* loaded from: classes13.dex */
public final class C0V5P extends AndroidViewModel {
    public static final /* synthetic */ int c = 0;
    public final MediatorLiveData<Bundle> a;
    public final MediatorLiveData<Bundle> b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0V5P(Application application) {
        super(application);
        Intrinsics.checkNotNullParameter(application, "application");
        this.a = new MediatorLiveData<>();
        this.b = new MediatorLiveData<>();
    }
}
