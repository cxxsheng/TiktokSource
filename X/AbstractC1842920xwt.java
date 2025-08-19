package X;

import android.text.TextUtils;
import androidx.lifecycle.MutableLiveData;
import com.ss.android.ugc.aweme.im.sdk.common.ListViewModel;
import com.ss.android.ugc.aweme.im.service.model.IMContact;
import com.ss.android.ugc.aweme.setting.UserPublishActiveness;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0xwt, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public abstract class AbstractC1842920xwt<T> extends ListViewModel<T> {
    public boolean e;
    public final MutableLiveData<Integer> f = new MutableLiveData<>();
    public final MutableLiveData<List<IMContact>> g = new MutableLiveData<>();
    public final MutableLiveData<List<IMContact>> h = new MutableLiveData<>();
    public final MutableLiveData<List<IMContact>> i = new MutableLiveData<>();
    public final MutableLiveData<List<IMContact>> j = new MutableLiveData<>();
    public final MutableLiveData<String> k = new MutableLiveData<>();
    public final MutableLiveData<Boolean> l = new MutableLiveData<>();

    /* renamed from: m, reason: collision with root package name */
    public final MutableLiveData<Boolean> f3813m;
    public int n;
    public int o;
    public final MutableLiveData<C397210Fb2> p;
    public final MutableLiveData<Boolean> q;

    public abstract void refresh();

    public abstract void search(String str);

    public final List<IMContact> kl1() {
        List<IMContact> value = this.j.getValue();
        if (value == null) {
            return CollectionsKt__CollectionsKt.emptyList();
        }
        return value;
    }

    public final String ll1() {
        String value = this.k.getValue();
        if (value == null) {
            return "";
        }
        return value;
    }

    public final boolean ml1() {
        Integer value = this.f.getValue();
        if (value != null && value.intValue() == 1) {
            return true;
        }
        return false;
    }

    public AbstractC1842920xwt() {
        new MutableLiveData();
        this.f3813m = new MutableLiveData<>();
        this.n = 24;
        this.o = UserPublishActiveness.INVALID_VALUE;
        this.p = new MutableLiveData<>();
        this.q = new MutableLiveData<>();
    }

    public final void nl1(int i) {
        this.f.postValue(Integer.valueOf(i));
        if (i == 0) {
            this.k.postValue("");
        }
    }

    public final void ol1(IMContact contact) {
        Intrinsics.checkNotNullParameter(contact, "contact");
        if (kl1().contains(contact)) {
            return;
        }
        List<IMContact> mutableList = CollectionsKt___CollectionsKt.toMutableList((Collection) kl1());
        mutableList.add(contact);
        this.j.postValue(mutableList);
        int i = 0;
        if (ml1()) {
            List<IMContact> value = this.h.getValue();
            if (value != null) {
                Iterator<IMContact> it = value.iterator();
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
            List<IMContact> value2 = this.g.getValue();
            if (value2 != null) {
                Iterator<IMContact> it2 = value2.iterator();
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
        MutableLiveData<C397210Fb2> mutableLiveData = this.p;
        C397210Fb2 c397210Fb2 = new C397210Fb2();
        c397210Fb2.LIZLLL = ml1();
        c397210Fb2.LIZIZ = i;
        c397210Fb2.LIZ = contact;
        c397210Fb2.LIZJ = true;
        mutableLiveData.postValue(c397210Fb2);
    }
}
