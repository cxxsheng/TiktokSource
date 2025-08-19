package com.bytedance.android.gamecp_business_impl.service.cloudgame;

import X.C19759612Cp;
import X.C1EWE;
import Y.ARunnableS375S0100000_39;
import com.GlobalProxyLancet;
import com.bytedance.android.gamecp.host_api.cloudgame.IXPlayApiForLive;
import com.bytedance.cloudplay.common.api.CloudPlayer;
import com.bytedance.cloudplay.common.model.VideoFrame;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.im.core.exp.ImSdkSlowDbOpCostLimitSettings;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.base.utils.ThreadUtils;
import com.ss.android.ugc.aweme.plugin.xground.player.api.PlayerEvent;
import com.ss.android.ugc.aweme.plugin.xground.player.api.PlayerListener;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import java.nio.ByteBuffer;
import java.util.List;

/* loaded from: classes35.dex */
public class XplayApiImpl$10 implements PlayerListener {
    public final /* synthetic */ IXPlayApiForLive.PlayerListener LIZ;
    public final /* synthetic */ C19759612Cp LIZIZ;

    @Override // com.ss.android.ugc.aweme.plugin.xground.player.api.PlayerListener
    public final void onCloudPlayerList(List<? extends CloudPlayer> list) {
    }

    @Override // com.ss.android.ugc.aweme.plugin.xground.player.api.PlayerListener
    public final void onVideoFrame(VideoFrame videoFrame) {
    }

    @Override // com.ss.android.ugc.aweme.plugin.xground.player.api.PlayerListener
    public final void onInitReqSuccess() {
        this.LIZ.onInitReqSuccess();
    }

    @Override // com.ss.android.ugc.aweme.plugin.xground.player.api.PlayerListener
    public final void onInitSuccess() {
        this.LIZIZ.LJ = false;
        C19759612Cp c19759612Cp = this.LIZIZ;
        c19759612Cp.LJIIIIZZ = true;
        c19759612Cp.LJFF = true;
        this.LIZ.onInitSuccess();
        C1EWE.LIZIZ(4, "XplayApiImpl", "onInitSuccess");
    }

    @Override // com.ss.android.ugc.aweme.plugin.xground.player.api.PlayerListener
    public final void onPlaySuccess() {
        String name;
        C1EWE.LIZIZ(4, "XplayApiImpl", "onPlaySuccess");
        C19759612Cp c19759612Cp = this.LIZIZ;
        c19759612Cp.getClass();
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "XplayApiImpl_connectToCloudGame_handler");
        transmitHandler.postDelayed(new ARunnableS375S0100000_39(c19759612Cp, 2), 1000L);
        this.LIZ.onPlaySuccess();
        try {
            C19759612Cp c19759612Cp2 = this.LIZIZ;
            IXPlayApiForLive.IResolutionInfo currentResolutionInfo = c19759612Cp2.getCurrentResolutionInfo();
            if (currentResolutionInfo != null && !(currentResolutionInfo instanceof IXPlayApiForLive.VirtualResolutionInfo)) {
                name = currentResolutionInfo.getName();
            } else {
                name = "自动";
            }
            c19759612Cp2.addMonitorCommonParams("gcp_definition_level", name);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.gam3.se.clo1.XplayApiImpl$10", "onPlaySuccess", "java/lang/Exception", ProfileManager.VERSION);
            C1EWE.LIZLLL("XplayApiImpl", null, e);
        }
        C19759612Cp c19759612Cp3 = this.LIZIZ;
        if (c19759612Cp3.LJII != null) {
            ThreadUtils.LIZJ(ImSdkSlowDbOpCostLimitSettings.DEFAULT, c19759612Cp3.LJII);
        }
    }

    @Override // com.ss.android.ugc.aweme.plugin.xground.player.api.PlayerListener
    public void onPlayEvent(PlayerEvent playerEvent) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("oonPlayEvent");
        sb.append(playerEvent);
        C1EWE.LIZIZ(4, "XplayApiImpl", StringBuilderCache.release(sb));
        this.LIZIZ.getClass();
        IXPlayApiForLive.PlayerEvent playerEvent2 = new IXPlayApiForLive.PlayerEvent(playerEvent.LIZ, playerEvent.LIZIZ);
        if (playerEvent2.getCode() == 8) {
            this.LIZIZ.LJFF = false;
        }
        this.LIZ.onPlayEvent(playerEvent2);
    }

    public XplayApiImpl$10(C19759612Cp c19759612Cp, IXPlayApiForLive.PlayerListener playerListener) {
        this.LIZIZ = c19759612Cp;
        this.LIZ = playerListener;
    }

    @Override // com.ss.android.ugc.aweme.plugin.xground.player.api.PlayerListener
    public final void onError(String str, String str2) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onError error ");
        sb.append(str);
        sb.append("message ");
        sb.append(str2);
        C1EWE.LIZIZ(6, "XplayApiImpl", StringBuilderCache.release(sb));
        this.LIZ.onError(str, str2);
    }

    @Override // com.ss.android.ugc.aweme.plugin.xground.player.api.PlayerListener
    public final void onInitFail(int i, String str) {
        this.LIZIZ.LJ = false;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onInitFail code ");
        sb.append(i);
        sb.append("error ");
        sb.append(str);
        C1EWE.LIZIZ(6, "XplayApiImpl", StringBuilderCache.release(sb));
        this.LIZ.onInitFail(i, str);
    }

    @Override // com.ss.android.ugc.aweme.plugin.xground.player.api.PlayerListener
    public final void onPlayFail(int i, String str) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onPlayFail code ");
        sb.append(i);
        sb.append("errMsg ");
        sb.append(str);
        C1EWE.LIZIZ(6, "XplayApiImpl", StringBuilderCache.release(sb));
        this.LIZ.onPlayFail(i, str);
    }

    @Override // com.ss.android.ugc.aweme.plugin.xground.player.api.PlayerListener
    public final void onSwitchResolution(Integer num, String str) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onSwitchResolution code ");
        sb.append(num);
        sb.append("id ");
        sb.append(str);
        C1EWE.LIZIZ(4, "XplayApiImpl", StringBuilderCache.release(sb));
        this.LIZ.onSwitchResolution(num, str);
    }

    @Override // com.ss.android.ugc.aweme.plugin.xground.player.api.PlayerListener
    public final void onAudioFrame(ByteBuffer byteBuffer, int i, int i2, int i3) {
        this.LIZ.onAudioFrame(byteBuffer, i, i2, i3);
    }
}
