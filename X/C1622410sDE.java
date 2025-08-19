package X;

import Y.AActionS415S0200000_32;
import com.bytedance.android.livesdk.arch.plugin.AbsTbPluginHandler;
import com.bytedance.android.livesdk.arch.plugin.handler.BehaviorPluginHandler;
import com.bytedance.android.livesdk.arch.plugin.handler.BizCheckPluginHandler;
import com.bytedance.android.livesdk.arch.plugin.handler.PreloadContentPluginHandler;
import com.bytedance.android.livesdk.arch.plugin.handler.TracePluginHandler;
import com.bytedance.android.livesdk.arch.plugin.handler.Unfold2MorePanelPluginHandler;
import com.bytedance.ies.sdk.widgets.DataCenter;
import io.reactivex.disposables.Disposables;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0sDE, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1622410sDE {
    public final InterfaceC1622060sCf LIZ;
    public final List<InterfaceC1622440sDH> LIZIZ;

    public final void LIZ() {
        LIZIZ(new TracePluginHandler());
        LIZIZ(new PreloadContentPluginHandler());
        LIZIZ(new BehaviorPluginHandler());
        LIZIZ(new Unfold2MorePanelPluginHandler());
        LIZIZ(new BizCheckPluginHandler());
    }

    public final void LIZJ(InterfaceC1622440sDH handler) {
        Intrinsics.checkNotNullParameter(handler, "handler");
        Boolean boolValueOf = Boolean.valueOf(((ArrayList) this.LIZIZ).remove(handler));
        if (boolValueOf.booleanValue()) {
            boolValueOf.booleanValue();
            handler.LIZJ();
        }
    }

    public final void LIZIZ(AbsTbPluginHandler handler) {
        Intrinsics.checkNotNullParameter(handler, "handler");
        if (!((ArrayList) this.LIZIZ).contains(handler)) {
            handler.LIZLLL(this.LIZ);
            handler.onRegister();
            ((ArrayList) this.LIZIZ).add(handler);
        }
        Intrinsics.checkNotNullExpressionValue(Disposables.LIZ(new AActionS415S0200000_32(this, handler, 4)), "fromAction(...)");
    }

    public C1622410sDE(InterfaceC1622060sCf tbContext, DataCenter dataCenter) {
        Intrinsics.checkNotNullParameter(tbContext, "tbContext");
        this.LIZ = tbContext;
        this.LIZIZ = new ArrayList();
    }
}
