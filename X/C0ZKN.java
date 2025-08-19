package X;

import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.platformplayer.layout.LivePlayerWidget;
import com.bytedance.android.livesdk.config.SSettingKey;
import com.bytedance.android.livesdk.padutils.PadConfigUtils;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.livesdkapi.roomplayer.AbsLivePlayerView;
import com.bytedance.android.livesdkapi.roomplayer.ILivePlayerClient;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0ZKN, reason: invalid class name */
/* loaded from: classes16.dex */
public final class C0ZKN {
    public static final boolean LIZIZ(LivePlayerWidget livePlayerWidget) {
        Integer value;
        Room roomLJJJ;
        Intrinsics.checkNotNullParameter(livePlayerWidget, "<this>");
        if (PadConfigUtils.LIZJ() || (value = new SSettingKey<Integer>() { // from class: X.04Tu
        }.getValue()) == null) {
            return false;
        }
        if (value.intValue() == 2) {
            return true;
        }
        if (value.intValue() != 1 || (roomLJJJ = livePlayerWidget.Xh().LJJJ()) == null) {
            return false;
        }
        return roomLJJJ.isMergeVSRoom();
    }

    public static final void LIZ(LivePlayerWidget livePlayerWidget) {
        ILivePlayerClient client;
        ILivePlayerClient client2;
        Intrinsics.checkNotNullParameter(livePlayerWidget, "<this>");
        Pair<Integer, Integer> pair = livePlayerWidget.T1;
        if (pair == null || livePlayerWidget.V1 == null) {
            return;
        }
        Intrinsics.checkNotNull(pair);
        int iIntValue = pair.getFirst().intValue();
        Pair<Integer, Integer> pair2 = livePlayerWidget.V1;
        Intrinsics.checkNotNull(pair2);
        if (iIntValue <= pair2.getFirst().intValue()) {
            Pair<Integer, Integer> pair3 = livePlayerWidget.T1;
            Intrinsics.checkNotNull(pair3);
            int iIntValue2 = pair3.getSecond().intValue();
            Pair<Integer, Integer> pair4 = livePlayerWidget.V1;
            Intrinsics.checkNotNull(pair4);
            if (iIntValue2 <= pair4.getSecond().intValue()) {
                AbsLivePlayerView playerView = livePlayerWidget.getPlayerView();
                if (playerView != null && (client2 = playerView.getClient()) != null) {
                    client2.setEnableSr(true);
                }
                ALogger.d("VerticleSrOptimize", "开启超分");
                return;
            }
        }
        AbsLivePlayerView playerView2 = livePlayerWidget.getPlayerView();
        if (playerView2 != null && (client = playerView2.getClient()) != null) {
            client.setEnableSr(false);
        }
        ALogger.d("VerticleSrOptimize", "关闭超分");
    }

    public static final void LIZJ(LivePlayerWidget livePlayerWidget, Pair<Integer, Integer> size, Integer num) {
        Intrinsics.checkNotNullParameter(livePlayerWidget, "<this>");
        Intrinsics.checkNotNullParameter(size, "size");
        if (size.getFirst().intValue() > 0 && size.getSecond().intValue() > 0) {
            livePlayerWidget.V1 = size;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("handleViewSizeChange=");
            sb.append(size);
            sb.append(",ori=");
            sb.append(num);
            ALogger.d("VerticleSrOptimize", StringBuilderCache.release(sb));
            LIZ(livePlayerWidget);
        }
    }
}
