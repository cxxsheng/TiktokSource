package X;

import Y.ACListenerS41S0100000_3;
import android.view.View;
import android.widget.TextView;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.GlobalProxyLancet;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.tetris.widgets.LiveWidget;
import com.bytedance.android.livesdk.chatroom.vs_base.util.DataCenterExtensionsKt;
import com.bytedance.android.livesdk.chatroom.vs_base.util.UtilityKotlinExtentionsKt;
import com.bytedance.android.livesdk.chatroom.vsplayer.model.PlayerViewControl;
import com.bytedance.android.livesdk.padutils.PadConfigUtils;
import com.bytedance.android.livesdkapi.depend.model.live.episode.Episode;
import com.bytedance.android.livesdkapi.depend.model.live.episode.EpisodeMod;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.ss.android.ugc.aweme.R;
import kotlin.jvm.internal.Intrinsics;

@PlayerViewControl(key = PlayerViewControl.KEY.LandScapeEpisodeInfo, type = PlayerViewControl.Type.TOP)
/* renamed from: X.06Yy, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes34.dex */
public final class C1669706Yy extends LiveWidget implements InterfaceC18375071m {
    public TextView a;
    public View b;
    public View c;
    public View d;

    @Override // X.InterfaceC18375071m
    public final void Vy() {
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.livesdk.preview.merge.AbsMergeWidget, X.AbstractC925760a5b, com.bytedance.ies.sdk.widgets.Widget, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    @Override // com.bytedance.ies.sdk.widgets.Widget
    public final int getLayoutId() {
        if (PadConfigUtils.LIZJ()) {
            return R.layout.__res_0x7f0d40d9;
        }
        return R.layout.__res_0x7f0d40d8;
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.livesdk.preview.merge.AbsMergeWidget, com.bytedance.ies.sdk.widgets.Widget
    public final void onDestroy() {
        InterfaceC1679906bC interfaceC1679906bCLIZ;
        super.onDestroy();
        InterfaceC1669606Yx interfaceC1669606YxLJ = C1704906fE.LJ();
        if (interfaceC1669606YxLJ != null && (interfaceC1679906bCLIZ = interfaceC1669606YxLJ.LIZ(this.dataCenter)) != null) {
            interfaceC1679906bCLIZ.unregisterReplaySwitchListener(this);
        }
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.ies.sdk.widgets.Widget
    public final void onCreate() {
        InterfaceC1679906bC interfaceC1679906bCLIZ;
        Episode episodeLIZ;
        super.onCreate();
        View view = this.contentView;
        if (view != null) {
            this.d = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id._45g_res_0x7f0ac99f);
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id._45f_res_0x7f0ac99e);
            Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
            this.a = (TextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id._45e_res_0x7f0ac99d);
            Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(...)");
            this.b = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
            this.c = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id._45d_res_0x7f0ac99c);
        } else {
            ALogger.e("VSLandscapeEpisodeInfo", "ttlive_replay_landscape_info_pad load info failed cause of empty null data");
        }
        DataCenter dataCenter = this.dataCenter;
        if (dataCenter != null && (episodeLIZ = DataCenterExtensionsKt.LIZ(dataCenter)) != null) {
            View view2 = this.c;
            if (view2 != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view2, new ACListenerS41S0100000_3(this, 136));
            }
            Ig(episodeLIZ);
        } else {
            ALogger.e("VSLandscapeEpisodeInfo", "vs_landscape_episode_info_widget load info failed cause of empty null data");
        }
        InterfaceC1669606Yx interfaceC1669606YxLJ = C1704906fE.LJ();
        if (interfaceC1669606YxLJ != null && (interfaceC1679906bCLIZ = interfaceC1669606YxLJ.LIZ(this.dataCenter)) != null) {
            interfaceC1679906bCLIZ.registerReplaySwitchListener(this, false);
        }
    }

    @Override // X.InterfaceC18375071m
    public final void JO(C1706906fY c1706906fY) {
        Episode episode = c1706906fY.LIZ;
        if (episode != null) {
            Ig(episode);
        }
    }

    public final void Ig(Episode episode) {
        TextView textView = null;
        if (AnonymousClass0701.LJIIIZ().LIZ() && !PadConfigUtils.LIZJ()) {
            TextView textView2 = this.a;
            if (textView2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("episodeTitleTv");
                textView2 = null;
            }
            textView2.setMaxWidth((int) (UtilityKotlinExtentionsKt.LIZJ(380) / AnonymousClass0701.LJIIIZ().LIZIZ()));
        }
        String str = episode.currentPeriod;
        if (str == null) {
            str = "";
        }
        StringBuilder sb = new StringBuilder();
        EpisodeMod episodeMod = episode.episodeMod;
        if (episodeMod != null && episodeMod.episodeStage == 3) {
            TextView textView3 = this.a;
            if (textView3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("episodeTitleTv");
                textView3 = null;
            }
            C1669806Yz.LIZLLL(textView3, 0);
            View view = this.b;
            if (view == null) {
                Intrinsics.throwUninitializedPropertyAccessException("episodeCloseView");
                view = null;
            }
            C1669806Yz.LJFF(view, UtilityKotlinExtentionsKt.LIZJ(36));
            View view2 = this.b;
            if (view2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("episodeCloseView");
                view2 = null;
            }
            view2.setBackgroundResource(R.drawable.__res_0x7f08730d);
        }
        if (str.length() > 0) {
            sb.append(str);
            sb.append(" ");
        }
        sb.append(episode.getTitleOpt());
        TextView textView4 = this.a;
        if (textView4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("episodeTitleTv");
        } else {
            textView = textView4;
        }
        textView.setText(sb.toString());
        if (episode.isReplay() && !episode.isMatchEpisode()) {
            View view3 = this.d;
            if (view3 != null) {
                view3.setVisibility(0);
                return;
            }
            return;
        }
        View view4 = this.d;
        if (view4 == null) {
            return;
        }
        view4.setVisibility(8);
    }
}
