package X;

import com.bytedance.android.live.effect.api.IMiddlewareEffectService;
import com.bytedance.android.live.effect.api.IMiddlewareLiveComposerManager;
import com.bytedance.android.live.effect.api.LiveEffectContextFactoryType;
import com.bytedance.android.live.utility.ServiceManager;

/* renamed from: X.0CFu, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes52.dex */
public final class C314870CFu {
    public static final IMiddlewareLiveComposerManager LIZ(boolean z) {
        if (z) {
            return ((IMiddlewareEffectService) ServiceManager.LJIIJ(IMiddlewareEffectService.class)).effectContext(LiveEffectContextFactoryType.DEFAULT).getComposerManager();
        }
        return ((IMiddlewareEffectService) ServiceManager.LJIIJ(IMiddlewareEffectService.class)).effectContext(LiveEffectContextFactoryType.LINK).getComposerManager();
    }
}
