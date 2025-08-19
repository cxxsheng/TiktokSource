package X;

import android.view.ViewGroup;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.android.live.api.KtExtFunsKt;
import com.bytedance.android.live.liveinteract.multianchor.model.ILinkMicMessage;
import com.bytedance.android.live.liveinteract.plantform.permission.model.BaseCheckException;
import com.bytedance.android.live.liveinteract.plantform.permission.model.OperateType;
import com.bytedance.android.livelinksdk.Client;
import com.bytedance.android.livesdk.ktvimpl.base.component.lyric.KaraokeLyricComponent;
import com.bytedance.android.livesdk.ktvimpl.base.component.midi.KaraokeMidiViewModel;
import com.bytedance.android.livesdk.ktvimpl.ktvroom.view.midi.KtvComponentMidiView;
import com.bytedance.android.livesdk.ktvimpl.realtimechorus.video.VideoChorusViewManager$updateMusicPanelIfNeed$1$4;
import com.bytedance.android.livesdk.link.model.bridge.ILinkMicMessageBridge;
import com.bytedance.android.livesdk.link.model.bridge.ILinkerMessageBridge;
import com.bytedance.android.livesdk.message.model.KtvMusic;
import com.bytedance.android.livesdk.message.model.MusicPanel;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.component.lyric.model.LyricsDisplayConfig;
import com.bytedance.memoryx.StringBuilderCache;
import defpackage.KaraokeLyricTimer;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS353S0000000_1;
import kotlin.jvm.internal.AFLambdaS357S0000000_5;
import kotlin.jvm.internal.ALambdaS899S0100000_15;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0PTH, reason: invalid class name */
/* loaded from: classes8.dex */
public final class C0PTH {
    public final ViewGroup LIZ;
    public final ViewGroup LIZIZ;
    public final LifecycleOwner LIZJ;
    public final C0C8C LIZLLL;
    public KaraokeLyricComponent LJ;
    public C0PTA LJFF;
    public MusicPanel LJI;
    public boolean LJII;
    public final C0PBX LJIIIIZZ;

    public final void LIZLLL() {
        KaraokeMidiViewModel karaokeMidiViewModel;
        KaraokeLyricTimer karaokeLyricTimer;
        KaraokeLyricComponent karaokeLyricComponent = this.LJ;
        if (karaokeLyricComponent != null && (karaokeLyricTimer = karaokeLyricComponent.k.LJFF) != null) {
            karaokeLyricTimer.LIZJ(null);
        }
        C0PTA c0pta = this.LJFF;
        if (c0pta != null && (karaokeMidiViewModel = c0pta.h) != null) {
            karaokeMidiViewModel.bl1(Long.valueOf(karaokeMidiViewModel.j));
        }
    }

    public final void LIZIZ() {
        C0C8G c0c8g;
        InterfaceC313400CAd interfaceC313400CAdMw;
        C0C8C c0c8c = this.LIZLLL;
        if (c0c8c != null && (c0c8g = (C0C8G) c0c8c.getScopeServiceOrNullInMultiLinkRoom(C0C8G.class)) != null && (interfaceC313400CAdMw = c0c8g.mw()) != null) {
            interfaceC313400CAdMw.LJIJ(this.LJIIIIZZ);
        }
        C0PTA c0pta = this.LJFF;
        if (c0pta != null) {
            c0pta.onDestroy();
        }
        this.LJFF = null;
        KaraokeLyricComponent karaokeLyricComponent = this.LJ;
        if (karaokeLyricComponent != null) {
            karaokeLyricComponent.onDestroy();
        }
        this.LJ = null;
    }

    public final void LIZJ() {
        KaraokeLyricComponent karaokeLyricComponent = this.LJ;
        if (karaokeLyricComponent != null) {
            KaraokeLyricTimer karaokeLyricTimer = karaokeLyricComponent.k.LJFF;
            if (karaokeLyricTimer != null) {
                karaokeLyricTimer.LIZIZ(null);
            }
            karaokeLyricComponent.LJII();
        }
        C0PTA c0pta = this.LJFF;
        if (c0pta != null) {
            KaraokeMidiViewModel karaokeMidiViewModel = c0pta.h;
            if (karaokeMidiViewModel != null) {
                KaraokeMidiViewModel.Yk1(karaokeMidiViewModel.g);
            }
            KtvComponentMidiView ktvComponentMidiView = c0pta.i;
            if (ktvComponentMidiView != null) {
                ktvComponentMidiView.g8();
            }
        }
    }

    public final void LJ(long j) {
        C0PTZ c0ptz;
        MusicPanel musicPanelLIZIZ;
        KaraokeMidiViewModel karaokeMidiViewModel;
        C0PBJ musicPlayer;
        KaraokeLyricComponent karaokeLyricComponent = this.LJ;
        if (karaokeLyricComponent != null && (c0ptz = karaokeLyricComponent.g) != null && (musicPanelLIZIZ = c0ptz.LIZIZ()) != null) {
            KtvMusic.Companion companion = KtvMusic.I;
            KtvMusic music = musicPanelLIZIZ.getMusic();
            companion.getClass();
            long jLIZIZ = KtvMusic.Companion.LIZIZ(music) * 1000;
            if (j > 0) {
                if (1 <= jLIZIZ && jLIZIZ < j) {
                    return;
                }
                KaraokeLyricComponent karaokeLyricComponent2 = this.LJ;
                if (karaokeLyricComponent2 != null) {
                    KaraokeLyricTimer karaokeLyricTimer = karaokeLyricComponent2.k.LJFF;
                    if (karaokeLyricTimer != null) {
                        karaokeLyricTimer.LIZ(j);
                    }
                    karaokeLyricComponent2.LJII();
                }
                C0PTA c0pta = this.LJFF;
                if (c0pta == null || (karaokeMidiViewModel = c0pta.h) == null) {
                    return;
                }
                long jAbs = Math.abs(karaokeMidiViewModel.j - j);
                if (j < karaokeMidiViewModel.j || jAbs < KaraokeMidiViewModel.r) {
                    return;
                }
                karaokeMidiViewModel.j = j;
                C0PCZ c0pczLIZJ = karaokeMidiViewModel.a.LIZJ();
                if (c0pczLIZJ == null || (musicPlayer = c0pczLIZJ.getMusicPlayer()) == null) {
                    return;
                }
                musicPlayer.LIZJ(j);
            }
        }
    }

    /* JADX WARN: Type inference failed for: r0v26, types: [X.0PTN] */
    public final void LIZ(LifecycleOwner owner) {
        KaraokeLyricComponent karaokeLyricComponent;
        C0C8G c0c8g;
        InterfaceC313400CAd interfaceC313400CAdMw;
        Intrinsics.checkNotNullParameter(owner, "owner");
        ViewGroup viewGroup = this.LIZIZ;
        if (viewGroup != null) {
            karaokeLyricComponent = new KaraokeLyricComponent(owner, viewGroup, new C0PTZ() { // from class: X.0PTN
                @Override // X.C0PTC
                public final MusicPanel LIZIZ() {
                    MusicPanel musicPanelCl1;
                    int i = C648360POl.g;
                    C648360POl c648360POlLIZ = C269790Ab0.LIZ();
                    if (c648360POlLIZ == null || (musicPanelCl1 = c648360POlLIZ.cl1()) == null) {
                        return this.LIZ.LJI;
                    }
                    return musicPanelCl1;
                }
            });
        } else {
            karaokeLyricComponent = null;
        }
        this.LJ = karaokeLyricComponent;
        if (karaokeLyricComponent != null) {
            karaokeLyricComponent.j = new ALambdaS899S0100000_15(this, 717);
            C649710PTq c649710PTq = karaokeLyricComponent.k;
            c649710PTq.getClass();
            LyricsDisplayConfig lyricsDisplayConfigLJ = c649710PTq.LJI.LJ();
            if (lyricsDisplayConfigLJ != null) {
                lyricsDisplayConfigLJ.LJI("#2AF2C9", "#B3FFFFFF");
            }
            float fLIZJ = C1621630sBy.LIZJ(19.0f);
            float fLIZJ2 = C1621630sBy.LIZJ(13.0f);
            LyricsDisplayConfig lyricsDisplayConfigLJ2 = karaokeLyricComponent.k.LJI.LJ();
            lyricsDisplayConfigLJ2.LJIIJ.setTextSize(fLIZJ);
            lyricsDisplayConfigLJ2.LJIIJJI.setTextSize(fLIZJ);
            lyricsDisplayConfigLJ2.LJIIL.setTextSize(fLIZJ);
            lyricsDisplayConfigLJ2.LJIIIIZZ.setTextSize(fLIZJ2);
            karaokeLyricComponent.k.LJI.LJ().LJIILJJIL = false;
            karaokeLyricComponent.k.LJI.LJ().LIZ = 8.0f;
            karaokeLyricComponent.LIZ(new ViewGroup.LayoutParams(-1, -1));
        }
        C0C8C c0c8c = this.LIZLLL;
        if (c0c8c != null && (c0c8g = (C0C8G) c0c8c.getScopeServiceOrNullInMultiLinkRoom(C0C8G.class)) != null && (interfaceC313400CAdMw = c0c8g.mw()) != null) {
            interfaceC313400CAdMw.LJIJJ(this.LJIIIIZZ, true);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v55, types: [X.0POo] */
    public final void LJFF(C648400POp param) {
        List<String> listListOf;
        KaraokeMidiViewModel karaokeMidiViewModel;
        MusicPanel musicPanelLIZIZ;
        String str;
        KtvMusic music;
        C0PTA c0pta;
        Intrinsics.checkNotNullParameter(param, "param");
        KtvMusic ktvMusic = null;
        Object[] objArr = 0;
        Object[] objArr2 = 0;
        Object[] objArr3 = 0;
        if (param.LIZJ && (this.LJII || C270760AcZ.LJIIIIZZ())) {
            LifecycleOwner lifecycleOwner = this.LIZJ;
            if (this.LJFF == null) {
                ViewGroup viewGroup = this.LIZ;
                if (viewGroup != null) {
                    c0pta = new C0PTA(lifecycleOwner, viewGroup, new C0PTD() { // from class: X.0POo
                        @Override // X.C0PTC
                        public final void LIZ() {
                        }

                        @Override // X.C0PTC
                        public final MusicPanel LIZIZ() {
                            int i = C648360POl.g;
                            C648360POl c648360POlLIZ = C269790Ab0.LIZ();
                            if (c648360POlLIZ != null) {
                                return c648360POlLIZ.cl1();
                            }
                            return null;
                        }

                        @Override // X.C0PTC
                        public final C0PCZ LIZJ() {
                            InterfaceC1702406ep<C0PCZ> interfaceC1702406epZk1;
                            C648350POk.f.getClass();
                            C648350POk c648350POkLIZ = C648300POf.LIZ();
                            if (c648350POkLIZ != null && (interfaceC1702406epZk1 = c648350POkLIZ.Zk1()) != null) {
                                return interfaceC1702406epZk1.getValue();
                            }
                            return null;
                        }

                        @Override // X.C0PTD
                        public final String getRoomId() {
                            IRoom value;
                            String idStr;
                            InterfaceC1162204Zt<IRoom> room = C313670CBe.LJ().getRoom();
                            if (room == null || (value = room.getValue()) == null || (idStr = value.getIdStr()) == null) {
                                return "";
                            }
                            return idStr;
                        }
                    });
                    c0pta.LIZ(new ViewGroup.LayoutParams(-1, -1));
                } else {
                    c0pta = null;
                }
                this.LJFF = c0pta;
            }
        } else {
            C0PTA c0pta2 = this.LJFF;
            if (c0pta2 != null) {
                c0pta2.onDestroy();
            }
            this.LJFF = null;
        }
        int i = 0;
        Object[] objArr4 = 0;
        if (param.LIZLLL.length() > 0) {
            listListOf = CollectionsKt__CollectionsJVMKt.listOf(param.LIZLLL);
        } else {
            listListOf = null;
        }
        MusicPanel musicPanel = this.LJI;
        if (musicPanel != null && (music = musicPanel.getMusic()) != null) {
            music.setId(((Number) LJI(Long.valueOf(KtExtFunsKt.parseLong(param.LIZ)), Long.valueOf(music.getId()), AFLambdaS353S0000000_1.get$arr$(15))).longValue());
            music.LJJJJIZL((String) LJI(param.LIZ, music.LJIILJJIL(), AFLambdaS357S0000000_5.get$arr$(120)));
            music.LJJJJJ(((Number) LJI(Integer.valueOf(param.LJ), Integer.valueOf(music.LJIILL()), AFLambdaS353S0000000_1.get$arr$(16))).intValue());
            music.LJJJJJL((List) LJI(listListOf, music.LJIILLIIL(), (VideoChorusViewManager$updateMusicPanelIfNeed$1$4) new Function1<List<? extends String>, Boolean>() { // from class: com.bytedance.android.livesdk.ktvimpl.realtimechorus.video.VideoChorusViewManager$updateMusicPanelIfNeed$1$4
                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Boolean invoke(List<? extends String> list) {
                    boolean z = false;
                    if (list != null && (!r4.isEmpty())) {
                        z = true;
                    }
                    return Boolean.valueOf(z);
                }
            }));
        } else {
            MusicPanel musicPanel2 = new MusicPanel(ktvMusic, i, objArr3 == true ? 1 : 0, objArr4 == true ? 1 : 0, MusicPanel.MusicPanelSource.KTV, objArr2 == true ? 1 : 0, objArr == true ? 1 : 0, 536870879);
            KtvMusic music2 = musicPanel2.getMusic();
            music2.setId(KtExtFunsKt.parseLong(param.LIZ));
            music2.LJJJJIZL(param.LIZ);
            music2.LJJJJJ(param.LJ);
            music2.LJJJJJL(listListOf);
            this.LJI = musicPanel2;
        }
        KaraokeLyricComponent karaokeLyricComponent = this.LJ;
        if (karaokeLyricComponent != null) {
            C649710PTq c649710PTq = karaokeLyricComponent.k;
            c649710PTq.getClass();
            C0PTZ c0ptz = c649710PTq.LIZJ;
            if (c0ptz != null && (musicPanelLIZIZ = c0ptz.LIZIZ()) != null) {
                List<String> listLJIILLIIL = musicPanelLIZIZ.getMusic().LJIILLIIL();
                if (listLJIILLIIL == null || (str = listLJIILLIIL.get(0)) == null) {
                    str = "";
                }
                String strLJFF = C648540PPd.LJFF(musicPanelLIZIZ.getMusicId(), str);
                StringBuilder sb = StringBuilderCache.get();
                sb.append("startMusic, path = ");
                sb.append(strLJFF);
                sb.append(", lyricUrl = ");
                sb.append(str);
                C0PTP.LIZ("KaraokeLyricPresenter", StringBuilderCache.release(sb));
                c649710PTq.LJ = param;
                c649710PTq.LJI.LIZ(str, strLJFF);
            }
        }
        C0PTA c0pta3 = this.LJFF;
        if (c0pta3 != null && (karaokeMidiViewModel = c0pta3.h) != null && karaokeMidiViewModel.f6681m.getValue() == null) {
            KaraokeMidiViewModel.Yk1(karaokeMidiViewModel.f);
            karaokeMidiViewModel.f6681m.setValue(null);
            karaokeMidiViewModel.al1(karaokeMidiViewModel.a.LIZIZ());
        }
    }

    public static Object LJI(Object obj, Object obj2, Function1 function1) {
        if (!((Boolean) function1.invoke(obj)).booleanValue()) {
            return obj2;
        }
        return obj;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v2, types: [X.0PBX] */
    public C0PTH(ViewGroup viewGroup, ViewGroup viewGroup2, LifecycleOwner owner, C0C8C c0c8c) {
        Intrinsics.checkNotNullParameter(owner, "owner");
        this.LIZ = viewGroup;
        this.LIZIZ = viewGroup2;
        this.LIZJ = owner;
        this.LIZLLL = c0c8c;
        Object[] objArr = 0 == true ? 1 : 0;
        Object[] objArr2 = 0 == true ? 1 : 0;
        Object[] objArr3 = 0 == true ? 1 : 0;
        this.LJI = new MusicPanel(null, 0, objArr, 0 == true ? 1 : 0, MusicPanel.MusicPanelSource.KTV, objArr2, objArr3, 536870879);
        this.LJIIIIZZ = new C0CLA() { // from class: X.0PBX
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

            @Override // X.InterfaceC316260CLd
            public final /* synthetic */ void o0() {
            }

            @Override // X.InterfaceC316080CKl
            public final void oe(long j, Throwable throwable) {
                Intrinsics.checkNotNullParameter(throwable, "throwable");
            }

            @Override // X.InterfaceC316290CLg
            public final void p3(long j, Throwable throwable) {
                Intrinsics.checkNotNullParameter(throwable, "throwable");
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
            public final void q0() {
                C0PAM.LIZ("VideoChorusViewManager", "onReleaseLiveClient");
                this.a.LJII = false;
            }

            @Override // X.InterfaceC313320C9v
            public final void cb(long j, InterfaceC316240CLb client) {
                Intrinsics.checkNotNullParameter(client, "client");
                C0PAM.LIZ("VideoChorusViewManager", "onLiveClientInitSuccess");
                this.a.LJII = true;
            }
        };
    }
}
