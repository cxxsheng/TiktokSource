package X;

import android.content.Context;
import android.net.Uri;
import android.view.Surface;
import android.view.ViewGroup;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.live.alphaplayer.model.VideoInfo;
import com.ss.ttm.player.MediaPlayer;
import com.ss.ttm.player.TTPlayerConfiger;

/* renamed from: X.18ja, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes40.dex */
public final class C21408718ja {
    public final Context LIZ;
    public final LifecycleOwner LIZIZ;
    public final ViewGroup LIZJ;
    public final boolean LIZLLL = false;
    public C21407418jN LJ;

    public final void LIZ() {
        C658060Pkn c1frc;
        if (this.LIZJ == null) {
            return;
        }
        final Context context = this.LIZ;
        LifecycleOwner lifecycleOwner = this.LIZIZ;
        C21407418jN c21407418jN = null;
        if (context != null && lifecycleOwner != null) {
            C2339031GaQ c2339031GaQ = new C2339031GaQ();
            c2339031GaQ.LIZ = context;
            c2339031GaQ.LIZIZ = lifecycleOwner;
            c2339031GaQ.LIZJ = 1;
            try {
                c1frc = new C658060Pkn<C2401241IsZ>(context) { // from class: X.1IsZ
                    public final Context g;
                    public C2401191IsU h;
                    public final AnonymousClass1834 i;
                    public final AnonymousClass1833 j;
                    public final AnonymousClass1835 k;
                    public final AnonymousClass1836 l;

                    @Override // X.C658060Pkn, X.InterfaceC2354601GzX
                    public final void LIZIZ() {
                        this.h.setScreenOnWhilePlaying(true);
                    }

                    @Override // X.C658060Pkn, X.InterfaceC2354601GzX
                    public final String LJI() {
                        return C2401241IsZ.class.getSimpleName();
                    }

                    @Override // X.C658060Pkn, X.InterfaceC2354601GzX
                    public final int getCurrentPosition() {
                        return this.h.getCurrentPosition();
                    }

                    @Override // X.C658060Pkn, X.InterfaceC2354601GzX
                    public final boolean isPlaying() {
                        return this.h.isPlaying();
                    }

                    @Override // X.C658060Pkn, X.InterfaceC2354601GzX
                    public final void pause() {
                        this.h.pause();
                    }

                    @Override // X.C658060Pkn, X.InterfaceC2354601GzX
                    public final void prepareAsync() {
                        this.h.prepareAsync();
                    }

                    @Override // X.C658060Pkn, X.InterfaceC2354601GzX
                    public final void release() {
                        this.h.release();
                    }

                    @Override // X.C658060Pkn, X.InterfaceC2354601GzX
                    public final void reset() {
                        this.h.reset();
                    }

                    @Override // X.C658060Pkn, X.InterfaceC2354601GzX
                    public final void start() {
                        this.h.start();
                    }

                    @Override // X.C658060Pkn, X.InterfaceC2354601GzX
                    public final void stop() {
                        this.h.stop();
                    }

                    @Override // X.C658060Pkn, X.InterfaceC2354601GzX
                    public final VideoInfo getVideoInfo() {
                        return new VideoInfo(this.h.getVideoWidth(), this.h.getVideoHeight(), this.h.getDuration());
                    }

                    @Override // X.C658060Pkn, X.InterfaceC2354601GzX
                    public final void LIZLLL() throws Exception {
                        TTPlayerConfiger.setValue(2, true);
                        TTPlayerConfiger.setValue(1, true);
                        TTPlayerConfiger.setValue(11, true);
                        C2401191IsU c2401191IsULIZ = C2401191IsU.LIZ(this.g);
                        if (c2401191IsULIZ == null) {
                            TTPlayerConfiger.setValue(2, true);
                            TTPlayerConfiger.setValue(1, true);
                            TTPlayerConfiger.setValue(11, true);
                            c2401191IsULIZ = C2401191IsU.LIZ(this.g);
                            if (c2401191IsULIZ == null || c2401191IsULIZ.isOSPlayer()) {
                                throw new Exception("create ttplayer failure");
                            }
                        }
                        this.h = c2401191IsULIZ;
                        c2401191IsULIZ.setIntOption(36, 1);
                        this.h.setIntOption(293, 1);
                        this.h.setIntOption(143, 1);
                        this.h.setOnPreparedListener(this.i);
                        this.h.setOnErrorListener(this.j);
                        this.h.setOnCompletionListener(this.k);
                        this.h.setOnInfoListener(this.l);
                    }

                    @Override // X.C658060Pkn, X.InterfaceC2354601GzX
                    public final void seekTo(int i) {
                        this.h.seekTo(i);
                    }

                    @Override // X.C658060Pkn, X.InterfaceC2354601GzX
                    public final void setLooping(boolean z) {
                        this.h.setLooping(z);
                    }

                    @Override // X.C658060Pkn, X.InterfaceC2354601GzX
                    public final void setSurface(Surface surface) {
                        this.h.setSurface(surface);
                    }

                    @Override // X.C658060Pkn, X.InterfaceC2354601GzX
                    public final void setDataSource(String str) {
                        if (this.h.isPlaying()) {
                            this.h.stop();
                        }
                        this.h.reset();
                        this.h.setDataSource(this.g, Uri.parse(str));
                    }

                    /* JADX WARN: Type inference failed for: r0v0, types: [X.1834] */
                    /* JADX WARN: Type inference failed for: r0v1, types: [X.1833] */
                    /* JADX WARN: Type inference failed for: r0v2, types: [X.1835] */
                    /* JADX WARN: Type inference failed for: r0v3, types: [X.1836] */
                    {
                        super(context);
                        this.i = new MediaPlayer.OnPreparedListener() { // from class: X.1834
                            @Override // com.ss.ttm.player.MediaPlayer.OnPreparedListener
                            public final void onPrepared(MediaPlayer mediaPlayer) {
                                C2401241IsZ c2401241IsZ = this.a;
                                InterfaceC657990Pkg<C658060Pkn<T>> interfaceC657990Pkg = c2401241IsZ.d;
                                if (interfaceC657990Pkg != 0) {
                                    interfaceC657990Pkg.LIZ(c2401241IsZ.a);
                                }
                            }
                        };
                        this.j = new MediaPlayer.OnErrorListener() { // from class: X.1833
                            @Override // com.ss.ttm.player.MediaPlayer.OnErrorListener
                            public final boolean onError(MediaPlayer mediaPlayer, int i, int i2) {
                                C2401241IsZ c2401241IsZ = this.a;
                                InterfaceC657970Pke<C658060Pkn<T>> interfaceC657970Pke = c2401241IsZ.e;
                                if (interfaceC657970Pke != 0) {
                                    interfaceC657970Pke.LIZ(i, i2, "TTMediaPlayer on error", c2401241IsZ.a);
                                    return false;
                                }
                                return false;
                            }
                        };
                        this.k = new MediaPlayer.OnCompletionListener() { // from class: X.1835
                            @Override // com.ss.ttm.player.MediaPlayer.OnCompletionListener
                            public final void onCompletion(MediaPlayer mediaPlayer) {
                                C2401241IsZ c2401241IsZ = this.a;
                                InterfaceC657960Pkd<C658060Pkn<T>> interfaceC657960Pkd = c2401241IsZ.c;
                                if (interfaceC657960Pkd != 0) {
                                    interfaceC657960Pkd.LIZ(c2401241IsZ.a);
                                }
                            }
                        };
                        this.l = new MediaPlayer.OnInfoListener() { // from class: X.1836
                            @Override // com.ss.ttm.player.MediaPlayer.OnInfoListener
                            public final boolean onInfo(MediaPlayer mediaPlayer, int i, int i2) {
                                C2401241IsZ c2401241IsZ = this.a;
                                if (i == 3) {
                                    InterfaceC657980Pkf<C658060Pkn<T>> interfaceC657980Pkf = c2401241IsZ.f;
                                    if (interfaceC657980Pkf != 0) {
                                        interfaceC657980Pkf.LIZ(c2401241IsZ.a);
                                        return false;
                                    }
                                    return false;
                                }
                                c2401241IsZ.getClass();
                                return false;
                            }
                        };
                        this.g = context;
                    }
                };
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.pla5.ad3.alp.alp6", "g", "java/lang/Exception", ProfileManager.VERSION);
                c1frc = new C1FRC();
            }
            C2354571GzU c2354571GzU = new C2354571GzU(c2339031GaQ, c1frc);
            c21407418jN = new C21407418jN(c2354571GzU);
            c2354571GzU.h = c21407418jN.g;
            c2354571GzU.LIZIZ(c21407418jN.h);
            c2354571GzU.v = c21407418jN.i;
            c21407418jN.LIZ(this.LIZJ);
        }
        this.LJ = c21407418jN;
    }

    public C21408718ja(Context context, Fragment fragment, ViewGroup viewGroup) {
        this.LIZ = context;
        this.LIZIZ = fragment;
        this.LIZJ = viewGroup;
        LIZ();
    }
}
