package X;

import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;
import com.ss.android.ugc.aweme.profile.model.NewUserCount;
import com.ss.android.ugc.aweme.viewmodel.Resource;

/* renamed from: X.10fv, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes33.dex */
public final class C19347610fv extends ViewModel {
    public final MutableLiveData<Resource<NewUserCount>> a = new MutableLiveData<>();
    public final MutableLiveData<Boolean> b = new MutableLiveData<>();
    public final MutableLiveData<Boolean> c;
    public int d;
    public int e;
    public final MutableLiveData<Boolean> f;

    public C19347610fv() {
        new MutableLiveData();
        new MutableLiveData();
        this.c = new MutableLiveData<>();
        this.d = -1;
        this.e = -1;
        this.f = new MutableLiveData<>();
    }
}
