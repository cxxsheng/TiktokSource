package X;

import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;
import com.ss.android.ugc.aweme.base.utils.NetworkStateManager;

/* renamed from: X.07sq, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes45.dex */
public final class C2044107sq extends ViewModel {
    public final C2044007sp a = new MutableLiveData<Boolean>() { // from class: X.07sp
        {
            setValue(Boolean.valueOf(NetworkStateManager.getInstance().LIZ()));
        }
    };
}
