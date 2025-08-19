package com.bytedance.android.btm.impl;

import X.C2303321Ez1;
import android.os.SystemClock;
import com.bytedance.android.btm.api.BtmLaunchApi;
import com.bytedance.android.btm.api.inner.ALogger;
import com.bytedance.android.btm.api.page.lifecycle.IBtmPageCallback;
import com.bytedance.android.btm.impl.page.BufferQueue;
import com.bytedance.android.btm.impl.page.unknown.UnionChainRecorder;
import com.bytedance.android.btm.impl.setting.BtmSetting;
import com.xiaomi.mipush.sdk.Constants;
import kotlin.Lazy;
import kotlin.jvm.internal.AFLambdaS348S0000000_50;

/* loaded from: classes47.dex */
public final class BtmLaunchImpl implements BtmLaunchApi, IBtmPageCallback {
    public static volatile boolean LIZ;
    public static final BtmLaunchImpl LIZIZ = new BtmLaunchImpl();

    @Override // com.bytedance.android.btm.api.page.lifecycle.IBtmPageCallback
    public final void onPageCreated(Object obj) {
    }

    @Override // com.bytedance.android.btm.api.page.lifecycle.IBtmPageCallback
    public final void onPageDestroyed(Object obj) {
    }

    @Override // com.bytedance.android.btm.api.page.lifecycle.IBtmPageCallback
    public final void onPageResumed(Object obj) {
    }

    @Override // com.bytedance.android.btm.api.BtmLaunchApi
    public final void onAppExit() {
        LIZ = true;
        ALogger.INSTANCE.btm("BtmLaunchImpl_onAppExit", false, AFLambdaS348S0000000_50.get$arr$(105));
    }

    @Override // com.bytedance.android.btm.api.BtmLaunchApi
    public final String getLaunchMode() {
        long j = C2303321Ez1.LJ;
        if (j > 0 && SystemClock.elapsedRealtime() - j > 5000) {
            int iLJJLIIIJILLIZJL = C2303321Ez1.LIZIZ().LJJLIIIJILLIZJL();
            if (iLJJLIIIJILLIZJL <= 1) {
                if (iLJJLIIIJILLIZJL == 1 && SystemClock.elapsedRealtime() - C2303321Ez1.LIZIZ().LJJLIL() >= Constants.ASSEMBLE_PUSH_RETRY_INTERVAL) {
                    return "hot";
                }
                return "warm";
            }
            return "hot";
        }
        return "cold";
    }

    @Override // com.bytedance.android.btm.api.page.lifecycle.IBtmPageCallback
    public final void onPagePaused(Object obj) {
        if (LIZ) {
            LIZ = false;
            ALogger.INSTANCE.btm("BtmLaunchImpl_onPagePaused", false, AFLambdaS348S0000000_50.get$arr$(106));
            String str = BufferQueue.LIZ;
            BufferQueue.LJII.clear();
            C2303321Ez1.LJFF.LIZJ().LJFF.clear();
            Lazy lazy = UnionChainRecorder.LIZ;
            if (BtmSetting.LIZLLL.LIZIZ().LIZJ().LJJIL() == 1) {
                UnionChainRecorder.LIZLLL.clear();
            }
        }
    }
}
