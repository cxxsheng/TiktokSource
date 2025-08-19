package X;

import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;
import com.ss.android.ugc.aweme.im.service.model.IMContact;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0e85, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1081060e85 extends ViewModel {
    public final MutableLiveData<Boolean> a = new MutableLiveData<>();
    public final MutableLiveData<Boolean> b = new MutableLiveData<>();
    public final MutableLiveData<Boolean> c = new MutableLiveData<>();
    public final MutableLiveData<Boolean> d = new MutableLiveData<>();
    public final MutableLiveData<Boolean> e = new MutableLiveData<>();
    public final MutableLiveData<Boolean> f = new MutableLiveData<>();
    public final List<String> g = new ArrayList();
    public final List<String> h = new ArrayList();
    public final List<IMContact> i = new ArrayList();

    public final void Yk1(String key) {
        Intrinsics.checkNotNullParameter(key, "key");
        if (!((ArrayList) this.h).contains(key)) {
            ((ArrayList) this.h).add(key);
        }
    }
}
