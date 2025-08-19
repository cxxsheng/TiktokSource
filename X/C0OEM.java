package X;

import android.content.Context;
import com.bytedance.android.livesdk.livecommerce.livereplay.adapter.module.ECProductCardItemUIModule;
import com.ss.android.ugc.aweme.kiwi.ui.QUIManager;
import com.ss.android.ugc.aweme.kiwi.ui.QUIModule;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0OEM, reason: invalid class name */
/* loaded from: classes7.dex */
public final class C0OEM {
    public static C0OEN LIZ(Context context, C0OHC params) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(params, "params");
        QUIManager qUIManager = new QUIManager();
        if (C0OEQ.LIZIZ(params.LJII)) {
            qUIManager.init((QUIModule) new ECProductCardItemUIModule(params), context, true);
        } else {
            qUIManager.init(new ECProductCardItemUIModule(params), context);
        }
        return new C0OEN(qUIManager, params);
    }
}
