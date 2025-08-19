package X;

import android.app.Application;
import androidx.lifecycle.AndroidViewModel;
import androidx.lifecycle.MediatorLiveData;
import com.aweme.account.thirdauthapi.bean.ThirdPartyAuthInfo;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0V5O, reason: invalid class name */
/* loaded from: classes13.dex */
public final class C0V5O extends AndroidViewModel {
    public static final /* synthetic */ int d = 0;
    public final MediatorLiveData<Boolean> a;
    public final MediatorLiveData<ThirdPartyAuthInfo> b;
    public final MediatorLiveData<String> c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0V5O(Application application) {
        super(application);
        Intrinsics.checkNotNullParameter(application, "application");
        this.a = new MediatorLiveData<>();
        this.b = new MediatorLiveData<>();
        this.c = new MediatorLiveData<>();
    }
}
