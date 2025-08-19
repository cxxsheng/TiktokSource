package X;

import io.noties.markwon.MarkwonConfiguration;
import io.noties.markwon.RenderProps;
import io.noties.markwon.SpanFactory;
import io.noties.markwon.core.CoreProps;
import io.noties.markwon.core.MarkwonTheme;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1EqG, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes46.dex */
public final class C2297891EqG implements SpanFactory {
    public static final float LIZ = C047S.LIZ(15);
    public static final float LIZIZ = C047S.LIZ(17);

    @Override // io.noties.markwon.SpanFactory
    public final Object getSpans(MarkwonConfiguration configuration, RenderProps props) {
        Intrinsics.checkNotNullParameter(configuration, "configuration");
        Intrinsics.checkNotNullParameter(props, "props");
        MarkwonTheme markwonThemeTheme = configuration.theme();
        Intrinsics.checkNotNullExpressionValue(markwonThemeTheme, "theme(...)");
        Integer numRequire = CoreProps.LJFF.require(props);
        Intrinsics.checkNotNullExpressionValue(numRequire, "require(...)");
        return new C2297781Eq5(markwonThemeTheme, numRequire.intValue());
    }
}
