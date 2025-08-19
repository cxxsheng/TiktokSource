package X;

import android.content.Context;
import com.ss.android.ugc.aweme.im.sdk.core.ConversationExtKt;
import com.ss.android.ugc.aweme.rips.InjectionAware;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0vSZ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public final class C1747240vSZ implements InterfaceC1709370uTU {
    public final InterfaceC1728110uxi a;

    @Override // X.InterfaceC1709370uTU
    public final boolean Dx() {
        return true;
    }

    public final InterfaceC1728110uxi LIZ() {
        return this.a;
    }

    @Override // com.ss.android.ugc.aweme.rips.DI
    public final InjectionAware getInjectionAware() {
        return LIZ().LJI();
    }

    public C1747240vSZ(InterfaceC1728110uxi ripsContext) {
        Intrinsics.checkNotNullParameter(ripsContext, "ripsContext");
        this.a = ripsContext;
    }

    @Override // X.InterfaceC1709370uTU
    public final boolean CN(String conversationId) {
        Intrinsics.checkNotNullParameter(conversationId, "conversationId");
        return ConversationExtKt.LJI((Context) ((C2279821E5h) getInjectionAware()).get(Context.class, null), C1723450uqC.LIZ().LJII(conversationId));
    }
}
