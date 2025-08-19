package com.bytedance.android.livesdk.ktvimpl.mv.opus;

import O.O;
import X.C0AZ3;
import X.C0PV5;
import X.C0PVZ;
import X.C0PXA;
import X.C0PXH;
import X.C0PXZ;
import X.C0Q6W;
import X.C309360Bxj;
import X.C652010Pb2;
import X.C657430Pjm;
import X.C668970Q5s;
import X.InterfaceC1591810rPs;
import X.InterfaceC1702406ep;
import X.InterfaceC271200AdH;
import X.InterfaceC639450Ovs;
import X.InterfaceC649360PSh;
import X.InterfaceC650590PXa;
import X.InterfaceC654430Pew;
import android.content.Context;
import android.graphics.SurfaceTexture;
import android.os.Build;
import android.view.Surface;
import android.view.SurfaceHolder;
import android.view.TextureView;
import android.view.ViewGroup;
import com.bytedance.android.live.ktv.common.util.KtvCommonConfigParams;
import com.bytedance.android.live.ktv.common.util.KtvSettingHelper;
import com.bytedance.android.live.liveinteract.api.IInteractService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.ktvimpl.base.KtvContext;
import com.bytedance.android.livesdk.ktvimpl.base.logger.KtvLoggerHelper;
import com.bytedance.android.livesdk.ktvimpl.mv.KtvMvPlayer;
import com.bytedance.android.livesdk.ktvimpl.mv.opus.OpusMvManager;
import com.bytedance.android.livesdk.log.MiddlewareLiveLogger;
import com.bytedance.android.livesdk.message.model.KtvMVInfo;
import com.bytedance.android.livesdk.message.model.KtvMusic;
import com.bytedance.android.livesdk.message.model.MusicPanel;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.helios.statichook.api.ExtraInfo;
import com.bytedance.helios.statichook.api.HeliosApiHook;
import com.bytedance.helios.statichook.api.HeliosOptimize;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.ugc.live.sdk.message.interfaces.IMessageManager;
import java.io.File;
import java.util.HashMap;
import kotlin.jvm.internal.ALambdaS899S0100000_15;
import kotlin.jvm.internal.Intrinsics;
import kotlin.properties.ReadOnlyProperty;
import kotlin.reflect.KProperty;

/* loaded from: classes8.dex */
public final class OpusMvManager {
    public final C0PV5 LIZ;
    public final ViewGroup LIZIZ;
    public final KtvContext LIZJ;
    public final TextureView LIZLLL;
    public final C657430Pjm LJ;
    public boolean LJFF;
    public boolean LJI;
    public final boolean LJII;
    public final boolean LJIIIIZZ;
    public final boolean LJIIIZ;
    public final C0PXA LJIIJ;
    public boolean LJIIJJI;
    public SurfaceTexture LJIIL;
    public final boolean LJIILIIL;

    public static void LIZ(InterfaceC639450Ovs interfaceC639450Ovs, int i) {
        if (HeliosOptimize.shouldSkip(9200011, interfaceC639450Ovs)) {
            interfaceC639450Ovs.switchVideoCapture(i);
            return;
        }
        Object[] objArr = {Integer.valueOf(i)};
        if (HeliosOptimize.shouldSkip(9200011, interfaceC639450Ovs, objArr)) {
            interfaceC639450Ovs.switchVideoCapture(i);
            return;
        }
        HeliosApiHook heliosApiHook = new HeliosApiHook();
        ExtraInfo extraInfo = new ExtraInfo(false, "(I)V");
        extraInfo.setHashTokenValue(105087833);
        extraInfo.psm = 0;
        if (heliosApiHook.preInvoke(9200011, "com/bytedance/android/live/pushstream/ILiveStream", "switchVideoCapture", interfaceC639450Ovs, objArr, "void", extraInfo).isIntercept()) {
            return;
        }
        interfaceC639450Ovs.switchVideoCapture(i);
    }

    public static InterfaceC639450Ovs LIZIZ() {
        InterfaceC271200AdH commonService;
        InterfaceC1702406ep<InterfaceC639450Ovs> liveStream;
        InterfaceC639450Ovs value;
        InterfaceC1591810rPs interfaceC1591810rPsLJIIJ = C309360Bxj.LJIIJ();
        if (interfaceC1591810rPsLJIIJ == null || (liveStream = interfaceC1591810rPsLJIIJ.getLiveStream()) == null || (value = liveStream.getValue()) == null) {
            IInteractService iInteractService = (IInteractService) ServiceManager.getService(IInteractService.class);
            if (iInteractService != null && (commonService = iInteractService.getCommonService()) != null) {
                return commonService.getLiveStream();
            }
            return null;
        }
        return value;
    }

    public final void LIZJ(boolean z) {
        InterfaceC649360PSh value;
        C0PVZ curState;
        MusicPanel musicPanelLIZIZ;
        KtvMusic music;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("setVideoSingState:");
        sb.append(z);
        C652010Pb2.LJFF(StringBuilderCache.release(sb));
        if (this.LJFF != z) {
            if (this.LIZ.isAnchor() && !z && (value = this.LIZJ.ol1().getValue()) != null && (curState = value.getCurState()) != null && (musicPanelLIZIZ = curState.LIZIZ()) != null && (music = musicPanelLIZIZ.getMusic()) != null) {
                InterfaceC650590PXa interfaceC650590PXaLJII = this.LJIIJ.LJII(music.LJIILIIL(), music.LJJIFFI());
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("setVideoSingState:");
                sb2.append(interfaceC650590PXaLJII.LJII());
                C652010Pb2.LJFF(StringBuilderCache.release(sb2));
                KtvMVInfo value2 = interfaceC650590PXaLJII.LJII().getValue();
                if (value2 != null) {
                    interfaceC650590PXaLJII.LJIIIIZZ(value2.getKtvMVType(), value2.getVideoId(), true);
                }
            }
            this.LJFF = z;
            if (z) {
                if (this.LJIIIZ) {
                    this.LJ.setVisibility(8);
                    C657430Pjm c657430Pjm = this.LJ;
                    if ((c657430Pjm instanceof C657430Pjm) && c657430Pjm != null) {
                        c657430Pjm.setBusinessVisible(8);
                    }
                }
                this.LJIIJ.LJIIL();
                this.LIZJ.Il1().setValue(Boolean.FALSE);
            } else {
                if (this.LJIIIZ) {
                    this.LJ.setVisibility(0);
                    C657430Pjm c657430Pjm2 = this.LJ;
                    if ((c657430Pjm2 instanceof C657430Pjm) && c657430Pjm2 != null) {
                        c657430Pjm2.setBusinessVisible(0);
                    }
                }
                this.LJIIJ.LJFF();
            }
        }
        this.LJFF = z;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v27, types: [X.0AZ2] */
    public OpusMvManager(C0PV5 dataEntity, ViewGroup container, Context context, KtvContext ktvContext) {
        IMessageManager iMessageManager;
        Intrinsics.checkNotNullParameter(dataEntity, "dataEntity");
        Intrinsics.checkNotNullParameter(container, "container");
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(ktvContext, "ktvContext");
        this.LIZ = dataEntity;
        this.LIZIZ = container;
        this.LIZJ = ktvContext;
        TextureView textureView = new TextureView(context);
        this.LIZLLL = textureView;
        C657430Pjm c657430Pjm = new C657430Pjm(context);
        this.LJ = c657430Pjm;
        ReadOnlyProperty readOnlyProperty = C0Q6W.V0;
        KProperty<?>[] kPropertyArr = C0Q6W.LIZ;
        this.LJII = ((Boolean) readOnlyProperty.getValue(null, kPropertyArr[331])).booleanValue();
        String str = (String) C668970Q5s.LLLZ.getValue(null, C668970Q5s.LIZ[211]);
        boolean zIsAnchor = dataEntity.isAnchor();
        this.LJIIIIZZ = zIsAnchor;
        boolean zLJIJJLI = KtvSettingHelper.LJIJJLI();
        this.LJIIIZ = zLJIJJLI;
        C0PXH c0pxh = new C0PXH();
        c0pxh.LIZ = Long.valueOf(dataEntity.getRoomEntity().getRoomId());
        HashMap<Integer, Integer> map = new HashMap<>();
        map.put(199, 1);
        if (((Boolean) C0Q6W.X0.getValue(null, kPropertyArr[333])).booleanValue()) {
            map.put(1, 1);
        }
        c0pxh.LJ = map;
        if (zIsAnchor) {
            InterfaceC639450Ovs stream = LIZIZ();
            Intrinsics.checkNotNull(stream);
            Intrinsics.checkNotNullParameter(stream, "stream");
            c0pxh.LIZIZ = stream;
        }
        String strLIZ = KtvCommonConfigParams.LIZ();
        String str2 = File.separator;
        String strC = O.C(strLIZ, str2, "musicPack", str2, "mv", str2);
        Intrinsics.checkNotNullExpressionValue(strC, "toString(...)");
        c0pxh.LIZJ = str;
        c0pxh.LIZLLL = strC;
        C0PXZ c0pxzLIZ = c0pxh.LIZ(context);
        this.LJIIJ = c0pxzLIZ;
        this.LJIILIIL = ((Boolean) C0Q6W.W0.getValue(null, kPropertyArr[332])).booleanValue();
        ktvContext.c = c0pxzLIZ;
        container.setVisibility(0);
        c0pxzLIZ.LJIILLIIL(new C0AZ3() { // from class: X.0AZ2
            @Override // X.C0AZ3
            public final void LIZ(int i, KtvMVInfo ktvMVInfo) {
                String str3;
                long jLongValue;
                if (i == 3 && ktvMVInfo != null && this.LIZ.LIZJ.Fl1()) {
                    if (ktvMVInfo.isOfficial()) {
                        str3 = "recommend";
                    } else {
                        str3 = "user";
                    }
                    String vId = ktvMVInfo.getVideoId();
                    Long playDuration = ktvMVInfo.getPlayDuration();
                    if (playDuration != null) {
                        jLongValue = playDuration.longValue();
                    } else {
                        jLongValue = 0;
                    }
                    long j = jLongValue / 1000;
                    DataCenter dataCenter = this.LIZ.LIZ.getDataCenter();
                    Long songId = ktvMVInfo.getSongId();
                    String songName = ktvMVInfo.getSongName();
                    String fromRequestType = ktvMVInfo.getFromRequestType();
                    Intrinsics.checkNotNullParameter(vId, "vId");
                    HashMap map2 = new HashMap();
                    KtvLoggerHelper.LJJIFFI(dataCenter, map2);
                    map2.put("song_id", String.valueOf(songId));
                    if (songName == null) {
                        songName = "";
                    }
                    map2.put("song_name", songName);
                    if (fromRequestType == null) {
                        fromRequestType = "";
                    }
                    map2.put("from_request_type", fromRequestType);
                    map2.put("mv_type", str3);
                    map2.put("mv_id", vId);
                    map2.put("duration", String.valueOf(j));
                    MiddlewareLiveLogger.inst().sendLog("livesdk_anchor_ksong_mv_play_duration", map2, IRoom.class, C274780Aj3.class);
                }
            }
        });
        c0pxzLIZ.p = new ALambdaS899S0100000_15(this, 655);
        c0pxzLIZ.r = new ALambdaS899S0100000_15(this, 656);
        KtvMvPlayer ktvMvPlayer = c0pxzLIZ.c;
        if ((ktvMvPlayer instanceof InterfaceC654430Pew) && ktvMvPlayer != null) {
            ktvContext.i.LIZIZ(ktvMvPlayer);
        }
        if (zLJIJJLI) {
            KtvMvPlayer ktvMvPlayer2 = c0pxzLIZ.c;
            SurfaceHolder holder = c657430Pjm.getHolder();
            Intrinsics.checkNotNullExpressionValue(holder, "getHolder(...)");
            ktvMvPlayer2.LJIJJ(holder);
            container.addView(c657430Pjm, 0, new ViewGroup.LayoutParams(-1, -1));
            c657430Pjm.setZOrderMediaOverlay(true);
            c0pxzLIZ.LIZ();
        } else {
            container.addView(textureView, 0, new ViewGroup.LayoutParams(-1, -1));
            textureView.setSurfaceTextureListener(new TextureView.SurfaceTextureListener() { // from class: X.0PXD
                @Override // android.view.TextureView.SurfaceTextureListener
                public final void onSurfaceTextureSizeChanged(SurfaceTexture surface, int i, int i2) {
                    Intrinsics.checkNotNullParameter(surface, "surface");
                }

                @Override // android.view.TextureView.SurfaceTextureListener
                public final void onSurfaceTextureUpdated(SurfaceTexture surface) {
                    Intrinsics.checkNotNullParameter(surface, "surface");
                }

                @Override // android.view.TextureView.SurfaceTextureListener
                public final boolean onSurfaceTextureDestroyed(SurfaceTexture surface) {
                    Intrinsics.checkNotNullParameter(surface, "surface");
                    this.a.LJIIL = surface;
                    return !r0.LJIILIIL;
                }

                @Override // android.view.TextureView.SurfaceTextureListener
                public final void onSurfaceTextureAvailable(SurfaceTexture surface, int i, int i2) {
                    Intrinsics.checkNotNullParameter(surface, "surface");
                    OpusMvManager opusMvManager = this.a;
                    if (opusMvManager.LJIILIIL) {
                        SurfaceTexture surfaceTexture = opusMvManager.LJIIL;
                        if (surfaceTexture != null && Build.VERSION.SDK_INT >= 26 && !surfaceTexture.isReleased() && !Intrinsics.areEqual(surface, surfaceTexture)) {
                            this.a.LIZLLL.setSurfaceTexture(surfaceTexture);
                            surface = surfaceTexture;
                        } else {
                            this.a.LJIIJ.setDisplay(new Surface(surface));
                        }
                        this.a.LJIIL = surface;
                    } else {
                        opusMvManager.LJIIJ.setDisplay(new Surface(surface));
                    }
                    OpusMvManager opusMvManager2 = this.a;
                    if (!opusMvManager2.LJII && !opusMvManager2.LJI) {
                        opusMvManager2.LJIIJ.LIZ();
                        this.a.LJI = true;
                    }
                }
            });
        }
        DataCenter dataCenter = dataEntity.getDataCenter();
        if (dataCenter != null && (iMessageManager = (IMessageManager) dataCenter.get("data_message_manager", (String) null)) != null) {
            c0pxzLIZ.LIZIZ(iMessageManager, true);
        }
    }
}
