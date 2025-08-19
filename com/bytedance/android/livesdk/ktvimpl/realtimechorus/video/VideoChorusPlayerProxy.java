package com.bytedance.android.livesdk.ktvimpl.realtimechorus.video;

import X.C0C8C;
import X.C0C8G;
import X.C0CLA;
import X.C0E5W;
import X.C0P8Y;
import X.C0PBH;
import X.C0PBJ;
import X.C0PBK;
import X.C0PBV;
import X.C0PCZ;
import X.C0PDC;
import X.C0PK2;
import X.C0PRJ;
import X.C0PWP;
import X.C269790Ab0;
import X.C644930PBg;
import X.C645140PCb;
import X.C648360POl;
import X.C648410POq;
import X.InterfaceC1162204Zt;
import X.InterfaceC271070Ad4;
import X.InterfaceC313400CAd;
import X.InterfaceC645380PCz;
import X.InterfaceC655010Pfs;
import Y.AObjectS153S0100000_15;
import Y.AObserverS386S0200000_15;
import android.text.TextUtils;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.Observer;
import com.bytedance.android.live.core.utils.UtilityKotlinExtentionsKt;
import com.bytedance.android.live.ktv.common.music.download.KtvMusicManager;
import com.bytedance.android.live.ktv.common.util.KtvSettingHelper;
import com.bytedance.android.live.link.IMultiLinkServiceExternal;
import com.bytedance.android.live.liveinteract.multianchor.model.ILinkMicMessage;
import com.bytedance.android.live.liveinteract.plantform.permission.model.BaseCheckException;
import com.bytedance.android.live.liveinteract.plantform.permission.model.OperateType;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livelinksdk.Client;
import com.bytedance.android.livesdk.ktvapi.model.PanelType;
import com.bytedance.android.livesdk.ktvimpl.base.KtvContext;
import com.bytedance.android.livesdk.ktvimpl.base.karaokestation.ktvcomponent.KtvComponentOrderSongDataContext;
import com.bytedance.android.livesdk.ktvimpl.base.util.KtvUtilsKt;
import com.bytedance.android.livesdk.ktvimpl.crossplatform.earmonitor.KtvEarMonitor;
import com.bytedance.android.livesdk.ktvimpl.crossplatform.midi.KtvMidiController;
import com.bytedance.android.livesdk.ktvimpl.crossplatform.player.KtvMusicPlayer;
import com.bytedance.android.livesdk.link.model.bridge.ILinkMicMessageBridge;
import com.bytedance.android.livesdk.link.model.bridge.ILinkerMessageBridge;
import com.bytedance.android.livesdk.message.model.KtvMusic;
import com.bytedance.android.livesdk.message.model.MusicPanel;
import com.bytedance.android.livesdk.rxbus.RxBus;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.google.gson.JsonObject;
import com.ss.avframework.livestreamv2.filter.IAudioFilterManager;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.Pair;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.jvm.internal.AFLambdaS369S0000000_15;
import kotlin.jvm.internal.ALambdaS30S0001000_15;
import kotlin.jvm.internal.ALambdaS899S0100000_15;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.math.MathKt__MathJVMKt;

/* loaded from: classes8.dex */
public final class VideoChorusPlayerProxy implements C0PCZ, InterfaceC645380PCz {
    public final String LIZ;
    public final C0C8C LIZIZ;
    public final MutableLiveData<Boolean> LIZJ;
    public final MutableLiveData<C645140PCb> LIZLLL;
    public final MutableLiveData<C648410POq> LJ;
    public KtvMusicPlayer LJFF;
    public final KtvEarMonitor LJI;
    public C0P8Y LJII;
    public KtvMidiController LJIIIIZZ;
    public final C0PRJ LJIIIZ;
    public final List<MusicPanel> LJIIJ;
    public final C0PBV LJIIJJI;
    public final VideoChorusPlayerProxy$musicDownloadCallback$1 LJIIL;

    @Override // X.C0PCZ
    public final C0PBH LIZIZ() {
        return this.LJII;
    }

    @Override // X.C0PCZ
    public final C0PBK LIZJ() {
        return this.LJIIIIZZ;
    }

    @Override // X.C0PCZ
    public final KtvEarMonitor LJ() {
        return this.LJI;
    }

    @Override // X.C0PCZ
    public final C0PBJ getMusicPlayer() {
        return this.LJFF;
    }

    @Override // X.InterfaceC645380PCz
    public final MusicPanel LJIIL() {
        return LJIJ();
    }

    public static MusicPanel LJIJ() {
        int i = C648360POl.g;
        C648360POl c648360POlLIZ = C269790Ab0.LIZ();
        if (c648360POlLIZ != null) {
            return c648360POlLIZ.cl1();
        }
        return null;
    }

    @Override // X.C0PCZ
    public final C645140PCb LJIIJJI() {
        return this.LIZLLL.getValue();
    }

    @Override // X.InterfaceC645380PCz
    public final InterfaceC1162204Zt<Map<String, C0PDC>> LJIILJJIL() {
        KtvContext.L1.getClass();
        return C0PWP.LJI().yl1();
    }

    @Override // X.C0PCZ
    public final C648410POq LJIILL() {
        return this.LJ.getValue();
    }

    @Override // X.C0PCZ
    public final boolean LJI() {
        Boolean value = this.LIZJ.getValue();
        if (value != null) {
            return value.booleanValue();
        }
        return false;
    }

    @Override // X.C0PCZ
    public final void LJIIJ() {
        RxBus.LIZJ().LIZ(new C0PK2(PanelType.ORDER_SONG_PANEL.getValue(), 14));
    }

    @Override // X.C0PCZ
    public final String LIZ() {
        MusicPanel musicPanelCl1;
        KtvMusic music;
        String json;
        int i = C648360POl.g;
        C648360POl c648360POlLIZ = C269790Ab0.LIZ();
        if (c648360POlLIZ == null || (musicPanelCl1 = c648360POlLIZ.cl1()) == null || (music = musicPanelCl1.getMusic()) == null || (json = GsonProtectorUtils.toJson(C0E5W.LIZJ, CollectionsKt__CollectionsJVMKt.listOf(music))) == null) {
            return "";
        }
        return json;
    }

    @Override // X.C0PCZ
    public final void LJFF() {
        UtilityKotlinExtentionsKt.LIZJ(this, AFLambdaS369S0000000_15.get$arr$(254));
        this.LJI.LIZ(false, false);
        KtvMusicPlayer ktvMusicPlayer = this.LJFF;
        if (ktvMusicPlayer != null) {
            ktvMusicPlayer.release();
        }
        this.LJFF = null;
        this.LJIIIIZZ = null;
        this.LJII = null;
        this.LIZJ.setValue(Boolean.FALSE);
    }

    /* JADX WARN: Type inference failed for: r1v1, types: [X.0P8Y] */
    @Override // X.C0PCZ
    public final void LJII() {
        this.LJFF = new KtvMusicPlayer(this, this.LIZIZ);
        final C0C8C c0c8c = this.LIZIZ;
        this.LJII = new C0PBH(c0c8c) { // from class: X.0P8Y
            public final C0C8C LIZ;

            public final IAudioFilterManager LIZLLL() {
                C0C8G c0c8g;
                C0CBI c0cbiLJLJLJ;
                InterfaceC639450Ovs interfaceC639450OvsLJIIIZ;
                C0C8C c0c8c2 = this.LIZ;
                if (c0c8c2 != null && (c0c8g = (C0C8G) c0c8c2.getScopeServiceOrNullInMultiLinkRoom(C0C8G.class)) != null && (c0cbiLJLJLJ = c0c8g.LJLJLJ()) != null && (interfaceC639450OvsLJIIIZ = c0cbiLJLJLJ.LJIIIZ()) != null) {
                    return interfaceC639450OvsLJIIIZ.getAudioFilterMgr();
                }
                return null;
            }

            {
                this.LIZ = c0c8c;
            }

            @Override // X.C0PBH
            public final void LIZIZ(float f) {
                IAudioFilterManager iAudioFilterManagerLIZLLL = LIZLLL();
                if (iAudioFilterManagerLIZLLL != null) {
                    iAudioFilterManagerLIZLLL.setVoiceVolume(f);
                }
            }

            @Override // X.C0PBH
            public final void LIZ(float f) {
                C0P8T iAudioFilterManagerProxy;
                IMultiLinkServiceExternal iMultiLinkServiceExternal = (IMultiLinkServiceExternal) ServiceManager.getService(IMultiLinkServiceExternal.class);
                if (iMultiLinkServiceExternal != null && (iAudioFilterManagerProxy = iMultiLinkServiceExternal.getIAudioFilterManagerProxy(LIZLLL())) != null) {
                    iAudioFilterManagerProxy.LIZ(f);
                }
            }

            @Override // X.C0PBH
            public final void LIZJ(float f) {
                C0C8G c0c8g;
                C0CBI c0cbiLJLJLJ;
                Client client;
                C0C8C c0c8c2 = this.LIZ;
                if (c0c8c2 != null && (c0c8g = (C0C8G) c0c8c2.getScopeServiceOrNullInMultiLinkRoom(C0C8G.class)) != null && (c0cbiLJLJLJ = c0c8g.LJLJLJ()) != null && (client = c0cbiLJLJLJ.getClient()) != null) {
                    client.LLF(MathKt__MathJVMKt.roundToInt(f));
                }
            }
        };
        this.LJIIIIZZ = new KtvMidiController();
        this.LJI.LJIIJ();
        this.LIZJ.setValue(Boolean.TRUE);
    }

    public final void LJIJI(C648410POq data) {
        Intrinsics.checkNotNullParameter(data, "data");
        this.LJ.setValue(data);
    }

    @Override // X.C0PCZ
    public final void LJIIIZ(C645140PCb data) {
        Intrinsics.checkNotNullParameter(data, "data");
        if (Intrinsics.areEqual(this.LIZ, data.LJ)) {
            this.LIZLLL.setValue(data);
        }
    }

    @Override // X.C0PCZ
    public final void LJIILIIL(JsonObject extraData) {
        Intrinsics.checkNotNullParameter(extraData, "extraData");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("downloadMusic ;; extraData == ");
        sb.append(extraData);
        C644930PBg.LIZIZ("VideoChorusPlayerProxy", StringBuilderCache.release(sb));
        MusicPanel musicPanelLJIJ = LJIJ();
        if (musicPanelLJIJ == null) {
            return;
        }
        if (((Boolean) KtvSettingHelper.LJIIL.getValue()).booleanValue()) {
            Iterator it = ((ArrayList) this.LJIIJ).iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                Object next = it.next();
                if (!((MusicPanel) next).getMusic().LJJIJIIJIL(musicPanelLJIJ.getMusic())) {
                    if (next != null) {
                        Iterator it2 = ((ArrayList) this.LJIIJ).iterator();
                        while (it2.hasNext()) {
                            MusicPanel musicPanel = (MusicPanel) it2.next();
                            KtvMusicManager ktvMusicManager = KtvMusicManager.LIZ;
                            KtvMusicManager.LIZ(musicPanel);
                        }
                    }
                }
            }
            ((ArrayList) this.LJIIJ).add(musicPanelLJIJ);
        }
        C0PRJ c0prj = this.LJIIIZ;
        Boolean bool = (Boolean) KtvSettingHelper.LJIIL.getValue();
        Intrinsics.checkNotNullExpressionValue(bool, "<get-LIVE_VIDEO_CHORUS_S…RITY_DOWNLOAD_MUSIC>(...)");
        C0PRJ.LIZ(c0prj, musicPanelLJIJ, this.LJIIL, bool.booleanValue());
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue
    java.lang.NullPointerException
     */
    @Override // X.C0PCZ
    public final Pair<Boolean, Boolean> LJIILLIIL(String str) {
        MusicPanel musicPanelLJIJ = LJIJ();
        if (musicPanelLJIJ == null) {
            Boolean bool = Boolean.FALSE;
            return new Pair<>(bool, bool);
        }
        boolean zLJIIIIZZ = KtvUtilsKt.LJIIIIZZ(musicPanelLJIJ);
        if (str != null) {
            switch (str.hashCode()) {
                case -1834375653:
                    if (str.equals("accompany")) {
                        return new Pair<>(Boolean.valueOf(com.bytedance.android.live.ktv.common.util.KtvUtilsKt.LJJII(musicPanelLJIJ)), Boolean.valueOf(zLJIIIIZZ));
                    }
                    break;
                case 3351329:
                    if (str.equals("midi")) {
                        return new Pair<>(Boolean.valueOf(com.bytedance.android.live.ktv.common.util.KtvUtilsKt.LJJIIJZLJL(musicPanelLJIJ)), Boolean.valueOf(zLJIIIIZZ));
                    }
                    break;
                case 103457887:
                    if (str.equals("lyric")) {
                        Lazy lazy = com.bytedance.android.live.ktv.common.util.KtvUtilsKt.LIZ;
                        return new Pair<>(Boolean.valueOf(!TextUtils.isEmpty(musicPanelLJIJ.getLrcLocalPath())), Boolean.valueOf(zLJIIIIZZ));
                    }
                    break;
                case 1379043793:
                    if (str.equals("original")) {
                        return new Pair<>(Boolean.valueOf(com.bytedance.android.live.ktv.common.util.KtvUtilsKt.LJJIJIIJI(musicPanelLJIJ)), Boolean.valueOf(zLJIIIIZZ));
                    }
                    break;
            }
        }
        Boolean bool2 = Boolean.FALSE;
        return new Pair<>(bool2, bool2);
    }

    @Override // X.C0PCZ
    public final void LJIIZILJ(LifecycleOwner owner, Observer<C648410POq> observer) {
        Intrinsics.checkNotNullParameter(owner, "owner");
        Intrinsics.checkNotNullParameter(observer, "observer");
        this.LJ.observe(owner, observer);
    }

    @Override // X.C0PCZ
    public final void V5(LifecycleOwner owner, AObjectS153S0100000_15 observer) {
        Intrinsics.checkNotNullParameter(owner, "owner");
        Intrinsics.checkNotNullParameter(observer, "observer");
        this.LIZJ.observe(owner, observer);
    }

    @Override // X.C0PCZ
    public final void LIZLLL(LifecycleOwner owner, Observer<C645140PCb> observer) {
        Intrinsics.checkNotNullParameter(owner, "owner");
        Intrinsics.checkNotNullParameter(observer, "observer");
        this.LIZLLL.observe(owner, new AObserverS386S0200000_15(new Ref.ObjectRef(), observer, 1));
    }

    @Override // X.C0PCZ
    public final void LJIIIIZZ(LifecycleOwner owner, Observer<C645140PCb> observer) {
        Intrinsics.checkNotNullParameter(owner, "owner");
        Intrinsics.checkNotNullParameter(observer, "observer");
        this.LIZLLL.observe(owner, new AObserverS386S0200000_15(new Ref.ObjectRef(), observer, 2));
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v7, types: [com.bytedance.android.livesdk.ktvimpl.realtimechorus.video.VideoChorusPlayerProxy$musicDownloadCallback$1] */
    /* JADX WARN: Type inference failed for: r2v0, types: [X.0CLA, X.0PBV] */
    public VideoChorusPlayerProxy(String roomId, C0C8C c0c8c) {
        C0C8G c0c8g;
        InterfaceC313400CAd interfaceC313400CAdMw;
        Intrinsics.checkNotNullParameter(roomId, "roomId");
        this.LIZ = roomId;
        this.LIZIZ = c0c8c;
        MutableLiveData<Boolean> mutableLiveData = new MutableLiveData<>();
        mutableLiveData.setValue(Boolean.FALSE);
        this.LIZJ = mutableLiveData;
        this.LIZLLL = new MutableLiveData<>();
        this.LJ = new MutableLiveData<>();
        KtvEarMonitor ktvEarMonitor = new KtvEarMonitor(c0c8c);
        ktvEarMonitor.LJIIIZ();
        this.LJI = ktvEarMonitor;
        this.LJIIIZ = new C0PRJ();
        this.LJIIJ = new ArrayList();
        ?? r2 = new C0CLA() { // from class: X.0PBV
            @Override // X.C0CA4
            public final /* synthetic */ void A2() {
            }

            @Override // X.C0CLA
            public final void A3(ILinkerMessageBridge msg) {
                Intrinsics.checkNotNullParameter(msg, "msg");
            }

            @Override // X.C0CLA
            public final /* synthetic */ void B() {
            }

            @Override // X.InterfaceC316060CKj
            public final void C2(long j, Throwable throwable) {
                Intrinsics.checkNotNullParameter(throwable, "throwable");
            }

            @Override // X.InterfaceC313320C9v
            public final void Fb(long j, Throwable throwable) {
                Intrinsics.checkNotNullParameter(throwable, "throwable");
            }

            @Override // X.C0CLA
            public final void K9(ILinkMicMessage msg) {
                Intrinsics.checkNotNullParameter(msg, "msg");
            }

            @Override // X.InterfaceC316280CLf
            public final void L2(Client client, int i, long j, Object... params) {
                Intrinsics.checkNotNullParameter(params, "params");
            }

            @Override // X.C0CLA
            public final /* synthetic */ void LJJJJ() {
            }

            @Override // X.InterfaceC316050CKi
            public final void LLFII(long j, Throwable throwable) {
                Intrinsics.checkNotNullParameter(throwable, "throwable");
            }

            @Override // X.C0CLA
            public final void LLIIII(ILinkMicMessageBridge msg) {
                Intrinsics.checkNotNullParameter(msg, "msg");
            }

            @Override // X.InterfaceC299950BiY
            public final /* synthetic */ void LLLLL(long j, OperateType operateType, BaseCheckException baseCheckException) {
                C299920BiV.LIZ(operateType, baseCheckException);
            }

            @Override // X.InterfaceC299950BiY
            public final void LLLLLLLLL(long j, OperateType operationType) {
                Intrinsics.checkNotNullParameter(operationType, "operationType");
            }

            @Override // X.C0CLA
            public final /* synthetic */ void LLLLLLLZIL() {
            }

            @Override // X.C0CLA
            public final void LLLZIL(ILinkMicMessageBridge msg) {
                Intrinsics.checkNotNullParameter(msg, "msg");
            }

            @Override // X.C0CLA
            public final void LLZLL(C0CLR error) {
                Intrinsics.checkNotNullParameter(error, "error");
            }

            @Override // X.InterfaceC316050CKi
            public final void LLZZ(long j, C12M5 response) {
                Intrinsics.checkNotNullParameter(response, "response");
            }

            @Override // X.InterfaceC316350CLm
            public final void T8(int i, int i2, Exception exception) {
                Intrinsics.checkNotNullParameter(exception, "exception");
            }

            @Override // X.C0CLA
            public final void W2(ILinkMicMessageBridge msg) {
                Intrinsics.checkNotNullParameter(msg, "msg");
            }

            @Override // X.C0CA3
            public final /* synthetic */ void W4() {
            }

            @Override // X.InterfaceC313320C9v
            public final InterfaceC316240CLb Xa(String liveCoreSetting) {
                Intrinsics.checkNotNullParameter(liveCoreSetting, "liveCoreSetting");
                return null;
            }

            @Override // X.InterfaceC316070CKk
            public final void Z1(long j, C12M5 response) {
                Intrinsics.checkNotNullParameter(response, "response");
            }

            @Override // X.InterfaceC316070CKk
            public final void Z6(long j, Throwable throwable) {
                Intrinsics.checkNotNullParameter(throwable, "throwable");
            }

            @Override // X.InterfaceC316080CKl
            public final void ab(long j, C12M5 response) {
                Intrinsics.checkNotNullParameter(response, "response");
            }

            @Override // X.InterfaceC313320C9v
            public final void cb(long j, InterfaceC316240CLb client) {
                Intrinsics.checkNotNullParameter(client, "client");
            }

            @Override // X.InterfaceC316060CKj
            public final void e5(long j, C12M5 response) {
                Intrinsics.checkNotNullParameter(response, "response");
            }

            @Override // X.InterfaceC316260CLd
            public final /* synthetic */ void g1(Client client, String str) {
                C0C93.LIZIZ(client, str);
            }

            @Override // X.InterfaceC316350CLm
            public final /* synthetic */ void ha(int i, int i2, int i3) {
            }

            @Override // X.InterfaceC316040CKh
            public final void ja(long j, Throwable throwable) {
                Intrinsics.checkNotNullParameter(throwable, "throwable");
            }

            @Override // X.InterfaceC316260CLd
            public final /* synthetic */ void mg(InterfaceC316240CLb interfaceC316240CLb, String str) {
                C0C93.LIZ(interfaceC316240CLb, str);
            }

            @Override // X.InterfaceC316040CKh
            public final void n7(long j, C12M5 response) {
                Intrinsics.checkNotNullParameter(response, "response");
            }

            @Override // X.InterfaceC316080CKl
            public final void oe(long j, Throwable throwable) {
                Intrinsics.checkNotNullParameter(throwable, "throwable");
            }

            @Override // X.InterfaceC316290CLg
            public final void p3(long j, Throwable throwable) {
                Intrinsics.checkNotNullParameter(throwable, "throwable");
            }

            @Override // X.InterfaceC316260CLd
            public final /* synthetic */ void q0() {
            }

            @Override // X.InterfaceC316290CLg
            public final void q1(long j, Client client) {
                Intrinsics.checkNotNullParameter(client, "client");
            }

            @Override // X.C0CLA
            public final /* synthetic */ void q9() {
            }

            @Override // X.C0CLA
            public final void u(ILinkMicMessageBridge msg) {
                Intrinsics.checkNotNullParameter(msg, "msg");
            }

            @Override // X.InterfaceC316280CLf
            public final /* synthetic */ void ue(Client client, int i, long j, Exception exc) {
            }

            @Override // X.InterfaceC316260CLd
            public final void o0() {
                this.a.LJFF();
            }
        };
        this.LJIIJJI = r2;
        this.LJIIL = new InterfaceC271070Ad4() { // from class: com.bytedance.android.livesdk.ktvimpl.realtimechorus.video.VideoChorusPlayerProxy$musicDownloadCallback$1
            @Override // X.InterfaceC271070Ad4
            public final void LIZJ(int i, MusicPanel musicPanel) {
                if (musicPanel != null) {
                    this.LIZ.getClass();
                    if (com.bytedance.android.live.ktv.common.util.KtvUtilsKt.LJIL(musicPanel, VideoChorusPlayerProxy.LJIJ())) {
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("music id == ");
                        sb.append(musicPanel.getMusicId());
                        sb.append(" ;; progress == ");
                        sb.append(i);
                        C644930PBg.LIZIZ("VideoChorusPlayerProxy", StringBuilderCache.release(sb));
                        UtilityKotlinExtentionsKt.LIZJ(this, new ALambdaS30S0001000_15(i, 7));
                    }
                }
            }

            @Override // X.InterfaceC271070Ad4
            public final void LIZ(MusicPanel musicPanel, int i, String str) {
                String strLJIJJ;
                String strLJIILJJIL;
                KtvMusic music;
                KtvComponentOrderSongDataContext.f.getClass();
                InterfaceC655010Pfs interfaceC655010PfsLIZ = KtvComponentOrderSongDataContext.Companion.LIZ();
                if (interfaceC655010PfsLIZ != null) {
                    if (musicPanel == null || (music = musicPanel.getMusic()) == null || (strLJIILJJIL = music.LJIILJJIL()) == null) {
                        strLJIILJJIL = "";
                    }
                    interfaceC655010PfsLIZ.HJ(strLJIILJJIL);
                }
                if (musicPanel != null) {
                    this.LIZ.getClass();
                    if (com.bytedance.android.live.ktv.common.util.KtvUtilsKt.LJIL(musicPanel, VideoChorusPlayerProxy.LJIJ())) {
                        ((ArrayList) this.LIZ.LJIIJ).remove(musicPanel);
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("musicDownloadCallback ");
                        KtvMusic music2 = musicPanel.getMusic();
                        if (music2 != null) {
                            strLJIJJ = music2.LJIJJ();
                        } else {
                            strLJIJJ = null;
                        }
                        sb.append(strLJIJJ);
                        sb.append(" onFailed errorCode : ");
                        sb.append(i);
                        sb.append("  ");
                        sb.append(str);
                        sb.append(' ');
                        C644930PBg.LIZIZ("VideoChorusPlayerProxy", StringBuilderCache.release(sb));
                        UtilityKotlinExtentionsKt.LIZJ(this, new ALambdaS899S0100000_15(musicPanel, 715));
                    }
                }
            }

            @Override // X.InterfaceC271070Ad4
            public final void LIZIZ(MusicPanel musicPanel, String str, String str2) {
                String strLJIILJJIL;
                KtvMusic music;
                KtvComponentOrderSongDataContext.f.getClass();
                InterfaceC655010Pfs interfaceC655010PfsLIZ = KtvComponentOrderSongDataContext.Companion.LIZ();
                if (interfaceC655010PfsLIZ != null) {
                    if (musicPanel == null || (music = musicPanel.getMusic()) == null || (strLJIILJJIL = music.LJIILJJIL()) == null) {
                        strLJIILJJIL = "";
                    }
                    interfaceC655010PfsLIZ.HJ(strLJIILJJIL);
                }
                if (musicPanel != null) {
                    this.LIZ.getClass();
                    if (com.bytedance.android.live.ktv.common.util.KtvUtilsKt.LJIL(musicPanel, VideoChorusPlayerProxy.LJIJ())) {
                        ((ArrayList) this.LIZ.LJIIJ).remove(musicPanel);
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("music id == ");
                        sb.append(musicPanel.getMusicId());
                        sb.append(" ;; onSuccessed");
                        C644930PBg.LIZIZ("VideoChorusPlayerProxy", StringBuilderCache.release(sb));
                        UtilityKotlinExtentionsKt.LIZJ(this, new ALambdaS899S0100000_15(musicPanel, 716));
                    }
                }
            }
        };
        if (c0c8c != null && (c0c8g = (C0C8G) c0c8c.getScopeServiceOrNullInMultiLinkRoom(C0C8G.class)) != null && (interfaceC313400CAdMw = c0c8g.mw()) != 0) {
            interfaceC313400CAdMw.LJIJJ(r2, true);
        }
    }
}
