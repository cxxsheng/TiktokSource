package X;

import com.bytedance.android.live.base.model.user.IBaseUser;
import com.bytedance.android.livesdk.gift.platform.business.dialog.v2.viewmodel.GiftStateMachineConfig;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0stP, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1648560stP extends GiftStateMachineConfig.Event {
    public final C266510APu LIZIZ;
    public final List<IBaseUser> LIZJ;
    public final boolean LIZLLL;

    @Override // com.bytedance.android.livesdk.gift.platform.business.dialog.v2.viewmodel.GiftStateMachineConfig.Event
    public final String LIZ() {
        return "UpdateGroupLiveList";
    }

    public C1648560stP(C266510APu c266510APu, List UserList) {
        Intrinsics.checkNotNullParameter(UserList, "UserList");
        this.LIZIZ = c266510APu;
        this.LIZJ = UserList;
        this.LIZLLL = true;
    }
}
