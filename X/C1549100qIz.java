package X;

import com.bytedance.ies.bullet.core.model.context.ContextProviderFactory;
import com.ss.android.ugc.aweme.ad.bullet.container.IBulletRootContainer;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0qIz, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1549100qIz extends C1532530psG {
    @Override // X.InterfaceC1547770qGq
    public final IBulletRootContainer LIZ(ContextProviderFactory context) {
        Intrinsics.checkNotNullParameter(context, "context");
        if (context instanceof ContextProviderFactory) {
            return new C1549300qJJ(context, new C1549090qIy());
        }
        return null;
    }
}
