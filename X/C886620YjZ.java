package X;

import com.ss.android.ugc.aweme.discover.ui.feedcontainer.mix.SearchCommonCard;
import com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.CachalotFeedViewModule;
import com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.feed.GeneralCachalotFeedViewModule;
import com.ss.ugc.android.cachalot.api.ICachalotCard;
import com.ss.ugc.android.cachalot.core.model.FeedStructModel;
import com.ss.ugc.android.cachalot.core.renderpipeline.CachalotCard;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0YjZ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes15.dex */
public final class C886620YjZ {
    public final InterfaceC886530YjQ LIZ;

    public final int LIZ() {
        int size;
        FeedStructModel feedStructModel;
        int iLIZIZ = LIZIZ(this.LIZ.LJJJJI());
        int position = this.LIZ.getPosition();
        List<FeedStructModel> listLJJLIIIIJ = this.LIZ.LJJLIIIIJ();
        if (listLJJLIIIIJ != null) {
            size = listLJJLIIIIJ.size();
        } else {
            size = 0;
        }
        while (true) {
            position++;
            if (position < size) {
                List<FeedStructModel> listLJJLIIIIJ2 = this.LIZ.LJJLIIIIJ();
                if (listLJJLIIIIJ2 != null) {
                    feedStructModel = (FeedStructModel) CollectionsKt___CollectionsKt.getOrNull(listLJJLIIIIJ2, position);
                } else {
                    feedStructModel = null;
                }
                int iLIZIZ2 = LIZIZ(feedStructModel);
                if (iLIZIZ2 > 0 && iLIZIZ == iLIZIZ2) {
                    return position;
                }
            } else {
                return -1;
            }
        }
    }

    public C886620YjZ(C886710Yji cardContext) {
        Intrinsics.checkNotNullParameter(cardContext, "cardContext");
        this.LIZ = cardContext;
    }

    public final int LIZIZ(FeedStructModel feedStructModel) {
        Object next;
        ICachalotCard iCachalotCardLLZLLIL;
        CachalotCard cachalotCard;
        if (feedStructModel != null) {
            Iterator<T> it = this.LIZ.getModuleContext().LIZLLL.LIZIZ().iterator();
            while (true) {
                if (it.hasNext()) {
                    next = it.next();
                    if (next instanceof GeneralCachalotFeedViewModule) {
                        break;
                    }
                } else {
                    next = null;
                    break;
                }
            }
            if (!(next instanceof GeneralCachalotFeedViewModule)) {
                next = null;
            }
            CachalotFeedViewModule cachalotFeedViewModule = (CachalotFeedViewModule) next;
            if (cachalotFeedViewModule != null && (iCachalotCardLLZLLIL = cachalotFeedViewModule.LLZLLIL(feedStructModel)) != null && (iCachalotCardLLZLLIL instanceof SearchCommonCard) && (cachalotCard = (CachalotCard) iCachalotCardLLZLLIL) != null) {
                return cachalotCard.getCardLeft();
            }
            return -1;
        }
        return -1;
    }
}
