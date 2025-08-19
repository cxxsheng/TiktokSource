package X;

import com.bytedance.android.live.core.setting.LiveInfraSettingKeys;
import com.bytedance.android.live.core.tetris.ComponentManagerABHelper;
import com.bytedance.android.livesdk.chatroom.broadcast.interact.AnchorPortraitInteractionFragment;
import com.bytedance.android.livesdk.chatroom.broadcast.interact.AnchorPortraitMediaReviewFragment;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.05yR, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes34.dex */
public final class C1569205yR {
    @JvmStatic
    public static final C04QX LIZ(boolean z, C1569305yS initParams) {
        C04QX anchorPortraitInteractionFragment;
        Intrinsics.checkNotNullParameter(initParams, "initParams");
        if (!z) {
            Boolean value = LiveInfraSettingKeys.LIVE_INTERACTION_FRAMEWORK_OPT.getValue();
            Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
            if (value.booleanValue() && ComponentManagerABHelper.LIZ() && ComponentManagerABHelper.LIZ() && ComponentManagerABHelper.LJ().getEnableRoomScene() && ComponentManagerABHelper.LIZJ()) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("create new interaction fragment, room is ");
                sb.append(initParams.LIZJ.getId());
                C1633706Lc.LIZIZ(StringBuilderCache.release(sb));
                return new C1569105yQ(initParams);
            }
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("create old interaction fragment, room is ");
        sb2.append(initParams.LIZJ.getId());
        C1633706Lc.LIZIZ(StringBuilderCache.release(sb2));
        if (z) {
            anchorPortraitInteractionFragment = new AnchorPortraitMediaReviewFragment();
        } else {
            anchorPortraitInteractionFragment = new AnchorPortraitInteractionFragment();
        }
        anchorPortraitInteractionFragment.setData(initParams.LIZ, true, initParams.LJII, initParams.LIZLLL);
        anchorPortraitInteractionFragment.setDataContext(initParams.LIZIZ);
        anchorPortraitInteractionFragment.setLiveMode(initParams.LJ);
        anchorPortraitInteractionFragment.setLiveStream(initParams.LJFF);
        anchorPortraitInteractionFragment.setLiveVideoClientFactory(initParams.LJI);
        return anchorPortraitInteractionFragment;
    }
}
