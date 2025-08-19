package X;

import Y.ACallableS59S0300000_26;
import android.os.Message;
import android.text.TextUtils;
import com.google.common.util.concurrent.ListenableFuture;
import com.ss.android.ugc.aweme.discover.model.request.SearchSugRequest;
import com.ss.android.ugc.aweme.search.common.bean.ECSearchSugResponse;
import java.util.LinkedList;
import java.util.concurrent.CancellationException;

/* renamed from: X.0gMk, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1167030gMk extends C0G80<ECSearchSugResponse> {
    public final /* synthetic */ C1166170gLM a;

    public C1167030gMk(C1166170gLM c1166170gLM) {
        this.a = c1166170gLM;
    }

    @Override // X.C0G80
    public final boolean checkParams(Object... objArr) {
        SearchSugRequest searchSugRequest;
        if (objArr == null || objArr.length == 0 || (searchSugRequest = (SearchSugRequest) objArr[0]) == null) {
            return false;
        }
        return !TextUtils.isEmpty(searchSugRequest.keyword);
    }

    @Override // X.C0G80
    public final boolean sendRequest(Object... objArr) {
        if (!super.sendRequest(objArr)) {
            return false;
        }
        this.mIsLoading = false;
        C1166170gLM c1166170gLM = this.a;
        c1166170gLM.getClass();
        long j = c1166170gLM.c + 1;
        c1166170gLM.c = j;
        C1167020gMj c1167020gMj = new C1167020gMj();
        c1167020gMj.LIZ = j;
        ((LinkedList) this.a.e).addLast(c1167020gMj);
        C1008460cEz.LIZIZ().LIZ(this.mHandler, new ACallableS59S0300000_26(c1167020gMj, this, objArr, 4), 0);
        return true;
    }

    @Override // X.C0G80, com.bytedance.common.utility.collection.WeakHandler.IHandler
    public final void handleMsg(Message message) {
        Object obj = message.obj;
        if (obj instanceof CancellationException) {
            return;
        }
        if (obj instanceof ECSearchSugResponse) {
            ECSearchSugResponse eCSearchSugResponse = (ECSearchSugResponse) obj;
            C1167020gMj c1167020gMj = eCSearchSugResponse.i;
            if (c1167020gMj == null || c1167020gMj.LIZJ) {
                return;
            }
            while (!this.a.e.isEmpty()) {
                C1167020gMj c1167020gMj2 = (C1167020gMj) ((LinkedList) this.a.e).pollFirst();
                long j = c1167020gMj2.LIZ;
                long j2 = c1167020gMj.LIZ;
                if (j < j2) {
                    c1167020gMj2.LIZJ = true;
                    ListenableFuture<ECSearchSugResponse> listenableFuture = c1167020gMj2.LIZIZ;
                    if (listenableFuture != null) {
                        listenableFuture.cancel(true);
                    }
                } else if (j == j2) {
                    eCSearchSugResponse.i = null;
                } else {
                    return;
                }
            }
            return;
        }
        super.handleMsg(message);
    }
}
