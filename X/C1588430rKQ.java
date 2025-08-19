package X;

import android.text.Spannable;
import com.bytedance.android.live.base.model.message.IBaseLiveMessage;
import com.bytedance.android.live.base.model.user.IBaseUser;
import com.bytedance.android.livesdk.interactivity.api.entity.DisplayTimeRecorder;
import com.bytedance.android.livesdkapi.message.IPublicAreaCommon;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0rKQ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1588430rKQ extends AbstractC1587520rIx<IBaseLiveMessage> implements InterfaceC1588450rKS {
    public final IBaseLiveMessage LJJIJ;
    public final AbstractC1588420rKP LJJIJIIJI;

    @Override // X.AbstractC1587520rIx
    public Spannable LJFF() {
        return null;
    }

    @Override // X.AbstractC1587520rIx
    public final IBaseUser LJJIFFI() {
        return null;
    }

    @Override // X.AbstractC1587520rIx
    public final AbstractC1588420rKP LJIJJ() {
        return this.LJJIJIIJI;
    }

    @Override // X.InterfaceC1588450rKS
    public final AbstractC1588420rKP getMessageModel() {
        return this.LJJIJIIJI;
    }

    @Override // X.AbstractC1587520rIx
    public final DisplayTimeRecorder LJJIJLIJ() {
        return this.LJJIJIIJI.LJIIJ();
    }

    @Override // X.AbstractC1587520rIx
    public final Long LJIIZILJ() {
        return Long.valueOf(this.LJJIJIIJI.LIZLLL());
    }

    @Override // X.AbstractC1587520rIx
    public final C261490A6m LJIJJLI() {
        IPublicAreaCommon iPublicAreaCommonLIZJ = this.LJJIJIIJI.LIZJ();
        if (iPublicAreaCommonLIZJ != null) {
            return iPublicAreaCommonLIZJ.getPersonalizedInfo();
        }
        return null;
    }

    @Override // X.AbstractC1587520rIx
    public final Boolean LJJIIZ() {
        return Boolean.valueOf(this.LJJIJIIJI.LJIIIZ());
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1588430rKQ(C0AD7 liveMessage, AbstractC1588420rKP messageModel) {
        super(liveMessage, 0);
        Intrinsics.checkNotNullParameter(liveMessage, "liveMessage");
        Intrinsics.checkNotNullParameter(messageModel, "messageModel");
        this.LJJIJ = liveMessage;
        this.LJJIJIIJI = messageModel;
        this.LJJIII = messageModel.LIZIZ;
    }
}
