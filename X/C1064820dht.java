package X;

import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;
import com.ss.android.ugc.aweme.im.service.model.IMContact;
import java.util.LinkedHashSet;

/* renamed from: X.0dht, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1064820dht extends ViewModel {
    public final MutableLiveData<Boolean> a = new MutableLiveData<>();
    public final LinkedHashSet<IMContact> b = new LinkedHashSet<>();
    public final LinkedHashSet<IMContact> c = new LinkedHashSet<>();
    public final MutableLiveData<Boolean> d = new MutableLiveData<>();

    public final void Yk1(IMContact iMContact) {
        if (iMContact != null && !this.c.contains(iMContact)) {
            this.c.add(iMContact);
        }
    }
}
