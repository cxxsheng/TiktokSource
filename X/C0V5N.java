package X;

import android.app.Application;
import androidx.lifecycle.AndroidViewModel;
import androidx.lifecycle.MediatorLiveData;
import java.util.LinkedHashSet;
import java.util.Set;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0V5N, reason: invalid class name */
/* loaded from: classes13.dex */
public final class C0V5N extends AndroidViewModel {
    public final MediatorLiveData<Integer> a;
    public final MediatorLiveData<Integer> b;
    public final Set<String> c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0V5N(Application application) {
        super(application);
        Intrinsics.checkNotNullParameter(application, "application");
        this.a = new MediatorLiveData<>();
        this.b = new MediatorLiveData<>();
        this.c = new LinkedHashSet();
    }
}
