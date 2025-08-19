package X;

import android.content.Context;
import com.ss.android.ugc.aweme.commercialize.utils.adrouter.AdRouterTask;
import com.ss.android.ugc.aweme.commercialize.utils.adrouter.handler.AbsAdRouterHandler;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0qiO, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1564850qiO {
    public final AdRouterTask LIZ = new AdRouterTask(0);

    public final void LIZ(AbsAdRouterHandler handler) {
        Intrinsics.checkNotNullParameter(handler, "handler");
        this.LIZ.LIZIZ.add(handler);
    }

    public final void LIZIZ(Context context) {
        if (context != null) {
            AdRouterTask adRouterTask = this.LIZ;
            adRouterTask.getClass();
            adRouterTask.LIZ = context;
        }
    }

    public final void LIZJ(C1554520qRj params) {
        Intrinsics.checkNotNullParameter(params, "params");
        AdRouterTask adRouterTask = this.LIZ;
        adRouterTask.getClass();
        adRouterTask.LIZJ = params;
    }
}
