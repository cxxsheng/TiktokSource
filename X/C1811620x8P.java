package X;

import com.bytedance.android.xr.fusion.XrAvCallActivity;
import com.bytedance.android.xr.fusion.business.XrGameSceneManager;
import com.bytedance.android.xr.fusion.feedshare.XrFeedShareSceneManager;
import com.bytedance.android.xr.fusion.feedshare.XrModifyVolumeDialog;
import com.bytedance.android.xr.group.room.XrRoomInfo;
import com.bytedance.android.xr.log.XrRtcLogger;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.lego.experiment.PageSessionHandleDelay;
import java.lang.ref.WeakReference;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0x8P, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public final class C1811620x8P {
    public C0OA2 LIZ;
    public WeakReference<XrModifyVolumeDialog> LIZIZ;

    static {
        new Object() { // from class: X.0x8Q
        };
    }

    public final void LIZ(XrAvCallActivity currentActivity, InterfaceC1811970x8y interfaceC1811970x8y, XrRoomInfo xrRoomInfo) {
        boolean z;
        XrGameSceneManager xrGameSceneManagerLJIJJLI;
        XrGameSceneManager xrGameSceneManagerLJIJJLI2;
        Intrinsics.checkNotNullParameter(currentActivity, "currentActivity");
        if (xrRoomInfo != null && (xrGameSceneManagerLJIJJLI2 = xrRoomInfo.LJIJJLI()) != null && xrGameSceneManagerLJIJJLI2.LJIIJ()) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            C1815710xF0 c1815710xF0 = C1815710xF0.LIZJ;
            int i = c1815710xF0.LIZIZ().getInt("EFFECT_GAME_BUBBLE_SHOW_COUNT", 0);
            boolean z2 = c1815710xF0.LIZIZ().getBoolean("FEED_SHARE_PANEL_VIEW", false);
            XrRtcLogger xrRtcLogger = XrRtcLogger.LIZ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("tryShowVolumeBubbleTips bubbleShowCount = ");
            sb.append(i);
            sb.append(", hasShowVolumePanel = ");
            sb.append(z2);
            C1822560xQ3.LIZLLL(xrRtcLogger, null, "FeedShareVolumeUIService", StringBuilderCache.release(sb), 1);
            if (!z2 && i < 1 && xrRoomInfo != null && (xrGameSceneManagerLJIJJLI = xrRoomInfo.LJIJJLI()) != null && xrGameSceneManagerLJIJJLI.LJIIJ()) {
                C0OA2 c0oa2 = this.LIZ;
                if ((c0oa2 != null && c0oa2.isShowing()) || interfaceC1811970x8y == null) {
                    return;
                }
                C0OA4 c0oa4 = new C0OA4(currentActivity);
                c0oa4.LJIIIIZZ = true;
                String string = currentActivity.getString(R.string.__res_0x7f11baf6);
                Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                c0oa4.LJIIJ = string;
                c0oa4.LJII = PageSessionHandleDelay.DEFAULT;
                c0oa4.LIZLLL = false;
                c0oa4.LJIJ = false;
                c0oa4.LJFF = -370;
                c0oa4.LIZIZ = 360.0f;
                C0OA2 c0oa22 = new C0OA2(c0oa4);
                this.LIZ = c0oa22;
                c0oa22.getContentView().measure(Integer.MIN_VALUE, Integer.MIN_VALUE);
                C1811010x7Q.LIZ(c0oa22, 150, interfaceC1811970x8y.getView(), 80);
                c1815710xF0.LIZIZ().LIZ(Integer.valueOf(i + 1), "EFFECT_GAME_BUBBLE_SHOW_COUNT");
                return;
            }
            return;
        }
        XrFeedShareSceneManager.a.getClass();
        if (XrFeedShareSceneManager.LJJIIJ()) {
            return;
        }
        C1815710xF0 c1815710xF02 = C1815710xF0.LIZJ;
        int i2 = c1815710xF02.LIZIZ().getInt("FEED_SHARE_BUBBLE_SHOW_COUNT", 0);
        long j = c1815710xF02.LIZIZ().getLong("FEED_SHARE_BUBBLE_SHOW_TIME", 0L);
        long jCurrentTimeMillis = System.currentTimeMillis();
        long j2 = (jCurrentTimeMillis - j) / 86400000;
        boolean z3 = c1815710xF02.LIZIZ().getBoolean("FEED_SHARE_PANEL_VIEW", false);
        XrRtcLogger xrRtcLogger2 = XrRtcLogger.LIZ;
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("tryShowVolumeBubbleTips bubbleShowCount = ");
        sb2.append(i2);
        sb2.append(", hasShowVolumePanel = ");
        sb2.append(z3);
        sb2.append("timeDiff = ");
        sb2.append(j2);
        C1822560xQ3.LIZLLL(xrRtcLogger2, null, "FeedShareVolumeUIService", StringBuilderCache.release(sb2), 1);
        if (z3 || i2 >= 3 || j2 < 1 || !XrFeedShareSceneManager.LJJI()) {
            return;
        }
        C0OA2 c0oa23 = this.LIZ;
        if ((c0oa23 == null || !c0oa23.isShowing()) && interfaceC1811970x8y != null) {
            C0OA4 c0oa42 = new C0OA4(currentActivity);
            c0oa42.LJIIIIZZ = true;
            String string2 = currentActivity.getString(R.string.__res_0x7f11baf8);
            Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
            c0oa42.LJIIJ = string2;
            c0oa42.LJII = PageSessionHandleDelay.DEFAULT;
            c0oa42.LIZLLL = false;
            c0oa42.LJIJ = false;
            c0oa42.LJFF = -370;
            c0oa42.LIZIZ = 360.0f;
            C0OA2 c0oa24 = new C0OA2(c0oa42);
            this.LIZ = c0oa24;
            c0oa24.getContentView().measure(Integer.MIN_VALUE, Integer.MIN_VALUE);
            C1811010x7Q.LIZ(c0oa24, 250, interfaceC1811970x8y.getView(), 80);
            c1815710xF02.LIZIZ().LIZ(Integer.valueOf(i2 + 1), "FEED_SHARE_BUBBLE_SHOW_COUNT");
            c1815710xF02.LIZIZ().LIZ(Long.valueOf(jCurrentTimeMillis), "FEED_SHARE_BUBBLE_SHOW_TIME");
        }
    }
}
