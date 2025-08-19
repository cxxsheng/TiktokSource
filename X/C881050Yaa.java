package X;

import androidx.lifecycle.ViewModel;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QLiveData;
import com.ss.android.ugc.aweme.search.model.card.ISearchData;
import com.ss.android.ugc.aweme.search.model.card.ShowSource;
import com.ss.ugc.android.cachalot.core.model.BusinessDataItem;
import com.ss.ugc.android.cachalot.core.model.FeedStructModel;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Yaa, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes15.dex */
public final class C881050Yaa extends ViewModel {
    public static final /* synthetic */ int a = 0;

    public static void Zk1(C0ZHL moduleContext) {
        Object next;
        C898510Z6o c898510Z6oH;
        List<FeedStructModel> flatList;
        Object data;
        ISearchData iSearchData;
        AbstractC881080Yad cardStatusContext;
        QLiveData<C886100Yij> qLiveData;
        Intrinsics.checkNotNullParameter(moduleContext, "moduleContext");
        Iterator<T> it = moduleContext.LIZLLL.LIZIZ().iterator();
        while (true) {
            if (it.hasNext()) {
                next = it.next();
                if (next instanceof InterfaceC887880Ylb) {
                    break;
                }
            } else {
                next = null;
                break;
            }
        }
        if (!(next instanceof InterfaceC887880Ylb)) {
            next = null;
        }
        InterfaceC887880Ylb interfaceC887880Ylb = (InterfaceC887880Ylb) next;
        if (interfaceC887880Ylb != null && (c898510Z6oH = interfaceC887880Ylb.h()) != null && (flatList = c898510Z6oH.getFlatList()) != null) {
            Iterator<T> it2 = flatList.iterator();
            while (it2.hasNext()) {
                BusinessDataItem businessDataItem = ((FeedStructModel) it2.next()).getBusinessDataItem();
                if (businessDataItem != null) {
                    data = businessDataItem.getData();
                } else {
                    data = null;
                }
                if ((data instanceof ISearchData) && (iSearchData = (ISearchData) data) != null && (cardStatusContext = iSearchData.getCardStatusContext()) != null && (qLiveData = cardStatusContext.LIZ) != null) {
                    qLiveData.postValue(new C886100Yij(false, ShowSource.FROM_STAGGER_VIDEO_INNER.getFrom(), cardStatusContext.LIZ()));
                }
            }
        }
    }

    public static void Yk1(C0ZHL moduleContext, int i) {
        Object next;
        ISearchData iSearchDataLLLII;
        AbstractC881080Yad cardStatusContext;
        QLiveData<C886100Yij> qLiveData;
        Intrinsics.checkNotNullParameter(moduleContext, "moduleContext");
        if (i < 0) {
            return;
        }
        Iterator<T> it = moduleContext.LIZLLL.LIZIZ().iterator();
        while (true) {
            if (it.hasNext()) {
                next = it.next();
                if (next instanceof InterfaceC891850Ys0) {
                    break;
                }
            } else {
                next = null;
                break;
            }
        }
        if (!(next instanceof InterfaceC891850Ys0)) {
            next = null;
        }
        InterfaceC891850Ys0 interfaceC891850Ys0 = (InterfaceC891850Ys0) next;
        if (interfaceC891850Ys0 != null && (iSearchDataLLLII = interfaceC891850Ys0.LLLII(i)) != null && (cardStatusContext = iSearchDataLLLII.getCardStatusContext()) != null && (qLiveData = cardStatusContext.LIZ) != null) {
            qLiveData.postValue(new C886100Yij(true, ShowSource.FROM_STAGGER_VIDEO_INNER.getFrom(), cardStatusContext.LIZ()));
        }
    }
}
