package X;

import com.bytedance.gamecp.cloudgame_impl.bussiness.debug.XplayDebugUtil;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.128i, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes35.dex */
public final class C197485128i {
    public static final /* synthetic */ int LIZ = 0;

    public static C0CVL LIZ(String gameId) {
        Intrinsics.checkNotNullParameter(gameId, "gameId");
        Integer numValueOf = Integer.valueOf(XplayDebugUtil.LIZIZ().getInt(XplayDebugUtil.LIZ(gameId, "supplier_sdk"), -1));
        if (numValueOf.intValue() <= 0) {
            numValueOf = null;
        }
        C0CVL c0cvl = new C0CVL(numValueOf);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("read, gameId=");
        sb.append(gameId);
        sb.append(", supplierSdkInfo=");
        sb.append(c0cvl);
        C197347123a.LIZLLL("SupplierSdkPlugin", StringBuilderCache.release(sb));
        return c0cvl;
    }
}
