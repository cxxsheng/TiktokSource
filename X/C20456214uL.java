package X;

import Y.ACallableS134S0200000_41;
import Y.AContinuationS56S0201000_41;
import bolts.Task;
import com.bytedance.im.core.client.mi.StrangerQueryType;
import com.bytedance.im.core.model.Conversation;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import com.ss.android.ugc.aweme.im.thread.ImThreadPoolExecutor;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.ExecutorService;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.14uL, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes37.dex */
public final class C20456214uL extends AbstractC20455714uG {
    public final ExecutorService i;
    public final String j;

    @Override // X.AbstractC20455714uG
    public final ExecutorService el1() {
        return this.i;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C20456214uL(ImThreadPoolExecutor singleExecutor) {
        super(StrangerQueryType.GARBAGE, singleExecutor);
        Intrinsics.checkNotNullParameter(singleExecutor, "singleExecutor");
        this.i = singleExecutor;
        this.j = "GarbageStrangerListModel";
    }

    @Override // X.InterfaceC20406414mJ
    public final void onUpdateConversation(Conversation conversation, int i) {
        if (!C1727090uw4.LIZ(conversation)) {
            return;
        }
        C568800MCl.LIZ();
        Task.call(new ACallableS134S0200000_41(this, conversation, 2), this.i).continueWith(new AContinuationS56S0201000_41(this, conversation, i, 1), Task.UI_THREAD_EXECUTOR);
    }

    @Override // X.AbstractC20455714uG
    public final void fl1(List<C1754790vek> sessionList, boolean z) {
        Intrinsics.checkNotNullParameter(sessionList, "sessionList");
        C568800MCl.LIZ();
        this.g = Boolean.valueOf(z);
        String str = this.j;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onLoadMore invoke: ");
        sb.append(((ArrayList) this.f).size());
        sb.append(", ");
        sb.append(sessionList.size());
        IMLog.i(str, StringBuilderCache.release(sb));
        if (z) {
            ((ArrayList) this.f).size();
        }
        ((ArrayList) this.f).addAll(sessionList);
        jl1(this.f);
        dl1().postValue(this.f);
    }

    @Override // X.AbstractC20455714uG
    public final void gl1(List<Conversation> list, List<C1754790vek> sessionList, boolean z) {
        Integer numValueOf;
        Intrinsics.checkNotNullParameter(sessionList, "sessionList");
        String str = this.j;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onRefresh: ");
        sb.append(((ArrayList) this.f).size());
        sb.append(", ");
        if (list != null) {
            numValueOf = Integer.valueOf(list.size());
        } else {
            numValueOf = null;
        }
        sb.append(numValueOf);
        sb.append(", ");
        sb.append(sessionList.size());
        sb.append(", ");
        sb.append(z);
        IMLog.i(str, StringBuilderCache.release(sb));
        C568800MCl.LIZ();
        if (sessionList.isEmpty()) {
            IMLog.i(this.j, "onRefresh sessionList and bottomSet is empty");
        } else {
            ((ArrayList) this.f).clear();
            ((ArrayList) this.f).addAll(sessionList);
            IMLog.i(this.j, "ABTest preload is open :dispatchUpdatesTo()");
        }
        if (z) {
            ((ArrayList) this.f).size();
        }
        jl1(this.f);
        dl1().postValue(this.f);
    }
}
