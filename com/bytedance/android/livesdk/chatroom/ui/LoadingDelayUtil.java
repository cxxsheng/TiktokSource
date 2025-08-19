package com.bytedance.android.livesdk.chatroom.ui;

import X.InterfaceC212618182j;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.dux.drawable.DoubleColorBallAnimationViewOld;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.JvmStatic;

/* loaded from: classes43.dex */
public final class LoadingDelayUtil {
    static {
        new LoadingDelayUtil();
    }

    @JvmStatic
    public static final void init(final boolean z, final long j) {
        DoubleColorBallAnimationViewOld.setIsOpenInvalidateDelayExp(z);
        DoubleColorBallAnimationViewOld.setExpDelayTime(j);
        ALogger.d("LoadingDelayUtil", new InterfaceC212618182j() { // from class: X.0Fqy
            @Override // X.InterfaceC212618182j
            public final String generate() {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("setExpDelayTime = ");
                sb.append(j);
                sb.append(", setEnableInvalidateDelay =");
                sb.append(z);
                return StringBuilderCache.release(sb);
            }
        });
    }
}
