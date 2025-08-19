package X;

import android.app.Application;
import androidx.lifecycle.AndroidViewModel;
import androidx.lifecycle.MediatorLiveData;
import com.ss.android.ugc.aweme.account.business.common.BaseLoginMethod;
import com.ss.android.ugc.aweme.account.business.common.LoginMethodManager;
import com.ss.android.ugc.aweme.account.business.common.PhoneLoginMethod;
import com.ss.android.ugc.aweme.account.utils.PhoneNumberUtil;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0VB8, reason: invalid class name */
/* loaded from: classes13.dex */
public final class C0VB8 extends AndroidViewModel {
    public static final /* synthetic */ int f = 0;
    public final MediatorLiveData<PhoneNumberUtil.PhoneNumber> a;
    public boolean b;
    public boolean c;
    public boolean d;
    public boolean e;

    public final void Yk1() {
        this.c = false;
        this.e = true;
    }

    public final void Zk1() {
        PhoneNumberUtil.PhoneNumber phoneNumber;
        PhoneNumberUtil.PhoneNumber value;
        BaseLoginMethod baseLoginMethodLJII = LoginMethodManager.LJII();
        if ((baseLoginMethodLJII instanceof PhoneLoginMethod) && (phoneNumber = ((PhoneLoginMethod) baseLoginMethodLJII).getPhoneNumber()) != null && phoneNumber.getNationalNumber() > 0 && (value = this.a.getValue()) != null) {
            value.getNationalNumber();
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0VB8(Application application) {
        super(application);
        Intrinsics.checkNotNullParameter(application, "application");
        this.a = new MediatorLiveData<>();
    }
}
