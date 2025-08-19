package com.bytedance.android.live.soloktv.fragment;

import X.C652510Pbq;
import X.C652710PcA;
import X.C653580PdZ;
import X.InterfaceC1162704Zy;
import Y.ACListenerS16S0200000_2;
import Y.ACListenerS40S0100000_2;
import android.os.Bundle;
import android.view.View;
import android.widget.TextView;
import androidx.fragment.app.Fragment;
import com.GlobalProxyLancet;
import com.bytedance.android.live.soloktv.view.SoloKtvTopBar;
import com.bytedance.android.livesdk.log.MiddlewareLiveLogger;
import com.bytedance.android.livesdk.message.model.MusicPanel;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.scalpel.scenemanager.core.SceneInterface;
import com.ss.android.ugc.aweme.R;
import com.ss.ttm.player.MediaPlayer;
import java.util.HashMap;
import kotlin.jvm.internal.ALambdaS846S0100000_15;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes8.dex */
public class BaseSoloKtvFragment extends Fragment implements SceneInterface {
    public SoloKtvTopBar c;

    @Override // com.bytedance.scalpel.scenemanager.core.SceneInterface
    public String getSceneFullName() {
        return "com/bytedance/android/live/soloktv/fragment/BaseSoloKtvFragment";
    }

    @Override // com.bytedance.scalpel.scenemanager.core.SceneInterface
    public String getSceneSimpleName() {
        return "BaseSoloKtvFragment";
    }

    public void wV() {
    }

    public void xV(View view) {
        Intrinsics.checkNotNullParameter(view, "view");
    }

    public void uV(View view) {
        MusicPanel value;
        C653580PdZ.G.getClass();
        String str = C652510Pbq.LIZ().f;
        C653580PdZ.G.getClass();
        InterfaceC1162704Zy<MusicPanel> interfaceC1162704ZyAl1 = C652510Pbq.LIZ().al1();
        if (interfaceC1162704ZyAl1 != null) {
            value = interfaceC1162704ZyAl1.getValue();
        } else {
            value = null;
        }
        C652710PcA.LJJIL(value, str);
    }

    public final void vV(View view) {
        SoloKtvTopBar soloKtvTopBar;
        if (view != null) {
            soloKtvTopBar = (SoloKtvTopBar) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.ywy);
        } else {
            soloKtvTopBar = null;
        }
        this.c = soloKtvTopBar;
        if (soloKtvTopBar != null) {
            View backArrow = soloKtvTopBar.getBackArrow();
            if (backArrow != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(backArrow, new ACListenerS40S0100000_2(this, MediaPlayer.MEDIA_PLAYER_OPTION_MODULE_ID));
            }
            TextView jumpTips = soloKtvTopBar.getJumpTips();
            if (jumpTips != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(jumpTips, new ACListenerS16S0200000_2(this, soloKtvTopBar, 96));
            }
        }
    }

    public void zV(SoloKtvTopBar view) {
        MusicPanel value;
        Intrinsics.checkNotNullParameter(view, "view");
        if (view.getRightMenuTyp() == 1) {
            C653580PdZ.G.getClass();
            String str = C652510Pbq.LIZ().f;
            HashMap map = new HashMap();
            InterfaceC1162704Zy<MusicPanel> interfaceC1162704ZyAl1 = C652510Pbq.LIZ().al1();
            if (interfaceC1162704ZyAl1 != null && (value = interfaceC1162704ZyAl1.getValue()) != null) {
                C652710PcA.LJJIFFI(value, map);
                map.put("from_request_type", value.getFromRequestType());
            }
            if (str == null) {
                str = "";
            }
            map.put("click_page", str);
            MiddlewareLiveLogger.inst().sendLog("livesdk_solo_ktv_tolive_click", map, IRoom.class);
            xV(view);
            view.LIZ(new ALambdaS846S0100000_15(this, 211));
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        vV(view);
    }
}
