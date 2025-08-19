package X;

import com.bytedance.android.live.base.model.user.IBaseUser;
import com.bytedance.android.livesdk.gift.platform.business.dialog.ui.panel.AbsPanel;
import com.bytedance.android.livesdk.gift.platform.business.dialog.v2.viewmodel.GiftStateMachineConfig;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0stu, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1648870stu extends GiftStateMachineConfig.Event {
    public final AbsPanel<?> LIZIZ;
    public final int LIZJ;
    public final int LIZLLL;
    public final IBaseUser LJ;
    public final int LJFF;
    public final boolean LJI;
    public final C1644440sml LJII;

    @Override // com.bytedance.android.livesdk.gift.platform.business.dialog.v2.viewmodel.GiftStateMachineConfig.Event
    public final String LIZ() {
        return "SendGift";
    }

    public /* synthetic */ C1648870stu(AbsPanel absPanel, int i, int i2, IBaseUser iBaseUser, C1644440sml c1644440sml) {
        this(absPanel, i, i2, iBaseUser, 0, false, c1644440sml);
    }

    public C1648870stu(AbsPanel<?> panel, int i, int i2, IBaseUser toUser, int i3, boolean z, C1644440sml showInfo) {
        Intrinsics.checkNotNullParameter(panel, "panel");
        Intrinsics.checkNotNullParameter(toUser, "toUser");
        Intrinsics.checkNotNullParameter(showInfo, "showInfo");
        this.LIZIZ = panel;
        this.LIZJ = i;
        this.LIZLLL = i2;
        this.LJ = toUser;
        this.LJFF = i3;
        this.LJI = z;
        this.LJII = showInfo;
    }
}
