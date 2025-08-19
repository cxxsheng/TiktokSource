package X;

import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.ss.android.ugc.aweme.feed.plato.business.experience.v2sequence.business.clientai.ClientAiFeatureConfig;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* renamed from: X.030W, reason: invalid class name */
/* loaded from: classes12.dex */
public final class C030W extends AbstractC886003Rn<Object> {
    public static final C030Y e = new InterfaceC885603Rj() { // from class: X.030Y
        @Override // X.InterfaceC885603Rj
        public final List<String> getScenes() {
            C886203Rp c886203Rp = C886203Rp.LIZ;
            return CollectionsKt__CollectionsJVMKt.listOf("global");
        }
    };
    public static final String f = String.valueOf(AppContextManager.INSTANCE.getAppId());
    public final ClientAiFeatureConfig b;
    public final C030Y c;
    public final String d;

    @Override // X.InterfaceC886503Rs
    public final InterfaceC885603Rj LJI() {
        return this.c;
    }

    @Override // X.InterfaceC886503Rs
    public final String LJII() {
        return this.d;
    }

    public C030W(ClientAiFeatureConfig config) {
        Intrinsics.checkNotNullParameter(config, "config");
        this.b = config;
        this.c = e;
        String featureName = config.getFeatureName();
        if (featureName == null || (StringsKt__StringsKt.isBlank(featureName) && (featureName = config.getBusinessKey()) == null)) {
            featureName = config.getBusinessKey();
        }
        this.d = featureName;
    }
}
