package X;

import com.bytedance.android.live.broadcastgame.opengame.behavior.MiniGameToolbarBehavior;
import com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.ToolbarButton;
import com.bytedance.android.livesdkapi.room.handler.toolbar.NewToolbarButtonConstants;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.07cB, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes34.dex */
public final class C1940807cB extends AbstractC1941107cE {
    @Override // X.AbstractC1941107cE
    public final NewToolbarButtonConstants LJIIJ() {
        return C1931207ad.LJ;
    }

    public C1940807cB() {
        super(null, null, 7);
    }

    @Override // X.AbstractC1941107cE
    public final C1940907cC LJIIIZ() {
        return new C1940907cC(ToolbarButton.OPEN_PLATFORM_MINI_GAME, null, null, null);
    }

    @Override // X.AbstractC1941107cE
    public final C078W LJI(C1888507Lc button, boolean z, boolean z2) {
        Intrinsics.checkNotNullParameter(button, "button");
        return new MiniGameToolbarBehavior();
    }
}
