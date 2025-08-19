package X;

import android.os.Bundle;
import com.bytedance.android.live.openplatform.impl.miniappcommon.context.MiniAppContext;
import com.bytedance.android.live.openplatform.impl.miniappcommon.context.OnMiniAppLifecycleChangeListener;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0oDd, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public class C1468900oDd extends AbstractC1468760oDP {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1468900oDd(MiniAppContext miniAppContext) {
        super(miniAppContext);
        Intrinsics.checkNotNullParameter(miniAppContext, "miniAppContext");
    }

    @Override // X.InterfaceC2350361Gsh
    public Bundle LIZ(Bundle bundle) {
        this.LIZ.LJIIIIZZ(OnMiniAppLifecycleChangeListener.MiniAppLifecycle.OnStop);
        this.LIZ.LJIIL(MiniAppContext.StopType.ON_MINI_APP_STOP);
        return null;
    }
}
