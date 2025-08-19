package X;

import com.bytedance.android.xr.business.effect.panel.XRStickerPanel$onStickerManagerInited$2;
import com.bytedance.android.xr.business.effect.panel.XRStickerPanel$onStickerManagerInited$3;
import com.bytedance.android.xr.business.effect.panel.XRStickerPanel$remoteMode$1;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0xJt, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public final class C1818740xJt {
    public final Function0<Boolean> LIZ;
    public final Function0<String> LIZIZ;
    public final C1818770xJw LIZJ;
    public final long LIZLLL;
    public final Function1<? super Function0<Unit>, Unit> LJ;

    public C1818740xJt(XRStickerPanel$remoteMode$1 remoteMode, XRStickerPanel$onStickerManagerInited$2 currentTab, C1818770xJw stickerCore, long j, XRStickerPanel$onStickerManagerInited$3 switchToSelfPanel) {
        Intrinsics.checkNotNullParameter(remoteMode, "remoteMode");
        Intrinsics.checkNotNullParameter(currentTab, "currentTab");
        Intrinsics.checkNotNullParameter(stickerCore, "stickerCore");
        Intrinsics.checkNotNullParameter(switchToSelfPanel, "switchToSelfPanel");
        this.LIZ = remoteMode;
        this.LIZIZ = currentTab;
        this.LIZJ = stickerCore;
        this.LIZLLL = j;
        this.LJ = switchToSelfPanel;
    }
}
