package X;

import com.bytedance.android.live.uikit.base.LiveFlavorUtils;
import com.bytedance.android.livesdk.config.ENABLE_LOCAL_LIFE_INDEPENDENT_MODULE;
import com.bytedance.android.livesdkapi.depend.model.live.LiveMode;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0786, reason: invalid class name */
/* loaded from: classes34.dex */
public final class AnonymousClass0786 {
    public static boolean LIZ(LiveMode liveMode) {
        if (liveMode == LiveMode.VIDEO && LiveFlavorUtils.isDouyinOrHuoshan && Intrinsics.areEqual(ENABLE_LOCAL_LIFE_INDEPENDENT_MODULE.INSTANCE.getValue(), Boolean.TRUE)) {
            return true;
        }
        return false;
    }
}
