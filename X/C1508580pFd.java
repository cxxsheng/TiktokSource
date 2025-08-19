package X;

import android.content.Context;
import com.bytedance.ies.android.rifle.initializer.depend.business.IBridgeMethodProvider;
import com.bytedance.ies.bullet.core.model.context.ContextProviderFactory;
import com.bytedance.ies.bullet.service.base.bridge.IBridgeMethod;
import com.ss.android.ugc.aweme.commercialize.depend.LiveAdDependImpl;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0pFd, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1508580pFd implements IBridgeMethodProvider {
    public C1508580pFd(WeakReference<Context> contextRef) {
        Intrinsics.checkNotNullParameter(contextRef, "contextRef");
    }

    @Override // com.bytedance.ies.android.rifle.initializer.depend.business.IBridgeMethodProvider
    public final List<IBridgeMethod> createBridges(ContextProviderFactory providerFactory) {
        Intrinsics.checkNotNullParameter(providerFactory, "providerFactory");
        ArrayList arrayList = new ArrayList();
        Iterator<T> it = C1033090csi.LIZ.LIZ().LJJIJIIJI(providerFactory).iterator();
        while (it.hasNext()) {
            arrayList.add(it.next());
        }
        arrayList.addAll(LiveAdDependImpl.LIZLLL().getNeedInjectJsBridge(providerFactory));
        arrayList.addAll(LiveAdDependImpl.LIZLLL().getInjectBridgeForRifle(providerFactory));
        return arrayList;
    }
}
