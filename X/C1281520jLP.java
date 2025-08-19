package X;

import android.content.Context;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.router.SmartRoute;
import com.bytedance.router.SmartRouter;
import com.ss.android.ugc.aweme.profile.panda.utils.PandaLog;
import kotlin.Lazy;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0jLP, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1281520jLP {
    public static void LIZ(Context context, Function1 block) {
        Intrinsics.checkNotNullParameter(block, "block");
        if (context == null) {
            Lazy lazy = PandaLog.LIZ;
            InterfaceC1240890iHs interfaceC1240890iHs = (InterfaceC1240890iHs) PandaLog.LIZ.getValue();
            StringBuilder sb = StringBuilderCache.get();
            sb.append("PANDA_");
            sb.append("ProCollectAct");
            interfaceC1240890iHs.w(StringBuilderCache.release(sb), "context is null");
            return;
        }
        SmartRoute smartRouteBuildRoute = SmartRouter.buildRoute(context, "aweme://user/profile/collection/landing/page");
        Intrinsics.checkNotNullExpressionValue(smartRouteBuildRoute, "buildRoute(...)");
        ((SmartRoute) block.invoke(smartRouteBuildRoute)).open();
    }
}
