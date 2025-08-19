package X;

import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;
import com.ss.android.ugc.aweme.arch.widgets.base.NextLiveData;
import com.ss.android.ugc.aweme.c2_base.viewmodel.ButtonCoverStatus;

/* renamed from: X.1BHk, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes42.dex */
public final class C2206531BHk extends ViewModel {
    public boolean a;
    public final MutableLiveData<String> b = new MutableLiveData<>();
    public final MutableLiveData<AbstractC2206631BHu> c = new MutableLiveData<>(C2206621BHt.LIZ);
    public final MutableLiveData<AbstractC2206581BHp> d = new MutableLiveData<>(C2206591BHq.LIZ);
    public final MutableLiveData<ButtonCoverStatus> e = new MutableLiveData<>(ButtonCoverStatus.None);
    public final NextLiveData<int[]> f = new NextLiveData<>(null);
    public final MutableLiveData<Boolean> g = new MutableLiveData<>(Boolean.FALSE);
}
