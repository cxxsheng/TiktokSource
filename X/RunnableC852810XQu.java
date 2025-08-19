package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.base.utils.ThreadUtils;
import com.ss.android.ugc.aweme.sidebar.combine.HomeSideBarLogicManager;
import com.ss.android.ugc.aweme.sidebar.entrance.HomeSideBarContainerViewModel;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0XQu, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes14.dex */
public final class RunnableC852810XQu implements Runnable {
    public CallbackRunnable _d_p;
    public final /* synthetic */ String a;
    public final /* synthetic */ int b;
    public final /* synthetic */ HomeSideBarLogicManager c;

    public RunnableC852810XQu(String str, int i, HomeSideBarLogicManager homeSideBarLogicManager) {
        this.a = str;
        this.b = i;
        this.c = homeSideBarLogicManager;
    }

    @Override // java.lang.Runnable
    public final void run() {
        String strLIZIZ;
        C852320XOx c852320XOx = C852320XOx.LIZ;
        String strLJI = C852320XOx.LJI();
        if (!Intrinsics.areEqual(this.a, strLJI)) {
            C1BQX c1bqx = C1BQX.LIZIZ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("hotSwitch abort, current hash=");
            sb.append(strLJI);
            sb.append(", req hash=");
            sb.append(this.a);
            c1bqx.LJIIIIZZ("HomeSideBarLogicManager", StringBuilderCache.release(sb));
            return;
        }
        C852320XOx.LJIILJJIL();
        final C0XPC c0xpcLIZJ = c852320XOx.LIZJ();
        C1BQX c1bqx2 = C1BQX.LIZIZ;
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("start hot switch, hash = ");
        if (c0xpcLIZJ != null) {
            strLIZIZ = c0xpcLIZJ.LIZIZ();
        } else {
            strLIZIZ = null;
        }
        sb2.append(strLIZIZ);
        sb2.append(", type = ");
        sb2.append(this.b);
        c1bqx2.LIZLLL("HomeSideBarLogicManager", StringBuilderCache.release(sb2));
        if (c0xpcLIZJ != null) {
            final HomeSideBarLogicManager homeSideBarLogicManager = this.c;
            final int i = this.b;
            ThreadUtils.runOnUiThread(new Runnable() { // from class: X.0XRD
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    HomeSideBarContainerViewModel homeSideBarContainerViewModel = homeSideBarLogicManager.d;
                    if (homeSideBarContainerViewModel == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("sideBarViewModel");
                        homeSideBarContainerViewModel = null;
                    }
                    C0XPC data = c0xpcLIZJ;
                    int i2 = i;
                    homeSideBarContainerViewModel.getClass();
                    Intrinsics.checkNotNullParameter(data, "data");
                    homeSideBarContainerViewModel.al1(false, data, i2);
                }
            });
        }
    }
}
