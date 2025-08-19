package X;

import android.os.SystemClock;
import android.util.LruCache;
import com.bytedance.ies.im.core.exp.ImSdkSlowDbOpCostLimitSettings;
import com.bytedance.ott.sourceui.api.CastSourceUIManager;
import com.ss.android.ugc.aweme.longervideo.landscape.cast.utils.CastUtils;
import com.ss.android.ugc.aweme.projectscreen_api.init.CastUIInitHelper;

/* renamed from: X.0930, reason: invalid class name */
/* loaded from: classes45.dex */
public final class AnonymousClass0930 {
    public static long LIZ;

    public static void LIZIZ() {
        LruCache<String, String> lruCache = CastUtils.LIZ;
        if (!C395601Yx.LIZ()) {
            return;
        }
        CastSourceUIManager castSourceUIManager = CastSourceUIManager.INSTANCE;
        if (!castSourceUIManager.isCasting()) {
            castSourceUIManager.stopPreSearchDevice();
            LIZ = -1L;
        }
    }

    public static void LIZ() {
        LruCache<String, String> lruCache = CastUtils.LIZ;
        if (!C395601Yx.LIZ() || SystemClock.uptimeMillis() - LIZ < ImSdkSlowDbOpCostLimitSettings.DEFAULT) {
            return;
        }
        LIZ = SystemClock.uptimeMillis();
        CastUIInitHelper.INSTANCE.initCastUI();
        CastSourceUIManager.INSTANCE.preSearchDevice();
    }
}
