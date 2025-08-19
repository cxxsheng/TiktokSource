package X;

import com.GlobalProxyLancet;
import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.tools.draft.security.database.XbizExprVersion;

/* renamed from: X.0G9x, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C415260G9x {
    public static final Keva LIZ = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo("xbrepo", 1);

    public static long LIZ() {
        String currentUserID;
        InterfaceC497690JWy accountService;
        InterfaceC765020Tsv interfaceC765020TsvLIZ = C2268221DjV.LIZ();
        if (interfaceC765020TsvLIZ != null && (accountService = interfaceC765020TsvLIZ.getAccountService()) != null) {
            currentUserID = accountService.getCurrentUserID();
        } else {
            currentUserID = null;
        }
        int iLIZ = XbizExprVersion.LIZ();
        Keva keva = LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("xb_");
        sb.append(iLIZ);
        sb.append('_');
        sb.append(currentUserID);
        return keva.getLong(StringBuilderCache.release(sb), -1L);
    }
}
