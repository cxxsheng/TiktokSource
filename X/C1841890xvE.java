package X;

import com.ss.android.ugc.aweme.im.picker.business.datasource.NoSupportPageDataSource;
import com.ss.android.ugc.aweme.im.sdk.abtest.AbImShareCandidateReduceExp;
import com.ss.android.ugc.aweme.im.sdk.core.IMUserRepository;
import com.ss.android.ugc.aweme.im.sdk.core.UserRequestParam;
import com.ss.android.ugc.aweme.im.sdk.topk.TopKFriendsManager;
import com.ss.android.ugc.aweme.im.service.model.IMContact;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0xvE, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public final class C1841890xvE extends NoSupportPageDataSource<String> implements InterfaceC1841700xuv {
    @Override // X.InterfaceC1841700xuv
    public final void LIZJ(List<? extends IMContact> contact) {
        Intrinsics.checkNotNullParameter(contact, "contact");
        Iterator<T> it = contact.iterator();
        while (it.hasNext()) {
            ((IMContact) it.next()).putExtra("insert_type", "close_friend");
        }
    }

    @Override // com.ss.android.ugc.aweme.im.picker.business.datasource.NoSupportPageDataSource
    public final Object LJIIJJI(Continuation<? super List<? extends String>> continuation) {
        List mutableList;
        Set setLIZIZ = TopKFriendsManager.LIZIZ();
        if (setLIZIZ == null || (mutableList = CollectionsKt___CollectionsKt.toMutableList((Collection) setLIZIZ)) == null) {
            return CollectionsKt__CollectionsKt.emptyList();
        }
        return mutableList;
    }

    @Override // X.AbstractC1840950xti
    public final IMContact LJI(Object obj) {
        String item = (String) obj;
        Intrinsics.checkNotNullParameter(item, "item");
        if (!C1748690vUu.LIZ(item)) {
            return null;
        }
        C0FF8 c0ff8 = new C0FF8();
        c0ff8.LIZ.LIZIZ = item;
        UserRequestParam userRequestParam = c0ff8.LIZ;
        userRequestParam.LJ = "RecommendDataSource";
        return IMUserRepository.LJIILJJIL(userRequestParam, null);
    }

    @Override // X.InterfaceC1841700xuv
    public final boolean LIZIZ(int i, List curList) {
        Intrinsics.checkNotNullParameter(curList, "curList");
        if (AbImShareCandidateReduceExp.LIZ().LIZ() && curList.size() >= AbImShareCandidateReduceExp.LIZ().LJ()) {
            return false;
        }
        return true;
    }
}
