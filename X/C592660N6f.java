package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.commerce.sdk.mall.categotytab.channel.follow.MallFollowContext;
import com.ss.android.ugc.aweme.commerce.sdk.mall.categotytab.channel.follow.component.MallFollowDataComponent;
import kotlin.collections.ArrayDeque;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0N6f, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C592660N6f implements InterfaceC592740N6n<C348001Gp, C409740FvF> {
    public final /* synthetic */ MallFollowDataComponent LIZ;
    public final /* synthetic */ ArrayDeque<String> LIZIZ;

    @Override // X.InterfaceC592740N6n
    public final void onSuccess(C348001Gp model) {
        Intrinsics.checkNotNullParameter(model, "model");
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // X.InterfaceC592740N6n
    public final void LIZ(C409740FvF error) {
        Intrinsics.checkNotNullParameter(error, "error");
        ((MallFollowContext) this.LIZ.LIZLLL()).LJIILIIL.addAll(this.LIZIZ);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("FollowImpressionAPI error, ");
        sb.append(error.LIZ());
        sb.append('.');
        C02GW.LIZ("MallFollowDataComponent", StringBuilderCache.release(sb));
    }

    public C592660N6f(MallFollowDataComponent mallFollowDataComponent, ArrayDeque<String> arrayDeque) {
        this.LIZ = mallFollowDataComponent;
        this.LIZIZ = arrayDeque;
    }
}
