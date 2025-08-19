package X;

import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.livesdk.config.SSettingKey;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.06TQ, reason: invalid class name */
/* loaded from: classes34.dex */
public final class C06TQ {
    public static final /* synthetic */ int LIZ = 0;

    public static final Boolean LIZ() {
        return new SSettingKey<Boolean>() { // from class: X.06TR
            {
                Boolean bool = Boolean.TRUE;
            }
        }.getValue();
    }

    @JvmStatic
    public static final void LIZIZ(String info) {
        Intrinsics.checkNotNullParameter(info, "info");
        ALogger.i("LiveWelfare", info);
    }
}
