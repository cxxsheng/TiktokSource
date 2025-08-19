package X;

import Y.ACallableS0S1110200_38;
import com.bytedance.common.utility.collection.CollectionUtils;
import com.bytedance.common.utility.collection.WeakHandler;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.feed.model.LogPbBean;
import com.ss.android.ugc.aweme.socialnotice.bean.BaseNotice;
import com.ss.android.ugc.aweme.socialnotice.bean.NoticeFrom;
import com.ss.android.ugc.aweme.socialnotice.bean.NoticeResponse;
import com.ss.android.ugc.aweme.socialnotice.count.NoticeCountClearManager;
import com.ss.android.ugc.aweme.socialnotice.expriment.NoticeConsistencyModelStatusMonitorExp;
import com.ss.android.ugc.aweme.socialnotice.expriment.NoticeConsistencyUnreadMonitorExp;
import com.ss.android.ugc.aweme.socialnotice.expriment.NoticeCountClearBadCaseOpt;
import com.ss.android.ugc.aweme.socialnotice.monitor.NoticeUnreadConsistencyMonitor;
import com.ss.android.ugc.aweme.socialnotice.utils.NoticeConstantsHelper;
import io.reactivex.Observable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.ALambdaS932S0100000_48;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;

/* renamed from: X.116U, reason: invalid class name */
/* loaded from: classes33.dex */
public final class C116U extends C0G80<NoticeResponse> {
    public final C110O a;
    public final Observable<?> b;
    public final int c;
    public boolean d;
    public long e;
    public long f;
    public boolean g;
    public final List<String> h;
    public boolean i;
    public boolean j;

    @Override // X.C0G80
    public final boolean checkParams(Object... params) {
        Intrinsics.checkNotNullParameter(params, "params");
        return true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r11v1, types: [T, com.ss.android.ugc.aweme.socialnotice.bean.NoticeResponse] */
    @Override // X.C0G80
    public final void handleData(NoticeResponse noticeResponse) throws JSONException {
        Long lValueOf;
        Long lValueOf2;
        Integer numValueOf;
        Boolean boolValueOf;
        int size;
        ArrayList arrayList;
        List<BaseNotice> noticeItems;
        List<BaseNotice> list;
        NoticeResponse noticeResponse2 = noticeResponse;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("handleData: isLoadMore=");
        sb.append(this.d);
        sb.append(", maxTime=");
        String imprId = null;
        if (noticeResponse2 != 0) {
            lValueOf = Long.valueOf(noticeResponse2.maxTime);
        } else {
            lValueOf = null;
        }
        sb.append(lValueOf);
        sb.append(", minTime=");
        if (noticeResponse2 != 0) {
            lValueOf2 = Long.valueOf(noticeResponse2.minTime);
        } else {
            lValueOf2 = null;
        }
        sb.append(lValueOf2);
        sb.append(", size=");
        if (noticeResponse2 != 0 && (list = noticeResponse2.items) != null) {
            numValueOf = Integer.valueOf(list.size());
        } else {
            numValueOf = null;
        }
        sb.append(numValueOf);
        sb.append(", hasMore=");
        if (noticeResponse2 != 0) {
            boolValueOf = Boolean.valueOf(noticeResponse2.isHasMore());
        } else {
            boolValueOf = null;
        }
        sb.append(boolValueOf);
        C19437810uT.LIZ(StringBuilderCache.release(sb));
        C2241281Ch9.LJII(noticeResponse2);
        if (noticeResponse2 == 0) {
            this.mData = null;
            C1321750kOI.LIZ(NoticeConstantsHelper.LJI(), 0, "");
            C2241281Ch9.LIZJ(C116V.LIZ(new ALambdaS932S0100000_48(this, 417)));
            return;
        }
        if (CollectionUtils.isEmpty(noticeResponse2.items)) {
            size = 0;
        } else {
            size = C0G0D.LIZ(noticeResponse2.items).size();
        }
        if (this.d) {
            this.e = noticeResponse2.maxTime;
            this.f = noticeResponse2.minTime;
        } else {
            List<BaseNotice> items = noticeResponse2.getItems();
            if (items != null && !items.isEmpty()) {
                this.e = noticeResponse2.maxTime;
                this.f = noticeResponse2.minTime;
                C2241281Ch9.LIZJ(C116V.LIZ(new ALambdaS932S0100000_48(this, 418)));
                if (NoticeConsistencyUnreadMonitorExp.LIZ()) {
                    NoticeUnreadConsistencyMonitor noticeUnreadConsistencyMonitor = C194880116d.LIZLLL.get(Integer.valueOf((NoticeConstantsHelper.LJI() * 100) + (!this.i ? 1 : 0)));
                    if (noticeUnreadConsistencyMonitor != 0) {
                        noticeUnreadConsistencyMonitor.LIZ(noticeResponse2);
                    }
                }
            }
        }
        if (NoticeConsistencyModelStatusMonitorExp.LIZ() && (noticeItems = noticeResponse2.getNoticeItems()) != null) {
            Iterator<T> it = noticeItems.iterator();
            while (it.hasNext()) {
                ((BaseNotice) it.next()).noticeFrom = NoticeFrom.FROM_NET.getFrom();
            }
        }
        if (NoticeCountClearBadCaseOpt.LIZ()) {
            List<Integer> list2 = NoticeCountClearManager.LIZ;
            NoticeCountClearManager.LJ(Integer.valueOf(NoticeConstantsHelper.LJI()));
        }
        if (!this.d && !this.i) {
            List<BaseNotice> items2 = noticeResponse2.getItems();
            if (items2 != null) {
                arrayList = new ArrayList();
                Iterator<T> it2 = items2.iterator();
                while (it2.hasNext()) {
                    String nid = ((BaseNotice) it2.next()).getNid();
                    if (nid != null) {
                        arrayList.add(nid);
                    }
                }
            } else {
                arrayList = null;
            }
            List listLIZ = C0G0D.LIZ(arrayList);
            int size2 = listLIZ.size();
            int size3 = 0;
            while (true) {
                if (size3 >= size2) {
                    break;
                }
                if (((ArrayList) this.h).contains(listLIZ.get(size3))) {
                    if (size3 == -1) {
                        break;
                    }
                } else {
                    size3++;
                }
            }
            size3 = listLIZ.size();
            this.a.LIZ(size3);
        }
        C110O c110o = this.a;
        c110o.LIZ(c110o.LIZ - noticeResponse2.vcdMergeTotal);
        List listTake = CollectionsKt___CollectionsKt.take(C0G0D.LIZ(noticeResponse2.getItems()), this.a.LIZ);
        Iterator it3 = listTake.iterator();
        while (it3.hasNext()) {
            ((BaseNotice) it3.next()).isUnRead = true;
        }
        C110O c110o2 = this.a;
        c110o2.LIZ(c110o2.LIZ - listTake.size());
        List<BaseNotice> list3 = noticeResponse2.items;
        if (!this.d) {
            ((ArrayList) this.h).clear();
        }
        List<String> list4 = this.h;
        List listLIZ2 = C0G0D.LIZ(list3);
        ArrayList arrayList2 = new ArrayList();
        Iterator it4 = listLIZ2.iterator();
        while (it4.hasNext()) {
            String nid2 = ((BaseNotice) it4.next()).getNid();
            if (nid2 != null) {
                arrayList2.add(nid2);
            }
        }
        ((ArrayList) list4).addAll(arrayList2);
        List<BaseNotice> items3 = noticeResponse2.getItems();
        if (items3 == null || items3.isEmpty()) {
            noticeResponse2.setHasMore(false);
        }
        this.mData = noticeResponse2;
        List<BaseNotice> list5 = noticeResponse2.items;
        if (list5 != null) {
            Iterator<BaseNotice> it5 = list5.iterator();
            while (it5.hasNext()) {
                it5.next().logPbBean = ((NoticeResponse) this.mData).logPbBean;
            }
        }
        List<BaseNotice> list6 = noticeResponse2.items;
        if (list6 == null || list6.isEmpty()) {
            int iLJI = NoticeConstantsHelper.LJI();
            LogPbBean logPbBean = noticeResponse2.logPbBean;
            if (logPbBean != null) {
                imprId = logPbBean.getImprId();
            }
            C1321750kOI.LIZ(iLJI, size, imprId);
            C2241281Ch9.LIZJ(C116V.LIZ(new ALambdaS932S0100000_48(this, 419)));
        }
        if (!this.i) {
            return;
        }
        this.i = false;
    }

    public C116U(C110O unReadHelper, Observable<?> observable) {
        Intrinsics.checkNotNullParameter(unReadHelper, "unReadHelper");
        this.a = unReadHelper;
        this.b = observable;
        this.c = !C205160159n.LIZIZ() ? 1 : 0;
        this.g = true;
        this.h = new ArrayList();
        this.i = true;
    }

    public final void LJIIJJI(long j, long j2, String str) {
        ACallableS0S1110200_38 aCallableS0S1110200_38;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("fetchFans: maxTime=");
        sb.append(j);
        sb.append(", minTime=");
        sb.append(j2);
        sb.append(", topNoticeIds=");
        sb.append(str);
        C19437810uT.LIZ(StringBuilderCache.release(sb));
        this.mIsLoading = true;
        boolean z = this.g;
        this.g = false;
        C1008460cEz c1008460cEzLIZIZ = C1008460cEz.LIZIZ();
        WeakHandler weakHandler = this.mHandler;
        if (this.b != null && !this.j) {
            this.j = true;
            aCallableS0S1110200_38 = new ACallableS0S1110200_38(j, j2, this, str, z, 1);
        } else {
            aCallableS0S1110200_38 = new ACallableS0S1110200_38(j, j2, this, str, z, 0);
        }
        c1008460cEzLIZIZ.LIZ(weakHandler, aCallableS0S1110200_38, 0);
    }
}
