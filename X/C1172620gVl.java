package X;

import androidx.lifecycle.ViewModel;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.search.model.SearchEnterParam;
import com.ss.android.ugc.aweme.search.model.SearchResultParam;
import java.util.HashSet;
import java.util.Iterator;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0gVl, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1172620gVl extends ViewModel {
    public static final /* synthetic */ int d = 0;
    public final C1172630gVm a;
    public final HashSet<InterfaceC1163710gHO> b;
    public final HashSet<InterfaceC1172640gVn> c;

    public C1172620gVl() {
        this(new C1172630gVm());
    }

    public final SearchEnterParam al1() {
        SearchResultParam searchResultParam = this.a.LIZ;
        if (searchResultParam != null) {
            return searchResultParam.getSearchEnterParam();
        }
        return null;
    }

    public final SearchResultParam Zk1() {
        SearchResultParam searchResultParamDeepCopy;
        C1172630gVm c1172630gVm = this.a;
        if (c1172630gVm.LIZIZ == null) {
            SearchResultParam searchResultParam = c1172630gVm.LIZ;
            if (searchResultParam != null) {
                searchResultParamDeepCopy = searchResultParam.deepCopy();
            } else {
                searchResultParamDeepCopy = null;
            }
            c1172630gVm.LIZIZ = searchResultParamDeepCopy;
        }
        return c1172630gVm.LIZIZ;
    }

    public C1172620gVl(C1172630gVm repository) {
        Intrinsics.checkNotNullParameter(repository, "repository");
        this.a = repository;
        this.b = new HashSet<>();
        this.c = new HashSet<>();
    }

    public final void Yk1(Object obj, String actionName) {
        Intrinsics.checkNotNullParameter(actionName, "actionName");
        C1172630gVm c1172630gVm = this.a;
        c1172630gVm.getClass();
        InterfaceC1172610gVk interfaceC1172610gVkLIZ = C1172550gVe.LIZ(actionName);
        SearchResultParam searchResultParam = c1172630gVm.LIZ;
        if (searchResultParam != null && interfaceC1172610gVkLIZ != null) {
            interfaceC1172610gVkLIZ.LIZ(searchResultParam, obj);
        }
        SearchResultParam searchResultParam2 = c1172630gVm.LIZIZ;
        if (searchResultParam2 != null && interfaceC1172610gVkLIZ != null) {
            interfaceC1172610gVkLIZ.LIZ(searchResultParam2, obj);
        }
        Iterator<InterfaceC1172640gVn> it = this.c.iterator();
        while (it.hasNext()) {
            it.next().vb1(new C1172690gVs(actionName, obj));
        }
    }

    public final void bl1(SearchResultParam searchResultParam, int i, String targetTabName) {
        SearchResultParam searchResultParamDeepCopy;
        Intrinsics.checkNotNullParameter(targetTabName, "targetTabName");
        C1172630gVm c1172630gVm = this.a;
        c1172630gVm.getClass();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("[设置源参] param: ");
        sb.append(searchResultParam);
        C1181120gjT.LIZ("SearchResultParamRepository", StringBuilderCache.release(sb));
        if (searchResultParam != null) {
            searchResultParamDeepCopy = searchResultParam.deepCopy();
        } else {
            searchResultParamDeepCopy = null;
        }
        c1172630gVm.LIZ = searchResultParamDeepCopy;
        c1172630gVm.LIZIZ = null;
        if (i >= 0 && targetTabName.length() > 0) {
            Iterator<InterfaceC1163710gHO> it = this.b.iterator();
            while (it.hasNext()) {
                it.next().LIZ(i);
            }
        }
    }
}
