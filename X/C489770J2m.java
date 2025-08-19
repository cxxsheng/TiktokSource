package X;

import android.app.Activity;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.appbase.context.service.ContextService;
import com.minigame.merge.miniapp.game.health.AntiAddictionMgr;
import com.minigame.merge.miniapp.game.health.GameHealthService;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0J2m, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C489770J2m implements InterfaceC486840IwJ {
    public static final /* synthetic */ int LIZ = 0;

    @Override // X.InterfaceC486840IwJ
    public final void LIZ(Activity activity, BdpAppContext appContext) {
        Intrinsics.checkNotNullParameter(appContext, "appContext");
        Intrinsics.checkNotNullParameter(activity, "activity");
        ContextService service = appContext.getService(GameHealthService.class);
        Intrinsics.checkNotNull(service, "null cannot be cast to non-null type com.minigame.merge.miniapp.game.health.AntiAddictionMgr");
        ((AntiAddictionMgr) service).onAppShow();
    }

    @Override // X.InterfaceC486840IwJ
    public final void LIZIZ(Activity activity, BdpAppContext appContext) {
        Intrinsics.checkNotNullParameter(appContext, "appContext");
        Intrinsics.checkNotNullParameter(activity, "activity");
        ContextService service = appContext.getService(GameHealthService.class);
        Intrinsics.checkNotNull(service, "null cannot be cast to non-null type com.minigame.merge.miniapp.game.health.AntiAddictionMgr");
        ((AntiAddictionMgr) service).onAppHide();
    }
}
