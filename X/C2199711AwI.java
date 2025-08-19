package X;

import android.app.Activity;
import com.ss.android.ugc.aweme.music.model.Music;
import com.ss.android.ugc.aweme.music.new_model.MusicBuzModel;
import com.ss.android.ugc.aweme.shortvideo.model.MusicModel;
import com.ss.android.ugc.aweme.tools.music.proxy.OldMusicService;
import com.ss.android.ugc.gamora.recorder.choosemusic.play.RecordPlayerMusicController;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1AwI, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes42.dex */
public final class C2199711AwI implements C0RGE {
    public volatile InterfaceC2199501Avx LIZ;
    public volatile InterfaceC2199741AwL LIZIZ;

    @Override // X.C0RGE
    public final void pause() {
        InterfaceC2199501Avx interfaceC2199501Avx = this.LIZ;
        if (interfaceC2199501Avx != null) {
            interfaceC2199501Avx.pause();
        }
    }

    @Override // X.C0RGE
    public final void resume() {
        InterfaceC2199501Avx interfaceC2199501Avx = this.LIZ;
        if (interfaceC2199501Avx != null) {
            interfaceC2199501Avx.resume();
        }
    }

    @Override // X.C0RGE
    public final void onDestroy() {
        InterfaceC2199501Avx interfaceC2199501Avx = this.LIZ;
        if (interfaceC2199501Avx != null) {
            interfaceC2199501Avx.onDestroy();
        }
        this.LIZIZ = null;
        this.LIZ = null;
    }

    @Override // X.C0RGE
    public final void LIZIZ(InterfaceC2199741AwL onMusicLoadingListener) {
        Intrinsics.checkNotNullParameter(onMusicLoadingListener, "onMusicLoadingListener");
        this.LIZIZ = onMusicLoadingListener;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v1, types: [X.1AwJ] */
    @Override // X.C0RGE
    public final void LIZ(final RecordPlayerMusicController playView) {
        Intrinsics.checkNotNullParameter(playView, "playView");
        this.LIZ = OldMusicService.LIZJ().LJIILIIL(new C1DQU() { // from class: X.1AwJ
            @Override // X.C1DQU
            public final void Kb() {
            }

            @Override // X.C1DQU
            public final boolean LLILLIZIL() {
                playView.LLILLIZIL();
                return false;
            }

            @Override // X.C1DQU
            public final Activity getCurActivity() {
                return playView.getCurActivity();
            }

            @Override // X.C1DQU
            public final MusicBuzModel getModel() {
                playView.getModel();
                return null;
            }

            @Override // X.C1DQU
            public final void Ma(MusicBuzModel musicBuzModel) {
                InterfaceC2199741AwL interfaceC2199741AwL = this.LIZIZ;
                if (interfaceC2199741AwL != null) {
                    interfaceC2199741AwL.LIZIZ();
                }
            }

            @Override // X.C1DQU
            public final void Ex(MusicBuzModel musicBuzModel, long j) {
                Music music;
                InterfaceC2199741AwL interfaceC2199741AwL = this.LIZIZ;
                if (interfaceC2199741AwL != null) {
                    if (musicBuzModel != null && (music = musicBuzModel.getMusic()) != null) {
                        music.convertToMusicModel();
                    }
                    interfaceC2199741AwL.LIZ();
                }
            }

            @Override // X.C1DQU
            public final void LLLLLIL(String str, MusicBuzModel musicBuzModel, String str2) {
                MusicModel musicModelConvertToMusicModel;
                Music music;
                InterfaceC2199731AwK interfaceC2199731AwK = playView;
                if (musicBuzModel != null && (music = musicBuzModel.getMusic()) != null) {
                    musicModelConvertToMusicModel = music.convertToMusicModel();
                } else {
                    musicModelConvertToMusicModel = null;
                }
                interfaceC2199731AwK.LLILLJJLI(str, musicModelConvertToMusicModel, str2);
            }
        });
    }

    @Override // X.C0RGE
    public final void LIZJ(Music music) {
        InterfaceC2199501Avx interfaceC2199501Avx = this.LIZ;
        if (interfaceC2199501Avx != null) {
            MusicBuzModel.Companion.getClass();
            interfaceC2199501Avx.LJJIII(11, C2259771DQe.LIZ(music), true);
        }
    }

    @Override // X.C0RGE
    public final void LIZLLL(MusicModel musicModel, String str) {
        InterfaceC2199501Avx interfaceC2199501Avx;
        InterfaceC2199501Avx interfaceC2199501Avx2;
        if (str != null && (interfaceC2199501Avx2 = this.LIZ) != null) {
            interfaceC2199501Avx2.LJJIIJ(str);
        }
        if (musicModel != null && (interfaceC2199501Avx = this.LIZ) != null) {
            interfaceC2199501Avx.LJJIFFI(musicModel, 11, false);
        }
    }
}
