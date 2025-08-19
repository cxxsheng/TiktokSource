package X;

import com.im.platform.PlatformAbility;
import com.ss.android.ugc.aweme.im.picker.business.datasource.NoSupportPageDataSource;
import com.ss.android.ugc.aweme.im.sdk.abtest.AbImShareCandidateReduceExp;
import com.ss.android.ugc.aweme.im.service.model.IMContact;
import java.util.Iterator;
import java.util.List;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0xvD, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public final class C1841880xvD extends NoSupportPageDataSource<IMContact> implements InterfaceC1841700xuv {
    @Override // X.AbstractC1840950xti
    public final IMContact LJI(Object obj) {
        IMContact item = (IMContact) obj;
        Intrinsics.checkNotNullParameter(item, "item");
        return item;
    }

    @Override // com.ss.android.ugc.aweme.im.picker.business.datasource.NoSupportPageDataSource
    public final Object LJIIJJI(Continuation<? super List<? extends IMContact>> continuation) {
        return PlatformAbility.LIZIZ.getShare().getRecentShareUserWithShareTimes(false);
    }

    @Override // X.InterfaceC1841700xuv
    public final void LIZJ(List<? extends IMContact> contact) {
        Intrinsics.checkNotNullParameter(contact, "contact");
        Iterator<T> it = contact.iterator();
        while (it.hasNext()) {
            ((IMContact) it.next()).putExtra("insert_type", "history_frequent_share");
        }
    }

    @Override // X.InterfaceC1841700xuv
    public final boolean LIZIZ(int i, List curList) {
        Intrinsics.checkNotNullParameter(curList, "curList");
        if ((AbImShareCandidateReduceExp.LIZ().LIZ() && curList.size() < AbImShareCandidateReduceExp.LIZ().LJ()) || i > curList.size() || i < 0) {
            return false;
        }
        return true;
    }
}
