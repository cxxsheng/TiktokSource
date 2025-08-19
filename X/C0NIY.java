package X;

import com.bytedance.ies.abmock.SettingsManager;
import com.ss.android.ugc.aweme.commerce.sdk.mall.preload.MallPreloadClassKt;
import com.ss.android.ugc.aweme.commerce.sdk.mall.preload.MixedMallPreloadUtil;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;

/* renamed from: X.0NIY, reason: invalid class name */
/* loaded from: classes7.dex */
public final class C0NIY implements Runnable {
    public static final C0NIY a = new C0NIY();
    public CallbackRunnable _d_p;

    @Override // java.lang.Runnable
    public final void run() {
        if (SettingsManager.getInstance().getIntValue("mall_preload_lego_task_timing", 1) == 2) {
            MixedMallPreloadUtil.LJIIJ(MixedMallPreloadUtil.LIZ, false, false, false, null, 31);
            MallPreloadClassKt.LIZ();
        }
    }
}
