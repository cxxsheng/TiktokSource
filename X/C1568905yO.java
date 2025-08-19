package X;

import com.bytedance.android.live.commonui.LiveSettingKeys;
import com.bytedance.android.live.core.setting.LiveInfraSettingKeys;
import com.bytedance.android.live.core.tetris.ComponentManagerABHelper;
import com.bytedance.android.live.core.utils.screen.FoldScreenUtils;
import com.bytedance.android.livesdk.chatroom.interact.AudienceLandscapeInteractionFragment;
import com.bytedance.android.livesdk.chatroom.interact.AudiencePortraitInteractionFragment;
import com.bytedance.android.livesdk.padutils.PadConfigUtils;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.05yO, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes34.dex */
public final class C1568905yO {
    @JvmStatic
    public static final C04QX LIZ(C1568805yN initParams) {
        C04QX audienceLandscapeInteractionFragment;
        Intrinsics.checkNotNullParameter(initParams, "initParams");
        Boolean value = LiveInfraSettingKeys.LIVE_INTERACTION_FRAMEWORK_OPT.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        if (value.booleanValue() && ComponentManagerABHelper.LIZ() && ComponentManagerABHelper.LIZ() && ComponentManagerABHelper.LJ().getEnableRoomScene() && ComponentManagerABHelper.LIZJ()) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("create new interaction fragment, room is ");
            sb.append(initParams.LIZJ.getId());
            C1633706Lc.LIZIZ(StringBuilderCache.release(sb));
            return new C1569005yP(initParams);
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("create old interaction fragment, room is ");
        sb2.append(initParams.LIZJ.getId());
        C1633706Lc.LIZIZ(StringBuilderCache.release(sb2));
        Room room = initParams.LIZJ;
        boolean z = initParams.LJI;
        C1116204Ib c1116204Ib = initParams.LJIIIZ;
        if (PadConfigUtils.LIZJ()) {
            audienceLandscapeInteractionFragment = new AudiencePortraitInteractionFragment(c1116204Ib);
        } else if ((LiveSettingKeys.LIVE_VS_FOLD_FIX_CONFIG.getValue().getEnable() && room.isMergeVSRoom() && FoldScreenUtils.LIZ() == 0) || z) {
            audienceLandscapeInteractionFragment = new AudiencePortraitInteractionFragment(c1116204Ib);
        } else {
            audienceLandscapeInteractionFragment = new AudienceLandscapeInteractionFragment(c1116204Ib);
        }
        audienceLandscapeInteractionFragment.registerInteractionListener(initParams.LJIIIIZZ);
        if (audienceLandscapeInteractionFragment.isAudiencePortrait()) {
            audienceLandscapeInteractionFragment.setNestedOutside(initParams.LJFF);
        }
        audienceLandscapeInteractionFragment.setData(initParams.LIZ, false, initParams.LJII, initParams.LIZLLL);
        audienceLandscapeInteractionFragment.setDataContext(initParams.LIZIZ);
        audienceLandscapeInteractionFragment.setRoomLogger(initParams.LJIIJ);
        audienceLandscapeInteractionFragment.setLiveMode(initParams.LJ);
        return audienceLandscapeInteractionFragment;
    }
}
