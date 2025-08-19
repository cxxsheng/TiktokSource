package X;

import androidx.fragment.app.Fragment;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;
import com.ss.android.ugc.aweme.compat.nullable.Observer;
import com.ss.android.ugc.aweme.im.service.model.IMContact;
import com.ss.android.ugc.aweme.im.share.ContactChangeReason;
import java.util.ArrayList;
import java.util.LinkedHashSet;
import java.util.List;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0cuu, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1034450cuu extends ViewModel {
    public static final /* synthetic */ int i = 0;
    public final MutableLiveData<Boolean> a;
    public final MutableLiveData<Pair<ContactChangeReason, List<IMContact>>> b;
    public final MutableLiveData<Integer> c;
    public boolean d;
    public final LinkedHashSet<IMContact> e;
    public final MutableLiveData<Pair<Boolean, Integer>> f;
    public boolean g;
    public String h;

    public final List<IMContact> Zk1() {
        Pair<ContactChangeReason, List<IMContact>> value = this.b.getValue();
        if (value != null) {
            return value.getSecond();
        }
        return null;
    }

    public C1034450cuu() {
        Boolean bool = Boolean.FALSE;
        this.a = new MutableLiveData<>(bool);
        this.b = new MutableLiveData<>(new Pair(ContactChangeReason.NONE, new ArrayList()));
        this.c = new MutableLiveData<>();
        this.e = new LinkedHashSet<>();
        this.f = new MutableLiveData<>(new Pair(bool, 0));
    }

    public final void bl1() {
        List<IMContact> arrayList;
        List<IMContact> second;
        Pair<ContactChangeReason, List<IMContact>> value = this.b.getValue();
        if (value != null && (second = value.getSecond()) != null) {
            second.clear();
        }
        MutableLiveData<Pair<ContactChangeReason, List<IMContact>>> mutableLiveData = this.b;
        ContactChangeReason contactChangeReason = ContactChangeReason.REMOVE_ALL;
        Pair<ContactChangeReason, List<IMContact>> value2 = mutableLiveData.getValue();
        if (value2 == null || (arrayList = value2.getSecond()) == null) {
            arrayList = new ArrayList<>();
        }
        mutableLiveData.postValue(new Pair<>(contactChangeReason, arrayList));
    }

    public final void Yk1(IMContact iMContact) {
        Pair<ContactChangeReason, List<IMContact>> value;
        List<IMContact> second;
        List<IMContact> arrayList;
        if (iMContact != null && (value = this.b.getValue()) != null && (second = value.getSecond()) != null && !second.contains(iMContact)) {
            Pair<ContactChangeReason, List<IMContact>> value2 = this.b.getValue();
            if (value2 == null || (arrayList = value2.getSecond()) == null) {
                arrayList = new ArrayList<>();
            }
            arrayList.add(iMContact);
            this.b.postValue(new Pair<>(ContactChangeReason.ADD, arrayList));
        }
    }

    public final void al1(Fragment owner, Observer observer) {
        Intrinsics.checkNotNullParameter(owner, "owner");
        Intrinsics.checkNotNullParameter(observer, "observer");
        this.b.observe(owner, observer);
    }
}
