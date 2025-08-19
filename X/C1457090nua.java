package X;

import com.bytedance.android.live.broadcast.bgbroadcast.game.floatwindow.message.AutoDismissCountDownTimer;
import com.bytedance.android.live.broadcast.bgbroadcast.game.floatwindow.message.MessageCountDownTimer;
import com.bytedance.android.live.broadcast.bgbroadcast.game.floatwindow.message.NormalCountDownTimer;
import com.bytedance.android.live.broadcast.bgbroadcast.game.floatwindow.message.TimeFormatCountDownTimer;
import com.bytedance.android.live.broadcast.bgbroadcast.game.floatwindow.message.TimeLeftCountDownTimer;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0nua, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1457090nua {
    public static MessageCountDownTimer LIZ(int i, AbstractC1457100nub lifecycle) {
        Intrinsics.checkNotNullParameter(lifecycle, "lifecycle");
        if (i != 1) {
            if (i != 2) {
                if (i != 3) {
                    if (i != 4) {
                        return null;
                    }
                    return new NormalCountDownTimer(lifecycle);
                }
                return new AutoDismissCountDownTimer(lifecycle);
            }
            return new TimeLeftCountDownTimer(lifecycle);
        }
        return new TimeFormatCountDownTimer(lifecycle);
    }
}
