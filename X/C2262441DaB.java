package X;

import Y.ACallableS131S0200000_38;
import android.os.Message;
import android.text.TextUtils;
import com.bytedance.common.utility.collection.CollectionUtils;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.FeedItemList;
import com.ss.android.ugc.aweme.feed.model.StoryGroupStruct;
import com.ss.android.ugc.aweme.profile.panda.utils.PandaLog;
import com.ss.android.ugc.aweme.profile.tab.api.PostAwemeRepo;
import com.ss.android.ugc.aweme.profile.tab.model.AbsPostAwemeModel;
import com.xiaomi.mipush.sdk.Constants;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;

/* renamed from: X.1DaB, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes44.dex */
public final class C2262441DaB extends AbsPostAwemeModel {
    public static final /* synthetic */ int l = 0;
    public final boolean d;
    public final String e;
    public final String f;
    public int g;
    public int h;
    public int i;
    public final String j = "CollectAwemeModel";
    public final CoroutineScope k;

    @Override // com.ss.android.ugc.aweme.profile.tab.model.AbsPostAwemeModel
    public final int LJJ() {
        return this.h;
    }

    @Override // com.ss.android.ugc.aweme.profile.tab.model.AbsPostAwemeModel
    public final int LJJI() {
        return this.i;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.ss.android.ugc.aweme.profile.tab.model.AbsPostAwemeModel
    public final boolean LJJIJIL() {
        T t2 = this.mData;
        if (t2 != 0 && ((FeedItemList) t2).isHasLocateItem()) {
            return true;
        }
        return false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.ss.android.ugc.aweme.profile.tab.model.AbsPostAwemeModel
    public final boolean LJJIJL() {
        T t2 = this.mData;
        if (t2 != 0 && ((FeedItemList) t2).getHotsoonHasMore() > 0) {
            return true;
        }
        return false;
    }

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

    @Override // com.ss.android.ugc.aweme.profile.tab.model.AbsPostAwemeModel
    public final void LJIILIIL() {
        int i;
        FeedItemList data = getData();
        if (this.d) {
            i = 1000;
        } else {
            i = Constants.ASSEMBLE_PUSH_RETRY_INTERVAL;
        }
        C2262431DaA.LJJJJLL(data, i);
        super.LJIILIIL();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.ss.android.ugc.aweme.profile.tab.model.AbsPostAwemeModel
    public final String LJJIIJ() {
        T t2 = this.mData;
        if (t2 != 0) {
            return String.valueOf(((FeedItemList) t2).getHotSoonText());
        }
        return "";
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final C2262601DaR LJJJJ() {
        long maxCursor;
        T t2;
        if (this.mListQueryType != 1 && (t2 = this.mData) != 0) {
            maxCursor = ((FeedItemList) t2).getMaxCursor();
        } else {
            maxCursor = 0;
        }
        return new C2262601DaR(16, this.e, this.f, maxCursor, 12, (FeedItemList) this.mData, null, 0);
    }

    @Override // X.C0G80
    public final boolean checkParams(Object... params) {
        Intrinsics.checkNotNullParameter(params, "params");
        if (params.length != 1) {
            return false;
        }
        return params[0] instanceof Integer;
    }

    @Override // X.AbstractC1023460cdB
    public final boolean deleteItem(Aweme aweme) {
        return C21629519e6.LIZIZ(getItems(), aweme, this.mNotifyListeners);
    }

    @Override // X.AbstractC1023460cdB
    public final void loadMoreList(Object... params) {
        Intrinsics.checkNotNullParameter(params, "params");
        C1008460cEz.LIZIZ().LIZ(this.mHandler, new ACallableS131S0200000_38(this, LJJJJ(), 5), 0);
    }

    @Override // X.AbstractC1023460cdB
    public final void refreshList(Object... params) {
        Intrinsics.checkNotNullParameter(params, "params");
        C1008460cEz.LIZIZ().LIZ(this.mHandler, new ACallableS131S0200000_38(this, LJJJJ(), 5), 0);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v2, types: [T, com.ss.android.ugc.aweme.feed.model.FeedItemList] */
    @Override // X.AbstractC1023460cdB
    public final void setItems(List<Aweme> list) {
        super.setItems(list);
        T t2 = this.mData;
        if (t2 == 0) {
            ?? feedItemList = new FeedItemList();
            feedItemList.setItems(list);
            this.mData = feedItemList;
            return;
        }
        ((FeedItemList) t2).setItems(list);
    }

    @Override // X.C0G80, com.bytedance.common.utility.collection.WeakHandler.IHandler
    public final void handleMsg(Message message) {
        Object obj;
        if (message != null) {
            obj = message.obj;
        } else {
            obj = null;
        }
        if (obj instanceof Error) {
            AbsPostAwemeModel.LastRequestResult lastRequestResult = AbsPostAwemeModel.LastRequestResult.FAILED;
            Intrinsics.checkNotNullParameter(lastRequestResult, "<set-?>");
            this.c = lastRequestResult;
            resetLoadingStatus(message);
            String str = this.j;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("handleMsg(), 类型不匹配，发生异常，但是API重构使用的kotlin协程，导致异常被catch住，显示网络异常页面，error: ");
            sb.append(message.obj);
            PandaLog.LIZIZ(str, StringBuilderCache.release(sb));
            List<InterfaceC410620Fwf> list = this.mNotifyListeners;
            if (list != null) {
                Iterator<InterfaceC410620Fwf> it = list.iterator();
                while (it.hasNext()) {
                    it.next().onFailed(new Exception("未知异常 CollectAwemeModel 请求收藏列表"));
                }
                return;
            }
            return;
        }
        super.handleMsg(message);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // X.AbstractC1023460cdB, X.C0G80
    public final boolean sendRequest(Object... params) {
        Intrinsics.checkNotNullParameter(params, "params");
        if (!checkParams(Arrays.copyOf(params, params.length))) {
            return false;
        }
        this.mIsLoading = true;
        Object obj = params[0];
        Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type kotlin.Int");
        this.mListQueryType = ((Integer) obj).intValue();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("awememodel sendrequest queryType:");
        sb.append(this.mListQueryType);
        ALog.d("Net_Diag", StringBuilderCache.release(sb));
        int i = this.mListQueryType;
        if (i != 1) {
            if (i == 4) {
                loadMoreList(Arrays.copyOf(params, params.length));
            }
        } else {
            T t2 = this.mData;
            if (t2 != 0) {
                ((FeedItemList) t2).setInvalidItemCount(0);
            }
            refreshList(Arrays.copyOf(params, params.length));
        }
        return true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r10v1, types: [T, com.ss.android.ugc.aweme.feed.model.FeedItemList, java.lang.Object] */
    @Override // X.C0G80
    public final void handleData(Object obj) {
        ?? data = (FeedItemList) obj;
        Intrinsics.checkNotNullParameter(data, "data");
        C1972707hK.LIZ.LJII(data.getLogPb(), data.getRequestId());
        boolean zIsEmpty = CollectionUtils.isEmpty(data.getItems());
        AbsPostAwemeModel.LastRequestResult lastRequestResult = AbsPostAwemeModel.LastRequestResult.SUCCESS;
        Intrinsics.checkNotNullParameter(lastRequestResult, "<set-?>");
        this.c = lastRequestResult;
        if (!zIsEmpty) {
            int size = 0;
            C2262431DaA.LJJJJLI(data, false, 16, 1000);
            int i = this.mListQueryType;
            if (i != 1) {
                if (i == 4) {
                    this.g = data.size();
                    this.h++;
                    T t2 = this.mData;
                    if (t2 != 0) {
                        size = ((FeedItemList) t2).size();
                    }
                    this.i = size;
                    T t3 = this.mData;
                    if (t3 == 0) {
                        this.mData = data;
                    } else {
                        if (CollectionUtils.isEmpty(((FeedItemList) t3).getItems())) {
                            ((FeedItemList) this.mData).setItems(data.getItems());
                        } else {
                            List<Aweme> items = ((FeedItemList) this.mData).getItems();
                            Intrinsics.checkNotNull(items);
                            List<Aweme> items2 = data.getItems();
                            List<Aweme> items3 = ((FeedItemList) this.mData).getItems();
                            if (items2 != null && items3 != null) {
                                ArrayList arrayList = new ArrayList();
                                for (Aweme aweme : items2) {
                                    arrayList.add(aweme);
                                    Iterator<Aweme> it = items3.iterator();
                                    while (true) {
                                        if (it.hasNext()) {
                                            if (TextUtils.equals(aweme.getAid(), it.next().getAid())) {
                                                arrayList.remove(aweme);
                                                break;
                                            }
                                        }
                                    }
                                }
                                items2 = arrayList;
                            }
                            Intrinsics.checkNotNull(items2);
                            items.addAll(items2);
                        }
                        ((FeedItemList) this.mData).setMaxCursor(data.getMaxCursor());
                        ((FeedItemList) this.mData).setHasMore(data.getHasMore() & ((FeedItemList) this.mData).getHasMore());
                    }
                    List<Aweme> items4 = ((FeedItemList) this.mData).getItems();
                    Intrinsics.checkNotNull(items4);
                    int size2 = items4.size();
                    List<Aweme> items5 = data.getItems();
                    Intrinsics.checkNotNull(items5);
                    if (size2 - items5.size() <= 10) {
                        int hasMore = data.getHasMore();
                        long maxCursor = data.getMaxCursor();
                        long minCursor = data.getMinCursor();
                        List<Aweme> items6 = data.getItems();
                        Intrinsics.checkNotNull(items6);
                        C566650M4e.LIZLLL(16, hasMore, items6.size(), maxCursor, minCursor, true);
                    }
                }
            } else {
                this.h = 1;
                this.i = 0;
                this.mData = data;
                int hasMore2 = data.getHasMore();
                long maxCursor2 = data.getMaxCursor();
                long minCursor2 = data.getMinCursor();
                List<Aweme> items7 = data.getItems();
                Intrinsics.checkNotNull(items7);
                C566650M4e.LIZLLL(16, hasMore2, items7.size(), maxCursor2, minCursor2, false);
            }
            T t4 = this.mData;
            if (t4 != 0) {
                ((FeedItemList) t4).setCursor(data.getCursor());
                ((FeedItemList) this.mData).setMaxCursor(data.getCursor());
            }
        } else {
            T t5 = this.mData;
            if (t5 != 0) {
                ((FeedItemList) t5).setHasMore(data.getHasMore());
                ((FeedItemList) this.mData).setMaxCursor(data.getCursor());
                if (this.mListQueryType == 1) {
                    ((FeedItemList) this.mData).setItems(data.getItems());
                }
            } else {
                this.mData = data;
            }
        }
        C410240Fw3.LIZ(((FeedItemList) this.mData).getItems());
    }

    public C2262441DaB(boolean z, String str, String str2) {
        this.d = z;
        this.e = str;
        this.f = str2;
        new PostAwemeRepo();
        this.k = CoroutineScopeKt.MainScope();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0086  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object LJJJJI(java.lang.String r10, java.util.List r11, kotlin.coroutines.Continuation r12) {
        /*
            r9 = this;
            boolean r0 = r12 instanceof com.ss.android.ugc.aweme.profile.tab2.collect_tab.CollectAwemeModel$removeCollectVideos$1
            if (r0 == 0) goto L86
            r8 = r12
            com.ss.android.ugc.aweme.profile.tab2.collect_tab.CollectAwemeModel$removeCollectVideos$1 r8 = (com.ss.android.ugc.aweme.profile.tab2.collect_tab.CollectAwemeModel$removeCollectVideos$1) r8
            int r2 = r8.label
            r1 = -2147483648(0xffffffff80000000, float:-0.0)
            r0 = r2 & r1
            if (r0 == 0) goto L86
            int r2 = r2 - r1
            r8.label = r2
        L12:
            java.lang.Object r6 = r8.result
            java.lang.Object r7 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r0 = r8.label
            r5 = 0
            r3 = 1
            if (r0 == 0) goto L63
            if (r0 != r3) goto L90
            java.lang.Object r4 = r8.L$1
            java.util.Set r4 = (java.util.Set) r4
            java.lang.Object r1 = r8.L$0
            X.0G80 r1 = (X.C0G80) r1
            kotlin.ResultKt.throwOnFailure(r6)
        L2b:
            X.084A r6 = (X.C084A) r6
            int r0 = r6.LIZ()
            if (r0 != 0) goto L8f
            T r3 = r1.mData
            com.ss.android.ugc.aweme.feed.model.FeedItemList r3 = (com.ss.android.ugc.aweme.feed.model.FeedItemList) r3
            java.util.List r0 = r3.getItems()
            if (r0 == 0) goto L8c
            java.util.ArrayList r5 = new java.util.ArrayList
            r5.<init>()
            java.util.Iterator r2 = r0.iterator()
        L46:
            boolean r0 = r2.hasNext()
            if (r0 == 0) goto L8c
            java.lang.Object r1 = r2.next()
            r0 = r1
            com.ss.android.ugc.aweme.feed.model.Aweme r0 = (com.ss.android.ugc.aweme.feed.model.Aweme) r0
            java.lang.String r0 = r0.getAid()
            boolean r0 = kotlin.collections.CollectionsKt.contains(r4, r0)
            r0 = r0 ^ 1
            if (r0 == 0) goto L46
            r5.add(r1)
            goto L46
        L63:
            kotlin.ResultKt.throwOnFailure(r6)
            java.lang.String r2 = X.C414301cY.LIZIZ(r11)
            java.util.Set r4 = kotlin.collections.CollectionsKt.toSet(r11)
            kotlinx.coroutines.CoroutineDispatcher r1 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO()
            com.ss.android.ugc.aweme.profile.tab2.collect_tab.CollectAwemeModel$removeCollectVideos$response$1 r0 = new com.ss.android.ugc.aweme.profile.tab2.collect_tab.CollectAwemeModel$removeCollectVideos$response$1
            r0.<init>(r2, r10, r5)
            r8.L$0 = r9
            r8.L$1 = r4
            r8.label = r3
            java.lang.Object r6 = kotlinx.coroutines.BuildersKt.withContext(r1, r0, r8)
            if (r6 != r7) goto L84
            return r7
        L84:
            r1 = r9
            goto L2b
        L86:
            com.ss.android.ugc.aweme.profile.tab2.collect_tab.CollectAwemeModel$removeCollectVideos$1 r8 = new com.ss.android.ugc.aweme.profile.tab2.collect_tab.CollectAwemeModel$removeCollectVideos$1
            r8.<init>(r9, r12)
            goto L12
        L8c:
            r3.setItems(r5)
        L8f:
            return r6
        L90:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r1.<init>(r0)
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C2262441DaB.LJJJJI(java.lang.String, java.util.List, kotlin.coroutines.Continuation):java.lang.Object");
    }

    @Override // com.ss.android.ugc.aweme.profile.tab.model.AbsPostAwemeModel
    public final boolean LJIJJ(Aweme aweme, Aweme aweme2, String str) {
        if (getItems() == null) {
            return false;
        }
        List<Aweme> items = getItems();
        Intrinsics.checkNotNull(items);
        if (items.isEmpty() || aweme == null) {
            return false;
        }
        List<Aweme> items2 = getItems();
        Intrinsics.checkNotNull(items2);
        int size = items2.size();
        for (int i = 0; i < size; i++) {
            List<Aweme> items3 = getItems();
            Intrinsics.checkNotNull(items3);
            Aweme aweme3 = items3.get(i);
            Intrinsics.checkNotNull(aweme3);
            if (TextUtils.equals(aweme3.getAid(), aweme.getAid())) {
                break;
            }
            if (TextUtils.equals(aweme3.getAid(), str) || C1659540tB7.LIZJ(aweme3, aweme)) {
                String aid = aweme3.getAid();
                List<Aweme> items4 = getItems();
                Intrinsics.checkNotNull(items4);
                int size2 = items4.size();
                for (int i2 = 0; i2 < size2; i2++) {
                    List<Aweme> items5 = getItems();
                    Intrinsics.checkNotNull(items5);
                    Aweme aweme4 = items5.get(i2);
                    Intrinsics.checkNotNull(aweme4);
                    if (TextUtils.equals(aweme4.getAid(), aid) || C1659540tB7.LIZJ(aweme4, aweme)) {
                        if (aweme4.getStoryGroup() != null) {
                            StoryGroupStruct storyGroup = aweme4.getStoryGroup();
                            Intrinsics.checkNotNull(storyGroup);
                            if (storyGroup.getTotal() >= 2) {
                                StringBuilder sb = StringBuilderCache.get();
                                sb.append(" wrappedAwemeId: ");
                                sb.append(aweme4.getAid());
                                sb.append(" total: ");
                                StoryGroupStruct storyGroup2 = aweme4.getStoryGroup();
                                Intrinsics.checkNotNull(storyGroup2);
                                sb.append(storyGroup2.getTotal());
                                sb.append(" deleteItem: ");
                                sb.append(aweme.getAid());
                                StringBuilderCache.release(sb);
                                C1659540tB7.LIZIZ(aweme4, aweme, aweme2);
                                for (InterfaceC410620Fwf interfaceC410620Fwf : this.mNotifyListeners) {
                                    if (interfaceC410620Fwf != null && (interfaceC410620Fwf instanceof InterfaceC1023640cdT)) {
                                        ((InterfaceC1023640cdT) interfaceC410620Fwf).onItemChanged(i2);
                                    }
                                }
                                return true;
                            }
                        }
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append(" wrappedAwemeId ");
                        sb2.append(aweme4.getAid());
                        sb2.append(" deleteItem: ");
                        sb2.append(aweme.getAid());
                        StringBuilderCache.release(sb2);
                        C21629519e6.LIZIZ(getItems(), aweme4, this.mNotifyListeners);
                        return true;
                    }
                }
                return false;
            }
        }
        return C21629519e6.LIZIZ(getItems(), aweme, this.mNotifyListeners);
    }
}
