package X;

import Y.ACallableS59S0300000_26;
import android.os.Message;
import android.text.TextUtils;
import com.bytedance.ies.abmock.ABManager;
import com.google.common.util.concurrent.ListenableFuture;
import com.ss.android.ugc.aweme.discover.model.SearchSugResponse;
import com.ss.android.ugc.aweme.discover.model.request.SearchSugRequest;
import com.ss.android.ugc.aweme.search.model.SearchEnterParam;
import java.util.LinkedList;
import java.util.concurrent.CancellationException;

/* renamed from: X.0gMl, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1167040gMl extends C0G80<SearchSugResponse> {
    public final /* synthetic */ C1165870gKs a;

    public C1167040gMl(C1165870gKs c1165870gKs) {
        this.a = c1165870gKs;
    }

    @Override // X.C0G80
    public final boolean sendRequest(Object... objArr) {
        if (!super.sendRequest(objArr)) {
            return false;
        }
        this.mIsLoading = false;
        C1165870gKs c1165870gKs = this.a;
        c1165870gKs.getClass();
        long j = c1165870gKs.d + 1;
        c1165870gKs.d = j;
        C1166410gLk c1166410gLk = new C1166410gLk();
        c1166410gLk.LIZ = j;
        ((LinkedList) this.a.f).addLast(c1166410gLk);
        C1008460cEz.LIZIZ().LIZ(this.mHandler, new ACallableS59S0300000_26(this, objArr, c1166410gLk, 1), 0);
        return true;
    }

    @Override // X.C0G80
    public final boolean checkParams(Object... objArr) {
        SearchSugRequest searchSugRequest;
        C1165870gKs c1165870gKs = this.a;
        SearchEnterParam searchEnterParam = c1165870gKs.c;
        if ((searchEnterParam != null && ((TextUtils.equals(searchEnterParam.getEnterSearchFrom(), "search_order_center") || TextUtils.equals(c1165870gKs.c.getEnterSearchFrom(), "search_good_things") || TextUtils.equals(c1165870gKs.c.getSearchStyle(), "commodity_center")) && !ABManager.getInstance().getBooleanValue(true, "should_show_sug", 31744, true))) || objArr == null || objArr.length == 0 || (searchSugRequest = (SearchSugRequest) objArr[0]) == null) {
            return false;
        }
        return !TextUtils.isEmpty(searchSugRequest.keyword);
    }

    @Override // X.C0G80, com.bytedance.common.utility.collection.WeakHandler.IHandler
    public final void handleMsg(Message message) {
        Object obj = message.obj;
        if (obj instanceof CancellationException) {
            return;
        }
        if (obj instanceof SearchSugResponse) {
            SearchSugResponse searchSugResponse = (SearchSugResponse) obj;
            C1166410gLk c1166410gLk = searchSugResponse.b;
            if (c1166410gLk == null || c1166410gLk.LIZJ) {
                return;
            }
            while (!this.a.f.isEmpty()) {
                C1166410gLk c1166410gLk2 = (C1166410gLk) ((LinkedList) this.a.f).pollFirst();
                long j = c1166410gLk2.LIZ;
                long j2 = c1166410gLk.LIZ;
                if (j < j2) {
                    c1166410gLk2.LIZJ = true;
                    ListenableFuture<SearchSugResponse> listenableFuture = c1166410gLk2.LIZIZ;
                    if (listenableFuture != null) {
                        listenableFuture.cancel(true);
                    }
                } else if (j == j2) {
                    searchSugResponse.b = null;
                } else {
                    return;
                }
            }
            return;
        }
        super.handleMsg(message);
    }
}
