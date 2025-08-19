package X;

import Y.ACallableS114S0200000_19;
import bolts.Task;
import com.ss.android.ugc.aweme.c2feed.exp.C2ChunkPreloadCoverOpt;
import com.ss.android.ugc.aweme.c2feed.exp.C2ChunkRequestExp;
import com.ss.android.ugc.aweme.c2feed.exp.C2PreloadConfigExp;
import com.ss.android.ugc.aweme.c2feed.helper.DataUtils;
import com.ss.android.ugc.aweme.c2page.common.flow.C2FeedAbsFlow;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.FeedItemList;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1BH9, reason: invalid class name */
/* loaded from: classes42.dex */
public final class C1BH9 implements InterfaceC552180LeP<C1BH6, FeedItemList, C407720Frz> {
    @Override // X.InterfaceC552180LeP
    public final void onRequestFailed(Throwable throwable) {
        Intrinsics.checkNotNullParameter(throwable, "throwable");
    }

    public static void LIZ(List list) {
        if (list != null) {
            int i = 0;
            for (Object obj : list) {
                int i2 = i + 1;
                if (i < 0) {
                    CollectionsKt__CollectionsKt.throwIndexOverflow();
                }
                DataUtils.LJFF((Aweme) obj);
                i = i2;
            }
        }
    }

    @Override // X.InterfaceC552180LeP
    public final void beforeRequest(C2FeedAbsFlow c2FeedAbsFlow, InterfaceC551120Lch interfaceC551120Lch) {
        C551130Lci.LIZIZ(c2FeedAbsFlow, interfaceC551120Lch);
    }

    @Override // X.InterfaceC552180LeP
    public final void beforeLoadMoreSuccess(C2FeedAbsFlow<C1BH6, FeedItemList, C407720Frz> flow, List<Aweme> list) {
        Intrinsics.checkNotNullParameter(flow, "flow");
    }

    @Override // X.InterfaceC552180LeP
    public final void beforeRefreshSuccess(C2FeedAbsFlow<C1BH6, FeedItemList, C407720Frz> flow, List<Aweme> list) {
        Intrinsics.checkNotNullParameter(flow, "flow");
    }

    @Override // X.InterfaceC552180LeP
    public final void afterLoadMoreSuccess(C2FeedAbsFlow<C1BH6, FeedItemList, C407720Frz> flow, List<Aweme> list) {
        Intrinsics.checkNotNullParameter(flow, "flow");
        LIZIZ(list, true);
    }

    @Override // X.InterfaceC552180LeP
    public final void afterRefreshSuccess(C2FeedAbsFlow<C1BH6, FeedItemList, C407720Frz> flow, List<Aweme> list) {
        Intrinsics.checkNotNullParameter(flow, "flow");
        LIZIZ(list, false);
    }

    public final void LIZIZ(List<? extends Aweme> list, boolean z) {
        C2PreloadConfigExp.LIZJ.getClass();
        if (((Boolean) C2PreloadConfigExp.LJIILJJIL.getValue()).booleanValue()) {
            return;
        }
        if (z && ((Boolean) C2ChunkPreloadCoverOpt.LIZ.getValue()).booleanValue() && ((Boolean) C2ChunkRequestExp.LIZIZ.getValue()).booleanValue()) {
            return;
        }
        if (((Boolean) C2PreloadConfigExp.LJIILIIL.getValue()).booleanValue()) {
            Task.callInBackground(new ACallableS114S0200000_19(list, this, 11));
        } else {
            LIZ(list);
        }
    }

    @Override // X.InterfaceC552180LeP
    public final void afterRequest(InterfaceC551120Lch interfaceC551120Lch, C2FeedAbsFlow c2FeedAbsFlow, FeedItemList feedItemList) {
        C551130Lci.LIZ(c2FeedAbsFlow, interfaceC551120Lch);
    }

    @Override // X.InterfaceC552180LeP
    public final void processNewResponse(FeedItemList feedItemList, C2FeedAbsFlow c2FeedAbsFlow, InterfaceC551120Lch interfaceC551120Lch) {
        C551130Lci.LIZJ(c2FeedAbsFlow, interfaceC551120Lch);
    }
}
