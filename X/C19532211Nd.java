package X;

import android.text.TextUtils;
import com.bytedance.android.gamecp.business.orderdownload.GameOrderDownloadManager;
import com.bytedance.android.gamecp.business.orderdownload.api.entity.GameOrderDownloadLaunchType;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;

/* renamed from: X.11Nd, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes35.dex */
public final class C19532211Nd {
    public static final C19532311Ne LIZ = new InterfaceC19532411Nf() { // from class: X.11Ne
        @Override // X.InterfaceC19532411Nf
        public final void LIZ(final String str, final String str2) {
            C11L7.LIZ.LIZLLL(new Runnable() { // from class: X.11Nh
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    if (TextUtils.isEmpty(str)) {
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("前后台/亮灭屏切换触发，type");
                        sb.append(str2);
                        C11LO.LIZ("GameTimerAndWarmLaunchTriggerManager", StringBuilderCache.release(sb));
                        ((InterfaceC19532011Nb) GameOrderDownloadManager.LIZIZ.getValue()).LIZ(GameOrderDownloadLaunchType.WARM, null);
                        return;
                    }
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("定时任务触发 keyWithGameId = ");
                    sb2.append(str);
                    sb2.append(",type:");
                    sb2.append(str2);
                    C11LO.LIZ("GameTimerAndWarmLaunchTriggerManager", StringBuilderCache.release(sb2));
                    ((InterfaceC19532011Nb) GameOrderDownloadManager.LIZIZ.getValue()).LIZ(GameOrderDownloadLaunchType.TIMER, str);
                }
            }, true);
        }
    };
}
