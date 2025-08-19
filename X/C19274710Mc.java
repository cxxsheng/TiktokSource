package X;

import Y.ACallableS131S0200000_38;
import Y.ACallableS425S0100000_38;
import com.bytedance.common.utility.collection.CollectionUtils;
import com.ss.android.ugc.aweme.awemeservice.AwemeService;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.PlayletCardStruct;
import com.ss.android.ugc.aweme.playlet.profiletab.model.PlayletTabListResponse;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.10Mc, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes33.dex */
public final class C19274710Mc extends AbstractC1023460cdB<PlayletCardStruct, PlayletTabListResponse> {
    public long a;
    public boolean b = true;

    @Override // X.C0G80
    public final boolean checkParams(Object... params) {
        Intrinsics.checkNotNullParameter(params, "params");
        return true;
    }

    @Override // X.AbstractC1023460cdB
    public final boolean isNewDataEmpty() {
        return false;
    }

    @Override // X.AbstractC1023460cdB
    public final boolean needCheckEmptyForQueryType() {
        return this.b;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // X.AbstractC1023460cdB
    public final boolean isHasMore() {
        PlayletTabListResponse playletTabListResponse = (PlayletTabListResponse) this.mData;
        if (playletTabListResponse != null) {
            return playletTabListResponse.getHasMore();
        }
        return false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // X.AbstractC1023460cdB
    public final List<PlayletCardStruct> getItems() {
        ArrayList<PlayletCardStruct> playletCards;
        PlayletTabListResponse playletTabListResponse = (PlayletTabListResponse) this.mData;
        if (playletTabListResponse != null && (playletCards = playletTabListResponse.getPlayletCards()) != null) {
            return playletCards;
        }
        return new ArrayList();
    }

    @Override // X.AbstractC1023460cdB
    public final void loadMoreList(Object... params) {
        Intrinsics.checkNotNullParameter(params, "params");
        C1008460cEz.LIZIZ().LIZ(this.mHandler, new ACallableS131S0200000_38(this, params, 6), 0);
    }

    @Override // X.AbstractC1023460cdB
    public final void refreshList(Object... params) {
        Intrinsics.checkNotNullParameter(params, "params");
        C1008460cEz.LIZIZ().LIZ(this.mHandler, new ACallableS425S0100000_38(params, 10), 0);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r9v1, types: [T, com.ss.android.ugc.aweme.playlet.profiletab.model.PlayletTabListResponse] */
    @Override // X.C0G80
    public final void handleData(Object obj) {
        boolean z;
        boolean hasMore;
        long cursor;
        ArrayList<PlayletCardStruct> arrayList;
        ArrayList<PlayletCardStruct> playletCards;
        boolean hasMore2;
        long cursor2;
        Collection<? extends PlayletCardStruct> collectionEmptyList;
        ?? r9 = (PlayletTabListResponse) obj;
        int size = 0;
        if (r9 != 0 && !CollectionUtils.isEmpty(r9.getPlayletCards())) {
            z = false;
        } else {
            z = true;
        }
        this.mIsNewDataEmpty = z;
        long cursor3 = 0;
        if (!z) {
            int i = this.mListQueryType;
            if (i != 1) {
                if (i == 4) {
                    PlayletTabListResponse playletTabListResponse = (PlayletTabListResponse) this.mData;
                    if (playletTabListResponse != null) {
                        ArrayList<PlayletCardStruct> playletCards2 = playletTabListResponse.getPlayletCards();
                        if (playletCards2 == null) {
                            playletCards2 = new ArrayList<>();
                        }
                        if (r9 == 0 || (collectionEmptyList = r9.getPlayletCards()) == null) {
                            collectionEmptyList = CollectionsKt__CollectionsKt.emptyList();
                        }
                        playletCards2.addAll(collectionEmptyList);
                        playletTabListResponse.setPlayletCards(playletCards2);
                    }
                    PlayletTabListResponse playletTabListResponse2 = (PlayletTabListResponse) this.mData;
                    if (playletTabListResponse2 != null) {
                        if (r9 != 0) {
                            cursor2 = r9.getCursor();
                        } else {
                            cursor2 = 0;
                        }
                        playletTabListResponse2.setCursor(cursor2);
                    }
                    PlayletTabListResponse playletTabListResponse3 = (PlayletTabListResponse) this.mData;
                    if (playletTabListResponse3 != null) {
                        if (r9 != 0) {
                            hasMore2 = r9.getHasMore();
                        } else {
                            hasMore2 = false;
                        }
                        playletTabListResponse3.setHasMore(hasMore2);
                    }
                }
            } else {
                this.mData = r9;
            }
        } else {
            int i2 = this.mListQueryType;
            if (i2 != 1) {
                if (i2 == 4) {
                    PlayletTabListResponse playletTabListResponse4 = (PlayletTabListResponse) this.mData;
                    if (playletTabListResponse4 != null) {
                        if (r9 != 0) {
                            cursor = r9.getCursor();
                        } else {
                            cursor = 0;
                        }
                        playletTabListResponse4.setCursor(cursor);
                    }
                    PlayletTabListResponse playletTabListResponse5 = (PlayletTabListResponse) this.mData;
                    if (playletTabListResponse5 != null) {
                        if (r9 != 0) {
                            hasMore = r9.getHasMore();
                        } else {
                            hasMore = false;
                        }
                        playletTabListResponse5.setHasMore(hasMore);
                    }
                }
            } else {
                this.mData = r9;
            }
        }
        PlayletTabListResponse playletTabListResponse6 = (PlayletTabListResponse) this.mData;
        if (playletTabListResponse6 == null || (arrayList = playletTabListResponse6.getPlayletCards()) == null) {
            arrayList = new ArrayList<>();
        }
        Iterator<PlayletCardStruct> it = arrayList.iterator();
        while (it.hasNext()) {
            List<Aweme> awemeList = it.next().getAwemeList();
            if (awemeList == null) {
                awemeList = new ArrayList<>();
            }
            Iterator<Aweme> it2 = awemeList.iterator();
            while (it2.hasNext()) {
                AwemeService.LJIJI().LLIIIZ(it2.next());
            }
        }
        if (this.mListQueryType == 1 && !isHasMore()) {
            PlayletTabListResponse playletTabListResponse7 = (PlayletTabListResponse) this.mData;
            if (playletTabListResponse7 != null && (playletCards = playletTabListResponse7.getPlayletCards()) != null) {
                size = playletCards.size();
            }
            EventBusWrapper.post(new C2008807n9(size));
        }
        if (r9 != 0) {
            cursor3 = r9.getCursor();
        }
        this.a = cursor3;
    }
}
