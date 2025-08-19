package X;

import android.text.TextUtils;
import io.noties.markwon.MarkwonConfiguration;
import io.noties.markwon.RenderProps;
import io.noties.markwon.SpanFactory;
import io.noties.markwon.core.CoreProps;
import java.util.Collection;
import java.util.Collections;
import org.commonmark.node.Link;

/* renamed from: X.1Fws, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes47.dex */
public class C2327471Fws extends AbstractC2327581Fx3 {
    @Override // X.AbstractC2327651FxA
    public final Collection<String> LIZJ() {
        return Collections.singleton("a");
    }

    @Override // X.AbstractC2327581Fx3
    public Object LJ(MarkwonConfiguration markwonConfiguration, RenderProps renderProps, InterfaceC2327701FxF interfaceC2327701FxF) {
        SpanFactory spanFactoryLIZ;
        String str = interfaceC2327701FxF.LIZLLL().get("href");
        if (!TextUtils.isEmpty(str) && (spanFactoryLIZ = ((C2299831EtO) markwonConfiguration.LJFF).LIZ(Link.class)) != null) {
            renderProps.LIZJ(CoreProps.LJI, str);
            return spanFactoryLIZ.getSpans(markwonConfiguration, renderProps);
        }
        return null;
    }
}
