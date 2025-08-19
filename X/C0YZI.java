package X;

import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import java.util.ArrayList;
import java.util.LinkedHashSet;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0YZI, reason: invalid class name */
/* loaded from: classes15.dex */
public class C0YZI<T> extends ViewModel {
    public final MutableLiveData<LinkedHashSet<T>> a;
    public final MutableLiveData<List<T>> b;
    public boolean c;

    public boolean bl1(String str, List list) {
        Intrinsics.checkNotNullParameter(list, "list");
        return false;
    }

    public boolean el1() {
        return false;
    }

    public List<T> getItems() {
        List<T> value = this.b.getValue();
        if (value == null) {
            return new ArrayList();
        }
        return value;
    }

    public C0YZI() {
        MutableLiveData<LinkedHashSet<T>> mutableLiveData = new MutableLiveData<>();
        this.a = mutableLiveData;
        MutableLiveData<List<T>> mutableLiveData2 = new MutableLiveData<>();
        this.b = mutableLiveData2;
        this.c = true;
        mutableLiveData.setValue(new LinkedHashSet<>());
        mutableLiveData2.setValue(new ArrayList());
    }

    public void cl1() {
        if (this.c) {
            LinkedHashSet<T> value = this.a.getValue();
            if (value != null) {
                value.clear();
            }
            List<T> value2 = this.b.getValue();
            if (value2 != null) {
                value2.clear();
                return;
            }
            return;
        }
        List<T> value3 = this.b.getValue();
        if (value3 == null) {
            return;
        }
        value3.clear();
    }

    public void dl1(String str) {
        cl1();
    }

    public void Yk1(Aweme aweme) {
        List<T> value;
        if (this.c) {
            LinkedHashSet<T> value2 = this.a.getValue();
            if (value2 != null && value2.add(aweme) && (value = this.b.getValue()) != null) {
                value.add(aweme);
                return;
            }
            return;
        }
        List<T> value3 = this.b.getValue();
        if (value3 == null) {
            return;
        }
        value3.add(aweme);
    }

    public void al1(List<? extends T> list) {
        LinkedHashSet<T> value;
        List<T> value2;
        if (list != null && !list.isEmpty()) {
            if (this.c) {
                LinkedHashSet linkedHashSet = new LinkedHashSet();
                ArrayList arrayList = new ArrayList();
                if (this.a.getValue() != null && this.b.getValue() != null) {
                    List<T> value3 = this.b.getValue();
                    if (value3 != null) {
                        arrayList.addAll(value3);
                    }
                    LinkedHashSet<T> value4 = this.a.getValue();
                    if (value4 != null) {
                        linkedHashSet.addAll(value4);
                    }
                    List<T> value5 = this.b.getValue();
                    if (value5 != null) {
                        value5.clear();
                    }
                    LinkedHashSet<T> value6 = this.a.getValue();
                    if (value6 != null) {
                        value6.clear();
                    }
                    for (T t2 : list) {
                        if (!linkedHashSet.contains(t2) && (value = this.a.getValue()) != null && value.add(t2) && (value2 = this.b.getValue()) != null) {
                            value2.add(t2);
                        }
                    }
                    LinkedHashSet<T> value7 = this.a.getValue();
                    if (value7 != null) {
                        value7.addAll(linkedHashSet);
                    }
                    List<T> value8 = this.b.getValue();
                    if (value8 != null) {
                        value8.addAll(arrayList);
                        return;
                    }
                    return;
                }
                return;
            }
            ArrayList arrayList2 = new ArrayList();
            List<T> value9 = this.b.getValue();
            if (value9 != null) {
                arrayList2.addAll(value9);
                value9.clear();
                value9.addAll(list);
                value9.addAll(arrayList2);
            }
        }
    }

    public void Zk1(String str, List list) {
        List<T> value;
        if (list == null || list.isEmpty() || bl1(str, list)) {
            return;
        }
        if (this.c) {
            for (T t2 : list) {
                LinkedHashSet<T> value2 = this.a.getValue();
                if (value2 != null && value2.add(t2) && (value = this.b.getValue()) != null) {
                    value.add(t2);
                }
            }
            return;
        }
        List<T> value3 = this.b.getValue();
        if (value3 != null) {
            value3.addAll(list);
        }
    }

    public void fl1(String str, List list) {
        List<T> value;
        List<T> value2;
        if (this.c) {
            LinkedHashSet<T> value3 = this.a.getValue();
            if (value3 != null) {
                value3.clear();
            }
            List<T> value4 = this.b.getValue();
            if (value4 != null) {
                value4.clear();
            }
            if (list != null && !list.isEmpty()) {
                LinkedHashSet<T> value5 = this.a.getValue();
                if (value5 != null) {
                    value5.addAll(list);
                }
                LinkedHashSet<T> value6 = this.a.getValue();
                if (value6 != null && (value2 = this.b.getValue()) != null) {
                    value2.addAll(new ArrayList(value6));
                    return;
                }
                return;
            }
            return;
        }
        List<T> value7 = this.b.getValue();
        if (value7 != null) {
            value7.clear();
        }
        if (list == null || list.isEmpty() || (value = this.b.getValue()) == null) {
            return;
        }
        value.addAll(list);
    }
}
