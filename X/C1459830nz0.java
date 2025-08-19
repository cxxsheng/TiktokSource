package X;

import android.os.Bundle;
import com.bytedance.android.live.broadcast.context.InteractToolsBaseContext;
import com.bytedance.android.live.broadcast.context.MiniAppPluginContext;
import java.util.LinkedHashSet;
import java.util.Set;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0nz0, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1459830nz0 extends AbstractC1459870nz4 {
    public final Set<String> b;

    public final void LIZ() {
        MiniAppPluginContext miniAppPluginContext;
        InterfaceC1459970nzE interfaceC1459970nzE;
        for (String event : CollectionsKt___CollectionsKt.toList(this.b)) {
            Intrinsics.checkNotNullParameter(event, "event");
            this.b.remove(event);
            InteractToolsBaseContext interactToolsBaseContext = this.a;
            if ((interactToolsBaseContext instanceof MiniAppPluginContext) && (miniAppPluginContext = (MiniAppPluginContext) interactToolsBaseContext) != null && (interfaceC1459970nzE = miniAppPluginContext.i) != null) {
                interfaceC1459970nzE.LIZ(event);
            }
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1459830nz0(InteractToolsBaseContext interactToolsContext) {
        super(interactToolsContext);
        Intrinsics.checkNotNullParameter(interactToolsContext, "interactToolsContext");
        this.b = new LinkedHashSet();
    }

    public final void LIZIZ(Bundle bundle, String command) {
        MiniAppPluginContext miniAppPluginContext;
        InterfaceC1459970nzE interfaceC1459970nzE;
        Intrinsics.checkNotNullParameter(command, "command");
        InteractToolsBaseContext interactToolsBaseContext = this.a;
        if ((interactToolsBaseContext instanceof MiniAppPluginContext) && (miniAppPluginContext = (MiniAppPluginContext) interactToolsBaseContext) != null && (interfaceC1459970nzE = miniAppPluginContext.i) != null) {
            interfaceC1459970nzE.executeCommand(command, bundle);
        }
    }
}
