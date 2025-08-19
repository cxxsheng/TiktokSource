package X;

import com.bytedance.android.live.base.model.message.IItemShareMessage;
import com.bytedance.android.live.base.model.user.IBaseUser;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0rHe, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public abstract class AbstractC1586710rHe extends AbstractC1586930rI0 {
    public final IItemShareMessage LJIIJJI;

    @Override // X.AbstractC1588420rKP
    public final IBaseUser LJI() {
        return this.LJIIJJI.getUserInMessage();
    }

    public AbstractC1586710rHe(IItemShareMessage message) {
        Intrinsics.checkNotNullParameter(message, "message");
        this.LJIIJJI = message;
        this.LJ = Long.valueOf(message.getMessageId());
        this.LJFF = message.getMessageMethod();
        this.LJI = Long.valueOf(message.getTimestamp());
    }
}
