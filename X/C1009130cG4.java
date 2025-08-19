package X;

import android.os.SystemClock;
import com.ss.android.ugc.aweme.feed.model.FeedItemList;
import com.ss.android.ugc.aweme.feed.model.LogPbBean;
import java.util.Arrays;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;

/* renamed from: X.0cG4, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C1009130cG4 extends C1004270c8E implements InterfaceC19249710Cm {
    public long h;
    public final C19250010Cp i;
    public boolean j;

    @Override // X.InterfaceC19249710Cm
    public final long getBeginTime() {
        return this.h;
    }

    @Override // X.InterfaceC19249710Cm
    public final boolean getHasOpen() {
        return this.j;
    }

    @Override // X.InterfaceC19249710Cm
    public final C19250010Cp getPerformanceMonitor() {
        return this.i;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v0, types: [X.0G80] */
    @Override // X.C1004270c8E, com.ss.android.ugc.aweme.common.presenter.BaseListPresenter, X.C2244551CmQ, X.InterfaceC410620Fwf
    public final void onSuccess() throws JSONException {
        String imprId;
        FeedItemList feedItemList;
        LogPbBean logPb;
        FeedItemList feedItemList2;
        super.onSuccess();
        ?? model = getModel();
        if (model == 0 || (feedItemList2 = (FeedItemList) model.getData()) == null || (imprId = feedItemList2.getRequestId()) == null) {
            C1008750cFS c1008750cFS = (C1008750cFS) getModel();
            if (c1008750cFS != null && (feedItemList = c1008750cFS.c) != null && (logPb = feedItemList.getLogPb()) != null) {
                imprId = logPb.getImprId();
            } else {
                imprId = null;
            }
        }
        onFetchedContent(true, imprId, null, null);
        getPerformanceMonitor().LIZIZ();
    }

    @Override // X.InterfaceC19249710Cm
    public final void setBeginTime(long j) {
        this.h = j;
    }

    @Override // X.InterfaceC19249710Cm
    public final void setHasOpen(boolean z) {
        this.j = true;
    }

    public C1009130cG4(String enterFrom) {
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        this.h = SystemClock.elapsedRealtime();
        this.i = C10DP.LIZ(enterFrom);
    }

    @Override // X.C1004270c8E, com.ss.android.ugc.aweme.common.presenter.BaseListPresenter, X.C2244551CmQ, X.InterfaceC410620Fwf
    public final void onFailed(Exception exc) throws JSONException {
        String message;
        super.onFailed(exc);
        if (exc != null) {
            message = exc.getMessage();
        } else {
            message = null;
        }
        C19249610Cl.LIZ(this, false, null, message, -2);
        getPerformanceMonitor().LIZIZ();
    }

    @Override // X.C1004270c8E, X.C2244551CmQ
    public final boolean sendRequest(Object... params) {
        Intrinsics.checkNotNullParameter(params, "params");
        setBeginTime(SystemClock.elapsedRealtime());
        return super.sendRequest(Arrays.copyOf(params, params.length));
    }

    @Override // X.InterfaceC19249710Cm
    public final void onFetchedContent(boolean z, String str, String str2, Integer num) {
        C19249610Cl.LIZ(this, true, str, str2, num);
    }
}
