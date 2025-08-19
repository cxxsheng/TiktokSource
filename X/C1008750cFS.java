package X;

import Y.ACallableS118S0200000_23;
import com.bytedance.common.utility.collection.CollectionUtils;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.common.presenter.InsertParam;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.FeedItemList;
import com.ss.android.ugc.aweme.feed.plato.common.fullfeed.template.FullFeedExtensionsFactory;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.main.auto_refresh.AutoRefreshType;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0cFS, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public class C1008750cFS extends AbstractC1023460cdB<Aweme, FeedItemList> implements Cloneable {
    public final FullFeedExtensionsFactory a;
    public boolean b;
    public FeedItemList c;
    public final List<InterfaceC1008810cFY<FeedItemList, C1008830cFa>> d;

    public Object clone() {
        return super.clone();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // X.AbstractC1023460cdB
    public final List<Aweme> getItems() {
        T t2 = this.mData;
        if (t2 == 0) {
            return null;
        }
        Intrinsics.checkNotNull(t2);
        return ((FeedItemList) t2).getItems();
    }

    @Override // X.C0G80
    public final boolean needInterceptHandleData() {
        AutoRefreshType type = AutoRefreshType.TAB_NEARBY;
        Intrinsics.checkNotNullParameter(type, "type");
        return false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // X.AbstractC1023460cdB
    public final boolean isHasMore() {
        T t2 = this.mData;
        if (t2 != 0) {
            Intrinsics.checkNotNull(t2);
            if (((FeedItemList) t2).isHasMore()) {
                return true;
            }
            return false;
        }
        return false;
    }

    @Override // X.C0G80
    public final boolean checkParams(Object... params) {
        Intrinsics.checkNotNullParameter(params, "params");
        if (params.length == 2) {
            return true;
        }
        return false;
    }

    @Override // X.AbstractC1023460cdB
    public final void loadLatestList(Object... params) {
        Intrinsics.checkNotNullParameter(params, "params");
        Object obj = params[1];
        Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type com.ss.android.ugc.aweme.feed.plato.common.fullfeed.template.data.FullFeedReqeust");
        C1008460cEz.LIZIZ().LIZ(this.mHandler, new ACallableS118S0200000_23((C1008830cFa) obj, this, 5), 0);
    }

    @Override // X.AbstractC1023460cdB
    public final void loadMoreList(Object... params) {
        Intrinsics.checkNotNullParameter(params, "params");
        Object obj = params[1];
        Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type com.ss.android.ugc.aweme.feed.plato.common.fullfeed.template.data.FullFeedReqeust");
        C1008460cEz.LIZIZ().LIZ(this.mHandler, new ACallableS118S0200000_23((C1008830cFa) obj, this, 5), 0);
    }

    @Override // X.AbstractC1023460cdB
    public final void refreshList(Object... params) {
        Intrinsics.checkNotNullParameter(params, "params");
        Object obj = params[1];
        Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type com.ss.android.ugc.aweme.feed.plato.common.fullfeed.template.data.FullFeedReqeust");
        C1008460cEz.LIZIZ().LIZ(this.mHandler, new ACallableS118S0200000_23((C1008830cFa) obj, this, 5), 0);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // X.AbstractC1023460cdB
    public final void setItems(List<Aweme> items) {
        Intrinsics.checkNotNullParameter(items, "items");
        T t2 = this.mData;
        if (t2 != 0) {
            Intrinsics.checkNotNull(t2);
            ((FeedItemList) t2).setItems(items);
        }
    }

    public C1008750cFS(FullFeedExtensionsFactory extensions) {
        Intrinsics.checkNotNullParameter(extensions, "extensions");
        this.a = extensions;
        this.d = CollectionsKt__CollectionsJVMKt.listOf(new C411380Fxt(extensions.LJIJI().getPageType()));
        this.mCount = 6;
    }

    @Override // X.AbstractC1023460cdB
    public final boolean deleteItem(Aweme aweme) {
        Aweme aweme2 = aweme;
        List<Aweme> items = getItems();
        if (aweme2 != null && aweme2.getAid() != null && items != null && !items.isEmpty()) {
            String aid = aweme2.getAid();
            Iterator<Aweme> it = items.iterator();
            int i = 0;
            while (true) {
                if (it.hasNext()) {
                    Aweme next = it.next();
                    if (next != null && Intrinsics.areEqual(aid, next.getAid())) {
                        it.remove();
                        break;
                    }
                    i++;
                } else {
                    i = -1;
                    break;
                }
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append("delete aweme : ");
            sb.append(aid);
            sb.append(", index is ");
            sb.append(i);
            CrashlyticsWrapper.log(6, "DeleteAweme", StringBuilderCache.release(sb));
            if (i >= 0) {
                if (!CollectionUtils.isEmpty(this.mNotifyListeners)) {
                    for (InterfaceC410620Fwf interfaceC410620Fwf : this.mNotifyListeners) {
                        if (interfaceC410620Fwf instanceof InterfaceC1023640cdT) {
                            ((InterfaceC1023640cdT) interfaceC410620Fwf).onItemDeletedNew(i, aid);
                        }
                    }
                }
            } else {
                return false;
            }
        } else {
            CrashlyticsWrapper.log(6, "DeleteAweme", "aweme is null or items is null, delete failed");
        }
        return true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:52:0x00f5  */
    @Override // X.C0G80
    /* renamed from: LJIIJJI, reason: merged with bridge method [inline-methods] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void handleData(com.ss.android.ugc.aweme.feed.model.FeedItemList r19) throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 969
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1008750cFS.handleData(com.ss.android.ugc.aweme.feed.model.FeedItemList):void");
    }

    @Override // X.AbstractC1023460cdB
    public final boolean insertItemList(List<Aweme> list, int i) {
        if (list == null || list.isEmpty()) {
            return false;
        }
        List items = getItems();
        if (items == null) {
            items = new ArrayList();
        }
        if (i < 0 || i > items.size()) {
            return false;
        }
        items.addAll(i, list);
        if (getItems() == null) {
            setItems(items);
        }
        C21012084x c21012084x = new C21012084x(new InsertParam(list, i, true, list.size()), items);
        List<InterfaceC410620Fwf> list2 = this.mNotifyListeners;
        if (list2 != null && list2.size() != 0) {
            for (InterfaceC410620Fwf interfaceC410620Fwf : this.mNotifyListeners) {
                if ((interfaceC410620Fwf instanceof InterfaceC1023640cdT) && interfaceC410620Fwf != null) {
                    InterfaceC1023640cdT interfaceC1023640cdT = (InterfaceC1023640cdT) interfaceC410620Fwf;
                    if (!interfaceC1023640cdT.onItemInsertedNew(c21012084x)) {
                        interfaceC1023640cdT.onItemInserted(c21012084x.LIZJ, c21012084x.position);
                    }
                }
            }
        }
        return true;
    }
}
