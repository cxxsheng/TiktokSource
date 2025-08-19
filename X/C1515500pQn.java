package X;

import com.bytedance.ies.android.rifle.initializer.depend.business.IStatefulBridgeMethodProvider;
import com.bytedance.ies.bullet.core.model.context.ContextProviderFactory;
import com.bytedance.ies.bullet.service.base.bridge.IBridgeMethod;
import com.ss.android.ugc.aweme.playable.BasePlayableRifle;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0pQn, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1515500pQn implements IStatefulBridgeMethodProvider {
    public final /* synthetic */ BasePlayableRifle LIZ;

    public C1515500pQn(BasePlayableRifle basePlayableRifle) {
        this.LIZ = basePlayableRifle;
    }

    @Override // com.bytedance.ies.android.rifle.initializer.depend.business.IStatefulBridgeMethodProvider, com.bytedance.ies.android.rifle.initializer.depend.business.IBridgeMethodProvider
    public final List<IBridgeMethod> createBridges(ContextProviderFactory providerFactory) {
        Intrinsics.checkNotNullParameter(providerFactory, "providerFactory");
        ArrayList arrayList = new ArrayList();
        arrayList.add(new C1515430pQg(this.LIZ.LIZLLL));
        return C835870Wju.LIZ(providerFactory, arrayList);
    }
}
