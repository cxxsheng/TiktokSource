package X;

import androidx.lifecycle.MutableLiveData;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.arch.widgets.base.NextLiveData;
import com.ss.android.ugc.aweme.privacy.ListViewModel;
import com.ss.android.ugc.aweme.privacy.model.CommonPanelParams;
import com.ss.android.ugc.aweme.profile.model.User;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsJvmKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1DC4, reason: invalid class name */
/* loaded from: classes44.dex */
public final class C1DC4 extends ListViewModel<Object> {
    public final CommonPanelParams e;
    public final List<User> f;
    public final List<User> g;
    public final MutableLiveData<String> h;
    public final NextLiveData i;
    public final MutableLiveData<Pair<Boolean, Object>> j;
    public final MutableLiveData<List<String>> k;
    public final MutableLiveData<String> l;

    /* renamed from: m, reason: collision with root package name */
    public final MutableLiveData<Unit> f4687m;
    public final MutableLiveData<Unit> n;

    public final List<User> dl1() {
        List listFilterIsInstance = CollectionsKt___CollectionsJvmKt.filterIsInstance(this.f, User.class);
        ArrayList arrayList = new ArrayList();
        for (Object obj : listFilterIsInstance) {
            if (!Intrinsics.areEqual(((User) obj).getUid(), AccountProxyService.userService().getCurUserId())) {
                arrayList.add(obj);
            }
        }
        HashSet hashSet = new HashSet();
        ArrayList arrayList2 = new ArrayList();
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            Object next = it.next();
            if (hashSet.add(((User) next).getUid())) {
                arrayList2.add(next);
            }
        }
        return CollectionsKt___CollectionsKt.toMutableList((Collection) arrayList2);
    }

    public C1DC4(CommonPanelParams commonPanelParams) {
        Intrinsics.checkNotNullParameter(commonPanelParams, "commonPanelParams");
        this.e = commonPanelParams;
        this.f = new ArrayList();
        this.g = new ArrayList();
        this.h = new MutableLiveData<>();
        this.i = new NextLiveData();
        this.j = new MutableLiveData<>();
        this.k = new MutableLiveData<>();
        new MutableLiveData();
        this.l = new MutableLiveData<>();
        this.f4687m = new MutableLiveData<>();
        this.n = new MutableLiveData<>();
    }

    public final void el1(User user, boolean z) {
        String uid;
        String uid2;
        String uid3;
        String uid4;
        if (z) {
            List<User> list = this.f;
            if ((list instanceof Collection) && ((ArrayList) list).isEmpty()) {
                ((ArrayList) this.f).add(user);
            } else {
                Iterator it = ((ArrayList) list).iterator();
                while (it.hasNext()) {
                    User user2 = (User) it.next();
                    if (user2 != null) {
                        uid3 = user2.getUid();
                    } else {
                        uid3 = null;
                    }
                    if (user != null) {
                        uid4 = user.getUid();
                    } else {
                        uid4 = null;
                    }
                    if (Intrinsics.areEqual(uid3, uid4)) {
                        break;
                    }
                }
                ((ArrayList) this.f).add(user);
            }
        } else {
            Iterator it2 = ((ArrayList) this.f).iterator();
            while (it2.hasNext()) {
                User user3 = (User) it2.next();
                if (user3 != null) {
                    uid = user3.getUid();
                } else {
                    uid = null;
                }
                if (user != null) {
                    uid2 = user.getUid();
                } else {
                    uid2 = null;
                }
                if (Intrinsics.areEqual(uid, uid2)) {
                    it2.remove();
                }
            }
        }
        this.i.setValue(Unit.INSTANCE);
    }
}
