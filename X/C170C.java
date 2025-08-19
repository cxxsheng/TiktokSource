package X;

import com.bytedance.android.live.revlink.link.core.service.AnchorUILayoutManager;
import com.bytedance.android.live.revlink.link.domain.streammix.GridWindowType;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.170C, reason: invalid class name */
/* loaded from: classes39.dex */
public final class C170C implements InterfaceC20900416jn {
    public final InterfaceC20900716jq a;
    public final AnchorUILayoutManager b;
    public final C0P7E c;
    public final Function1<String, Boolean> d;
    public final Function1<String, GridWindowType> e;

    @Override // X.InterfaceC20889516i2, X.InterfaceC20885716hQ
    public final InterfaceC20901616jz getContext() {
        return this.a;
    }

    @Override // X.InterfaceC20873516fS
    public final InterfaceC20901816k1 getLinkInstanceService() {
        return this.a;
    }

    @Override // X.InterfaceC20900416jn, X.InterfaceC20889516i2, X.InterfaceC20885716hQ
    public final InterfaceC20900716jq getContext() {
        return this.a;
    }

    public C170C(C20974716vm context, AnchorUILayoutManager uiLayoutManager, C0P7E c0p7e, Function1 queryIsLiveTypeAudio, Function1 queryWindowType) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(uiLayoutManager, "uiLayoutManager");
        Intrinsics.checkNotNullParameter(queryIsLiveTypeAudio, "queryIsLiveTypeAudio");
        Intrinsics.checkNotNullParameter(queryWindowType, "queryWindowType");
        this.a = context;
        this.b = uiLayoutManager;
        this.c = c0p7e;
        this.d = queryIsLiveTypeAudio;
        this.e = queryWindowType;
    }
}
