package X;

import com.bytedance.ies.bullet.service.base.api.IServiceToken;
import com.bytedance.ies.bullet.service.base.impl.BaseBulletService;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0pkA, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1527510pkA extends AbstractC1527520pkB {
    @Override // com.bytedance.ies.bullet.lynx.ILynxDelegateProvider
    public final AbstractC1526910pjC LIZ(BaseBulletService service, IServiceToken context) {
        Intrinsics.checkNotNullParameter(service, "service");
        Intrinsics.checkNotNullParameter(context, "context");
        return new C1527460pk5(service, context);
    }

    @Override // X.AbstractC1527520pkB
    public final C1527460pk5 LIZIZ(BaseBulletService service, IServiceToken context, String sessionId) {
        Intrinsics.checkNotNullParameter(service, "service");
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(sessionId, "sessionId");
        return new C1527460pk5(service, context, sessionId);
    }
}
