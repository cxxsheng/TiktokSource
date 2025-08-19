package X;

import X.InterfaceC1340780ksz;
import com.ss.android.ugc.aweme.favorites.model.CollectsResponse;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.platform.collect.api.ICollectService;
import com.ss.android.ugc.aweme.profile.IProfileOutService;
import com.ss.android.ugc.aweme.profile.ProfileOutServiceImpl;
import java.util.Set;
import kotlin.Unit;
import kotlin.collections.SetsKt__SetsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0ktE, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public final class C1340930ktE<V extends InterfaceC1340780ksz> implements InterfaceC1340760ksx<C1341050ktQ, V, CollectsResponse> {
    @Override // X.InterfaceC1340760ksx
    public final Set<InterfaceC1340810kt2<C1341050ktQ, V, CollectsResponse>> LIZ() {
        ICollectService.LIZ.getClass();
        C1121320fB1.LIZ().LIZIZ();
        return SetsKt__SetsKt.mutableSetOf(new C1340710kss(), new AbstractC1340820kt3<C1341050ktQ, V, CollectsResponse>() { // from class: X.0kt5
            @Override // X.InterfaceC1340810kt2
            public final void LIZJ(boolean z) {
            }

            @Override // X.InterfaceC1340810kt2
            public final void LIZLLL(boolean z) {
            }

            @Override // X.InterfaceC1340810kt2
            public final void LIZ(Object obj, boolean z) {
                C1341050ktQ c1341050ktQ;
                Aweme aweme;
                InterfaceC1340110kru interfaceC1340110kru;
                String strLJI;
                CollectsResponse response = (CollectsResponse) obj;
                Intrinsics.checkNotNullParameter(response, "response");
                if (z && (c1341050ktQ = (C1341050ktQ) this.b) != null && (aweme = c1341050ktQ.LIZ) != null && (interfaceC1340110kru = this.a) != null && (strLJI = interfaceC1340110kru.LJI()) != null) {
                    IProfileOutService iProfileOutServiceLIZ = ProfileOutServiceImpl.LIZ();
                    String aid = aweme.getAid();
                    if (aid == null) {
                        aid = "";
                    }
                    iProfileOutServiceLIZ.LJJJ(1, 2, aweme, aid, strLJI, response.LJJLIIJ(), response.LJJLIIIJLJLI(), this.c, null);
                }
            }
        });
    }

    public C1340930ktE(Function1<? super C1340940ktF, Unit> paramsBuilder) {
        Intrinsics.checkNotNullParameter(paramsBuilder, "paramsBuilder");
        paramsBuilder.invoke(new C1340940ktF());
    }
}
