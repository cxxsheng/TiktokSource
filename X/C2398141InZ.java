package X;

import com.bytedance.android.livesdk.gift.model.ISendGiftResult;
import com.bytedance.android.livesdk.gift.platform.business.dialog.ui.panel.AbsPanel;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1InZ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes50.dex */
public final class C2398141InZ extends AbstractC1652650t00 {
    public final AbsPanel<?> LIZ;
    public final int LIZIZ;
    public final int LIZJ;
    public final ISendGiftResult LIZLLL;
    public final int LJ;

    public C2398141InZ(int i, int i2, int i3, ISendGiftResult iSendGiftResult, AbsPanel curPanel) {
        Intrinsics.checkNotNullParameter(curPanel, "curPanel");
        this.LIZ = curPanel;
        this.LIZIZ = i;
        this.LIZJ = i2;
        this.LIZLLL = iSendGiftResult;
        this.LJ = i3;
    }
}
