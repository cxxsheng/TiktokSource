package X;

import android.content.Context;
import com.GlobalProxyLancet;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.03UJ, reason: invalid class name */
/* loaded from: classes12.dex */
public final class C03UJ {
    public static final Keva LIZ;
    public static volatile String LIZIZ;

    static {
        String curUserId = AccountProxyService.get().userService().getCurUserId();
        Intrinsics.checkNotNullExpressionValue(curUserId, "getCurUserId(...)");
        LIZIZ = curUserId;
        Context applicationContext = AppContextManager.INSTANCE.getApplicationContext();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("searchaibase_");
        sb.append(LIZIZ);
        LIZ = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepoFromSp(applicationContext, StringBuilderCache.release(sb), 0);
    }
}
