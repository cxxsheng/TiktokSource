package X;

import androidx.lifecycle.MutableLiveData;
import com.bytedance.commerce.base.string.StringUtilKt;
import com.ss.android.ugc.aweme.im.sdk.common.ListViewModel;
import com.ss.android.ugc.aweme.im.service.model.IMContact;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt__MutableCollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0xsn, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public abstract class AbstractC1840380xsn<T extends IMContact> extends ListViewModel<T> {
    public String e;
    public List<? extends IMContact> f;
    public final MutableLiveData<List<IMContact>> g = new MutableLiveData<>();
    public final MutableLiveData<List<IMContact>> h = new MutableLiveData<>();
    public final MutableLiveData<List<IMContact>> i = new MutableLiveData<>();

    public void pl1() {
    }

    public abstract void ql1(boolean z, String str);

    public abstract void search(String str);

    @Override // androidx.lifecycle.ViewModel
    public void onCleared() {
        super.onCleared();
    }

    public final boolean ol1() {
        return StringUtilKt.isNotNullOrEmpty(this.e);
    }

    public AbstractC1840380xsn() {
        new MutableLiveData();
        new MutableLiveData();
    }

    public void ll1() {
        int size;
        List<IMContact> value = this.i.getValue();
        if (value != null) {
            size = value.size();
        } else {
            size = 0;
        }
        MutableLiveData<List<IMContact>> mutableLiveData = this.i;
        List<IMContact> listMl1 = ml1();
        ArrayList arrayList = new ArrayList();
        int i = 0;
        for (IMContact iMContact : listMl1) {
            int i2 = i + 1;
            if (i < 0) {
                CollectionsKt__CollectionsKt.throwIndexOverflow();
            }
            if (i < size - 1) {
                arrayList.add(iMContact);
            }
            i = i2;
        }
        mutableLiveData.postValue(arrayList);
    }

    public final List<IMContact> ml1() {
        List<IMContact> value = this.i.getValue();
        if (value == null) {
            value = CollectionsKt__CollectionsKt.emptyList();
        }
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(value, 10));
        Iterator<T> it = value.iterator();
        while (it.hasNext()) {
            arrayList.add(((IMContact) it.next()).getSingleId());
        }
        Set mutableSet = CollectionsKt___CollectionsKt.toMutableSet(arrayList);
        ArrayList arrayList2 = new ArrayList();
        int size = value.size();
        for (int i = 0; i < size; i++) {
            if (mutableSet.contains(value.get(i).getSingleId())) {
                arrayList2.add(value.get(i));
                mutableSet.remove(value.get(i).getSingleId());
            }
        }
        return arrayList2;
    }

    public final List<IMContact> nl1() {
        List<IMContact> value = this.g.getValue();
        if (value == null) {
            value = CollectionsKt__CollectionsKt.emptyList();
        }
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(value, 10));
        Iterator<T> it = value.iterator();
        while (it.hasNext()) {
            arrayList.add(((IMContact) it.next()).getSingleId());
        }
        Set mutableSet = CollectionsKt___CollectionsKt.toMutableSet(arrayList);
        ArrayList arrayList2 = new ArrayList();
        int size = value.size();
        for (int i = 0; i < size; i++) {
            if (mutableSet.contains(value.get(i).getSingleId())) {
                arrayList2.add(value.get(i));
                mutableSet.remove(value.get(i).getSingleId());
            }
        }
        return arrayList2;
    }

    public final void kl1(IMContact contact) {
        List<IMContact> arrayList;
        Intrinsics.checkNotNullParameter(contact, "contact");
        List<IMContact> value = this.g.getValue();
        if (value == null || (arrayList = CollectionsKt___CollectionsKt.toMutableList((Collection) value)) == null) {
            arrayList = new ArrayList<>();
        }
        if (!arrayList.contains(contact)) {
            arrayList.add(contact);
        }
        this.g.setValue(arrayList);
    }

    public boolean rl1(boolean z, final IMContact contact, String str) {
        List<? extends IMContact> list;
        Intrinsics.checkNotNullParameter(contact, "contact");
        List<IMContact> mutableList = CollectionsKt___CollectionsKt.toMutableList((Collection) ml1());
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(mutableList, 10));
        Iterator it = mutableList.iterator();
        while (it.hasNext()) {
            arrayList.add(((IMContact) it.next()).getSingleId());
        }
        if (arrayList.contains(contact.getSingleId())) {
            if (!z) {
                CollectionsKt__MutableCollectionsKt.removeAll((List) mutableList, (Function1) new Function1<IMContact, Boolean>() { // from class: com.ss.android.ugc.aweme.im.sdk.relations.newpanel.base.BaseContactListViewModelV2$setSelectedMember$newList$1$1
                    {
                        super(1);
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Boolean invoke(IMContact iMContact) {
                        IMContact it2 = iMContact;
                        Intrinsics.checkNotNullParameter(it2, "it");
                        return Boolean.valueOf(Intrinsics.areEqual(it2.getSingleId(), contact.getSingleId()));
                    }
                });
            }
        } else if (z && (list = this.f) != null) {
            ArrayList arrayList2 = new ArrayList();
            for (Object obj : list) {
                if (Intrinsics.areEqual(((IMContact) obj).getSingleId(), contact.getSingleId())) {
                    arrayList2.add(obj);
                }
            }
            mutableList.addAll(arrayList2);
        }
        this.i.setValue(mutableList);
        return z;
    }
}
