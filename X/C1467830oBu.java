package X;

import android.os.Bundle;
import com.bytedance.android.live.openplatform.impl.base.context.OpenPlatformContext;
import com.bytedance.android.live.openplatform.impl.minigamecommon.context.MiniGameContext;
import java.util.LinkedHashSet;
import java.util.Set;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0oBu, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1467830oBu extends AbstractC1465370o7w {
    public final Set<String> a;

    @Override // X.AbstractC1465370o7w
    public final void onDestroy() {
        super.onDestroy();
        LJI();
    }

    public final void LJI() {
        for (String event : CollectionsKt___CollectionsKt.toList(this.a)) {
            Intrinsics.checkNotNullParameter(event, "event");
            this.a.remove(event);
            OpenPlatformContext openPlatformContext = getOpenPlatformContext();
            Intrinsics.checkNotNull(openPlatformContext, "null cannot be cast to non-null type com.bytedance.android.live.openplatform.impl.minigamecommon.context.MiniGameContext");
            InterfaceC1459970nzE interfaceC1459970nzE = ((MiniGameContext) openPlatformContext).j;
            if (interfaceC1459970nzE != null) {
                interfaceC1459970nzE.LIZ(event);
            }
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1467830oBu(OpenPlatformContext openPlatformContext) {
        super(openPlatformContext);
        Intrinsics.checkNotNullParameter(openPlatformContext, "openPlatformContext");
        this.a = new LinkedHashSet();
    }

    public final void LJII(Bundle bundle, String command) {
        Intrinsics.checkNotNullParameter(command, "command");
        OpenPlatformContext openPlatformContext = getOpenPlatformContext();
        Intrinsics.checkNotNull(openPlatformContext, "null cannot be cast to non-null type com.bytedance.android.live.openplatform.impl.minigamecommon.context.MiniGameContext");
        InterfaceC1459970nzE interfaceC1459970nzE = ((MiniGameContext) openPlatformContext).j;
        if (interfaceC1459970nzE != null) {
            interfaceC1459970nzE.executeCommand(command, bundle);
        }
    }

    public final void LJIIIIZZ(String event, InterfaceC2350361Gsh listener) {
        Intrinsics.checkNotNullParameter(event, "event");
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.a.add(event);
        OpenPlatformContext openPlatformContext = getOpenPlatformContext();
        Intrinsics.checkNotNull(openPlatformContext, "null cannot be cast to non-null type com.bytedance.android.live.openplatform.impl.minigamecommon.context.MiniGameContext");
        InterfaceC1459970nzE interfaceC1459970nzE = ((MiniGameContext) openPlatformContext).j;
        if (interfaceC1459970nzE != null) {
            interfaceC1459970nzE.LIZIZ(event, listener);
        }
    }
}
