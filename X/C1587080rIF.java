package X;

import com.bytedance.android.live.base.model.message.IPublicAreaHoverMessage;
import com.bytedance.android.live.base.model.user.IBaseUser;
import com.bytedance.android.livesdk.interactivity.api.entity.PSMessageAction;
import com.bytedance.android.livesdk.interactivity.api.publicscreen.PublicScreenConfig$MessageModelType;
import com.bytedance.android.livesdkapi.message.IPublicAreaCommon;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0rIF, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1587080rIF extends AbstractC1588420rKP {
    public final IPublicAreaHoverMessage LJII;
    public final PublicScreenConfig$MessageModelType LJIIIIZZ;
    public PSMessageAction LJIIIZ;
    public final C1588390rKM LJIIJ;

    @Override // X.AbstractC1588420rKP
    public final IBaseUser LJI() {
        return null;
    }

    @Override // X.AbstractC1588420rKP
    public final PSMessageAction LIZ() {
        return this.LJIIIZ;
    }

    @Override // X.AbstractC1588420rKP
    public final InterfaceC1588820rL3<? extends AbstractC1588420rKP, ? extends AbstractC1589150rLa> LIZIZ() {
        return this.LJIIJ;
    }

    @Override // X.AbstractC1588420rKP
    public final PublicScreenConfig$MessageModelType LJFF() {
        return this.LJIIIIZZ;
    }

    @Override // X.AbstractC1588420rKP
    public final IPublicAreaCommon LIZJ() {
        return this.LJII.getOrInitPublicAreaCommon();
    }

    public C1587080rIF(IPublicAreaHoverMessage msg) {
        Intrinsics.checkNotNullParameter(msg, "msg");
        this.LJII = msg;
        this.LJ = Long.valueOf(msg.getMessageId());
        this.LJFF = msg.getMessageMethod();
        this.LJI = Long.valueOf(msg.getTimestamp());
        this.LJIIIIZZ = PublicScreenConfig$MessageModelType.HOVER_AREA;
        this.LJIIIZ = PSMessageAction.SYSTEM;
        this.LJIIJ = C1588390rKM.LIZ;
    }
}
