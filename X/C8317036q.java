package X;

import com.ss.android.ugc.aweme.feed.plato.business.experience.v2sequence.core.operators.OperatorConfig;
import com.ss.android.ugc.aweme.feed.plato.business.experience.v2sequence.core.provider.LogFeatureProviderConfig;
import com.ss.android.ugc.aweme.feed.plato.business.experience.v2sequence.core.provider.LogSceneSelectorConfig;
import java.util.List;

/* renamed from: X.036q, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes12.dex */
public final class C8317036q extends AbstractC8314036n {
    public final List<String> f;
    public final String g;
    public final /* synthetic */ LogFeatureProviderConfig h;

    @Override // X.InterfaceC886503Rs
    public final String LJII() {
        return this.g;
    }

    @Override // X.AbstractC886003Rn, X.InterfaceC886503Rs
    public final List<OperatorConfig> LJIIIIZZ() {
        return this.h.getMergeOperator();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C8317036q(LogFeatureProviderConfig logFeatureProviderConfig, LogSceneSelectorConfig logSceneSelectorConfig) {
        super(logSceneSelectorConfig);
        this.h = logFeatureProviderConfig;
        logFeatureProviderConfig.getLogEvent();
        this.f = logFeatureProviderConfig.getLogParams();
        this.g = logFeatureProviderConfig.getFeatureKey();
    }
}
