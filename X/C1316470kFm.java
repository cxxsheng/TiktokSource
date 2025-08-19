package X;

import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.ss.android.ugc.aweme.miniapp_api.model.params.ExtraParams;
import com.ss.android.ugc.aweme.miniapp_api.services.MiniAppServiceProxy;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0kFm, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public final class C1316470kFm {
    public static void LIZ(String schema) {
        Intrinsics.checkNotNullParameter(schema, "schema");
        MiniAppServiceProxy.inst().getService().openMiniApp(AppContextManager.INSTANCE.getApplicationContext(), schema, new ExtraParams());
    }
}
