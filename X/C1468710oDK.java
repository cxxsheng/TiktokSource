package X;

import com.bytedance.android.live.openplatform.impl.base.context.OpenPlatformContext;
import com.bytedance.android.live.openplatform.impl.miniappcommon.context.MiniAppContext;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.Set;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0oDK, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1468710oDK extends AbstractC1465370o7w {
    public final Set<String> a;

    @Override // X.AbstractC1465370o7w
    public final void onDestroy() {
        super.onDestroy();
        LJI();
    }

    public final void LJI() {
        Iterator it = CollectionsKt___CollectionsKt.toList(this.a).iterator();
        while (it.hasNext()) {
            LJIIIZ((String) it.next());
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1468710oDK(OpenPlatformContext openPlatformContext) {
        super(openPlatformContext);
        Intrinsics.checkNotNullParameter(openPlatformContext, "openPlatformContext");
        this.a = new LinkedHashSet();
    }

    public final void LJIIIZ(String event) {
        Intrinsics.checkNotNullParameter(event, "event");
        this.a.remove(event);
        OpenPlatformContext openPlatformContext = getOpenPlatformContext();
        Intrinsics.checkNotNull(openPlatformContext, "null cannot be cast to non-null type com.bytedance.android.live.openplatform.impl.miniappcommon.context.MiniAppContext");
        InterfaceC1459970nzE interfaceC1459970nzE = ((MiniAppContext) openPlatformContext).i;
        if (interfaceC1459970nzE != null) {
            interfaceC1459970nzE.LIZ(event);
        }
    }

    public static void LJII(C1468710oDK c1468710oDK, String command) {
        Intrinsics.checkNotNullParameter(command, "command");
        OpenPlatformContext openPlatformContext = c1468710oDK.getOpenPlatformContext();
        Intrinsics.checkNotNull(openPlatformContext, "null cannot be cast to non-null type com.bytedance.android.live.openplatform.impl.miniappcommon.context.MiniAppContext");
        InterfaceC1459970nzE interfaceC1459970nzE = ((MiniAppContext) openPlatformContext).i;
        if (interfaceC1459970nzE != null) {
            interfaceC1459970nzE.executeCommand(command, null);
        }
    }

    public final void LJIIIIZZ(String event, InterfaceC2350361Gsh listener) {
        Intrinsics.checkNotNullParameter(event, "event");
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.a.add(event);
        OpenPlatformContext openPlatformContext = getOpenPlatformContext();
        Intrinsics.checkNotNull(openPlatformContext, "null cannot be cast to non-null type com.bytedance.android.live.openplatform.impl.miniappcommon.context.MiniAppContext");
        InterfaceC1459970nzE interfaceC1459970nzE = ((MiniAppContext) openPlatformContext).i;
        if (interfaceC1459970nzE != null) {
            interfaceC1459970nzE.LIZIZ(event, listener);
        }
    }
}
