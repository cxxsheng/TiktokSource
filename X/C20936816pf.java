package X;

import com.bytedance.android.livesdk.link.model.IProfitInteractionScoreMessage;
import com.bytedance.android.livesdk.link.model.bridge.IProfitInteractionScoreMessageBridge;
import com.bytedance.tools.kcp.modelx.runtime.FlexModel;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.16pf, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public final class C20936816pf implements InterfaceC21057717Lw {
    public static final /* synthetic */ int LIZJ = 0;
    public Long LIZ;
    public final String LIZIZ = "FeedMultiLinkTimeCacheUnit";

    @Override // X.InterfaceC21057717Lw
    public final String getTag() {
        return this.LIZIZ;
    }

    @Override // X.InterfaceC21057717Lw
    public final String getMessageMethod() {
        C2481609hD.LIZIZ.getClass();
        return C2481609hD.LJIIL.getName();
    }

    @Override // X.InterfaceC21057717Lw
    public final void LIZ(InterfaceC1638720sdX _message) {
        Intrinsics.checkNotNullParameter(_message, "_message");
        if (_message instanceof IProfitInteractionScoreMessageBridge) {
            this.LIZ = Long.valueOf(((IProfitInteractionScoreMessage) ((FlexModel) _message).castTo(IProfitInteractionScoreMessage.class)).getLinkStartTime());
        }
    }
}
