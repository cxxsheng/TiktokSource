package X;

import android.content.Context;
import android.net.Uri;
import com.bytedance.android.live.revenue.core.scope.RevenueGlobalScope;
import com.bytedance.android.scope.ScopeManager;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0ogK, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1486690ogK {
    public static final void LIZ(Context context, Uri uri) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(uri, "uri");
        RevenueGlobalScope.Companion companion = RevenueGlobalScope.Companion;
        ScopeManager.LIZ.getClass();
        Object objLJFF = ScopeManager.LJFF(companion, InterfaceC824070WEg.class);
        if (objLJFF != null) {
            ((InterfaceC824070WEg) objLJFF).LLZLLLL(context, uri);
            return;
        }
        throw new NullPointerException("null cannot be cast to non-null type com.bytedance.android.live.revenue.platform.schema.api.ISchemeService");
    }

    public static final void LIZIZ(Context context, String uriString) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(uriString, "uriString");
        RevenueGlobalScope.Companion companion = RevenueGlobalScope.Companion;
        ScopeManager.LIZ.getClass();
        Object objLJFF = ScopeManager.LJFF(companion, InterfaceC824070WEg.class);
        if (objLJFF != null) {
            ((InterfaceC824070WEg) objLJFF).S(context, uriString);
            return;
        }
        throw new NullPointerException("null cannot be cast to non-null type com.bytedance.android.live.revenue.platform.schema.api.ISchemeService");
    }
}
