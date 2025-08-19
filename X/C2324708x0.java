package X;

import com.ss.android.ugc.aweme.feed.danmaku.DanmakuService;
import com.ss.android.ugc.aweme.feed.danmaku.IDanmakuService;
import com.ss.android.ugc.aweme.power.PowerGlobalScopeTask$registerDanmuBlankState$1;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.GlobalScope;

/* renamed from: X.08x0, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes45.dex */
public final class C2324708x0 {
    public static InterfaceC20154913mq LIZ;

    public static void LIZ(C20153913mg listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        if (LIZ == null) {
            LIZ = listener;
            IDanmakuService iDanmakuServiceLIZ = DanmakuService.LIZ();
            Intrinsics.checkNotNullExpressionValue(iDanmakuServiceLIZ, "getService(...)");
            BuildersKt__Builders_commonKt.launch$default(GlobalScope.INSTANCE, null, null, new PowerGlobalScopeTask$registerDanmuBlankState$1(iDanmakuServiceLIZ.H(), null), 3, null);
        }
    }
}
