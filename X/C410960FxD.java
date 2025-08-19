package X;

import Y.ACallableS0S2001100_9;
import android.text.TextUtils;
import com.bytedance.common.utility.collection.CollectionUtils;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.awemeservice.AwemeService;
import com.ss.android.ugc.aweme.awemeservice.RequestIdService;
import com.ss.android.ugc.aweme.awemeservice.api.IRequestIdService;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.FeedItemList;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* renamed from: X.0FxD, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C410960FxD extends AbstractC1023460cdB<Aweme, FeedItemList> {
    /* JADX WARN: Multi-variable type inference failed */
    @Override // X.AbstractC1023460cdB
    public final List<Aweme> getItems() {
        T t2 = this.mData;
        if (t2 == 0) {
            return null;
        }
        return ((FeedItemList) t2).getItems();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // X.AbstractC1023460cdB
    public final boolean isHasMore() {
        T t2 = this.mData;
        if (t2 != 0 && ((FeedItemList) t2).isHasMore()) {
            return true;
        }
        return false;
    }

    @Override // X.C0G80
    public final boolean checkParams(Object... objArr) {
        if (objArr != null && objArr.length == 5) {
            return true;
        }
        return false;
    }

    @Override // X.AbstractC1023460cdB
    public final void refreshList(Object... objArr) {
        C1008460cEz.LIZIZ().LIZ(this.mHandler, new ACallableS0S2001100_9((String) objArr[1], (String) objArr[2], 0L, 2), 0);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // X.AbstractC1023460cdB
    public final void loadMoreList(Object... objArr) {
        C1008460cEz.LIZIZ().LIZ(this.mHandler, new ACallableS0S2001100_9((String) objArr[1], (String) objArr[2], ((FeedItemList) this.mData).getCursor(), 2), 0);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v0, types: [T, com.ss.android.ugc.aweme.feed.model.FeedItemList] */
    /* JADX WARN: Type inference failed for: r10v1, types: [T, com.ss.android.ugc.aweme.feed.model.FeedItemList] */
    @Override // X.C0G80
    public final void handleData(Object obj) {
        boolean z;
        int isTop;
        Aweme awemeLJIJ;
        ?? r10 = (FeedItemList) obj;
        if (r10 != 0) {
            if (r10.getFetchType() == 0) {
                z = true;
            } else {
                z = false;
                if (r10 != 0) {
                }
            }
            if (!CollectionUtils.isEmpty(r10.getItems())) {
                int size = r10.getItems().size();
                for (int i = 0; i < size; i++) {
                    Aweme aweme = r10.getItems().get(i);
                    if (aweme == null) {
                        isTop = -1;
                    } else {
                        isTop = aweme.getIsTop();
                        if (aweme.isSelfSee() || aweme.isProhibited()) {
                            awemeLJIJ = AwemeService.LJIJI().LJIJ(0, aweme);
                        }
                        if (!z && isTop >= 0) {
                            awemeLJIJ.setIsTop(isTop);
                        }
                        IRequestIdService iRequestIdServiceLJ = RequestIdService.LJ();
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append(awemeLJIJ.getAid());
                        sb.append(0);
                        iRequestIdServiceLJ.LIZJ(i, StringBuilderCache.release(sb), r10.getRequestId());
                        r10.getItems().set(i, awemeLJIJ);
                    }
                    awemeLJIJ = AwemeService.LJIJI().LLIIIZ(aweme);
                    if (!z) {
                    }
                    IRequestIdService iRequestIdServiceLJ2 = RequestIdService.LJ();
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append(awemeLJIJ.getAid());
                    sb2.append(0);
                    iRequestIdServiceLJ2.LIZJ(i, StringBuilderCache.release(sb2), r10.getRequestId());
                    r10.getItems().set(i, awemeLJIJ);
                }
                int i2 = this.mListQueryType;
                if (i2 != 1) {
                    if (i2 == 4) {
                        T t2 = this.mData;
                        if (t2 == 0) {
                            this.mData = r10;
                            return;
                        }
                        if (CollectionUtils.isEmpty(((FeedItemList) t2).getItems())) {
                            ((FeedItemList) this.mData).setItems(r10.getItems());
                        } else {
                            List<Aweme> items = ((FeedItemList) this.mData).getItems();
                            List<Aweme> items2 = r10.getItems();
                            List<Aweme> items3 = ((FeedItemList) this.mData).getItems();
                            if (items2 != null && items3 != null) {
                                ArrayList arrayList = new ArrayList();
                                for (Aweme aweme2 : items2) {
                                    arrayList.add(aweme2);
                                    Iterator<Aweme> it = items3.iterator();
                                    while (true) {
                                        if (it.hasNext()) {
                                            if (TextUtils.equals(aweme2.getAid(), it.next().getAid())) {
                                                arrayList.remove(aweme2);
                                                break;
                                            }
                                        }
                                    }
                                }
                                items2 = arrayList;
                            }
                            items.addAll(items2);
                        }
                        ((FeedItemList) this.mData).setMaxCursor(r10.getMaxCursor());
                        ((FeedItemList) this.mData).setHasMore(r10.getHasMore() & ((FeedItemList) this.mData).getHasMore());
                        ((FeedItemList) this.mData).setCursor(r10.getCursor());
                        return;
                    }
                    return;
                }
                this.mData = r10;
                return;
            }
        }
        T t3 = this.mData;
        if (t3 != 0) {
            if (r10 != 0) {
                ((FeedItemList) t3).setHasMore(r10.getHasMore());
                ((FeedItemList) this.mData).setMaxCursor(r10.getMaxCursor());
                ((FeedItemList) this.mData).setCursor(r10.getCursor());
                return;
            }
            ((FeedItemList) t3).setHasMore(0);
            return;
        }
        if (r10 == 0) {
            ?? feedItemList = new FeedItemList();
            this.mData = feedItemList;
            feedItemList.setHasMore(0);
            return;
        }
        this.mData = r10;
    }
}
