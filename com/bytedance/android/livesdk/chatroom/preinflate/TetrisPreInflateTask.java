package com.bytedance.android.livesdk.chatroom.preinflate;

import android.content.Context;
import androidx.appcompat.app.AppCompatActivity;
import com.bytedance.android.live.core.performance.layer.LayerFrameworkOptHelper;
import com.bytedance.android.live.core.setting.LiveInfraSettingKeys;
import com.bytedance.android.live.core.tetris.layer.LayerLog;
import com.bytedance.android.live.core.tetris.layout.IViewPool;
import com.bytedance.android.live.core.tetris.layout.ViewPools;
import com.bytedance.android.live.core.tetris.utils.TetrisOptABHelper;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS298S0000000_2;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes34.dex */
public final class TetrisPreInflateTask {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS298S0000000_2.get$arr$(56));

    public static void LIZ(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        LayerFrameworkOptHelper.LIZ.getClass();
        if (!LayerFrameworkOptHelper.LIZ() || !LiveInfraSettingKeys.LIVE_LAYER_FRAMEWORK_OPT.getValue().LJ() || TetrisOptABHelper.INSTANCE.enablePreloadForTetrisLayoutInRoom()) {
            return;
        }
        boolean z = context instanceof AppCompatActivity;
        IViewPool iViewPoolObtainViewPool = ViewPools.obtainViewPool((AppCompatActivity) context);
        int offScreenCache = iViewPoolObtainViewPool.getOffScreenCache();
        for (int i = 0; i < offScreenCache; i++) {
            for (Map.Entry entry : ((Map) LIZ.getValue()).entrySet()) {
                if (iViewPoolObtainViewPool.getCacheCount(((Number) entry.getKey()).intValue()) <= 1) {
                    iViewPoolObtainViewPool.preInflateWithParentClass(((Number) entry.getKey()).intValue(), (Class) entry.getValue());
                }
            }
        }
    }

    public static void LIZIZ(AppCompatActivity context) {
        Intrinsics.checkNotNullParameter(context, "context");
        if (!TetrisOptABHelper.INSTANCE.enablePreload()) {
            return;
        }
        LayerLog.LIZ.trace("on preview pre inflate of tetris");
        IViewPool iViewPoolObtainUniversalViewPool = ViewPools.obtainUniversalViewPool(context);
        int offScreenCache = iViewPoolObtainUniversalViewPool.getOffScreenCache();
        for (int i = 0; i < offScreenCache; i++) {
            for (Map.Entry entry : ((Map) LIZ.getValue()).entrySet()) {
                if (iViewPoolObtainUniversalViewPool.getCacheCount(((Number) entry.getKey()).intValue()) <= 2) {
                    iViewPoolObtainUniversalViewPool.preInflateWithParentClass(((Number) entry.getKey()).intValue(), (Class) entry.getValue());
                }
            }
        }
    }
}
