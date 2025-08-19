package X;

import Y.ACallableS118S0200000_23;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.collection.CollectionUtils;
import com.bytedance.common.utility.collection.WeakHandler;
import com.bytedance.crash.Ensure;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.awemeservice.AwemeService;
import com.ss.android.ugc.aweme.awemeservice.RequestIdService;
import com.ss.android.ugc.aweme.awemeservice.api.IRequestIdService;
import com.ss.android.ugc.aweme.common.presenter.InsertParam;
import com.ss.android.ugc.aweme.feed.listener.ReplaceResult;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.FeedItemList;
import com.ss.android.ugc.aweme.feed.model.LogPbBean;
import com.ss.android.ugc.aweme.feed.plato.common.fullfeed.template.FullFeedExtensionsFactory;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.xtab.newtab.common.LiveSubMultiTabExtensionsFactory;
import com.ss.android.ugc.aweme.xtab.singlefeed.AbsLiveTabExtensionsFactory$getMobDataContributor$1;
import com.tt.miniapp.audio.background.BgAudioManagerClient;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.TypeIntrinsics;

/* renamed from: X.0cFR, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C1008740cFR extends AbstractC1023460cdB<Aweme, FeedItemList> implements Cloneable, InterfaceC1972907hM {
    public final FullFeedExtensionsFactory a;
    public boolean b;
    public boolean c;
    public FeedItemList d;
    public FeedItemList e;
    public final List<InterfaceC1008800cFX<FeedItemList, C1008830cFa>> f;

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

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0026  */
    @Override // X.AbstractC1023460cdB
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean isHasMore() {
        /*
            r3 = this;
            T r0 = r3.mData
            if (r0 == 0) goto L26
            kotlin.jvm.internal.Intrinsics.checkNotNull(r0)
            com.ss.android.ugc.aweme.feed.model.FeedItemList r0 = (com.ss.android.ugc.aweme.feed.model.FeedItemList) r0
            boolean r0 = r0.isHasMore()
            if (r0 == 0) goto L26
            r2 = 1
        L10:
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "isHasMore: "
            r1.append(r0)
            r1.append(r2)
            java.lang.String r1 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            java.lang.String r0 = "LiveSubMultiTabFeedFetchModel"
            X.C932530aGW.LIZIZ(r0, r1)
            return r2
        L26:
            r2 = 0
            goto L10
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1008740cFR.isHasMore():boolean");
    }

    @Override // X.C0G80
    public final boolean checkParams(Object... params) {
        Intrinsics.checkNotNullParameter(params, "params");
        if (params.length == 2) {
            return true;
        }
        return false;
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

    public C1008740cFR(LiveSubMultiTabExtensionsFactory extensions) {
        Intrinsics.checkNotNullParameter(extensions, "extensions");
        this.a = extensions;
        extensions.getClass();
        final int pageType = new AbsLiveTabExtensionsFactory$getMobDataContributor$1(extensions).getPageType();
        this.f = CollectionsKt__CollectionsJVMKt.listOf(new InterfaceC1008800cFX<FeedItemList, C1008830cFa>(pageType) { // from class: X.0Fxs
            public final int LIZ;

            {
                this.LIZ = pageType;
            }

            @Override // X.InterfaceC1008800cFX
            public final FeedItemList LIZ(FeedItemList data, C1008830cFa request) {
                String imprId;
                Intrinsics.checkNotNullParameter(data, "data");
                Intrinsics.checkNotNullParameter(request, "request");
                List<Aweme> items = data.getItems();
                if (items != null) {
                    LogPbBean logPb = data.getLogPb();
                    if (logPb == null || (imprId = logPb.getImprId()) == null) {
                        imprId = "";
                    }
                    int i = this.LIZ;
                    if (items.size() != 0) {
                        int size = items.size();
                        for (int i2 = 0; i2 < size; i2++) {
                            Aweme awemeLLIIIZ = items.get(i2);
                            if (awemeLLIIIZ != null) {
                                awemeLLIIIZ.setRequestId(imprId);
                                if ((awemeLLIIIZ.isLive() && !awemeLLIIIZ.isAd()) || awemeLLIIIZ.isShoppingCardAweme() || (awemeLLIIIZ = AwemeService.LJIJI().LLIIIZ(awemeLLIIIZ)) != null) {
                                    IRequestIdService iRequestIdServiceLJ = RequestIdService.LJ();
                                    StringBuilder sb = StringBuilderCache.get();
                                    sb.append(awemeLLIIIZ.getAid());
                                    sb.append(i);
                                    iRequestIdServiceLJ.LIZJ(i2, StringBuilderCache.release(sb), imprId);
                                    items.set(i2, awemeLLIIIZ);
                                }
                            }
                        }
                    }
                }
                return data;
            }
        });
        this.mCount = 6;
    }

    @Override // X.AbstractC1023460cdB
    public final void loadLatestList(Object... params) {
        Intrinsics.checkNotNullParameter(params, "params");
        Object obj = params[1];
        Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type com.ss.android.ugc.aweme.feed.plato.common.fullfeed.template.data.FullFeedReqeust");
        C1008460cEz.LIZIZ().LIZ(this.mHandler, new ACallableS118S0200000_23((C1008830cFa) obj, this, 8), 0);
    }

    @Override // X.AbstractC1023460cdB
    public final void loadMoreList(Object... params) {
        Intrinsics.checkNotNullParameter(params, "params");
        Object obj = params[1];
        Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type com.ss.android.ugc.aweme.feed.plato.common.fullfeed.template.data.FullFeedReqeust");
        C1008460cEz.LIZIZ().LIZ(this.mHandler, new ACallableS118S0200000_23((C1008830cFa) obj, this, 8), 0);
    }

    @Override // X.AbstractC1023460cdB, X.C0G80
    public final boolean sendRequest(Object... params) {
        Intrinsics.checkNotNullParameter(params, "params");
        this.c = false;
        if (!checkParams(Arrays.copyOf(params, params.length))) {
            return false;
        }
        Object obj = params[1];
        Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type com.ss.android.ugc.aweme.feed.plato.common.fullfeed.template.data.FullFeedReqeust");
        this.c = ((C1008830cFa) obj).LIZLLL.containsKey("SHOULD_LOCAL_REFRESH");
        return super.sendRequest(Arrays.copyOf(params, params.length));
    }

    public final ArrayList<Aweme> LJIIJJI(ArrayList<Aweme> arrayList) {
        ArrayList arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayList, 10));
        Iterator<Aweme> it = arrayList.iterator();
        while (it.hasNext()) {
            String aid = it.next().getAid();
            if (aid == null) {
                aid = "";
            }
            arrayList2.add(aid);
        }
        HashSet hashSet = new HashSet(arrayList2);
        if (hashSet.size() != arrayList.size()) {
            Ensure.ensureNotReachHere(new Throwable(), "Replace_Error");
            ArrayList<Aweme> arrayList3 = new ArrayList<>();
            Iterator<Aweme> it2 = arrayList.iterator();
            Intrinsics.checkNotNullExpressionValue(it2, "iterator(...)");
            while (it2.hasNext()) {
                Aweme next = it2.next();
                if (TypeIntrinsics.asMutableCollection(hashSet).remove(next.getAid())) {
                    arrayList3.add(next);
                }
            }
            return arrayList3;
        }
        return arrayList;
    }

    @Override // X.AbstractC1023460cdB
    public final void refreshList(Object... params) {
        Intrinsics.checkNotNullParameter(params, "params");
        Object obj = params[1];
        Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type com.ss.android.ugc.aweme.feed.plato.common.fullfeed.template.data.FullFeedReqeust");
        C1008830cFa c1008830cFa = (C1008830cFa) obj;
        if (this.c) {
            FeedItemList feedItemList = this.e;
            if (feedItemList != null) {
                int i = 0;
                for (Object obj2 : this.f) {
                    int i2 = i + 1;
                    if (i < 0) {
                        CollectionsKt__CollectionsKt.throwIndexOverflow();
                    }
                    ((InterfaceC1008800cFX) obj2).LIZ(feedItemList, c1008830cFa);
                    i = i2;
                }
                this.a.LJIIL().LJIILJJIL(feedItemList);
                WeakHandler weakHandler = this.mHandler;
                weakHandler.sendMessage(weakHandler.obtainMessage(0, feedItemList));
                return;
            }
            return;
        }
        C1008460cEz.LIZIZ().LIZ(this.mHandler, new ACallableS118S0200000_23(c1008830cFa, this, 8), 0);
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
    /* JADX WARN: Removed duplicated region for block: B:52:0x00f7  */
    /* JADX WARN: Type inference failed for: r6v1, types: [T, com.ss.android.ugc.aweme.feed.model.FeedItemList, java.lang.Object] */
    @Override // X.C0G80
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void handleData(java.lang.Object r19) throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 994
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1008740cFR.handleData(java.lang.Object):void");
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
            if (items != null) {
                ArrayList<Aweme> arrayList = new ArrayList<>(items);
                if (arrayList.isEmpty()) {
                    interfaceC999670c0o.LIZ(null, "current item list is empty");
                    replaceResult.LIZ = 102;
                    replaceResult.LIZIZ = "current item list is empty";
                    return replaceResult;
                }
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
                    ArrayList<Aweme> arrayListLJIIJJI = LJIIJJI(arrayList);
                    List<Aweme> items2 = getItems();
                    if (items2 != null) {
                        items2.clear();
                    }
                    List<Aweme> items3 = getItems();
                    if (items3 != null) {
                        items3.addAll(arrayListLJIIJJI);
                    }
                    interfaceC999670c0o.onSuccess(arrayListLJIIJJI);
                    replaceResult.LIZLLL = arrayListLJIIJJI;
                    replaceResult.LIZ = 0;
                    replaceResult.LIZIZ = "success";
                    return replaceResult;
                }
                interfaceC999670c0o.LIZ(null, "invalid indexes");
                replaceResult.LIZ = 103;
                replaceResult.LIZIZ = "invalid indexes";
            }
            return replaceResult;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.xt.new10.dat.LiveSubMultiTabFeedFetchModel", "repite", "java/lang/Exception", ProfileManager.VERSION);
            interfaceC999670c0o.LIZ(e, BgAudioManagerClient.API_CALLBACK_EXCEPTION);
            replaceResult.LIZ = 104;
            replaceResult.LIZIZ = BgAudioManagerClient.API_CALLBACK_EXCEPTION;
            replaceResult.LIZJ = e;
            return replaceResult;
        }
    }
}
