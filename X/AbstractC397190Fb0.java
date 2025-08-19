package X;

import android.text.TextUtils;
import androidx.lifecycle.MutableLiveData;
import com.ss.android.ugc.aweme.im.sdk.chat.group.model.IMMember;
import com.ss.android.ugc.aweme.im.sdk.common.ListViewModel;
import com.ss.android.ugc.aweme.im.service.model.IMContact;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import kotlin.Pair;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Fb0, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes54.dex */
public abstract class AbstractC397190Fb0<T> extends ListViewModel<T> {
    public int f;
    public final MutableLiveData<Boolean> o;
    public final MutableLiveData<Boolean> p;
    public final MutableLiveData<C397210Fb2> q;
    public final MutableLiveData<Boolean> r;
    public final MutableLiveData<Boolean> s;
    public final boolean e = true;
    public final MutableLiveData<List<IMContact>> g = new MutableLiveData<>();
    public final MutableLiveData<Boolean> h = new MutableLiveData<>();
    public final MutableLiveData<List<IMContact>> i = new MutableLiveData<>();
    public final MutableLiveData<Pair<List<String>, List<Integer>>> j = new MutableLiveData<>();
    public final MutableLiveData<Integer> k = new MutableLiveData<>();
    public final MutableLiveData<Integer> l = new MutableLiveData<>();

    /* renamed from: m, reason: collision with root package name */
    public final MutableLiveData<List<IMContact>> f1555m = new MutableLiveData<>();
    public final MutableLiveData<String> n = new MutableLiveData<>();

    public abstract void refresh();

    public abstract void search(String str);

    public boolean ml1() {
        return this.e;
    }

    @Override // androidx.lifecycle.ViewModel
    public void onCleared() {
        super.onCleared();
    }

    public void tl1() {
        this.s.setValue(Boolean.TRUE);
    }

    public final String nl1() {
        String value = this.n.getValue();
        if (value == null) {
            return "";
        }
        return value;
    }

    public final List<IMContact> pl1() {
        List<IMContact> value = this.f1555m.getValue();
        if (value == null) {
            return CollectionsKt__CollectionsKt.emptyList();
        }
        return value;
    }

    public final int ol1() {
        List<IMContact> value = this.g.getValue();
        if (value != null) {
            return value.size();
        }
        return 0;
    }

    public int ql1() {
        List<IMContact> value = this.f1555m.getValue();
        if (value != null) {
            return value.size();
        }
        return 0;
    }

    public final boolean rl1() {
        Integer value = this.k.getValue();
        if (value != null && value.intValue() == 3) {
            return true;
        }
        return false;
    }

    public final boolean sl1() {
        Integer value = this.l.getValue();
        if (value != null && value.intValue() == 1) {
            return true;
        }
        return false;
    }

    public void ll1() {
        if (ml1()) {
            int iQl1 = ql1();
            MutableLiveData<List<IMContact>> mutableLiveData = this.f1555m;
            List<IMContact> listPl1 = pl1();
            ArrayList arrayList = new ArrayList();
            int i = 0;
            for (T t2 : listPl1) {
                int i2 = i + 1;
                if (i < 0) {
                    CollectionsKt__CollectionsKt.throwIndexOverflow();
                }
                if (i < iQl1 - 1) {
                    arrayList.add(t2);
                }
                i = i2;
            }
            mutableLiveData.postValue(arrayList);
        }
    }

    public AbstractC397190Fb0() {
        new MutableLiveData();
        new ArrayList();
        this.o = new MutableLiveData<>();
        this.p = new MutableLiveData<>();
        this.q = new MutableLiveData<>();
        this.r = new MutableLiveData<>();
        this.s = new MutableLiveData<>();
    }

    public final void vl1(int i) {
        this.k.postValue(Integer.valueOf(i));
    }

    public final void ul1(int i) {
        this.l.postValue(Integer.valueOf(i));
        if (i == 0) {
            this.n.postValue("");
        }
    }

    public final void kl1(String str) {
        if (str == null) {
            return;
        }
        List<IMContact> listPl1 = pl1();
        ArrayList arrayList = new ArrayList();
        for (T t2 : listPl1) {
            IMContact iMContact = (IMContact) t2;
            if (!(iMContact instanceof IMMember) || !Intrinsics.areEqual(iMContact.getUidS(), str)) {
                arrayList.add(t2);
            }
        }
        this.f1555m.postValue(arrayList);
    }

    public void wl1(IMContact contact) {
        List<IMContact> listSingletonList;
        Intrinsics.checkNotNullParameter(contact, "contact");
        List<IMContact> value = this.f1555m.getValue();
        int i = 0;
        boolean z = true;
        if (value != null && (listSingletonList = CollectionsKt___CollectionsKt.toMutableList((Collection) value)) != null) {
            if (listSingletonList.contains(contact)) {
                listSingletonList.remove(contact);
                z = false;
            } else {
                listSingletonList.add(contact);
            }
        } else {
            listSingletonList = Collections.singletonList(contact);
        }
        if (sl1()) {
            List<IMContact> value2 = this.i.getValue();
            if (value2 != null) {
                Iterator<IMContact> it = value2.iterator();
                while (it.hasNext()) {
                    if (TextUtils.equals(it.next().getUidS(), contact.getUidS())) {
                        break;
                    } else {
                        i++;
                    }
                }
                i = -1;
            }
        } else {
            List<IMContact> value3 = this.g.getValue();
            if (value3 != null) {
                Iterator<IMContact> it2 = value3.iterator();
                while (it2.hasNext()) {
                    if (TextUtils.equals(it2.next().getUidS(), contact.getUidS())) {
                        break;
                    } else {
                        i++;
                    }
                }
                i = -1;
            }
        }
        MutableLiveData<C397210Fb2> mutableLiveData = this.q;
        C397210Fb2 c397210Fb2 = new C397210Fb2();
        c397210Fb2.LIZLLL = sl1();
        c397210Fb2.LIZIZ = i;
        c397210Fb2.LIZ = contact;
        c397210Fb2.LIZJ = z;
        mutableLiveData.postValue(c397210Fb2);
        this.f1555m.postValue(listSingletonList);
    }
}
