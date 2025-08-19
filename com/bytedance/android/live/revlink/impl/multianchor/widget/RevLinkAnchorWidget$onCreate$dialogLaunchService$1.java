package com.bytedance.android.live.revlink.impl.multianchor.widget;

import X.C20981016wn;
import X.C20995116z4;
import com.bytedance.android.live.revlink.link.core.service.AnchorUILayoutManager;
import com.bytedance.android.live.revlink.link.streaminteract.RevLinkStreamInteractScope;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* loaded from: classes39.dex */
public /* synthetic */ class RevLinkAnchorWidget$onCreate$dialogLaunchService$1 extends FunctionReferenceImpl implements Function0<AnchorUILayoutManager> {
    public RevLinkAnchorWidget$onCreate$dialogLaunchService$1(Object obj) {
        super(0, obj, RevLinkAnchorWidget.class, "getUILayoutManager", "getUILayoutManager()Lcom/bytedance/android/live/revlink/link/core/service/AnchorUILayoutManager;", 0);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // kotlin.jvm.functions.Function0
    public final AnchorUILayoutManager invoke() {
        RevLinkStreamInteractScope revLinkStreamInteractScope;
        C20995116z4 c20995116z4 = ((RevLinkAnchorWidget) this.receiver).j;
        if (c20995116z4 != null && (revLinkStreamInteractScope = c20995116z4.LJIJ) != null) {
            return C20981016wn.LIZ(revLinkStreamInteractScope);
        }
        return null;
    }
}
