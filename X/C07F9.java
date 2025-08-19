package X;

import android.view.ViewTreeObserver;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.matchroom.MatchRoomLandScapeAnimUtil;
import com.bytedance.memoryx.StringBuilderCache;

/* renamed from: X.07F9, reason: invalid class name */
/* loaded from: classes34.dex */
public final class C07F9 implements ViewTreeObserver.OnWindowFocusChangeListener {
    public static final C07F9 a = new C07F9();

    @Override // android.view.ViewTreeObserver.OnWindowFocusChangeListener
    public final void onWindowFocusChanged(boolean z) {
        MatchRoomLandScapeAnimUtil matchRoomLandScapeAnimUtil = MatchRoomLandScapeAnimUtil.LIZ;
        matchRoomLandScapeAnimUtil.getClass();
        if (!MatchRoomLandScapeAnimUtil.LIZIZ) {
            return;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("window focus change, current:");
        sb.append(z);
        ALogger.i("MatchRoomAnimUtil", StringBuilderCache.release(sb));
        MatchRoomLandScapeAnimUtil.LJIIIZ = Boolean.valueOf(z);
        if (z) {
            matchRoomLandScapeAnimUtil.getClass();
            if (MatchRoomLandScapeAnimUtil.LIZLLL != 0) {
                matchRoomLandScapeAnimUtil.LJJI();
            }
        }
    }
}
