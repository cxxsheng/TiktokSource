package X;

import android.app.Activity;
import android.content.Context;
import android.graphics.Rect;
import com.GlobalProxyLancet;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.memoryx.StringBuilderCache;

/* renamed from: X.06kp, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes34.dex */
public final class C1739606kp extends AbstractC1711206gF {
    public int LIZJ = -1;
    public int LIZLLL = -1;

    public final int LJIILL(Context context) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("playFragmentLongSide context ");
        sb.append(context);
        sb.append(", playFragmentLongSide ");
        sb.append(this.LIZJ);
        ALogger.d("ReplayPlayFragmentUIState", StringBuilderCache.release(sb));
        int i = this.LIZJ;
        if (i <= 0) {
            Rect rect = new Rect();
            if (context instanceof Activity) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_IpcLancet_getWindowVisibleDisplayFrame(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(((Activity) context).getWindow()), rect);
            }
            return rect.height();
        }
        return i;
    }

    public final int LJIILLIIL(Context context) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("playFragmentShortSide context ");
        sb.append(context);
        sb.append(", playFragmentShortSide ");
        sb.append(this.LIZLLL);
        ALogger.d("ReplayPlayFragmentUIState", StringBuilderCache.release(sb));
        int i = this.LIZLLL;
        if (i <= 0) {
            Rect rect = new Rect();
            if (context instanceof Activity) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_IpcLancet_getWindowVisibleDisplayFrame(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(((Activity) context).getWindow()), rect);
            }
            return rect.width();
        }
        return i;
    }
}
