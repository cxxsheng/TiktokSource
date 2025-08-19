package X;

import Y.ARunnableS361S0100000_25;
import android.view.SurfaceView;
import android.view.TextureView;
import com.bytedance.ies.nle.editor_jni.INLEListenerCommon;
import com.bytedance.ies.nle.editor_jni.INLEListenerFirstFrame;
import com.bytedance.ies.nle.editor_jni.INLEListenerPlayerStatus;
import com.bytedance.ies.nle.editor_jni.INLEListenerSeek;
import com.bytedance.ies.nle.editor_jni.INLEListenerVideoOutput;
import com.bytedance.ies.nle.editor_jni.INLEModelChangeListener;
import com.bytedance.ies.nle.editor_jni.INLEPlayer;
import com.bytedance.ies.nle.editor_jni.INLEPurePlayer;
import com.bytedance.ies.nle.editor_jni.NLEPlayerState;
import com.bytedance.ies.nle.editor_jni.NLESeekFlag;
import com.bytedance.ies.nle.editor_jni.NLESetRangeMode;
import com.bytedance.ies.nlemedia.NLESurfaceFlag;
import com.ss.android.vesdk.VEEditor;
import kotlin.NotImplementedError;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0eXV, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1096820eXV extends C1096370eWm implements INLEPlayer {
    public INLEListenerPlayerStatus LIZIZ;
    public final Object LIZJ = new Object();
    public INLEListenerSeek LIZLLL;
    public INLEListenerVideoOutput LJ;

    @Override // com.bytedance.ies.nle.editor_jni.INLEPurePlayer
    public final boolean LLILL() {
        return false;
    }

    @Override // com.bytedance.ies.nle.editor_jni.INLEPlayer
    public final void Q0(INLEModelChangeListener iNLEModelChangeListener) {
    }

    @Override // com.bytedance.ies.nle.editor_jni.INLEPurePlayer
    public final int LLILZ() {
        LJJJIL().execute(new ARunnableS361S0100000_25(this, 3));
        return 0;
    }

    @Override // com.bytedance.ies.nle.editor_jni.INLEPlayer
    public final int S0() {
        LJJJIL().execute(new ARunnableS361S0100000_25(this, 5));
        return 0;
    }

    @Override // com.bytedance.ies.nle.editor_jni.INLEPlayer
    public final void V0() {
        throw new NotImplementedError(Intrinsics.stringPlus("An operation is not implemented: ", "Not yet implemented"));
    }

    @Override // com.bytedance.ies.nle.editor_jni.INLEPurePlayer
    public final int destroy() {
        LJJJIL().execute(new ARunnableS361S0100000_25(this, 6));
        return 0;
    }

    @Override // com.bytedance.ies.nle.editor_jni.INLEPurePlayer
    public final int pause() {
        LJJJIL().execute(new ARunnableS361S0100000_25(this, 7));
        return 0;
    }

    @Override // com.bytedance.ies.nle.editor_jni.INLEPurePlayer
    public final int play() {
        LJJJIL().execute(new ARunnableS361S0100000_25(this, 2));
        return 0;
    }

    @Override // com.bytedance.ies.nle.editor_jni.INLEPurePlayer
    public final int preload() {
        throw new NotImplementedError(Intrinsics.stringPlus("An operation is not implemented: ", "Not yet implemented"));
    }

    @Override // com.bytedance.ies.nle.editor_jni.INLEPurePlayer
    public final int prepare() {
        LJJJIL().execute(new ARunnableS361S0100000_25(this, 4));
        return 0;
    }

    @Override // com.bytedance.ies.nle.editor_jni.INLEPurePlayer
    public final int stop() {
        LJJJIL().execute(new ARunnableS361S0100000_25(this, 8));
        return 0;
    }

    @Override // com.bytedance.ies.nle.editor_jni.INLEPurePlayer
    public final int LLIL() {
        VEEditor vEEditorLJLJL = LJLJL();
        if (vEEditorLJLJL == null) {
            C1098040eZT.LJI("refreshCurrentFrame: ve null");
            return -301;
        }
        return vEEditorLJLJL.refreshCurrentFrame();
    }

    @Override // com.bytedance.ies.nle.editor_jni.INLEPurePlayer
    public final long getCurrentPosition() {
        VEEditor vEEditorLJLJL = LJLJL();
        if (vEEditorLJLJL == null) {
            C1098040eZT.LJI(".getCurrentPosition: ve null");
            return -301L;
        }
        return C724860SOr.LIZIZ(vEEditorLJLJL.getCurPosition());
    }

    @Override // com.bytedance.ies.nle.editor_jni.INLEPurePlayer
    public final long getDuration() {
        VEEditor vEEditorLJLJL = LJLJL();
        if (vEEditorLJLJL == null) {
            C1098040eZT.LJI("getDuration: ve null");
            return -301L;
        }
        return C724860SOr.LIZIZ(vEEditorLJLJL.getDuration());
    }

    @Override // com.bytedance.ies.nle.editor_jni.INLEPlayer
    public final NLEPlayerState state() {
        VEEditor vEEditorLJLJL = LJLJL();
        if (vEEditorLJLJL == null) {
            C1098040eZT.LJI("state: ve null");
            return NLEPlayerState.ANY;
        }
        VEEditor.VEState state = vEEditorLJLJL.getState();
        Intrinsics.checkNotNullExpressionValue(state, "veEditor.state");
        switch (C1IBA.LIZ[state.ordinal()]) {
        }
        return NLEPlayerState.ANY;
    }

    @Override // com.bytedance.ies.nle.editor_jni.INLEPlayer
    public final void U0(INLEListenerPlayerStatus iNLEListenerPlayerStatus) {
        this.LIZIZ = iNLEListenerPlayerStatus;
    }

    @Override // com.bytedance.ies.nle.editor_jni.INLEPlayer
    public final void P0(INLEListenerCommon iNLEListenerCommon) {
        if (iNLEListenerCommon == null) {
            return;
        }
        LJLJJLL().LJJIII().LIZ(iNLEListenerCommon);
    }

    @Override // com.bytedance.ies.nle.editor_jni.INLEPlayer, com.bytedance.ies.nle.editor_jni.INLEPurePlayer
    public final int seekTime(long j) {
        throw new NotImplementedError(Intrinsics.stringPlus("An operation is not implemented: ", "Not yet implemented"));
    }

    @Override // com.bytedance.ies.nle.editor_jni.INLEPlayer
    public final void L0(INLEListenerCommon iNLEListenerCommon) {
        if (iNLEListenerCommon == null) {
            return;
        }
        C1096650eXE c1096650eXELJJIII = LJLJJLL().LJJIII();
        c1096650eXELJJIII.getClass();
        c1096650eXELJJIII.LJIIJ.remove(iNLEListenerCommon);
    }

    @Override // com.bytedance.ies.nle.editor_jni.INLEPurePlayer
    public final void LLILIL(NLESurfaceFlag which) {
        Intrinsics.checkNotNullParameter(which, "which");
        throw new NotImplementedError(Intrinsics.stringPlus("An operation is not implemented: ", "Not yet implemented"));
    }

    @Override // com.bytedance.ies.nle.editor_jni.INLEPurePlayer
    public final void LLILLIZIL(INLEPurePlayer.INLEPurePlayerInfoListener listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        throw new NotImplementedError(Intrinsics.stringPlus("An operation is not implemented: ", "Not yet implemented"));
    }

    @Override // com.bytedance.ies.nle.editor_jni.INLEPurePlayer
    public final void LLILLJJLI(NLESurfaceFlag which) {
        Intrinsics.checkNotNullParameter(which, "which");
        throw new NotImplementedError(Intrinsics.stringPlus("An operation is not implemented: ", "Not yet implemented"));
    }

    @Override // com.bytedance.ies.nle.editor_jni.INLEPurePlayer
    public final void LLILZIL(INLEPurePlayer.INLEPurePlayerInfoListener listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        throw new NotImplementedError(Intrinsics.stringPlus("An operation is not implemented: ", "Not yet implemented"));
    }

    @Override // com.bytedance.ies.nle.editor_jni.INLEPlayer
    public final void N0(Object surface) {
        Intrinsics.checkNotNullParameter(surface, "surface");
        throw new NotImplementedError(Intrinsics.stringPlus("An operation is not implemented: ", "Not yet implemented"));
    }

    @Override // com.bytedance.ies.nle.editor_jni.INLEPlayer
    public final int T0(long j) {
        VEEditor vEEditorLJLJL = LJLJL();
        if (vEEditorLJLJL == null) {
            C1098040eZT.LJI("refreshCurrentFrameWithMode: ve null");
            return -301;
        }
        return vEEditorLJLJL.refreshCurrentFrameWithMode((int) j);
    }

    @Override // com.bytedance.ies.nle.editor_jni.INLEPlayer
    public final void W0(INLEListenerVideoOutput iNLEListenerVideoOutput) {
        this.LJ = iNLEListenerVideoOutput;
        C1096650eXE c1096650eXELJJIII = LJLJJLL().LJJIII();
        InterfaceC1114870f0c interfaceC1114870f0c = new InterfaceC1114870f0c() { // from class: X.0eXW
            @Override // X.InterfaceC1114870f0c
            public final void LIZ(int i, int i2) {
                C1096820eXV this$0 = this.LIZ;
                Intrinsics.checkNotNullParameter(this$0, "this$0");
                INLEListenerVideoOutput iNLEListenerVideoOutput2 = this$0.LJ;
                if (iNLEListenerVideoOutput2 != null) {
                    iNLEListenerVideoOutput2.LLLILZLLLI(i, C724860SOr.LIZIZ(i2));
                }
            }
        };
        c1096650eXELJJIII.getClass();
        c1096650eXELJJIII.LJIIIIZZ = interfaceC1114870f0c;
        VEEditor vEEditor = c1096650eXELJJIII.LIZLLL;
        if (vEEditor != null) {
            vEEditor.setVideoOutputListener(interfaceC1114870f0c);
        }
    }

    @Override // com.bytedance.ies.nle.editor_jni.INLEPlayer
    public final void X0(final INLEListenerFirstFrame iNLEListenerFirstFrame) {
        C1096650eXE c1096650eXELJJIII = LJLJJLL().LJJIII();
        InterfaceC730870Sew interfaceC730870Sew = new InterfaceC730870Sew() { // from class: X.0eXY
            @Override // X.InterfaceC730870Sew
            public final void LJIILLIIL() {
                INLEListenerFirstFrame iNLEListenerFirstFrame2 = iNLEListenerFirstFrame;
                if (iNLEListenerFirstFrame2 != null) {
                    iNLEListenerFirstFrame2.LJIILLIIL();
                }
            }
        };
        c1096650eXELJJIII.getClass();
        c1096650eXELJJIII.LJFF = interfaceC730870Sew;
    }

    @Override // com.bytedance.ies.nle.editor_jni.INLEPlayer
    public final int J0(long j, long j2) {
        return LJZ(j, j2, NLESetRangeMode.EDITOR_TIMERANGE_FLAG_BEFORE_SPEED);
    }

    @Override // com.bytedance.ies.nle.editor_jni.INLEPlayer
    public final void O0(int i, int i2) {
        throw new NotImplementedError(Intrinsics.stringPlus("An operation is not implemented: ", "Not yet implemented"));
    }

    @Override // com.bytedance.ies.nle.editor_jni.INLEPurePlayer
    public final void LLILII(SurfaceView surfaceView, NLESurfaceFlag flag) {
        Intrinsics.checkNotNullParameter(flag, "flag");
        throw new NotImplementedError(Intrinsics.stringPlus("An operation is not implemented: ", "Not yet implemented"));
    }

    @Override // com.bytedance.ies.nle.editor_jni.INLEPurePlayer
    public final void LLILLL(TextureView textureView, NLESurfaceFlag flag) {
        Intrinsics.checkNotNullParameter(textureView, "textureView");
        Intrinsics.checkNotNullParameter(flag, "flag");
        throw new NotImplementedError(Intrinsics.stringPlus("An operation is not implemented: ", "Not yet implemented"));
    }

    @Override // com.bytedance.ies.nle.editor_jni.INLEPlayer
    public final int M0(long j, NLESeekFlag nLESeekFlag) {
        VEEditor vEEditorLJLJL = LJLJL();
        if (vEEditorLJLJL == null) {
            C1098040eZT.LJI("seekGoing: ve null");
            return -301;
        }
        return vEEditorLJLJL.seek(C724860SOr.LIZ(j), C1IBB.LJIIIIZZ(nLESeekFlag));
    }

    public final int LJZ(long j, long j2, NLESetRangeMode nLESetRangeMode) {
        int iOrdinal;
        VEEditor vEEditorLJLJL = LJLJL();
        if (vEEditorLJLJL == null) {
            C1098040eZT.LJI("setPlayRange: ve null");
            return -301;
        }
        int iLIZ = C724860SOr.LIZ(j);
        int iLIZ2 = C724860SOr.LIZ(j2);
        VEEditor.SET_RANGE_MODE[] set_range_modeArrValues = VEEditor.SET_RANGE_MODE.values();
        if (nLESetRangeMode == null) {
            iOrdinal = 0;
        } else {
            iOrdinal = nLESetRangeMode.ordinal();
        }
        return vEEditorLJLJL.setInOut(iLIZ, iLIZ2, set_range_modeArrValues[iOrdinal]);
    }

    @Override // com.bytedance.ies.nle.editor_jni.INLEPlayer
    public final int R0(long j, NLESeekFlag nLESeekFlag, INLEListenerSeek iNLEListenerSeek) {
        this.LIZLLL = iNLEListenerSeek;
        VEEditor vEEditorLJLJL = LJLJL();
        if (vEEditorLJLJL == null) {
            C1098040eZT.LJI("seekDone: ve null");
            return -301;
        }
        return vEEditorLJLJL.seek(C724860SOr.LIZ(j), C1IBB.LJIIIIZZ(nLESeekFlag), new InterfaceC730860Sev() { // from class: X.0eXX
            @Override // X.InterfaceC730860Sev
            public final void LIZ(int i) {
                C1096820eXV this$0 = this.LIZ;
                Intrinsics.checkNotNullParameter(this$0, "this$0");
                INLEListenerSeek iNLEListenerSeek2 = this$0.LIZLLL;
                if (iNLEListenerSeek2 != null) {
                    iNLEListenerSeek2.LIZ(i);
                }
            }
        });
    }

    @Override // com.bytedance.ies.nle.editor_jni.INLEPlayer
    public final int K0(long j, NLESeekFlag nLESeekFlag, float f, float f2) {
        throw new NotImplementedError(Intrinsics.stringPlus("An operation is not implemented: ", "Not yet implemented"));
    }
}
