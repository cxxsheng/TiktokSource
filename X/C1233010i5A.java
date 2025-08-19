package X;

import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;
import com.ss.android.ugc.aweme.services.social.closefriends.IMomentExchangeExitViewModel;
import com.ss.android.ugc.aweme.services.social.closefriends.MomentExitAction;

/* renamed from: X.0i5A, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1233010i5A extends ViewModel implements IMomentExchangeExitViewModel {
    public static final /* synthetic */ int b = 0;
    public final MutableLiveData<MomentExitAction> a = new MutableLiveData<>();

    @Override // com.ss.android.ugc.aweme.services.social.closefriends.IMomentExchangeExitViewModel
    public final LiveData<MomentExitAction> getExitAction() {
        return this.a;
    }
}
