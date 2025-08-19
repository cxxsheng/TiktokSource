package X;

import com.ss.android.ugc.aweme.feed.mensa.model.MensaContext;
import com.ss.android.ugc.aweme.feed.mensa.model.MensaParams;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import java.util.Map;

/* renamed from: X.19SC, reason: invalid class name */
/* loaded from: classes40.dex */
public interface C19SC extends InterfaceC547400LSd {
    boolean avoidEnterMaskLayerByClickSpan(MensaContext mensaContext, Aweme aweme);

    boolean forceShowExpand(MensaParams mensaParams, Aweme aweme);

    String provideEndOmitText(MensaContext mensaContext, Aweme aweme, boolean z, float f, int i);

    @Override // X.InterfaceC547400LSd
    /* synthetic */ Map<String, Integer> providePriorityInfo();

    @Override // X.InterfaceC547400LSd
    /* synthetic */ Map<String, String> providePrioritySceneInfo();

    String provideToggleText(MensaContext mensaContext, Aweme aweme);
}
