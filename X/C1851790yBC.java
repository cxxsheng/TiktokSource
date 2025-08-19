package X;

import com.ss.android.ugc.aweme.im.sdk.relations.adapter.TopRecommendOnlineUserListAdapter;
import com.ss.android.ugc.aweme.im.sdk.relations.core.onlinelist.model.RecommendFriendsInfo;
import com.ss.android.ugc.aweme.vh.UpdateStateFrom;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0yBC, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public class C1851790yBC extends AbstractC1851610yAu<C1852040yBb> {
    @Override // X.AbstractC1852350yC6
    /* renamed from: LJLI, reason: merged with bridge method [inline-methods] */
    public C1852040yBb LJJZ(C0BII c0bii) {
        return new C1852040yBb(c0bii);
    }

    @Override // X.AbstractC1852350yC6
    public boolean LJJLL(C0BII c0bii) {
        C1852870yCw c1852870yCw;
        Object obj = null;
        if ((c0bii instanceof C1852870yCw) && (c1852870yCw = (C1852870yCw) c0bii) != null) {
            obj = c1852870yCw.LIZJ;
        }
        if ((obj instanceof RecommendFriendsInfo) && obj != null) {
            return true;
        }
        return false;
    }

    @Override // com.ss.android.ugc.aweme.im.service.vh.component.SkylightVHComponent
    /* renamed from: LJL, reason: merged with bridge method [inline-methods] */
    public final void LJJZZIII(C1852040yBb state, UpdateStateFrom from) {
        TopRecommendOnlineUserListAdapter topRecommendOnlineUserListAdapterLLJJJJLIIL;
        InterfaceC1850850y9g interfaceC1850850y9g;
        Intrinsics.checkNotNullParameter(state, "state");
        Intrinsics.checkNotNullParameter(from, "from");
        super.LJJZZIII(state, from);
        TopRecommendOnlineUserListAdapter topRecommendOnlineUserListAdapter = null;
        if (this.LJIIIIZZ) {
            InterfaceC1852320yC3 interfaceC1852320yC3 = this.LJI;
            if (interfaceC1852320yC3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("outerProvider");
                interfaceC1852320yC3 = null;
            }
            if ((interfaceC1852320yC3 instanceof InterfaceC1850850y9g) && (interfaceC1850850y9g = (InterfaceC1850850y9g) interfaceC1852320yC3) != null) {
                topRecommendOnlineUserListAdapterLLJJJJLIIL = interfaceC1850850y9g.LLJJJJLIIL();
            } else {
                topRecommendOnlineUserListAdapterLLJJJJLIIL = null;
            }
            if (topRecommendOnlineUserListAdapterLLJJJJLIIL instanceof C0B7U) {
                topRecommendOnlineUserListAdapter = topRecommendOnlineUserListAdapterLLJJJJLIIL;
            }
            this.LJIILIIL = topRecommendOnlineUserListAdapter;
            return;
        }
        this.LJIILIIL = null;
    }
}
