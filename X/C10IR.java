package X;

import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;
import com.ss.android.ugc.aweme.profile.model.CardEntry;
import java.util.List;

/* renamed from: X.10IR, reason: invalid class name */
/* loaded from: classes33.dex */
public final class C10IR extends ViewModel {
    public final MutableLiveData<Boolean> a;
    public final MutableLiveData<List<CardEntry>> b;
    public final MutableLiveData<C0BRV> c;

    public C10IR() {
        MutableLiveData<Boolean> mutableLiveData = new MutableLiveData<>();
        mutableLiveData.setValue(Boolean.FALSE);
        this.a = mutableLiveData;
        this.b = new MutableLiveData<>();
        this.c = new MutableLiveData<>();
    }
}
