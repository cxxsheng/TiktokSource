package X;

import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.ss.android.ugc.aweme.discover.api.SearchApi;
import com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.struct.RealApi;
import com.ss.ugc.android.cachalot.core.model.BusinessDataItem;
import com.ss.ugc.android.cachalot.core.model.FeedStructModel;
import com.ss.ugc.android.cachalot.core.model.FlatFeedModelToListHelper$makeNodeEditTransaction$1;
import com.ss.ugc.android.cachalot.core.model.TreeEditApi;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0gvy, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1188870gvy {
    public final RealApi LIZ = (RealApi) SearchApi.LJ().create(RealApi.class);
    public boolean LIZIZ;

    public static void LIZ(FeedStructModel feedStructModel, C0ZHL moduleContext) {
        C874120YAt c874120YAt;
        Object obj;
        Object next;
        InterfaceC896970Z0q interfaceC896970Z0qA0;
        TreeEditApi treeEditApiLLZZ;
        FlatFeedModelToListHelper$makeNodeEditTransaction$1 flatFeedModelToListHelper$makeNodeEditTransaction$1LIZ;
        Intrinsics.checkNotNullParameter(moduleContext, "moduleContext");
        if (feedStructModel != null && (c874120YAt = moduleContext.LIZLLL) != null) {
            Iterator<T> it = c874120YAt.LIZIZ().iterator();
            while (true) {
                obj = null;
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
            if (next instanceof InterfaceC891850Ys0) {
                obj = next;
            }
            InterfaceC891850Ys0 interfaceC891850Ys0 = (InterfaceC891850Ys0) obj;
            if (interfaceC891850Ys0 != null && (interfaceC896970Z0qA0 = interfaceC891850Ys0.a0()) != null && (treeEditApiLLZZ = interfaceC896970Z0qA0.LLZZ()) != null && (flatFeedModelToListHelper$makeNodeEditTransaction$1LIZ = treeEditApiLLZZ.LIZ(feedStructModel)) != null) {
                flatFeedModelToListHelper$makeNodeEditTransaction$1LIZ.remove();
            }
        }
    }

    public static FeedStructModel LIZIZ(C0ZHL moduleContext, String str) {
        Object next;
        C898510Z6o c898510Z6oH;
        List<FeedStructModel> flatList;
        String asString;
        JsonObject log;
        JsonElement jsonElement;
        Intrinsics.checkNotNullParameter(moduleContext, "moduleContext");
        C874120YAt c874120YAt = moduleContext.LIZLLL;
        Object obj = null;
        if (c874120YAt == null) {
            return null;
        }
        Iterator<T> it = c874120YAt.LIZIZ().iterator();
        while (true) {
            if (it.hasNext()) {
                next = it.next();
                if (next instanceof AbstractC887860YlZ) {
                    break;
                }
            } else {
                next = null;
                break;
            }
        }
        if (!(next instanceof AbstractC887860YlZ)) {
            next = null;
        }
        AbstractC887860YlZ abstractC887860YlZ = (AbstractC887860YlZ) next;
        if (abstractC887860YlZ == null || (c898510Z6oH = abstractC887860YlZ.h()) == null || (flatList = c898510Z6oH.getFlatList()) == null) {
            return null;
        }
        Iterator<T> it2 = flatList.iterator();
        while (true) {
            if (!it2.hasNext()) {
                break;
            }
            Object next2 = it2.next();
            BusinessDataItem businessDataItem = ((FeedStructModel) next2).getBusinessDataItem();
            if (businessDataItem != null && (log = businessDataItem.getLog()) != null && (jsonElement = log.get("search_result_id")) != null) {
                asString = jsonElement.getAsString();
            } else {
                asString = null;
            }
            if (Intrinsics.areEqual(asString, str)) {
                obj = next2;
                break;
            }
        }
        return (FeedStructModel) obj;
    }
}
