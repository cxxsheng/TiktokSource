package X;

import android.app.Application;
import androidx.lifecycle.AndroidViewModel;
import androidx.lifecycle.MediatorLiveData;
import com.ss.android.ugc.aweme.account.utils.PhoneNumberUtil;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0V5L, reason: invalid class name */
/* loaded from: classes13.dex */
public final class C0V5L extends AndroidViewModel {
    public static final /* synthetic */ int c = 0;
    public final MediatorLiveData<PhoneNumberUtil.PhoneNumber> a;
    public final MediatorLiveData<PhoneNumberUtil.PhoneNumber> b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0V5L(Application application) {
        super(application);
        Intrinsics.checkNotNullParameter(application, "application");
        this.a = new MediatorLiveData<>();
        this.b = new MediatorLiveData<>();
    }
}
