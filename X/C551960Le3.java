package X;

import com.ss.android.ugc.aweme.c2page.common.flow.C2FeedAbsFlow;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.viewmodel.FlowAwemeSet;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Le3, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C551960Le3 implements InterfaceC552180LeP<InterfaceC551120Lch, Object, FlowAwemeSet> {
    public final /* synthetic */ Function1<List<Aweme>, Unit> a;

    /* JADX WARN: Multi-variable type inference failed */
    public C551960Le3(Function1<? super List<Aweme>, Unit> function1) {
        this.a = function1;
    }

    @Override // X.InterfaceC552180LeP
    public final void onRequestFailed(Throwable throwable) {
        Intrinsics.checkNotNullParameter(throwable, "throwable");
    }

    @Override // X.InterfaceC552180LeP
    public final void beforeRequest(C2FeedAbsFlow<InterfaceC551120Lch, Object, FlowAwemeSet> c2FeedAbsFlow, InterfaceC551120Lch interfaceC551120Lch) {
        C551130Lci.LIZIZ(c2FeedAbsFlow, interfaceC551120Lch);
    }

    @Override // X.InterfaceC552180LeP
    public final void afterLoadMoreSuccess(C2FeedAbsFlow<InterfaceC551120Lch, Object, FlowAwemeSet> flow, List<Aweme> list) {
        Intrinsics.checkNotNullParameter(flow, "flow");
    }

    @Override // X.InterfaceC552180LeP
    public final void afterRefreshSuccess(C2FeedAbsFlow<InterfaceC551120Lch, Object, FlowAwemeSet> flow, List<Aweme> list) {
        Intrinsics.checkNotNullParameter(flow, "flow");
    }

    @Override // X.InterfaceC552180LeP
    public final void beforeRefreshSuccess(C2FeedAbsFlow<InterfaceC551120Lch, Object, FlowAwemeSet> flow, List<Aweme> list) {
        Intrinsics.checkNotNullParameter(flow, "flow");
    }

    @Override // X.InterfaceC552180LeP
    public final void beforeLoadMoreSuccess(C2FeedAbsFlow<InterfaceC551120Lch, Object, FlowAwemeSet> flow, List<Aweme> list) {
        Intrinsics.checkNotNullParameter(flow, "flow");
        this.a.invoke(list);
    }

    @Override // X.InterfaceC552180LeP
    public final void afterRequest(InterfaceC551120Lch interfaceC551120Lch, C2FeedAbsFlow<InterfaceC551120Lch, Object, FlowAwemeSet> c2FeedAbsFlow, Object obj) {
        C551130Lci.LIZ(c2FeedAbsFlow, interfaceC551120Lch);
    }

    @Override // X.InterfaceC552180LeP
    public final void processNewResponse(Object obj, C2FeedAbsFlow<InterfaceC551120Lch, Object, FlowAwemeSet> c2FeedAbsFlow, InterfaceC551120Lch interfaceC551120Lch) {
        C551130Lci.LIZJ(c2FeedAbsFlow, interfaceC551120Lch);
    }
}
