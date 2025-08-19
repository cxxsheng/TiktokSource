package X;

import android.content.Context;
import android.media.AudioManager;
import android.view.Surface;
import android.view.SurfaceHolder;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.vcloud.strategy.IPlayStrategyRef;
import com.ss.android.ugc.playerkit.exp.PlayerSettingCenter;
import com.ss.ttm.player.MediaPlayer;
import com.ss.ttm.player.PlaybackParams;
import com.ss.ttm.player.TTPlayerConfiger;
import com.ss.ttvideoengine.SeekCompletionListener;
import com.ss.ttvideoengine.utils.Error;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import java.util.Map;

/* renamed from: X.0IJt, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public abstract class AbstractC468780IJt {
    public static int b4 = 1;
    public int C;
    public InterfaceC468900IKf C2;
    public WeakReference<IPlayStrategyRef> C3;
    public int E;
    public int F;
    public boolean G;
    public C0IKO G2;
    public boolean G3;
    public boolean H;
    public int H0;
    public int H2;
    public boolean H3;
    public boolean I;

    /* renamed from: J, reason: collision with root package name */
    public boolean f1605J;
    public boolean K;
    public boolean L;
    public C0IKN L0;
    public boolean M;
    public boolean N;

    /* renamed from: O, reason: collision with root package name */
    public long f1606O;
    public boolean P;
    public int P0;
    public String P1;
    public boolean P3;
    public boolean Q;
    public int R;
    public long T;
    public SeekCompletionListener U;
    public int V;
    public int V0;
    public int V3;
    public boolean W;
    public boolean Z;
    public int b1;
    public int b2;
    public Context d;
    public MediaPlayer e;
    public C0IKY f;
    public int g;
    public int g2;
    public HashMap<Integer, Integer> h;
    public volatile Surface i;
    public SurfaceHolder j;
    public int k;
    public WeakReference<SurfaceHolder> l;

    /* renamed from: m, reason: collision with root package name */
    public int f1609m;
    public int n;
    public PlaybackParams o;
    public C0IKE o3;
    public int p;
    public int p1;
    public int p2;
    public int q;
    public int r;
    public boolean u;
    public boolean u2;
    public int v1;
    public int v2;
    public String[] x;
    public long x1;
    public Error x2;
    public int y1;
    public C0ILI y2;
    public boolean z;
    public String a = "";
    public String b = "";
    public String c = "";
    public int s = -1;

    /* renamed from: t, reason: collision with root package name */
    public int f1610t = -1;
    public String v = "";
    public String w = "";
    public C0IKU y = C0IKU.LIZLLL;
    public String A = "";
    public final int B = 1;
    public int D = -1;
    public boolean S = true;

    /* renamed from: X, reason: collision with root package name */
    public float f1607X = -1.0f;

    /* renamed from: Y, reason: collision with root package name */
    public float f1608Y = -1.0f;
    public boolean g1 = true;
    public int u1 = 30;
    public int C1 = -1;
    public int H1 = -1;
    public int L1 = -1;
    public int T1 = -1;
    public int V1 = -1;
    public String P2 = "";
    public String T2 = "";
    public String V2 = "";

    public abstract String LJ();

    public void LJII(int i) {
    }

    public void LJIIIIZZ(MediaPlayer mediaPlayer) {
    }

    public boolean LJIIIZ(MediaPlayer mediaPlayer, int i, int i2) {
        return false;
    }

    public void LJIIJ(MediaPlayer mediaPlayer, int i, int i2) {
    }

    public void LJIIJJI(MediaPlayer mediaPlayer) {
    }

    public void LJIIL(int i, int i2) {
    }

    public void LJIILIIL() {
    }

    public void LJIILJJIL(MediaPlayer mediaPlayer, int i, int i2) {
    }

    public final int getBufferingType() {
        return this.f1610t;
    }

    public final String getEnterFrom() {
        return this.c;
    }

    public final int getLoadedProgress() {
        return this.H0;
    }

    public final int getPlaybackState() {
        return this.n;
    }

    public final boolean isLooping() {
        return this.W;
    }

    public final int getDuration() {
        return this.o3.LJII;
    }

    public final int getLoadState() {
        return this.o3.LIZJ;
    }

    public final boolean isOSPlayer() {
        return isPlayerType(2);
    }

    public final boolean isShouldPlay() {
        return this.o3.LJIJJ;
    }

    public final boolean isStarted() {
        return this.o3.LJIIJJI;
    }

    public final int getVideoHeight() {
        MediaPlayer mediaPlayer = this.e;
        if (mediaPlayer != null) {
            return mediaPlayer.getVideoHeight();
        }
        return 0;
    }

    public final int getVideoWidth() {
        MediaPlayer mediaPlayer = this.e;
        if (mediaPlayer != null) {
            return mediaPlayer.getVideoWidth();
        }
        return 0;
    }

    public final int getWatchedDuration() {
        C0IKN c0ikn = this.L0;
        if (c0ikn != null) {
            return c0ikn.LIZJ();
        }
        return 0;
    }

    public final boolean LJIILL() {
        if (PlayerSettingCenter.getPlayinternalOptimize() && this.e.getPlayerType() == 1 && this.o3.LIZIZ == 3 && this.G3) {
            return true;
        }
        return false;
    }

    public final void LJIIZILJ() {
        this.e.release();
        if (!PlayerSettingCenter.getCcv2OnceConfigOnlyReleaseWhenEngineRelease()) {
            this.y2.LIZLLL();
        }
        this.e = null;
        this.o3.LJIJI = false;
    }

    public final boolean isInHousePlayer() {
        if (!isPlayerType(0) && !isPlayerType(1) && !isPlayerType(3) && !isPlayerType(4)) {
            return false;
        }
        return true;
    }

    public boolean isMute() {
        C0IKE c0ike = this.o3;
        if (c0ike.LIZIZ != 3 || (!c0ike.LJIJJ && this.n != 2)) {
            return this.Z;
        }
        boolean z = this.Z;
        MediaPlayer mediaPlayer = this.e;
        if (mediaPlayer != null) {
            return mediaPlayer.isMute();
        }
        return z;
    }

    public final boolean LJI() {
        if (this.e.getPlayerType() != 0 && this.e.getPlayerType() != 5 && this.e.getPlayerType() != 3 && this.e.getPlayerType() != 4) {
            return false;
        }
        return true;
    }

    public final boolean LJIJJLI() {
        if (LJIILL()) {
            return false;
        }
        int i = this.n;
        if ((i == 0 || i == 3) && !this.f1605J) {
            return true;
        }
        MediaPlayer mediaPlayer = this.e;
        if (mediaPlayer == null || mediaPlayer.getPlayerType() != 0 || this.f1605J) {
            return false;
        }
        return true;
    }

    public final void LJIILLIIL() {
        if (this.e == null) {
            return;
        }
        C0IKY c0iky = new C0IKY(this);
        this.f = c0iky;
        this.e.setOnPreparedListener(c0iky);
        this.e.setOnInfoListener(this.f);
        this.e.setOnBufferingUpdateListener(this.f);
        this.e.setOnCompletionListener(this.f);
        this.e.setOnErrorListener(this.f);
        this.e.setOnSeekCompleteListener(this.f);
        this.e.setOnVideoSizeChangedListener(this.f);
        this.e.setOnSARChangedListener(this.f);
    }

    public void LJIJ() {
        this.e.setIntOption(94, LIZIZ(415, this.b1));
        this.e.setIntOption(98, LIZIZ(340, this.y1));
        this.e.setIntOption(261, this.v1);
        LJIJI(this.Z);
        float f = this.f1607X;
        if (f >= 0.0f) {
            float f2 = this.f1608Y;
            if (f2 >= 0.0f) {
                LJIJJ(f, f2);
            }
        }
        if (this.o3.LJFF == 1) {
            this.e.setIntOption(182, this.P0);
            this.e.setIntOption(181, this.V0);
        }
        if (this.g == 5) {
            String str = this.P1;
            if (str != null) {
                this.e.setStringOption(5000, str);
            }
            int i = this.T1;
            if (i >= 0) {
                this.e.setIntOption(5001, i);
            }
            int i2 = this.V1;
            if (i2 >= 0) {
                this.e.setIntOption(5002, i2);
            }
            int i3 = this.b2;
            if (i3 >= 0) {
                this.e.setIntOption(5003, i3);
            }
            int i4 = this.g2;
            if (i4 >= 0) {
                this.e.setIntOption(5004, i4);
            }
            int i5 = this.p2;
            if (i5 >= 0) {
                this.e.setIntOption(5005, i5);
            }
        }
    }

    public final void setEnterFrom(String str) {
        this.c = str;
    }

    public final String LJIL(Surface surface) {
        return C13XX.LJIIIIZZ(surface);
    }

    public static String LJFF(AbstractC468780IJt abstractC468780IJt) {
        if (abstractC468780IJt == null) {
            return "TTVideoEngine";
        }
        return abstractC468780IJt.LJ();
    }

    public static int LJJ(MediaPlayer mediaPlayer) {
        if (mediaPlayer == null) {
            return 0;
        }
        int playerType = mediaPlayer.getPlayerType();
        if (playerType == 0) {
            return 2;
        }
        if (playerType != 2) {
            int i = 3;
            if (playerType != 3) {
                i = 4;
                if (playerType != 4) {
                    i = 5;
                    if (playerType != 5) {
                        return 0;
                    }
                }
            }
            return i;
        }
        return 1;
    }

    public void setIsMute(boolean z) {
        C469380IMb.LIZLLL(LJ(), String.format("setIsMute:%s", Boolean.valueOf(z)));
        this.Z = z;
        LJIJI(z);
    }

    public final void setSubTag(String str) {
        String strLJ = LJ();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("setSubTag: ");
        sb.append(str);
        C469380IMb.LIZLLL(strLJ, StringBuilderCache.release(sb));
        this.b = str;
    }

    public final void setTag(String str) {
        String strLJ = LJ();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("setTag: ");
        sb.append(str);
        C469380IMb.LIZLLL(strLJ, StringBuilderCache.release(sb));
        this.a = str;
    }

    public final void LJIJI(boolean z) {
        float f;
        MediaPlayer mediaPlayer = this.e;
        if (mediaPlayer != null) {
            if (mediaPlayer.isOSPlayer()) {
                if (z) {
                    f = 0.0f;
                } else {
                    f = 1.0f;
                }
                try {
                    mediaPlayer.setVolume(f, f);
                    return;
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.tt.ttv6", "seplamut", "java/lang/Exception", ProfileManager.VERSION);
                    C469380IMb.LIZIZ(e);
                    return;
                }
            }
            mediaPlayer.setIsMute(z);
        }
    }

    public final boolean isPlayerType(int i) {
        int i2;
        MediaPlayer mediaPlayer = this.e;
        if (mediaPlayer != null) {
            int playerType = mediaPlayer.getPlayerType();
            i2 = 2;
            if (playerType != 0) {
                if (playerType != 1) {
                    if (playerType != 2) {
                        i2 = 3;
                        if (playerType != 3) {
                            i2 = 4;
                            if (playerType != 4) {
                                i2 = 5;
                                if (playerType != 5) {
                                    StringBuilder sb = StringBuilderCache.get();
                                    sb.append("unknown internal player type: ");
                                    sb.append(playerType);
                                    throw new RuntimeException(StringBuilderCache.release(sb));
                                }
                            }
                        }
                    } else {
                        i2 = 1;
                    }
                } else {
                    i2 = 0;
                }
            }
        } else {
            i2 = this.g;
        }
        if (i2 != i) {
            return false;
        }
        return true;
    }

    public void setLooping(boolean z) {
        String strLJ = LJ();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("setLooping:");
        sb.append(z);
        C469380IMb.LIZLLL(strLJ, StringBuilderCache.release(sb));
        this.W = z;
        MediaPlayer mediaPlayer = this.e;
        if (mediaPlayer != null) {
            mediaPlayer.setLooping(z);
        }
    }

    public void setPlaybackParams(PlaybackParams playbackParams) {
        this.o = playbackParams;
        if (this.e != null) {
            try {
                if (isPlayerType(2) && !this.f1605J) {
                    return;
                }
                this.e.setPlaybackParams(playbackParams);
            } catch (NullPointerException e) {
                CatcherTrace.reportThrowable(e, "c.s.tt.ttv6", "sepla11p", "java/lang/NullPointerException", ProfileManager.VERSION);
            }
        }
    }

    public final void LJJI(Map<Integer, Integer> map) {
        int i;
        int i2;
        if (map == null) {
            return;
        }
        int i3 = 0;
        if (this.g == 1) {
            i = 1;
        } else {
            i = 0;
        }
        HashMap map2 = (HashMap) map;
        map2.put(2, Integer.valueOf(i));
        int i4 = this.g;
        if (i4 != 2 && i4 != 5) {
            i2 = 1;
        } else {
            i2 = 0;
        }
        map2.put(1, Integer.valueOf(i2));
        HashMap<Integer, Integer> map3 = this.h;
        if (this.g == 5) {
            i3 = 1;
        }
        map3.put(26, Integer.valueOf(i3));
        map2.put(11, Integer.valueOf(this.C));
        map2.put(100, Integer.valueOf(this.B));
        if (this.N) {
            this.E = 2 | this.E;
        }
        map2.put(43, Integer.valueOf(this.E));
        if (LIZIZ(85, this.D) >= 0) {
            map2.put(27, Integer.valueOf(LIZIZ(85, this.D)));
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:43:0x0066 A[ORIG_RETURN, RETURN] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public int getIntOption(int r7) {
        /*
            r6 = this;
            com.ss.ttm.player.MediaPlayer r3 = r6.e
            r0 = 480(0x1e0, float:6.73E-43)
            r5 = -1
            if (r7 == r0) goto Lb3
            r2 = 3
            java.lang.String r1 = "audio"
            switch(r7) {
                case 43: goto L9e;
                case 44: goto L8d;
                case 45: goto L7c;
                case 46: goto L6b;
                case 47: goto L68;
                case 48: goto L4c;
                case 49: goto L39;
                case 50: goto L34;
                case 51: goto L31;
                case 52: goto L5f;
                case 53: goto L28;
                case 54: goto L25;
                case 55: goto L22;
                case 56: goto L1d;
                case 57: goto L18;
                default: goto Ld;
            }
        Ld:
            int r0 = r6.H2     // Catch: java.lang.Throwable -> Lb6
            if (r0 <= 0) goto L67
            X.0IKf r0 = r6.C2     // Catch: java.lang.Throwable -> Lb6
            int r0 = r0.getIntOption(r7)     // Catch: java.lang.Throwable -> Lb6
            return r0
        L18:
            X.0IKE r0 = r6.o3     // Catch: java.lang.Throwable -> Lb6
            int r5 = r0.LIZIZ     // Catch: java.lang.Throwable -> Lb6
            return r5
        L1d:
            X.0IKE r0 = r6.o3     // Catch: java.lang.Throwable -> Lb6
            int r5 = r0.LIZJ     // Catch: java.lang.Throwable -> Lb6
            return r5
        L22:
            int r5 = r6.n     // Catch: java.lang.Throwable -> Lb6
            return r5
        L25:
            int r5 = r6.f1610t     // Catch: java.lang.Throwable -> Lb6
            return r5
        L28:
            X.0IKN r0 = r6.L0     // Catch: java.lang.Throwable -> Lb6
            if (r0 == 0) goto L67
            int r5 = r0.LIZJ()     // Catch: java.lang.Throwable -> Lb6
            return r5
        L31:
            int r5 = r6.H0     // Catch: java.lang.Throwable -> Lb6
            return r5
        L34:
            X.0IKE r0 = r6.o3     // Catch: java.lang.Throwable -> Lb6
            int r5 = r0.LJII     // Catch: java.lang.Throwable -> Lb6
            return r5
        L39:
            android.content.Context r0 = r6.d     // Catch: java.lang.Throwable -> Lb6
            if (r0 == 0) goto L67
            java.lang.Object r0 = r0.getSystemService(r1)     // Catch: java.lang.Throwable -> Lb6
            android.media.AudioManager r0 = (android.media.AudioManager) r0     // Catch: java.lang.Throwable -> Lb6
            if (r0 == 0) goto L66
            int r5 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_simradar_lancet_AudioManagerLancet_getStreamVolume(r0, r2)     // Catch: java.lang.Throwable -> Lb6
            if (r5 >= 0) goto L67
            goto L66
        L4c:
            android.content.Context r0 = r6.d     // Catch: java.lang.Throwable -> Lb6
            if (r0 == 0) goto L67
            java.lang.Object r0 = r0.getSystemService(r1)     // Catch: java.lang.Throwable -> Lb6
            android.media.AudioManager r0 = (android.media.AudioManager) r0     // Catch: java.lang.Throwable -> Lb6
            if (r0 == 0) goto L66
            int r5 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_simradar_lancet_AudioManagerLancet_getStreamMaxVolume(r0, r2)     // Catch: java.lang.Throwable -> Lb6
            if (r5 >= 0) goto L67
            goto L66
        L5f:
            if (r3 == 0) goto L66
            int r5 = r3.getCurrentPosition()     // Catch: java.lang.Throwable -> Lb6
            return r5
        L66:
            r5 = 0
        L67:
            return r5
        L68:
            int r5 = r6.g     // Catch: java.lang.Throwable -> Lb6
            return r5
        L6b:
            int r0 = r6.L1     // Catch: java.lang.Throwable -> Lb6
            if (r0 >= 0) goto L79
            if (r3 == 0) goto L79
            r0 = 140(0x8c, float:1.96E-43)
            int r0 = r3.getIntOption(r0, r5)     // Catch: java.lang.Throwable -> Lb6
            r6.L1 = r0     // Catch: java.lang.Throwable -> Lb6
        L79:
            int r5 = r6.L1     // Catch: java.lang.Throwable -> Lb6
            return r5
        L7c:
            int r0 = r6.H1     // Catch: java.lang.Throwable -> Lb6
            if (r0 >= 0) goto L8a
            if (r3 == 0) goto L8a
            r0 = 141(0x8d, float:1.98E-43)
            int r0 = r3.getIntOption(r0, r5)     // Catch: java.lang.Throwable -> Lb6
            r6.H1 = r0     // Catch: java.lang.Throwable -> Lb6
        L8a:
            int r5 = r6.H1     // Catch: java.lang.Throwable -> Lb6
            return r5
        L8d:
            int r0 = r6.C1     // Catch: java.lang.Throwable -> Lb6
            if (r0 >= 0) goto L9b
            if (r3 == 0) goto L9b
            r0 = 158(0x9e, float:2.21E-43)
            int r0 = r3.getIntOption(r0, r5)     // Catch: java.lang.Throwable -> Lb6
            r6.C1 = r0     // Catch: java.lang.Throwable -> Lb6
        L9b:
            int r5 = r6.C1     // Catch: java.lang.Throwable -> Lb6
            return r5
        L9e:
            X.0IKE r1 = r6.o3     // Catch: java.lang.Throwable -> Lb6
            int r0 = r1.LJI     // Catch: java.lang.Throwable -> Lb6
            if (r0 >= 0) goto Lae
            if (r3 == 0) goto Lae
            r0 = 157(0x9d, float:2.2E-43)
            int r0 = r3.getIntOption(r0, r5)     // Catch: java.lang.Throwable -> Lb6
            r1.LJI = r0     // Catch: java.lang.Throwable -> Lb6
        Lae:
            X.0IKE r0 = r6.o3     // Catch: java.lang.Throwable -> Lb6
            int r5 = r0.LJI     // Catch: java.lang.Throwable -> Lb6
            return r5
        Lb3:
            int r5 = r6.v1     // Catch: java.lang.Throwable -> Lb6
            return r5
        Lb6:
            r4 = move-exception
            java.lang.String r3 = "c.s.tt.ttv6"
            java.lang.String r2 = "gint3opt2"
            java.lang.String r1 = "java/lang/Throwable"
            java.lang.String r0 = "1"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r3, r2, r1, r0)
            X.C469380IMb.LIZIZ(r4)
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: X.AbstractC468780IJt.getIntOption(int):int");
    }

    public final float LIZ(float f, int i) {
        if (this.H2 > 0) {
            return this.C2.getFloatOption(i);
        }
        return f;
    }

    public final int LIZIZ(int i, int i2) {
        if (this.H2 > 0) {
            return this.C2.getIntOption(i);
        }
        return i2;
    }

    public final String LIZJ(int i, String str) {
        if (this.H2 > 0) {
            return this.C2.getStringOption(i);
        }
        return str;
    }

    public final void LIZLLL(Context context, int i) {
        int i2;
        boolean z;
        this.d = context;
        this.g = i;
        this.h = new HashMap<>();
        this.Z = false;
        this.F = b4;
        b4 = 0;
        TTPlayerConfiger.setValue(6, false);
        boolean z2 = true;
        if (i != 2 && i != 5) {
            i2 = 1;
        } else {
            i2 = 0;
        }
        TTPlayerConfiger.setValue(1, i2);
        if (i == 1) {
            z = true;
        } else {
            z = false;
        }
        TTPlayerConfiger.setValue(2, z);
        if (i != 5) {
            z2 = false;
        }
        TTPlayerConfiger.setValue(26, z2);
        TTPlayerConfiger.setValue(11, false);
        TTPlayerConfiger.setValue(4, false);
    }

    public final void LJIJJ(float f, float f2) {
        float f3;
        MediaPlayer mediaPlayer = this.e;
        if (mediaPlayer == null) {
            return;
        }
        if (LIZIZ(415, this.b1) == 0 && !isInHousePlayer()) {
            if (f != 0.0f) {
                f3 = 1.0f;
                f2 = 1.0f;
            } else {
                f3 = f;
            }
            AudioManager audioManager = (AudioManager) this.d.getSystemService("audio");
            if (audioManager != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_player_AudioFocusLancet_setStreamVolume(audioManager, 3, (int) f, 0);
            }
            f = f3;
        }
        mediaPlayer.setVolume(f, f2);
    }

    public void setStringOption(int i, String str) {
        if (i != 5000) {
            if (this.H2 > 0) {
                this.G2.LIZJ(this.C2.setStringOption(i, str));
            }
        } else {
            MediaPlayer mediaPlayer = this.e;
            if (mediaPlayer != null && mediaPlayer.getPlayerType() == 5) {
                this.e.setStringOption(5000, str);
            }
            this.P1 = str;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void setIntOption(int i, int i2) {
        boolean z;
        boolean z2;
        boolean z3;
        if (this.H2 > 0) {
            if (i != 3) {
                if (i != 100) {
                    if (i != 117) {
                        if (i != 480) {
                            switch (i) {
                                case 5001:
                                    this.T1 = i2;
                                    MediaPlayer mediaPlayer = this.e;
                                    if (mediaPlayer != null && mediaPlayer.getPlayerType() == 5) {
                                        this.e.setIntOption(5001, i2);
                                        break;
                                    }
                                    break;
                                case 5002:
                                    this.V1 = i2;
                                    MediaPlayer mediaPlayer2 = this.e;
                                    if (mediaPlayer2 != null && mediaPlayer2.getPlayerType() == 5) {
                                        this.e.setIntOption(5002, i2);
                                        break;
                                    }
                                    break;
                                case 5003:
                                    this.b2 = i2;
                                    MediaPlayer mediaPlayer3 = this.e;
                                    if (mediaPlayer3 != null && mediaPlayer3.getPlayerType() == 5) {
                                        this.e.setIntOption(5003, i2);
                                        break;
                                    }
                                    break;
                                case 5004:
                                    this.g2 = i2;
                                    MediaPlayer mediaPlayer4 = this.e;
                                    if (mediaPlayer4 != null && mediaPlayer4.getPlayerType() == 5) {
                                        this.e.setIntOption(5004, i2);
                                        break;
                                    }
                                    break;
                                case 5005:
                                    this.p2 = i2;
                                    MediaPlayer mediaPlayer5 = this.e;
                                    if (mediaPlayer5 != null && mediaPlayer5.getPlayerType() == 5) {
                                        this.e.setIntOption(5005, i2);
                                        break;
                                    }
                                    break;
                                default:
                                    this.G2.LIZJ(this.C2.setIntOption(i, i2));
                                    break;
                            }
                            return;
                        }
                        this.v1 = i2;
                        this.x1 = System.currentTimeMillis();
                        MediaPlayer mediaPlayer6 = this.e;
                        if (mediaPlayer6 == null) {
                            return;
                        }
                        mediaPlayer6.setIntOption(261, i2);
                        return;
                    }
                    TTPlayerConfiger.setValue(4, i2);
                    return;
                }
                if (i2 != 0) {
                    z3 = 1;
                } else {
                    z3 = 0;
                }
                this.g1 = z3;
                MediaPlayer mediaPlayer7 = this.e;
                if (mediaPlayer7 == null) {
                    return;
                }
                mediaPlayer7.setIntOption(196, !z3);
                return;
            }
            this.C = i2;
            TTPlayerConfiger.setValue(11, i2);
            return;
        }
        if (i != 3) {
            if (i != 7) {
                if (i != 85) {
                    if (i != 100) {
                        if (i != 117) {
                            if (i != 340) {
                                if (i != 415) {
                                    if (i != 480) {
                                        if (i != 5010) {
                                            if (i != 27) {
                                                if (i != 28) {
                                                    switch (i) {
                                                        case 5001:
                                                            this.T1 = i2;
                                                            MediaPlayer mediaPlayer8 = this.e;
                                                            if (mediaPlayer8 != null && mediaPlayer8.getPlayerType() == 5) {
                                                                this.e.setIntOption(5001, i2);
                                                                break;
                                                            }
                                                            break;
                                                        case 5002:
                                                            this.V1 = i2;
                                                            MediaPlayer mediaPlayer9 = this.e;
                                                            if (mediaPlayer9 != null && mediaPlayer9.getPlayerType() == 5) {
                                                                this.e.setIntOption(5002, i2);
                                                                break;
                                                            }
                                                            break;
                                                        case 5003:
                                                            this.b2 = i2;
                                                            MediaPlayer mediaPlayer10 = this.e;
                                                            if (mediaPlayer10 != null && mediaPlayer10.getPlayerType() == 5) {
                                                                this.e.setIntOption(5003, i2);
                                                                break;
                                                            }
                                                            break;
                                                        case 5004:
                                                            this.g2 = i2;
                                                            MediaPlayer mediaPlayer11 = this.e;
                                                            if (mediaPlayer11 != null && mediaPlayer11.getPlayerType() == 5) {
                                                                this.e.setIntOption(5004, i2);
                                                                break;
                                                            }
                                                            break;
                                                        case 5005:
                                                            this.p2 = i2;
                                                            MediaPlayer mediaPlayer12 = this.e;
                                                            if (mediaPlayer12 != null && mediaPlayer12.getPlayerType() == 5) {
                                                                this.e.setIntOption(5005, i2);
                                                                break;
                                                            }
                                                            break;
                                                    }
                                                    return;
                                                }
                                                this.u1 = i2;
                                                return;
                                            }
                                            this.p1 = i2;
                                            return;
                                        }
                                        if (i2 != 0) {
                                            z2 = true;
                                        } else {
                                            z2 = false;
                                        }
                                        this.u2 = z2;
                                        return;
                                    }
                                    this.v1 = i2;
                                    this.x1 = System.currentTimeMillis();
                                    MediaPlayer mediaPlayer13 = this.e;
                                    if (mediaPlayer13 == null) {
                                        return;
                                    }
                                    mediaPlayer13.setIntOption(261, i2);
                                    return;
                                }
                                this.b1 = i2;
                                MediaPlayer mediaPlayer14 = this.e;
                                if (mediaPlayer14 == null) {
                                    return;
                                }
                                mediaPlayer14.setIntOption(94, i2);
                                return;
                            }
                            this.y1 = i2;
                            MediaPlayer mediaPlayer15 = this.e;
                            if (mediaPlayer15 == null) {
                                return;
                            }
                            mediaPlayer15.setIntOption(98, i2);
                            return;
                        }
                        TTPlayerConfiger.setValue(4, i2);
                        return;
                    }
                    if (i2 != 0) {
                        z = 1;
                    } else {
                        z = 0;
                    }
                    this.g1 = z;
                    MediaPlayer mediaPlayer16 = this.e;
                    if (mediaPlayer16 == null) {
                        return;
                    }
                    mediaPlayer16.setIntOption(196, !z);
                    return;
                }
                this.D = i2;
                return;
            }
            this.o3.LJFF = i2;
            String strLJ = LJ();
            StringBuilder sb = StringBuilderCache.get();
            sb.append("hardware enable = ");
            sb.append(this.o3.LJFF);
            C469380IMb.LIZLLL(strLJ, StringBuilderCache.release(sb));
            MediaPlayer mediaPlayer17 = this.e;
            if (mediaPlayer17 == null) {
                return;
            }
            mediaPlayer17.setIntOption(59, i2);
            return;
        }
        this.C = i2;
        TTPlayerConfiger.setValue(11, i2);
    }
}
