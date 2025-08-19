package X;

import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.MediatorLiveData;
import androidx.lifecycle.ViewModel;
import androidx.lifecycle.ViewModelProviders;
import java.util.List;

/* renamed from: X.0Qvk, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C690330Qvk extends ViewModel {
    public final MediatorLiveData<List<C1361530lQS>> a = new MediatorLiveData<>();

    public static C690330Qvk Yk1(FragmentActivity fragmentActivity) {
        return (C690330Qvk) ViewModelProviders.of(fragmentActivity).get(C690330Qvk.class);
    }
}
