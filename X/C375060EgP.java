package X;

import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;
import com.ss.android.ugc.aweme.im.IMProxy;
import com.ss.android.ugc.aweme.im.service.service.IExternalContactService;
import com.ss.android.ugc.aweme.privacy.model.PermissionDialogConfig;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;

/* renamed from: X.0EgP, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes54.dex */
public final class C375060EgP extends ViewModel {
    public final PermissionDialogConfig a;
    public final CoroutineScope b;
    public final MutableLiveData<InterfaceC375040EgN> c;
    public final MutableLiveData d;
    public final MutableLiveData<Unit> e;
    public final MutableLiveData f;
    public final List<C097Q> g;
    public final Map<String, Boolean> h;
    public final Map<String, Boolean> i;
    public final MutableLiveData<Integer> j;
    public final MutableLiveData k;
    public final MutableLiveData<Integer> l;

    /* renamed from: m, reason: collision with root package name */
    public final MutableLiveData<String> f1531m;
    public final MutableLiveData n;
    public String o;

    @Override // androidx.lifecycle.ViewModel
    public final void onCleared() {
        super.onCleared();
        CoroutineScopeKt.cancel$default(this.b, null, 1, null);
    }

    public C375060EgP(PermissionDialogConfig permissionDialogConfig) {
        Intrinsics.checkNotNullParameter(permissionDialogConfig, "permissionDialogConfig");
        this.a = permissionDialogConfig;
        this.b = CoroutineScopeKt.MainScope();
        MutableLiveData<InterfaceC375040EgN> mutableLiveData = new MutableLiveData<>(new C375020EgL());
        this.c = mutableLiveData;
        this.d = mutableLiveData;
        MutableLiveData<Unit> mutableLiveData2 = new MutableLiveData<>();
        this.e = mutableLiveData2;
        this.f = mutableLiveData2;
        this.g = new ArrayList();
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        this.h = linkedHashMap;
        this.i = linkedHashMap;
        MutableLiveData<Integer> mutableLiveData3 = new MutableLiveData<>();
        this.j = mutableLiveData3;
        this.k = mutableLiveData3;
        this.l = new MutableLiveData<>(0);
        MutableLiveData<String> mutableLiveData4 = new MutableLiveData<>();
        this.f1531m = mutableLiveData4;
        this.n = mutableLiveData4;
        this.o = "";
    }

    public final void Yk1(String keyword) {
        Intrinsics.checkNotNullParameter(keyword, "keyword");
        this.o = keyword;
        MutableLiveData<InterfaceC375040EgN> mutableLiveData = this.c;
        List<C097Q> list = this.g;
        boolean z = true;
        if (keyword.length() != 0) {
            ArrayList arrayList = new ArrayList();
            ArrayList arrayList2 = (ArrayList) list;
            Iterator it = arrayList2.iterator();
            while (it.hasNext()) {
                Object next = it.next();
                C097Q c097q = (C097Q) next;
                IExternalContactService contactService = IMProxy.get().getContactService();
                ArrayList arrayList3 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayList2, 10));
                Iterator it2 = arrayList2.iterator();
                while (it2.hasNext()) {
                    arrayList3.add(((C097Q) it2.next()).LIZ);
                }
                if (contactService.searchFollowIMUser(arrayList3, this.o, false).contains(c097q.LIZ)) {
                    arrayList.add(next);
                }
            }
            list = arrayList;
        }
        if (keyword.length() <= 0) {
            z = false;
        }
        mutableLiveData.setValue(new C375050EgO(list, z));
    }
}
