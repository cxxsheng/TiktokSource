package X;

import com.bytedance.android.live.base.model.user.IBaseUser;
import com.bytedance.android.livesdk.gift.platform.business.dialog.v2.viewmodel.GiftStateMachineConfig;

/* renamed from: X.0spH, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1646000spH extends GiftStateMachineConfig.Event {
    public final IBaseUser LIZIZ;

    @Override // com.bytedance.android.livesdk.gift.platform.business.dialog.v2.viewmodel.GiftStateMachineConfig.Event
    public final String LIZ() {
        return "ChangeDefaultReceiver";
    }

    public C1646000spH(IBaseUser iBaseUser) {
        this.LIZIZ = iBaseUser;
    }
}
