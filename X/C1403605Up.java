package X;

import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;
import com.ss.android.ugc.aweme.profile.model.User;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.05Up, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes23.dex */
public final class C1403605Up extends ViewModel {
    public final List<User> a = new ArrayList();
    public final MutableLiveData<String> b = new MutableLiveData<>();
    public final MutableLiveData<List<User>> c = new MutableLiveData<>();
    public final MutableLiveData<User> d = new MutableLiveData<>();
    public final MutableLiveData<String> e;
    public final MutableLiveData<User> f;
    public final MutableLiveData<Unit> g;
    public final MutableLiveData<Unit> h;
    public final MutableLiveData<Unit> i;

    public C1403605Up() {
        new MutableLiveData();
        this.e = new MutableLiveData<>();
        this.f = new MutableLiveData<>();
        this.g = new MutableLiveData<>();
        this.h = new MutableLiveData<>();
        this.i = new MutableLiveData<>();
    }

    public final void Yk1(User user) {
        String uid;
        Iterator it = ((ArrayList) this.a).iterator();
        int i = 0;
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            User user2 = (User) it.next();
            String uid2 = null;
            if (user != null) {
                uid = user.getUid();
            } else {
                uid = null;
            }
            if (user2 != null) {
                uid2 = user2.getUid();
            }
            if (Intrinsics.areEqual(uid, uid2)) {
                if (i != -1) {
                    ((ArrayList) this.a).remove(i);
                }
            } else {
                i++;
            }
        }
        ((ArrayList) this.a).add(user);
        this.c.setValue(this.a);
    }

    public final void Zk1(List<User> lastExcludeUserList) {
        String uid;
        String uid2;
        String uid3;
        String uid4;
        String uid5;
        Intrinsics.checkNotNullParameter(lastExcludeUserList, "lastExcludeUserList");
        List<User> list = this.a;
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list, 10));
        Iterator<User> it = list.iterator();
        while (true) {
            String uid6 = null;
            if (!it.hasNext()) {
                break;
            }
            User next = it.next();
            if (next != null) {
                uid6 = next.getUid();
            }
            arrayList.add(uid6);
        }
        ArrayList arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(lastExcludeUserList, 10));
        for (User user : lastExcludeUserList) {
            if (user != null) {
                uid5 = user.getUid();
            } else {
                uid5 = null;
            }
            arrayList2.add(uid5);
        }
        if (arrayList.containsAll(arrayList2)) {
            for (User user2 : lastExcludeUserList) {
                Iterator it2 = ((ArrayList) this.a).iterator();
                int i = 0;
                while (true) {
                    if (!it2.hasNext()) {
                        break;
                    }
                    User user3 = (User) it2.next();
                    if (user3 != null) {
                        uid3 = user3.getUid();
                    } else {
                        uid3 = null;
                    }
                    if (user2 != null) {
                        uid4 = user2.getUid();
                    } else {
                        uid4 = null;
                    }
                    if (Intrinsics.areEqual(uid3, uid4)) {
                        if (i != -1) {
                            ((ArrayList) this.a).remove(i);
                        }
                    } else {
                        i++;
                    }
                }
            }
            this.c.setValue(this.a);
            return;
        }
        for (User user4 : lastExcludeUserList) {
            Iterator it3 = ((ArrayList) this.a).iterator();
            int i2 = 0;
            while (true) {
                if (!it3.hasNext()) {
                    break;
                }
                User user5 = (User) it3.next();
                if (user4 != null) {
                    uid = user4.getUid();
                } else {
                    uid = null;
                }
                if (user5 != null) {
                    uid2 = user5.getUid();
                } else {
                    uid2 = null;
                }
                if (Intrinsics.areEqual(uid, uid2)) {
                    if (i2 == -1) {
                    }
                } else {
                    i2++;
                }
            }
            ((ArrayList) this.a).add(user4);
        }
        this.c.setValue(this.a);
    }
}
