package X;

import com.bytedance.android.livesdk.gift.model.DIYGiftCardInfo;
import com.bytedance.android.livesdk.gift.platform.business.dialog.ui.panel.AbsPanel;
import com.bytedance.android.livesdk.gift.platform.business.dialog.v3.stateMachine.DIYCardSelectType;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0szz, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1652640szz extends AbstractC1652650t00 {
    public final AbsPanel<?> LIZ;
    public final int LIZIZ;
    public final boolean LIZJ;
    public final DIYCardSelectType LIZLLL;
    public final DIYGiftCardInfo LJ;

    public C1652640szz(AbsPanel curPanel, int i) {
        Intrinsics.checkNotNullParameter(curPanel, "curPanel");
        Intrinsics.checkNotNullParameter(null, "selectType");
        this.LIZ = curPanel;
        this.LIZIZ = i;
        this.LIZJ = false;
        this.LIZLLL = null;
        this.LJ = null;
    }
}
