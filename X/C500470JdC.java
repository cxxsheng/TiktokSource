package X;

import android.view.View;
import io.noties.markwon.AbstractMarkwonPlugin;
import io.noties.markwon.MarkwonConfiguration;
import java.util.Map;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0JdC, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C500470JdC extends AbstractMarkwonPlugin {
    public final InterfaceC498000JYd LIZ;

    public C500470JdC(InterfaceC498000JYd linkDepend) {
        Intrinsics.checkNotNullParameter(linkDepend, "linkDepend");
        this.LIZ = linkDepend;
    }

    @Override // io.noties.markwon.AbstractMarkwonPlugin, io.noties.markwon.MarkwonPlugin
    public final void configureConfiguration(MarkwonConfiguration.Builder builder) {
        Intrinsics.checkNotNullParameter(builder, "builder");
        super.configureConfiguration(builder);
        builder.LIZLLL = new InterfaceC500460JdB() { // from class: X.0JdA
            @Override // X.InterfaceC2298131Eqe
            public final void LIZIZ(View view, String str) {
                LIZJ(view, str, MapsKt__MapsKt.emptyMap());
            }

            @Override // X.InterfaceC500460JdB
            public final void LIZJ(View view, String link, Map<String, String> extra) {
                Intrinsics.checkNotNullParameter(view, "view");
                Intrinsics.checkNotNullParameter(link, "link");
                Intrinsics.checkNotNullParameter(extra, "extra");
                this.LIZ.LIZ.LIZ(view, link, extra);
            }
        };
    }
}
