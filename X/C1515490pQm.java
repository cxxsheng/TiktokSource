package X;

import android.content.Context;
import com.bytedance.ies.android.rifle.initializer.depend.business.IBridgeMethodProvider;
import com.bytedance.ies.bullet.core.model.context.ContextProviderFactory;
import com.bytedance.ies.bullet.service.base.bridge.IBridgeMethod;
import com.ss.android.ugc.aweme.playable.BasePlayableRifle;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0pQm, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1515490pQm implements IBridgeMethodProvider {
    public final /* synthetic */ BasePlayableRifle LIZ;

    public C1515490pQm(BasePlayableRifle basePlayableRifle) {
        this.LIZ = basePlayableRifle;
    }

    @Override // com.bytedance.ies.android.rifle.initializer.depend.business.IBridgeMethodProvider
    public final List<IBridgeMethod> createBridges(ContextProviderFactory providerFactory) {
        Intrinsics.checkNotNullParameter(providerFactory, "providerFactory");
        ArrayList arrayList = new ArrayList();
        BasePlayableRifle basePlayableRifle = this.LIZ;
        arrayList.add(new C1515430pQg(basePlayableRifle.LIZLLL));
        arrayList.add(new C1515620pQz());
        final WeakReference<Context> weakReference = basePlayableRifle.LJFF;
        if (weakReference != null) {
            arrayList.add(new IBridgeMethodProvider(weakReference) { // from class: X.0pFe
                public final WeakReference<Context> LIZ;

                {
                    Intrinsics.checkNotNullParameter(weakReference, "contextRef");
                    this.LIZ = weakReference;
                }

                @Override // com.bytedance.ies.android.rifle.initializer.depend.business.IBridgeMethodProvider
                public final List<IBridgeMethod> createBridges(ContextProviderFactory providerFactory2) {
                    Intrinsics.checkNotNullParameter(providerFactory2, "providerFactory");
                    return C1033090csi.LIZ.LIZ().LJJIZ(providerFactory2, this.LIZ);
                }
            });
        }
        arrayList.add(new C1508600pFf());
        return C835870Wju.LIZ(providerFactory, arrayList);
    }
}
