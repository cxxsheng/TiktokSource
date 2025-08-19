package X;

import android.app.Application;
import androidx.lifecycle.AndroidViewModel;
import androidx.lifecycle.MediatorLiveData;
import com.ss.android.ugc.aweme.account.utils.PhoneNumberUtil;
import java.util.HashMap;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0V5M, reason: invalid class name */
/* loaded from: classes13.dex */
public final class C0V5M extends AndroidViewModel {
    public final MediatorLiveData<String> a;
    public final MediatorLiveData<String> b;
    public final MediatorLiveData<PhoneNumberUtil.PhoneNumber> c;
    public final MediatorLiveData<String> d;
    public final MediatorLiveData<String> e;
    public final HashMap<String, Long> f;
    public final HashMap<String, Long> g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0V5M(Application application) {
        super(application);
        Intrinsics.checkNotNullParameter(application, "application");
        this.a = new MediatorLiveData<>();
        this.b = new MediatorLiveData<>();
        this.c = new MediatorLiveData<>();
        this.d = new MediatorLiveData<>();
        this.e = new MediatorLiveData<>();
        this.f = new HashMap<>();
        this.g = new HashMap<>();
    }
}
