package X;

import com.bytedance.ies.bullet.core.model.context.ContextProviderFactory;
import com.ss.android.ugc.aweme.ad.base.component.BaseAdFeedComponent;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.0qvy, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public abstract class AbstractC1573270qvy extends BaseAdFeedComponent implements InterfaceC1573360qw7 {
    public abstract void LJ(C1569150qpK c1569150qpK);

    public final ContextProviderFactory LJJLIIIJJIZ() {
        ContextProviderFactory contextProviderFactory = new ContextProviderFactory();
        contextProviderFactory.registerHolder(InterfaceC1567600qmp.class, new InterfaceC1567600qmp() { // from class: X.0qw2
            @Override // X.InterfaceC1567600qmp
            public final void LJ(C1569150qpK logModel) {
                Intrinsics.checkNotNullParameter(logModel, "logModel");
                this.LIZ.LJ(logModel);
            }
        });
        contextProviderFactory.registerHolder(InterfaceC1567770qn6.class, new InterfaceC1567770qn6() { // from class: X.0qw3
            @Override // X.InterfaceC1567770qn6
            public final void LIZ(JSONObject params) {
                Intrinsics.checkNotNullParameter(params, "params");
                this.LIZ.LJJIIJZLJL(params);
            }
        });
        return contextProviderFactory;
    }

    @Override // X.InterfaceC1573360qw7
    public void LJJIIJZLJL(JSONObject params) {
        Intrinsics.checkNotNullParameter(params, "params");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AbstractC1573270qvy(C146D provider) {
        super(provider);
        Intrinsics.checkNotNullParameter(provider, "provider");
    }
}
