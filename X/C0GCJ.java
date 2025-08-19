package X;

import android.app.Application;
import androidx.lifecycle.AndroidViewModel;
import androidx.lifecycle.MutableLiveData;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0GCJ, reason: invalid class name */
/* loaded from: classes2.dex */
public final class C0GCJ extends AndroidViewModel {
    public final MutableLiveData<Pair<Integer, Integer>> a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0GCJ(Application application) {
        super(application);
        Intrinsics.checkNotNullParameter(application, "application");
        this.a = new MutableLiveData<>();
    }
}
