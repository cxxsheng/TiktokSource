package X;

import Y.ACallableS432S0100000_46;
import android.text.TextUtils;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.constants.CommonConstants;
import com.ss.android.ugc.aweme.awemeservice.AwemeService;
import com.ss.android.ugc.aweme.awemeservice.RequestIdService;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.FeedItemList;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0FxG, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C410990FxG extends AbstractC1023460cdB<Aweme, FeedItemList> {
    public static final String g;
    public final String a;
    public final String b;
    public final String c;
    public final List<Aweme> d;
    public final int e;
    public final int f;

    /* JADX WARN: Multi-variable type inference failed */
    @Override // X.AbstractC1023460cdB
    public final List<Aweme> getItems() {
        FeedItemList feedItemList = (FeedItemList) this.mData;
        if (feedItemList != null) {
            return feedItemList.getItems();
        }
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // X.AbstractC1023460cdB
    public final boolean isHasMore() {
        FeedItemList feedItemList = (FeedItemList) this.mData;
        if (feedItemList != null) {
            return feedItemList.isHasMore();
        }
        return false;
    }

    static {
        StringBuilder sb = StringBuilderCache.get();
        sb.append(CommonConstants.LIZIZ);
        sb.append("/aweme/v1/aweme/post/");
        g = StringBuilderCache.release(sb);
    }

    /* JADX WARN: Removed duplicated region for block: B:28:0x007b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJIIJJI() {
        /*
            r9 = this;
            java.util.List r0 = r9.getItems()
            r5 = 0
            if (r0 == 0) goto La4
            boolean r0 = r0.isEmpty()
            if (r0 != 0) goto La4
            java.util.List r4 = r9.getItems()
            kotlin.jvm.internal.Intrinsics.checkNotNull(r4)
            java.util.List<com.ss.android.ugc.aweme.feed.model.Aweme> r1 = r9.d
            r8 = 0
            if (r1 == 0) goto L77
            java.util.ArrayList r7 = new java.util.ArrayList
            r0 = 10
            int r0 = kotlin.collections.CollectionsKt.collectionSizeOrDefault(r1, r0)
            r7.<init>(r0)
            java.util.Iterator r6 = r1.iterator()
            r3 = 0
        L29:
            boolean r0 = r6.hasNext()
            if (r0 == 0) goto L5b
            java.lang.Object r0 = r6.next()
            int r2 = r3 + 1
            if (r3 >= 0) goto L3a
            kotlin.collections.CollectionsKt.throwIndexOverflow()
        L3a:
            com.ss.android.ugc.aweme.feed.model.Aweme r0 = (com.ss.android.ugc.aweme.feed.model.Aweme) r0
            java.lang.String r1 = r0.getAid()
            java.lang.Object r0 = kotlin.collections.CollectionsKt.getOrNull(r4, r3)
            com.ss.android.ugc.aweme.feed.model.Aweme r0 = (com.ss.android.ugc.aweme.feed.model.Aweme) r0
            if (r0 == 0) goto L59
            java.lang.String r0 = r0.getAid()
        L4c:
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
            java.lang.Boolean r0 = java.lang.Boolean.valueOf(r0)
            r7.add(r0)
            r3 = r2
            goto L29
        L59:
            r0 = r8
            goto L4c
        L5b:
            boolean r0 = r7.isEmpty()
            if (r0 != 0) goto L7e
            java.util.Iterator r1 = r7.iterator()
        L65:
            boolean r0 = r1.hasNext()
            if (r0 == 0) goto L7e
            java.lang.Object r0 = r1.next()
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            boolean r0 = r0.booleanValue()
            if (r0 != 0) goto L65
        L77:
            java.util.List<com.ss.android.ugc.aweme.feed.model.Aweme> r0 = r9.d
            if (r0 == 0) goto L7e
            r4.addAll(r5, r0)
        L7e:
            int r3 = r4.size()
            r2 = 0
        L83:
            if (r2 >= r3) goto La0
            java.lang.Object r0 = r4.get(r2)
            com.ss.android.ugc.aweme.feed.model.Aweme r0 = (com.ss.android.ugc.aweme.feed.model.Aweme) r0
            java.lang.String r1 = r0.getAid()
            java.lang.String r0 = r9.c
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
            if (r0 == 0) goto La1
            java.lang.Object r0 = r4.remove(r2)
            if (r0 == 0) goto La0
            r4.add(r5, r0)
        La0:
            return
        La1:
            int r2 = r2 + 1
            goto L83
        La4:
            java.util.List<com.ss.android.ugc.aweme.feed.model.Aweme> r0 = r9.d
            r9.setItems(r0)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C410990FxG.LJIIJJI():void");
    }

    @Override // X.AbstractC1023460cdB
    public final void refreshList(Object... params) {
        Intrinsics.checkNotNullParameter(params, "params");
        loadMoreList(params);
    }

    @Override // X.C0G80
    public final boolean checkParams(Object... params) {
        Intrinsics.checkNotNullParameter(params, "params");
        if (params.length != 1 || !(params[0] instanceof Integer)) {
            return false;
        }
        return true;
    }

    @Override // X.AbstractC1023460cdB
    public final void loadMoreList(Object... params) {
        Intrinsics.checkNotNullParameter(params, "params");
        C1008460cEz.LIZIZ().LIZ(this.mHandler, new ACallableS432S0100000_46(this, 7), 0);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v0, types: [T, com.ss.android.ugc.aweme.feed.model.FeedItemList] */
    @Override // X.AbstractC1023460cdB
    public final void setItems(List<Aweme> list) {
        T t2 = this.mData;
        if (t2 == 0) {
            ?? feedItemList = new FeedItemList();
            this.mData = feedItemList;
            feedItemList.setHasMore(1);
            return;
        }
        ((FeedItemList) t2).setItems(list);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r10v1, types: [T, com.ss.android.ugc.aweme.feed.model.FeedItemList, java.lang.Object] */
    @Override // X.C0G80
    public final void handleData(Object obj) {
        ArrayList arrayList;
        ?? data = (FeedItemList) obj;
        Intrinsics.checkNotNullParameter(data, "data");
        int i = this.mListQueryType;
        int i2 = 0;
        if (i != 1) {
            if (i == 4) {
                T t2 = this.mData;
                if (t2 == 0) {
                    this.mData = data;
                    LJIIJJI();
                } else {
                    List<Aweme> items = ((FeedItemList) t2).getItems();
                    if (items != null && !items.isEmpty()) {
                        List<Aweme> items2 = ((FeedItemList) this.mData).getItems();
                        Intrinsics.checkNotNull(items2);
                        List<Aweme> items3 = data.getItems();
                        List<Aweme> items4 = ((FeedItemList) this.mData).getItems();
                        if (items3 != null) {
                            if (items4 != null) {
                                ArrayList arrayList2 = new ArrayList();
                                for (Aweme aweme : items3) {
                                    arrayList2.add(aweme);
                                    Iterator<Aweme> it = items4.iterator();
                                    while (true) {
                                        if (it.hasNext()) {
                                            if (TextUtils.equals(aweme.getAid(), it.next().getAid())) {
                                                arrayList2.remove(aweme);
                                                break;
                                            }
                                        }
                                    }
                                }
                                items3 = arrayList2;
                            }
                        } else {
                            items3 = CollectionsKt__CollectionsKt.emptyList();
                        }
                        items2.addAll(items3);
                    } else {
                        ((FeedItemList) this.mData).setItems(data.getItems());
                        LJIIJJI();
                    }
                    ((FeedItemList) this.mData).setMaxCursor(data.getMaxCursor());
                    ((FeedItemList) this.mData).setHasMore(data.getHasMore() & ((FeedItemList) this.mData).getHasMore());
                }
            }
        } else {
            this.mData = data;
            LJIIJJI();
        }
        FeedItemList feedItemList = (FeedItemList) this.mData;
        if (feedItemList != null) {
            List<Aweme> items5 = feedItemList.getItems();
            if (items5 != null) {
                arrayList = new ArrayList();
                for (Object obj2 : items5) {
                    int i3 = i2 + 1;
                    if (i2 < 0) {
                        CollectionsKt__CollectionsKt.throwIndexOverflow();
                    }
                    Aweme aweme2 = (Aweme) obj2;
                    Aweme awemeLLIIIZ = AwemeService.LJIJI().LLIIIZ(aweme2);
                    StringBuilder sb = StringBuilderCache.get();
                    Intrinsics.checkNotNull(aweme2);
                    sb.append(aweme2.getAid());
                    sb.append("2032");
                    RequestIdService.LJ().LIZJ(i2, StringBuilderCache.release(sb), feedItemList.getRequestId());
                    if (awemeLLIIIZ != null) {
                        arrayList.add(awemeLLIIIZ);
                    }
                    i2 = i3;
                }
            } else {
                arrayList = null;
            }
            feedItemList.setItems(arrayList);
        }
    }

    public C410990FxG(int i, String userId, String secUid, String startId, List list, int i2) {
        i = (i2 & 16) != 0 ? 0 : i;
        int i3 = (i2 & 32) != 0 ? 20 : 0;
        Intrinsics.checkNotNullParameter(userId, "userId");
        Intrinsics.checkNotNullParameter(secUid, "secUid");
        Intrinsics.checkNotNullParameter(startId, "startId");
        this.a = userId;
        this.b = secUid;
        this.c = startId;
        this.d = list;
        this.e = i;
        this.f = i3;
    }
}
