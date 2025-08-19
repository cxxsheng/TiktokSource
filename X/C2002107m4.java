package X;

import Y.AObjectS144S0100000_4;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.ViewModel;
import androidx.lifecycle.ViewModelProviders;
import com.ss.android.ugc.aweme.arch.widgets.base.NextLiveData;
import com.ss.android.ugc.aweme.compat.nullable.Observer;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.singlecreation.SingleCreationIgnoreTag;

@SingleCreationIgnoreTag
/* renamed from: X.07m4, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes45.dex */
public final class C2002107m4 extends ViewModel {
    public final NextLiveData<Aweme> a = new NextLiveData<>();

    public static Aweme al1(FragmentActivity fragmentActivity) {
        return bl1(fragmentActivity).getValue();
    }

    public static NextLiveData<Aweme> bl1(FragmentActivity fragmentActivity) {
        return ((C2002107m4) ViewModelProviders.of(fragmentActivity).get(C2002107m4.class)).a;
    }

    public static void cl1(FragmentActivity fragmentActivity, Aweme aweme) {
        bl1(fragmentActivity).setValue(aweme);
    }

    public static void dl1(FragmentActivity fragmentActivity, Observer<Aweme> observer) {
        bl1(fragmentActivity).removeObserver(observer);
    }

    public static void Yk1(FragmentActivity fragmentActivity, LifecycleOwner lifecycleOwner, InterfaceC2137908Ja interfaceC2137908Ja) {
        bl1(fragmentActivity).observe(lifecycleOwner, new AObjectS144S0100000_4(interfaceC2137908Ja, 276));
    }

    public static AObjectS144S0100000_4 Zk1(FragmentActivity fragmentActivity, LifecycleOwner lifecycleOwner, InterfaceC2137908Ja interfaceC2137908Ja) {
        AObjectS144S0100000_4 aObjectS144S0100000_4 = new AObjectS144S0100000_4(interfaceC2137908Ja, 275);
        bl1(fragmentActivity).observe(lifecycleOwner, aObjectS144S0100000_4);
        return aObjectS144S0100000_4;
    }
}
