package X;

import androidx.lifecycle.MutableLiveData;
import com.GlobalProxyLancet;
import com.bytedance.ies.nle.editor_jni.INLEListenerCommon;
import com.bytedance.ies.nle.editor_jni.INLEListenerSeek;
import com.bytedance.ies.nle.editor_jni.INLEListenerVideoOutput;
import com.bytedance.ies.nle.editor_jni.INLEPlayer;
import com.bytedance.ies.nle.editor_jni.NLESeekFlag;
import com.bytedance.ies.nle.editor_jni.NLESegmentNewTextTemplate;
import com.bytedance.ies.nle.editor_jni.NLESegmentSticker;
import com.bytedance.ies.nle.editor_jni.NLESegmentTextTemplate;
import com.bytedance.ies.nle.editor_jni.NLEStyStickerAnim;
import com.bytedance.ies.nle.editor_jni.NLETrackSlot;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.vesdk.VEEditor;
import com.ss.android.vesdk.VETimelineParams;
import com.ss.android.vesdk.runtime.VEEditorResManager;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.TimeUnit;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0SMq, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes10.dex */
public class C724330SMq implements InterfaceC723030SHq {
    public final C0SHZ a;
    public final MutableLiveData<Long> b;
    public final MutableLiveData c;
    public boolean d;
    public final List<String> e;
    public String f;
    public final Object g;
    public final TransmitHandler h;
    public INLEPlayer i;
    public boolean j;
    public boolean k;
    public long l;

    /* renamed from: m, reason: collision with root package name */
    public long f2175m;
    public boolean n;
    public boolean o;
    public final C724340SMr p;
    public final C724370SMu q;

    @Override // X.InterfaceC723030SHq
    public final String LJII() {
        return this.f;
    }

    @Override // X.InterfaceC723030SHq
    public final MutableLiveData LJIIIIZZ() {
        return this.c;
    }

    @Override // X.InterfaceC723030SHq
    public final List<String> LJIIJJI() {
        return this.e;
    }

    @Override // X.InterfaceC723030SHq
    public final boolean isPlaying() {
        return this.d;
    }

    @Override // X.InterfaceC723030SHq
    public final void LJIILJJIL() {
        this.k = false;
        this.n = false;
    }

    @Override // X.InterfaceC723030SHq
    public final long LJ() {
        if (this.a.getHasInitialized()) {
            INLEPlayer iNLEPlayer = this.i;
            if (iNLEPlayer == null) {
                Intrinsics.throwUninitializedPropertyAccessException("nlePlayer");
                iNLEPlayer = null;
            }
            return iNLEPlayer.getCurrentPosition() / 1000;
        }
        return 0L;
    }

    @Override // X.InterfaceC723030SHq
    public final void LJIILIIL() {
        if (this.a.getHasInitialized()) {
            long[] jArr = new long[2];
            this.a.getSelectedSlotTimeRange(jArr, null);
            LJI(jArr[0], jArr[1], false);
        }
    }

    @Override // X.InterfaceC723030SHq
    public final long LJIILL() {
        if (this.a.getHasInitialized()) {
            INLEPlayer iNLEPlayer = this.i;
            if (iNLEPlayer == null) {
                Intrinsics.throwUninitializedPropertyAccessException("nlePlayer");
                iNLEPlayer = null;
            }
            return iNLEPlayer.getDuration() / 1000;
        }
        return 0L;
    }

    public String LJIJI() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getFilesDir(this.a.getActivity()).getAbsolutePath());
        sb.append('/');
        return StringBuilderCache.release(sb);
    }

    @Override // X.InterfaceC723030SHq
    public final void prepare() {
        if (this.a.getHasInitialized()) {
            INLEPlayer iNLEPlayer = this.i;
            if (iNLEPlayer == null) {
                Intrinsics.throwUninitializedPropertyAccessException("nlePlayer");
                iNLEPlayer = null;
            }
            iNLEPlayer.prepare();
        }
    }

    @Override // X.InterfaceC723030SHq
    public final void destroy() {
        if (this.a.getHasInitialized()) {
            INLEPlayer iNLEPlayer = this.i;
            INLEPlayer iNLEPlayer2 = null;
            if (iNLEPlayer == null) {
                Intrinsics.throwUninitializedPropertyAccessException("nlePlayer");
                iNLEPlayer = null;
            }
            iNLEPlayer.L0(this.q);
            if (!this.o) {
                INLEPlayer iNLEPlayer3 = this.i;
                if (iNLEPlayer3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("nlePlayer");
                } else {
                    iNLEPlayer2 = iNLEPlayer3;
                }
                iNLEPlayer2.destroy();
                this.o = false;
            }
        }
    }

    @Override // X.InterfaceC723030SHq
    public final void pause() {
        if (this.a.getHasInitialized()) {
            C722920SHf.LJIJJ(this.a, "is_play_while_exit_edit", Boolean.valueOf(this.d));
            this.d = false;
            INLEPlayer iNLEPlayer = this.i;
            if (iNLEPlayer == null) {
                Intrinsics.throwUninitializedPropertyAccessException("nlePlayer");
                iNLEPlayer = null;
            }
            iNLEPlayer.pause();
            C724590SNq.LIZIZ.LIZ("key_mainViewModel").postValue(0);
        }
    }

    private final void LJIJ() {
        if (this.a.getHasInitialized()) {
            this.d = true;
            INLEPlayer iNLEPlayer = null;
            if (LJIILL() - LJ() < 100) {
                LJIIZILJ(null);
                seek(0L);
            }
            INLEPlayer iNLEPlayer2 = this.i;
            if (iNLEPlayer2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("nlePlayer");
            } else {
                iNLEPlayer = iNLEPlayer2;
            }
            iNLEPlayer.play();
            C724590SNq.LIZIZ.LIZ("key_mainViewModel").postValue(1);
        }
    }

    @Override // X.InterfaceC723030SHq
    public final void play() {
        if (this.n) {
            if (this.a.getHasInitialized() && this.k) {
                this.d = true;
                INLEPlayer iNLEPlayer = null;
                if (TimeUnit.MICROSECONDS.toMillis(this.l) - LJ() < 30) {
                    INLEPlayer iNLEPlayer2 = this.i;
                    if (iNLEPlayer2 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("nlePlayer");
                        iNLEPlayer2 = null;
                    }
                    iNLEPlayer2.M0(this.f2175m, NLESeekFlag.EDITOR_SEEK_FLAG_LastSeek);
                }
                INLEPlayer iNLEPlayer3 = this.i;
                if (iNLEPlayer3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("nlePlayer");
                } else {
                    iNLEPlayer = iNLEPlayer3;
                }
                iNLEPlayer.play();
                C724590SNq.LIZIZ.LIZ("key_mainViewModel").postValue(1);
                return;
            }
            return;
        }
        LJIJ();
    }

    @Override // X.InterfaceC723030SHq
    public final void LJFF(boolean z) {
        this.d = z;
    }

    @Override // X.InterfaceC723030SHq
    public final void setActive(boolean z) {
        this.j = z;
    }

    @Override // X.InterfaceC723030SHq
    public final void LJIIJ(int i) {
        this.a.getNleSession().LJI().LJJZZI(i);
    }

    @Override // X.InterfaceC723030SHq
    public void LJIIIZ(long j) {
        if (j >= 0 && this.a.getHasInitialized()) {
            this.d = false;
            this.k = false;
            C722920SHf.LJIJI(this.a, "move_track_to_position", Long.valueOf(j));
            INLEPlayer iNLEPlayer = this.i;
            if (iNLEPlayer == null) {
                Intrinsics.throwUninitializedPropertyAccessException("nlePlayer");
                iNLEPlayer = null;
            }
            iNLEPlayer.M0(j, NLESeekFlag.EDITOR_SEEK_FLAG_LastSeek);
        }
    }

    @Override // X.InterfaceC723030SHq
    public final void LJIIZILJ(Integer num) {
        if (this.a.getHasInitialized()) {
            INLEPlayer iNLEPlayer = null;
            if (num == null) {
                INLEPlayer iNLEPlayer2 = this.i;
                if (iNLEPlayer2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("nlePlayer");
                } else {
                    iNLEPlayer = iNLEPlayer2;
                }
                iNLEPlayer.LLIL();
                return;
            }
            INLEPlayer iNLEPlayer3 = this.i;
            if (iNLEPlayer3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("nlePlayer");
            } else {
                iNLEPlayer = iNLEPlayer3;
            }
            iNLEPlayer.T0(num.intValue());
        }
    }

    @Override // X.InterfaceC723030SHq
    public void seek(long j) {
        if (this.a.getHasInitialized()) {
            this.d = false;
            this.k = false;
            INLEPlayer iNLEPlayer = this.i;
            if (iNLEPlayer == null) {
                Intrinsics.throwUninitializedPropertyAccessException("nlePlayer");
                iNLEPlayer = null;
            }
            iNLEPlayer.M0(C721520SBv.LJJ(j), NLESeekFlag.EDITOR_SEEK_FLAG_LastSeek);
        }
    }

    /* JADX WARN: Type inference failed for: r0v7, types: [X.0SMr] */
    /* JADX WARN: Type inference failed for: r0v8, types: [X.0SMu] */
    public C724330SMq(C0SHZ editorContext) {
        Intrinsics.checkNotNullParameter(editorContext, "editorContext");
        this.a = editorContext;
        MutableLiveData<Long> mutableLiveData = new MutableLiveData<>();
        this.b = mutableLiveData;
        this.c = mutableLiveData;
        this.e = new ArrayList();
        this.g = new Object();
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "DefaultPlayer_<init>_playHandler");
        this.h = transmitHandler;
        this.j = true;
        this.p = new INLEListenerVideoOutput() { // from class: X.0SMr
            @Override // com.bytedance.ies.nle.editor_jni.INLEListenerVideoOutput
            public final void LLLILZLLLI(int i, long j) {
                final C724330SMq c724330SMq = this.a;
                if (!c724330SMq.j) {
                    return;
                }
                synchronized (c724330SMq.g) {
                    if (i == 0) {
                        if (c724330SMq.k && 33000 + j >= c724330SMq.l) {
                            c724330SMq.pause();
                            c724330SMq.h.post(new Runnable() { // from class: X.0SMt
                                public CallbackRunnable _d_p;

                                @Override // java.lang.Runnable
                                public final void run() {
                                    C724330SMq c724330SMq2 = c724330SMq;
                                    c724330SMq2.LJIIIZ(c724330SMq2.l - 1000);
                                    C724330SMq c724330SMq3 = c724330SMq;
                                    c724330SMq3.k = c724330SMq3.n;
                                }
                            });
                            return;
                        }
                    }
                    c724330SMq.b.postValue(Long.valueOf(j));
                }
            }
        };
        this.q = new INLEListenerCommon() { // from class: X.0SMu
            @Override // com.bytedance.ies.nle.editor_jni.INLEListenerCommon
            public final void LLIIIL(int i, long j, float f, String str) {
                if (4098 == i) {
                    this.a.pause();
                }
            }
        };
    }

    @Override // X.InterfaceC723030SHq
    public final void LJIIL(NLETrackSlot stickerSlot) {
        Intrinsics.checkNotNullParameter(stickerSlot, "stickerSlot");
        if (NLESegmentSticker.LIZ(stickerSlot.LJJLIIIJILLIZJL()) == null && NLESegmentTextTemplate.LIZJ(stickerSlot.LJJLIIIJILLIZJL()) == null && NLESegmentNewTextTemplate.LIZ(stickerSlot.LJJLIIIJILLIZJL()) == null) {
            throw new IllegalStateException("only support NLESegmentSticker and NLESegmentTextTemplate");
        }
        this.a.getNleSession().LIZJ().LJJLIL(stickerSlot.getUUID(), false);
        this.a.getNleSession().LIZJ().LIZIZ();
    }

    @Override // X.InterfaceC723030SHq
    public final void J0(long j, long j2) {
        LJIIIZ(j);
        this.k = true;
        this.f2175m = j;
        this.l = j2;
        this.n = true;
    }

    @Override // X.InterfaceC723030SHq
    public final void LIZJ(INLEPlayer play, boolean z) {
        Intrinsics.checkNotNullParameter(play, "play");
        this.o = z;
        this.i = play;
        INLEPlayer iNLEPlayer = null;
        play.W0(this.p);
        INLEPlayer iNLEPlayer2 = this.i;
        if (iNLEPlayer2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("nlePlayer");
        } else {
            iNLEPlayer = iNLEPlayer2;
        }
        iNLEPlayer.P0(this.q);
    }

    @Override // X.InterfaceC723030SHq
    public void LIZ(long j, INLEListenerSeek listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        if (this.a.getHasInitialized()) {
            this.d = false;
            this.k = false;
            INLEPlayer iNLEPlayer = this.i;
            if (iNLEPlayer == null) {
                Intrinsics.throwUninitializedPropertyAccessException("nlePlayer");
                iNLEPlayer = null;
            }
            if (iNLEPlayer.R0(C721520SBv.LJJ(j), NLESeekFlag.EDITOR_SEEK_FLAG_LastSeek, listener) != 0) {
                listener.LIZ(-1);
            }
        }
    }

    @Override // X.InterfaceC723030SHq
    public final void LIZIZ(NLETrackSlot stickerSlot, int i) {
        Boolean boolValueOf;
        boolean z;
        NLEStyStickerAnim nLEStyStickerAnimLIZIZ;
        boolean z2;
        Intrinsics.checkNotNullParameter(stickerSlot, "stickerSlot");
        NLESegmentSticker nLESegmentStickerLIZ = NLESegmentSticker.LIZ(stickerSlot.LJJLIIIJILLIZJL());
        NLESegmentTextTemplate nLESegmentTextTemplateLIZJ = NLESegmentTextTemplate.LIZJ(stickerSlot.LJJLIIIJILLIZJL());
        if (nLESegmentStickerLIZ == null && nLESegmentTextTemplateLIZJ == null) {
            throw new IllegalStateException("only support NLESegmentSticker");
        }
        if (nLESegmentStickerLIZ != null && (nLEStyStickerAnimLIZIZ = nLESegmentStickerLIZ.LIZIZ()) != null) {
            if (i == 1 ? !(nLEStyStickerAnimLIZIZ.LIZLLL() || nLEStyStickerAnimLIZIZ.LIZIZ() == null || !nLEStyStickerAnimLIZIZ.LIZIZ().LJIIJ() || !nLEStyStickerAnimLIZIZ.LJI() || nLEStyStickerAnimLIZIZ.LIZJ() <= 0) : !(i == 2 ? nLEStyStickerAnimLIZIZ.LIZLLL() || nLEStyStickerAnimLIZIZ.LJ() == null || !nLEStyStickerAnimLIZIZ.LJ().LJIIJ() || !nLEStyStickerAnimLIZIZ.LJII() || nLEStyStickerAnimLIZIZ.LJFF() <= 0 : i != 3 || !nLEStyStickerAnimLIZIZ.LIZLLL() || nLEStyStickerAnimLIZIZ.LIZIZ() == null || !nLEStyStickerAnimLIZIZ.LIZIZ().LJIIJ() || !nLEStyStickerAnimLIZIZ.LJI() || nLEStyStickerAnimLIZIZ.LIZJ() <= 0)) {
                z2 = true;
            } else {
                z2 = false;
            }
            boolValueOf = Boolean.valueOf(z2);
        } else {
            boolValueOf = null;
        }
        if (i == 4) {
            z = true;
        } else {
            z = false;
        }
        if (!Intrinsics.areEqual(boolValueOf, Boolean.TRUE) && !z) {
            this.a.getNleSession().LIZJ().LJJLIL(stickerSlot.getUUID(), false);
            this.a.getNleSession().LIZJ().LIZIZ();
        } else {
            this.a.getNleSession().LIZJ().LJJLIL(stickerSlot.getUUID(), true);
            this.a.getNleSession().LIZJ().LJJL(i, 3600000L);
        }
    }

    @Override // X.InterfaceC723030SHq
    public final void LJI(long j, long j2, boolean z) {
        INLEPlayer iNLEPlayer = this.i;
        if (iNLEPlayer == null) {
            Intrinsics.throwUninitializedPropertyAccessException("nlePlayer");
            iNLEPlayer = null;
        }
        iNLEPlayer.M0(j, NLESeekFlag.EDITOR_SEEK_FLAG_LastSeek);
        this.k = true;
        this.f2175m = j;
        this.l = j2;
        this.n = z;
        LJIJ();
    }

    @Override // X.InterfaceC723030SHq
    public void LIZLLL(long j, final Boolean bool, final Function0<Unit> function0) {
        if (this.a.getHasInitialized()) {
            INLEPlayer iNLEPlayer = this.i;
            if (iNLEPlayer == null) {
                Intrinsics.throwUninitializedPropertyAccessException("nlePlayer");
                iNLEPlayer = null;
            }
            iNLEPlayer.R0(C721520SBv.LJJ(j), NLESeekFlag.EDITOR_SEEK_FLAG_LastSeek, new INLEListenerSeek() { // from class: X.0SMs
                @Override // com.bytedance.ies.nle.editor_jni.INLEListenerSeek
                public final void LIZ(int i) {
                    if (Intrinsics.areEqual(bool, Boolean.TRUE)) {
                        C724590SNq.LIZIZ.LIZ("key_mainViewModel").postValue(3);
                        Function0<Unit> function02 = function0;
                        if (function02 != null) {
                            function02.invoke();
                        }
                    }
                }
            });
        }
    }

    @Override // X.InterfaceC723030SHq
    public final VEEditor LJIILLIIL(final String videoPath, final String str, final C0SHT listener) {
        Intrinsics.checkNotNullParameter(videoPath, "videoPath");
        Intrinsics.checkNotNullParameter(listener, "listener");
        final String strLJIJI = LJIJI();
        final VEEditorResManager vEEditorResManager = new VEEditorResManager(strLJIJI);
        VEEditor vEEditorGenReverseVideo = VEEditor.genReverseVideo(vEEditorResManager, new VETimelineParams(new String[]{videoPath}), 0, -1, new InterfaceC1755670vgA() { // from class: X.0Sa3
            @Override // X.InterfaceC1755670vgA
            public final void LIZ(double d) {
                listener.LIZ(d * 0.95d);
            }

            /* JADX WARN: Removed duplicated region for block: B:59:0x00fa  */
            @Override // X.InterfaceC1755670vgA
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final void LIZIZ(int r20) throws java.lang.Throwable {
                /*
                    Method dump skipped, instructions count: 464
                    To view this dump add '--comments-level debug' option
                */
                throw new UnsupportedOperationException("Method not decompiled: X.C727840Sa3.LIZIZ(int):void");
            }
        });
        Intrinsics.checkNotNull(vEEditorGenReverseVideo);
        return vEEditorGenReverseVideo;
    }

    @Override // X.InterfaceC723030SHq
    public void K0(long j, NLESeekFlag nLESeekFlag, float f, float f2) {
        if (this.a.getHasInitialized()) {
            this.d = false;
            this.k = false;
            INLEPlayer iNLEPlayer = this.i;
            if (iNLEPlayer == null) {
                Intrinsics.throwUninitializedPropertyAccessException("nlePlayer");
                iNLEPlayer = null;
            }
            iNLEPlayer.K0(C721520SBv.LJJ(j), nLESeekFlag, f, f2);
        }
    }
}
