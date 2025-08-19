package X;

import Y.ACListenerS53S0100000_16;
import Y.AObjectS186S0200000_9;
import Y.AObserverS387S0200000_16;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.FrameLayout;
import androidx.appcompat.app.AppCompatActivity;
import androidx.lifecycle.MutableLiveData;
import com.GlobalProxyLancet;
import com.bytedance.creativex.camerakit.camera.session.ICaptureSessionProtoService;
import com.bytedance.objectcontainer.ObjectContainer;
import com.heytap.mcssdk.constant.MessageConstant;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.shortvideo.CameraComponentModel;
import com.ss.android.ugc.aweme.shortvideo.ShortVideoContext;
import com.ss.android.ugc.aweme.shortvideo.monitor.CreativeMonitorExperiment;
import com.ss.android.ugc.aweme.shortvideo.util.ToolsLogUtil;
import com.ss.android.ugc.aweme.sticker.types.game.IGameContext;
import com.ss.android.ugc.aweme.tools.RecordingSpeed;
import com.ss.android.ugc.effectmanager.effect.model.Effect;

/* renamed from: X.0REz, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C696860REz implements InterfaceC693880R3n {
    public final InterfaceC687550QrG LIZ;
    public final ObjectContainer LIZIZ;
    public final InterfaceC704490RdU LIZJ;
    public final ICaptureSessionProtoService LIZLLL;
    public final C0RF4 LJ;
    public final C0RF5 LJFF;
    public final AppCompatActivity LJI;
    public Effect LJII;
    public boolean LJIIIIZZ;
    public long LJIIIZ;
    public boolean LJIIJ;
    public boolean LJIIJJI;
    public int LJIIL;
    public boolean LJIILIIL;
    public final IGameContext LJIILJJIL;
    public final InterfaceC692420Qz7 LJIILL;
    public final C0GX3 LJIILLIIL;
    public final C0RF1 LJIIZILJ;

    @Override // X.InterfaceC693880R3n
    public final void onDestroy() {
        this.LJIILLIIL.LJJIJIIJIL(this.LJIIZILJ);
    }

    @Override // X.InterfaceC693880R3n
    public final void pauseGame() {
        this.LJIIIIZZ = false;
        this.LJ.LIZ();
    }

    public final ShortVideoContext LIZJ() {
        return ((C694390R5m) C0R63.LIZJ(this.LIZIZ, this.LJI).get(C694390R5m.class)).a;
    }

    public final void LJ() {
        if (this.LJIIJJI) {
            if (this.LJIIIZ > 0) {
                ShortVideoContext shortVideoContextLIZJ = LIZJ();
                if (shortVideoContextLIZJ != null) {
                    shortVideoContextLIZJ.LJJLJ(this.LJIIIZ);
                }
                this.LJIIIZ = 0L;
                return;
            }
            return;
        }
        this.LJIIIIZZ = false;
        InterfaceC692890Qzs interfaceC692890QzsLIZ = ((C692410Qz6) this.LJIILL).LIZ();
        C0R50 c0r50 = new C0R50("on quit game");
        c0r50.LIZ = 6;
        interfaceC692890QzsLIZ.a81(c0r50);
        ShortVideoContext shortVideoContextLIZJ2 = LIZJ();
        if (shortVideoContextLIZJ2 != null) {
            shortVideoContextLIZJ2.b.y = 0;
        }
        int i = this.LJIIL;
        if (i != 0) {
            if (i == 1) {
                this.LJ.LIZJ(this.LJII);
                return;
            }
            return;
        }
        LIZIZ();
    }

    /* JADX WARN: Removed duplicated region for block: B:29:0x00cb  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x00d3  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZIZ() {
        /*
            r6 = this;
            long r1 = r6.LJIIIZ
            r3 = 0
            int r0 = (r1 > r3 ? 1 : (r1 == r3 ? 0 : -1))
            if (r0 <= 0) goto L15
            com.ss.android.ugc.aweme.shortvideo.ShortVideoContext r2 = r6.LIZJ()
            if (r2 == 0) goto L13
            long r0 = r6.LJIIIZ
            r2.LJJLJ(r0)
        L13:
            r6.LJIIIZ = r3
        L15:
            boolean r0 = r6.LJIIJJI
            if (r0 == 0) goto L1a
            return
        L1a:
            X.0Qz7 r0 = r6.LJIILL
            X.0Qz6 r0 = (X.C692410Qz6) r0
            X.0Qzs r0 = r0.LIZ()
            r5 = 1
            r2 = 0
            r0.uO(r5, r2)
            X.0RF5 r3 = r6.LJFF
            X.0RF3 r3 = (X.C0RF3) r3
            android.view.View r1 = r3.LIZIZ
            if (r1 == 0) goto L3b
            r0 = 8
            r1.setVisibility(r0)
            android.widget.FrameLayout r1 = r3.LIZJ
            android.view.View r0 = r3.LIZIZ
            com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(r1, r0)
        L3b:
            r6.LJIIJ = r2
            com.bytedance.objectcontainer.ObjectContainer r1 = r6.LIZIZ
            androidx.appcompat.app.AppCompatActivity r0 = r6.LJI
            androidx.lifecycle.ViewModelProvider r1 = X.C0R63.LIZJ(r1, r0)
            java.lang.Class<X.0QQ7> r0 = X.C0QQ7.class
            androidx.lifecycle.ViewModel r0 = r1.get(r0)
            X.0QQ7 r0 = (X.C0QQ7) r0
            r0.b = r2
            com.ss.android.ugc.aweme.sticker.types.game.IGameContext r0 = r6.LJIILJJIL
            r0.LIZIZ()
            com.ss.android.ugc.aweme.shortvideo.ShortVideoContext r4 = r6.LIZJ()
            if (r4 == 0) goto Ld3
            com.ss.android.ugc.aweme.shortvideo.CameraComponentModel r0 = r4.b
            r0.y = r2
            com.ss.android.ugc.aweme.shortvideo.CameraComponentModel r0 = r4.b
            com.ss.android.ugc.aweme.shortvideo.WorkSpace.Workspace r0 = r0.j
            java.lang.String r0 = r0.getMusicPath()
            if (r0 == 0) goto Ld3
            com.bytedance.creativex.camerakit.camera.session.ICaptureSessionProtoService r0 = r6.LIZLLL
            com.ss.android.ugc.asve.recorder.media.IMediaController r0 = r0.getMediaController()
            r0.LJJJJI(r5)
            com.bytedance.creativex.camerakit.camera.session.ICaptureSessionProtoService r0 = r6.LIZLLL
            com.ss.android.ugc.asve.recorder.effect.IEffectController r0 = r0.getEffectController()
            r0.LJJIJIIJIL(r5)
        L7a:
            X.0RdU r0 = r6.LIZJ
            X.0Rca r0 = (X.C703930Rca) r0
            r0.enableDoubleClick(r5)
            if (r4 == 0) goto L8f
            X.0kqJ r1 = X.C1339120kqJ.LIZIZ
            java.lang.String r0 = "GameModule#finishGame setMuted"
            com.ss.android.ugc.aweme.shortvideo.util.ToolsLogUtil.i(r1, r0)
            boolean r0 = r6.LJIILIIL
            r4.setMuted(r0)
        L8f:
            X.0QrG r2 = r6.LIZ
            boolean r0 = r6.LJIILIIL
            r1 = r0 ^ 1
            java.lang.String r0 = "bpea-audio_tools_game_mode_with_music_control_finish"
            com.bytedance.bpea.cert.token.TokenCert r0 = X.C1496380ovx.LIZ(r0)
            r2.fo(r0, r1)
            if (r4 == 0) goto Lcb
            X.0Tsv r0 = X.C2268221DjV.LIZ()
            X.0RZS r3 = r0.LJIILLIIL()
            com.bytedance.objectcontainer.ObjectContainer r2 = r6.LIZIZ
            boolean r1 = r4.LJJJ()
            boolean r0 = r4.isMuted()
            r5 = r5 ^ r0
            r3.enableAECAndLoudness(r2, r1, r5)
            com.ss.android.ugc.aweme.shortvideo.CameraComponentModel r0 = r4.b
            com.ss.android.ugc.aweme.shortvideo.model.GameDuetResource r0 = r0.A
            if (r0 == 0) goto Lcb
            X.0Qz7 r0 = r6.LJIILL
            X.0Qz6 r0 = (X.C692410Qz6) r0
            X.0Qzs r0 = r0.LIZ()
            r0.closeRecording()
        Lc7:
            r0 = 0
            r6.LJII = r0
            return
        Lcb:
            X.0RF4 r1 = r6.LJ
            com.ss.android.ugc.effectmanager.effect.model.Effect r0 = r6.LJII
            r1.LJ(r0)
            goto Lc7
        Ld3:
            com.bytedance.creativex.camerakit.camera.session.ICaptureSessionProtoService r0 = r6.LIZLLL
            com.ss.android.ugc.asve.recorder.media.IMediaController r0 = r0.getMediaController()
            r0.LJJJJI(r2)
            com.bytedance.creativex.camerakit.camera.session.ICaptureSessionProtoService r0 = r6.LIZLLL
            com.ss.android.ugc.asve.recorder.effect.IEffectController r0 = r0.getEffectController()
            r0.LJJIJIIJIL(r2)
            goto L7a
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C696860REz.LIZIZ():void");
    }

    @Override // X.InterfaceC693880R3n
    public final void LIZLLL() {
        ShortVideoContext shortVideoContextLIZJ = LIZJ();
        if (shortVideoContextLIZJ == null || this.LIZLLL.getMediaController().LJJJJIZL()) {
            return;
        }
        ((C692410Qz6) this.LJIILL).LIZ().uO(true, false);
        if (shortVideoContextLIZJ.LJLLLL()) {
            this.LIZ.fo(C1496380ovx.LIZ("bpea-audio_tools_game_mode_with_duet_init"), true);
        }
        this.LJIIIIZZ = true;
        if (this.LJIIIZ == 0) {
            this.LJIIIZ = shortVideoContextLIZJ.b.b;
        }
        this.LJ.LIZIZ();
        shortVideoContextLIZJ.LJJLJ(2147483647L);
        this.LJIILIIL = shortVideoContextLIZJ.isMuted();
        ToolsLogUtil.i(C1339120kqJ.LIZIZ, "GameModule#startPlay setMuted");
        shortVideoContextLIZJ.setMuted(false);
        this.LIZ.fo(C1496380ovx.LIZ("bpea-audio_tools_game_mode_with_music_control_init"), true);
        this.LIZLLL.getMediaController().LJJJJLL();
        this.LIZLLL.getMediaController().LJJIL(false);
        CameraComponentModel cameraComponentModel = shortVideoContextLIZJ.b;
        cameraComponentModel.y = 1;
        if (cameraComponentModel.A != null) {
            this.LIZLLL.getEffectController().LIZJ(MessageConstant.MessageType.MESSAGE_DATA, r0.getGameScore(), 0L, "");
        }
        this.LJIILJJIL.LIZ();
        C692410Qz6 c692410Qz6 = (C692410Qz6) this.LJIILL;
        c692410Qz6.LIZ().Bl(new C0R56(RecordingSpeed.NORMAL));
        c692410Qz6.LIZ().E20(new C0R0T(1, null, 30));
    }

    @Override // X.InterfaceC693880R3n
    public final void LIZ(String str, int i, Effect effect) throws Throwable {
        this.LJIIL = i;
        this.LJII = effect;
        this.LJ.LIZLLL(effect);
        this.LJIIJ = true;
        this.LJIIJJI = false;
        ((C0QQ7) C0R63.LIZJ(this.LIZIZ, this.LJI).get(C0QQ7.class)).b = true;
        C0RF3 c0rf3 = (C0RF3) this.LJFF;
        if (c0rf3.LIZIZ == null) {
            FrameLayout frameLayout = c0rf3.LIZJ;
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(frameLayout.getContext()), R.layout.__res_0x7f0d1ef5, frameLayout, false);
            c0rf3.LIZIZ = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.ll__res_0x7f0a4ebb), new ACListenerS53S0100000_16(c0rf3, 159));
            }
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(c0rf3.LIZJ);
        c0rf3.LIZJ.addView(c0rf3.LIZIZ);
        View view = c0rf3.LIZIZ;
        if (view != null) {
            view.setVisibility(0);
        }
        this.LIZLLL.getMediaController().LJJJJI(false);
        this.LIZLLL.getEffectController().LJJIJIIJIL(false);
        ((C703930Rca) this.LIZJ).enableDoubleClick(false);
        ShortVideoContext shortVideoContextLIZJ = LIZJ();
        if (!this.LJIIIIZZ && shortVideoContextLIZJ != null) {
            CreativeMonitorExperiment.LJII("enter_prop_game_page", new AObjectS186S0200000_9(shortVideoContextLIZJ, effect, 2));
        }
        if (this.LJII != null) {
            C696850REy c696850REyLIZ = C0RF0.LIZ(this.LJI, "VideoRecord");
            int i2 = c696850REyLIZ.LIZ.getInt(this.LJII.getEffectId(), 0);
            this.LIZLLL.getEffectController().LIZJ(46, 1L, i2, str);
            String effectId = this.LJII.getEffectId();
            int i3 = i2 + 1;
            if (c696850REyLIZ.LIZIZ == null) {
                c696850REyLIZ.LIZIZ = c696850REyLIZ.LIZ.edit();
            }
            c696850REyLIZ.LIZIZ.putInt(effectId, i3).apply();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v0, types: [X.0GR3, X.0RF1] */
    public C696860REz(AppCompatActivity appCompatActivity, ObjectContainer objectContainer, C0GX3 c0gx3, InterfaceC687550QrG interfaceC687550QrG, C0RF3 c0rf3, C692430Qz8 c692430Qz8, C692410Qz6 c692410Qz6, C0RF4 c0rf4) {
        ?? r1 = new C0GR3() { // from class: X.0RF1
            @Override // X.C0GR3
            public final boolean onKeyDown(int i, KeyEvent keyEvent) {
                C696860REz c696860REz = this.a;
                if (c696860REz.LJIIJ && i == 4) {
                    if (c696860REz.LJIIIIZZ) {
                        c696860REz.LJ();
                        return true;
                    }
                    c696860REz.LIZIZ();
                    return true;
                }
                return false;
            }
        };
        this.LJIIZILJ = r1;
        this.LIZ = interfaceC687550QrG;
        this.LIZIZ = objectContainer;
        this.LIZJ = interfaceC687550QrG.Of1();
        this.LIZLLL = interfaceC687550QrG.l0();
        this.LJ = c0rf4;
        this.LJI = appCompatActivity;
        this.LJIILJJIL = c692430Qz8;
        this.LJIILL = c692410Qz6;
        this.LJIILLIIL = c0gx3;
        c0gx3.LJJLIL(r1);
        this.LJFF = c0rf3;
        c0rf3.LIZ = new C0RF2(this, c692430Qz8);
        C0QQ7 c0qq7 = (C0QQ7) C0R63.LIZJ(objectContainer, appCompatActivity).get(C0QQ7.class);
        if (c0qq7.a == null) {
            c0qq7.a = new MutableLiveData<>();
        }
        c0qq7.a.observe(C0R66.LJ(objectContainer, appCompatActivity, false), new AObserverS387S0200000_16(this, c692410Qz6, 3));
    }
}
