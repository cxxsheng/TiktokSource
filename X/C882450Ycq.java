package X;

import Y.AObjectS159S0100000_21;
import android.os.Message;
import androidx.lifecycle.MutableLiveData;
import com.ss.android.ugc.aweme.discover.commodity.api.v3.ECSearchCommodityResponse;
import com.ss.android.ugc.aweme.discover.model.SearchAggregateCommodity;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Ycq, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes15.dex */
public final class C882450Ycq extends AbstractC1023460cdB<SearchAggregateCommodity, ECSearchCommodityResponse> implements C0LMX {
    public InterfaceC1195610h6q a;
    public InterfaceC882460Ycr b;
    public final AObjectS159S0100000_21 c = new AObjectS159S0100000_21(this, 347);

    @Override // X.C0G80
    public final boolean checkParams(Object... params) {
        Intrinsics.checkNotNullParameter(params, "params");
        return true;
    }

    @Override // X.AbstractC1023460cdB
    public final void refreshList(Object... params) {
        Intrinsics.checkNotNullParameter(params, "params");
    }

    @Override // X.AbstractC1023460cdB
    public final List<SearchAggregateCommodity> getItems() {
        List<SearchAggregateCommodity> items;
        InterfaceC882460Ycr interfaceC882460Ycr = this.b;
        if (interfaceC882460Ycr == null || (items = interfaceC882460Ycr.getItems()) == null) {
            return new ArrayList();
        }
        return items;
    }

    @Override // X.AbstractC1023460cdB
    public final boolean isHasMore() {
        InterfaceC1195610h6q interfaceC1195610h6q = this.a;
        if (interfaceC1195610h6q == null || !interfaceC1195610h6q.isHasMore()) {
            return false;
        }
        return true;
    }

    /* JADX WARN: Removed duplicated region for block: B:35:0x0054 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:40:0x0012 A[SYNTHETIC] */
    @Override // X.C0LMX
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.util.List<com.ss.android.ugc.aweme.feed.model.Aweme> getAwemeList() {
        /*
            r6 = this;
            java.util.List r0 = r6.getItems()
            java.util.ArrayList r5 = new java.util.ArrayList
            r5.<init>()
            java.util.ArrayList r4 = new java.util.ArrayList
            r4.<init>()
            java.util.Iterator r3 = r0.iterator()
        L12:
            boolean r0 = r3.hasNext()
            if (r0 == 0) goto L5e
            java.lang.Object r2 = r3.next()
            com.ss.android.ugc.aweme.discover.model.SearchAggregateCommodity r2 = (com.ss.android.ugc.aweme.discover.model.SearchAggregateCommodity) r2
            if (r2 == 0) goto L12
            java.lang.Integer r0 = r2.getResultType()
            if (r0 == 0) goto L5b
            int r1 = r0.intValue()
            r0 = 99
            if (r1 != r0) goto L5b
            com.ss.android.ugc.aweme.discover.model.SearchCommodityDynamicPatch r0 = r2.getDynamicPatch()
            if (r0 == 0) goto L12
            java.util.List r1 = r0.getAwemeList()
            if (r1 == 0) goto L12
            int r0 = r1.size()
            if (r0 <= 0) goto L58
            r0 = 0
            java.lang.Object r1 = r1.get(r0)
            java.lang.String r0 = "get(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r0)
            boolean r0 = r5.add(r1)
            java.lang.Boolean r0 = java.lang.Boolean.valueOf(r0)
        L52:
            if (r0 == 0) goto L12
            r4.add(r0)
            goto L12
        L58:
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            goto L52
        L5b:
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            goto L52
        L5e:
            java.util.HashSet r4 = new java.util.HashSet
            r4.<init>()
            java.util.ArrayList r3 = new java.util.ArrayList
            r3.<init>()
            java.util.Iterator r2 = r5.iterator()
        L6c:
            boolean r0 = r2.hasNext()
            if (r0 == 0) goto L87
            java.lang.Object r1 = r2.next()
            r0 = r1
            com.ss.android.ugc.aweme.feed.model.Aweme r0 = (com.ss.android.ugc.aweme.feed.model.Aweme) r0
            java.lang.String r0 = r0.getAid()
            boolean r0 = r4.add(r0)
            if (r0 == 0) goto L6c
            r3.add(r1)
            goto L6c
        L87:
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C882450Ycq.getAwemeList():java.util.List");
    }

    @Override // X.C0G80, com.bytedance.common.utility.collection.WeakHandler.IHandler
    public final void handleMsg(Message message) {
        super.handleMsg(message);
        List<InterfaceC410620Fwf> list = this.mNotifyListeners;
        if (list != null) {
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                ((InterfaceC410620Fwf) it.next()).onSuccess();
            }
        }
    }

    @Override // X.AbstractC1023460cdB
    public final void loadMoreList(Object... params) {
        List<SearchAggregateCommodity> items;
        SearchAggregateCommodity searchAggregateCommodity;
        MutableLiveData<C1197710hAE<?>> mutableLiveDataQx;
        MutableLiveData<C1197710hAE<?>> mutableLiveDataQx2;
        Intrinsics.checkNotNullParameter(params, "params");
        InterfaceC1195610h6q interfaceC1195610h6q = this.a;
        if (interfaceC1195610h6q != null && (mutableLiveDataQx2 = interfaceC1195610h6q.qx()) != null) {
            mutableLiveDataQx2.removeObserver(this.c);
        }
        if (isHasMore()) {
            InterfaceC1195610h6q interfaceC1195610h6q2 = this.a;
            if (interfaceC1195610h6q2 != null && (mutableLiveDataQx = interfaceC1195610h6q2.qx()) != null) {
                mutableLiveDataQx.observeForever(this.c);
            }
            InterfaceC882460Ycr interfaceC882460Ycr = this.b;
            String level = null;
            if (interfaceC882460Ycr != null && (items = interfaceC882460Ycr.getItems()) != null && (searchAggregateCommodity = (SearchAggregateCommodity) CollectionsKt___CollectionsKt.lastOrNull((List) items)) != null) {
                level = searchAggregateCommodity.getLevel();
            }
            InterfaceC1195610h6q interfaceC1195610h6q3 = this.a;
            if (interfaceC1195610h6q3 != null) {
                interfaceC1195610h6q3.cj(level);
            }
        }
    }
}
