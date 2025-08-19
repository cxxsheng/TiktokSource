package X;

import com.bytedance.android.live.effect.api.LiveEffectContextFactoryDelegate$Type;
import com.bytedance.android.live.effect.base.setting.LiveEffectSettings;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0nHj, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1433000nHj {
    public static void LIZ(Function0 operation) {
        Intrinsics.checkNotNullParameter(operation, "operation");
        if (LiveEffectSettings.LIVE_ENABLE_STICKER_DATA_PRE_LOAD_OPTIMIZE.getValue().booleanValue()) {
            if (InterfaceC1432320nGd.LIZJ.LIZ(LiveEffectContextFactoryDelegate$Type.DEFAULT).booleanValue()) {
                operation.invoke();
                return;
            }
            return;
        }
        operation.invoke();
    }
}
