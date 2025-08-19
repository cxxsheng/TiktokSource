package X;

import Y.ACallableS118S0200000_23;
import androidx.fragment.app.Fragment;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.collection.CollectionUtils;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.common.presenter.InsertParam;
import com.ss.android.ugc.aweme.feed.listener.ReplaceResult;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.FeedItemList;
import com.ss.android.ugc.aweme.feed.plato.common.fullfeed.template.FullFeedExtensionsFactory;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.main.auto_refresh.AutoRefreshType;
import com.tt.miniapp.audio.background.BgAudioManagerClient;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0cFT, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C1008760cFT extends AbstractC1023460cdB<Aweme, FeedItemList> implements Cloneable, InterfaceC1972907hM {
    public final FullFeedExtensionsFactory a;
    public final Fragment b;
    public boolean c;
    public FeedItemList d;
    public final List<InterfaceC1008810cFY<FeedItemList, C1008830cFa>> e;

    public final Object clone() {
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
        C1008460cEz.LIZIZ().LIZ(this.mHandler, new ACallableS118S0200000_23((C1008830cFa) obj, this, 6), 0);
    }

    @Override // X.AbstractC1023460cdB
    public final void loadMoreList(Object... params) {
        Intrinsics.checkNotNullParameter(params, "params");
        Object obj = params[1];
        Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type com.ss.android.ugc.aweme.feed.plato.common.fullfeed.template.data.FullFeedReqeust");
        C1008460cEz.LIZIZ().LIZ(this.mHandler, new ACallableS118S0200000_23((C1008830cFa) obj, this, 6), 0);
    }

    @Override // X.AbstractC1023460cdB
    public final void refreshList(Object... params) {
        Intrinsics.checkNotNullParameter(params, "params");
        Object obj = params[1];
        Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type com.ss.android.ugc.aweme.feed.plato.common.fullfeed.template.data.FullFeedReqeust");
        C1008460cEz.LIZIZ().LIZ(this.mHandler, new ACallableS118S0200000_23((C1008830cFa) obj, this, 6), 0);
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
    /* JADX WARN: Removed duplicated region for block: B:50:0x00db  */
    /* JADX WARN: Type inference failed for: r9v1, types: [T, com.ss.android.ugc.aweme.feed.model.FeedItemList, java.lang.Object] */
    @Override // X.C0G80
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void handleData(java.lang.Object r9) {
        /*
            Method dump skipped, instructions count: 710
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1008760cFT.handleData(java.lang.Object):void");
    }

    public C1008760cFT(FullFeedExtensionsFactory extensions, Fragment fragment) {
        Intrinsics.checkNotNullParameter(extensions, "extensions");
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        this.a = extensions;
        this.b = fragment;
        this.e = CollectionsKt__CollectionsJVMKt.listOf(new C411380Fxt(extensions.LJIJI().getPageType()));
        this.mCount = 6;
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

    @Override // X.InterfaceC1972907hM
    public final ReplaceResult replaceItems(List<? extends Aweme> newItemList, int i, int i2, InterfaceC999670c0o interfaceC999670c0o) {
        Intrinsics.checkNotNullParameter(newItemList, "newItemList");
        ReplaceResult replaceResult = new ReplaceResult();
        try {
            if (newItemList.isEmpty()) {
                interfaceC999670c0o.LIZ(null, "empty list");
                replaceResult.LIZ = 101;
                replaceResult.LIZIZ = "empty list";
                return replaceResult;
            }
            List<Aweme> items = getItems();
            Intrinsics.checkNotNull(items);
            ArrayList arrayList = new ArrayList(items);
            if (arrayList.isEmpty()) {
                interfaceC999670c0o.LIZ(null, "current item list is empty");
                replaceResult.LIZ = 102;
                replaceResult.LIZIZ = "current item list is empty";
                return replaceResult;
            }
            arrayList.size();
            if (i >= 0 && i < arrayList.size() && i2 >= 0 && i2 < arrayList.size() && i <= i2) {
                int size = arrayList.size();
                while (arrayList.size() > size - ((i2 - i) + 1)) {
                    arrayList.remove(i);
                }
                int i3 = 0;
                for (Object obj : newItemList) {
                    int i4 = i3 + 1;
                    if (i3 < 0) {
                        CollectionsKt__CollectionsKt.throwIndexOverflow();
                    }
                    arrayList.add(i3 + i, (Aweme) obj);
                    i3 = i4;
                }
                List<Aweme> items2 = getItems();
                Intrinsics.checkNotNull(items2);
                items2.clear();
                try {
                    arrayList.size();
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.s.a.u.aw.f.pla21.pla33", "repite", "java/lang/Throwable", ProfileManager.VERSION);
                }
                ReplaceResult replaceResultLIZLLL = C1675550taw.LIZ.LIZLLL("homepage_playlet_stream", arrayList, newItemList, i, i2, this.b);
                List<Aweme> items3 = getItems();
                Intrinsics.checkNotNull(items3);
                items3.addAll(arrayList);
                interfaceC999670c0o.onSuccess(arrayList);
                replaceResult.LIZLLL = arrayList;
                replaceResult.LIZ = 0;
                replaceResult.LIZIZ = "success";
                if (replaceResultLIZLLL != null && replaceResultLIZLLL.LIZ == 1) {
                    replaceResult.LIZ = replaceResultLIZLLL.LIZ;
                    replaceResult.LIZIZ = replaceResultLIZLLL.LIZIZ;
                }
                return replaceResult;
            }
            interfaceC999670c0o.LIZ(null, "invalid indexes");
            replaceResult.LIZ = 103;
            replaceResult.LIZIZ = "invalid indexes";
            return replaceResult;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.f.pla21.pla33", "repite", "java/lang/Exception", ProfileManager.VERSION);
            interfaceC999670c0o.LIZ(e, BgAudioManagerClient.API_CALLBACK_EXCEPTION);
            replaceResult.LIZ = 104;
            replaceResult.LIZIZ = BgAudioManagerClient.API_CALLBACK_EXCEPTION;
            replaceResult.LIZJ = e;
            return replaceResult;
        }
    }
}
