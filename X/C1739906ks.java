package X;

import android.content.Context;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.graphics.RectF;
import android.view.View;
import androidx.fragment.app.FragmentActivity;
import com.bytedance.android.live.commonui.LiveSettingKeys;
import com.bytedance.android.live.core.setting.SettingKey;
import com.bytedance.android.live.core.utils.screen.FoldScreenUtils;
import com.bytedance.android.live.matchroom.MatchRoomLandScapeAnimUtil;
import com.bytedance.android.livesdk.chatroom.ui.VideoViewParams;
import com.bytedance.android.livesdk.chatroom.vs_base.base.ReplayFragmentScope;
import com.bytedance.android.livesdk.chatroom.vs_base.base.util.ReplayRoomFragmentScopeUtil;
import com.bytedance.android.livesdk.chatroom.vs_base.ui.uistate.ReplayStatusBarUIState;
import com.bytedance.android.livesdk.chatroom.vs_base.util.UtilityKotlinExtentionsKt;
import com.bytedance.android.livesdk.padutils.PadConfigUtils;
import com.bytedance.android.livesdkapi.model.VSFoldFixConfig;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.videoshop.context.VideoContext;
import com.ss.android.videoshop.mediaview.LayerHostMediaLayout;
import com.ss.android.videoshop.mediaview.SimpleMediaView;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;
import t.TimonTransmit;

/* renamed from: X.06ks, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes34.dex */
public final class C1739906ks extends AbstractC1711206gF {
    public final float LJIILLIIL() {
        if (LJIIL() && !LJII()) {
            return 74.0f;
        }
        return 0.0f;
    }

    public static VideoViewParams LJIJ() {
        int i;
        int i2 = C1621630sBy.LJIILL(C1621630sBy.LJI()).widthPixels;
        int i3 = (int) (C1621630sBy.LJIILL(C1621630sBy.LJI()).widthPixels / 1.7777778f);
        if (PadConfigUtils.LIZJ()) {
            i = 90;
        } else {
            i = 94;
        }
        return new VideoViewParams(i2, i3, UtilityKotlinExtentionsKt.LIZJ(i), 0.0f);
    }

    public final VideoViewParams LJIIZILJ(Context context, DataCenter dataCenter) {
        int iLJIILL;
        int iLIZJ;
        int iLJIILL2;
        if ((LIZIZ() && C1621630sBy.LJIJI().getConfiguration().orientation == 2) || LJ()) {
            ReplayFragmentScope replayFragmentScope = ReplayRoomFragmentScopeUtil.LIZ;
            iLJIILL = ((C1739606kp) ReplayRoomFragmentScopeUtil.LIZ(C1739606kp.class)).LJIILLIIL(context);
            iLIZJ = C1621630sBy.LIZJ(LJIILLIIL());
        } else {
            ReplayFragmentScope replayFragmentScope2 = ReplayRoomFragmentScopeUtil.LIZ;
            iLJIILL = ((C1739606kp) ReplayRoomFragmentScopeUtil.LIZ(C1739606kp.class)).LJIILL(context);
            iLIZJ = C1621630sBy.LIZJ(LJIILLIIL());
        }
        int i = iLJIILL - iLIZJ;
        if (!LJ()) {
            iLJIILL2 = ((C1739606kp) ReplayRoomFragmentScopeUtil.LIZ(C1739606kp.class)).LJIILLIIL(context);
        } else {
            iLJIILL2 = ((C1739606kp) ReplayRoomFragmentScopeUtil.LIZ(C1739606kp.class)).LJIILL(context);
        }
        return new VideoViewParams(iLJIILL2, i - ((ReplayStatusBarUIState) ReplayRoomFragmentScopeUtil.LIZ(ReplayStatusBarUIState.class)).LJIIZILJ(context, dataCenter, LJ()), 0, 0.0f);
    }

    public final VideoViewParams LJIJJ(Context context, DataCenter dataCenter) {
        int iLJIILL;
        LayerHostMediaLayout layerHostMediaLayout;
        RectF textureRealRectF;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(dataCenter, "dataCenter");
        SettingKey<VSFoldFixConfig> settingKey = LiveSettingKeys.LIVE_VS_FOLD_FIX_CONFIG;
        if (settingKey.getValue().getEnable() && LIZIZ() && LJI()) {
            return LJIJ();
        }
        if ((LJII() || (settingKey.getValue().getEnable() && LIZIZ())) && (LJIIL() || LIZJ())) {
            return LJIIZILJ(context, dataCenter);
        }
        if (LIZJ()) {
            if (LJ()) {
                iLJIILL = C847640X6x.LJII();
            } else {
                ReplayFragmentScope replayFragmentScope = ReplayRoomFragmentScopeUtil.LIZ;
                iLJIILL = ((C1739606kp) ReplayRoomFragmentScopeUtil.LIZ(C1739606kp.class)).LJIILL(context);
            }
            VideoContext videoContext = VideoContext.getVideoContext(context);
            if (videoContext != null && (layerHostMediaLayout = videoContext.getLayerHostMediaLayout()) != null && (textureRealRectF = layerHostMediaLayout.getTextureRealRectF()) != null) {
                return new VideoViewParams(MathKt__MathJVMKt.roundToInt((iLJIILL * 1.7777778f) + 0.5d), iLJIILL, 0, textureRealRectF.left);
            }
            return new VideoViewParams(MathKt__MathJVMKt.roundToInt(iLJIILL * 1.7777778f), iLJIILL, 0, 0.0f);
        }
        if (LJIIL()) {
            return LJIIZILJ(context, dataCenter);
        }
        if (LJI() && LJ()) {
            int i = C1621630sBy.LJIILL(C1621630sBy.LJI()).widthPixels - C1711106gE.LIZ;
            return new VideoViewParams(i, (int) (i / 1.7777778f), 0, 0.0f);
        }
        return LJIJ();
    }

    public final void LJIILL(final View view, final SimpleMediaView simpleMediaView, boolean z) {
        Intrinsics.checkNotNullParameter(simpleMediaView, "simpleMediaView");
        if (z) {
            if (LJIIIIZZ() && view != null) {
                TimonTransmit.android_view_View_post(view, new Runnable() { // from class: X.06ky
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        C1HSV textureContainer;
                        Object videoView;
                        boolean z2;
                        LayerHostMediaLayout layerHostMediaLayout = simpleMediaView.getLayerHostMediaLayout();
                        FragmentActivity fragmentActivity = null;
                        if (layerHostMediaLayout != null && (textureContainer = layerHostMediaLayout.getTextureContainer()) != null && (videoView = textureContainer.getVideoView()) != null) {
                            View view2 = view;
                            C1739906ks c1739906ks = this;
                            MatchRoomLandScapeAnimUtil matchRoomLandScapeAnimUtil = MatchRoomLandScapeAnimUtil.LIZ;
                            matchRoomLandScapeAnimUtil.getClass();
                            MatchRoomLandScapeAnimUtil.LJIIZILJ((View) videoView);
                            Context context = view2.getContext();
                            if (context instanceof FragmentActivity) {
                                fragmentActivity = (FragmentActivity) context;
                            }
                            matchRoomLandScapeAnimUtil.getClass();
                            MatchRoomLandScapeAnimUtil.LJIILJJIL(fragmentActivity);
                            if (!c1739906ks.LJII() && (!LiveSettingKeys.LIVE_VS_FOLD_FIX_CONFIG.getValue().getEnable() || !FoldScreenUtils.LJ())) {
                                z2 = true;
                            } else {
                                z2 = false;
                            }
                            MatchRoomLandScapeAnimUtil.LJIILL(z2);
                        }
                    }
                });
                return;
            }
            return;
        }
        MatchRoomLandScapeAnimUtil.LIZ.getClass();
        MatchRoomLandScapeAnimUtil.LJIIJJI(0L);
    }

    public final void LJIJI(SimpleMediaView simpleMediaView, Context context, boolean z) {
        Configuration configuration;
        LayerHostMediaLayout layerHostMediaLayout;
        Resources resources;
        if (simpleMediaView == null) {
            return;
        }
        if (LiveSettingKeys.LIVE_VS_FOLD_FIX_CONFIG.getValue().getEnable() && LJIIL() && FoldScreenUtils.LJ()) {
            LayerHostMediaLayout layerHostMediaLayout2 = simpleMediaView.getLayerHostMediaLayout();
            if (layerHostMediaLayout2 != null) {
                layerHostMediaLayout2.setTextureLayout(0);
                return;
            }
            return;
        }
        if ((LJIIL() || z) && !LJII()) {
            if (context != null && (resources = context.getResources()) != null) {
                configuration = resources.getConfiguration();
            } else {
                configuration = null;
            }
            if (!C06JG.LIZIZ(configuration) && (layerHostMediaLayout = simpleMediaView.getLayerHostMediaLayout()) != null) {
                layerHostMediaLayout.setTextureLayout(2);
            }
        }
    }
}
