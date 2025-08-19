package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.player.sdk.api.PlayerCommand;
import com.ss.android.ugc.aweme.video.simplayer.IVideoMute;
import com.ss.android.ugc.playerkit.injector.InjectedConfigManager;
import com.ss.android.ugc.playerkit.radar.SimRadar;
import com.ss.ttvideoengine.TTVideoEngine;
import java.util.HashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.13Wi, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes36.dex */
public final class C20065713Wi extends C20049813Qf {
    public boolean c;
    public float d;
    public final IVideoMute e;

    @Override // X.C20049813Qf, X.C13X4
    public final Map<String, String> LJIL() {
        HashMap map = new HashMap();
        map.put("is_video_mute", String.valueOf(C13YW.LIZIZ(Boolean.valueOf(this.e.isVideoMute(this.b.getSourceId())))));
        map.put("is_mute_video", String.valueOf(C13YW.LIZIZ(Boolean.valueOf(this.e.isMuteVideo(this.b.getSourceId())))));
        map.put("is_global_mute", String.valueOf(C13YW.LIZIZ(Boolean.valueOf(TTVideoEngine.isGlobalMute()))));
        return map;
    }

    @Override // X.C20049813Qf, X.InterfaceC20049713Qe
    public final boolean LIZLLL(PlayerCommand<?> playerCommand) {
        return playerCommand instanceof C1282210jMW;
    }

    @Override // X.C20049813Qf, X.InterfaceC20067413Wz
    public final void LJJLIIIJILLIZJL(boolean z) {
        LJFF("reset", false);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C20065713Wi(InterfaceC20049613Qd info) {
        super(info);
        Intrinsics.checkNotNullParameter(info, "info");
        this.d = 1.0f;
        IVideoMute iVideoMute = (IVideoMute) InjectedConfigManager.getConfig(IVideoMute.class);
        this.e = iVideoMute == null ? IVideoMute.DEF : iVideoMute;
    }

    @Override // X.C20049813Qf, X.InterfaceC20049713Qe
    public final <T> T execCommand(PlayerCommand<T> command) {
        Intrinsics.checkNotNullParameter(command, "command");
        if (command instanceof C1282210jMW) {
            command.getClass();
            LJFF("Command", false);
            return (T) Boolean.TRUE;
        }
        return null;
    }

    /* JADX WARN: Removed duplicated region for block: B:9:0x001d  */
    @Override // X.C20049813Qf, X.InterfaceC20067413Wz
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJJ(java.util.Map<java.lang.String, java.lang.Object> r5) {
        /*
            r4 = this;
            java.lang.String r0 = "headers"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r5, r0)
            java.lang.String r0 = "header_prepare_data"
            java.lang.Object r0 = X.C20049913Qg.LIZ(r0, r5)
            com.ss.android.ugc.playerkit.model.PrepareData r0 = (com.ss.android.ugc.playerkit.model.PrepareData) r0
            r3 = 0
            if (r0 == 0) goto L23
            com.ss.android.ugc.playerkit.model.SimPlayOption r2 = r0.LJZL
            if (r2 == 0) goto L24
            boolean r1 = r2.LJFF
        L16:
            java.lang.String r0 = "onPrepare"
            r4.LJFF(r0, r1)
            if (r2 == 0) goto L1f
            java.lang.Object r3 = r2.LJII
        L1f:
            java.lang.String.valueOf(r3)
            return
        L23:
            r2 = r3
        L24:
            r1 = 0
            goto L16
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C20065713Wi.LJJ(java.util.Map):void");
    }

    public final void LJFF(String str, boolean z) {
        this.c = z;
        C13XJ player = this.b.getPlayer();
        if (player != null) {
            player.setIsMute(this.c);
        }
        InterfaceC20049613Qd interfaceC20049613Qd = this.b;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("EngineMuteHelper: ");
        sb.append(str);
        sb.append(" setIsMute ");
        sb.append(this.c);
        SimRadar.keyScan(interfaceC20049613Qd, StringBuilderCache.release(sb), new Object[0]);
    }
}
