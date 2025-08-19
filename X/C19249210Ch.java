package X;

import android.app.Application;
import androidx.lifecycle.AndroidViewModel;
import androidx.lifecycle.MutableLiveData;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.10Ch, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes33.dex */
public final class C19249210Ch extends AndroidViewModel {
    public final MutableLiveData<Pair<Integer, C1098060eZV>> a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C19249210Ch(Application application) {
        super(application);
        Intrinsics.checkNotNullParameter(application, "application");
        this.a = new MutableLiveData<>();
    }
}
