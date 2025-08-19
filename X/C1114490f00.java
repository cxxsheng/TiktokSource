package X;

import android.graphics.Bitmap;
import android.graphics.Rect;
import android.os.Handler;
import android.util.Log;
import android.view.Surface;
import android.view.SurfaceView;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.nle.editor_jni.INLEExporter;
import com.bytedance.ies.nle.editor_jni.INLEListenerBeginVideoFrame;
import com.bytedance.ies.nle.editor_jni.INLEListenerCommon;
import com.bytedance.ies.nle.editor_jni.INLEListenerCompile;
import com.bytedance.ies.nle.editor_jni.INLEListenerEncoder;
import com.bytedance.ies.nle.editor_jni.INLEListenerFirstFrame;
import com.bytedance.ies.nle.editor_jni.INLEListenerGetImage;
import com.bytedance.ies.nle.editor_jni.INLEListenerSeek;
import com.bytedance.ies.nle.editor_jni.INLEListenerSurfaceStatus;
import com.bytedance.ies.nle.editor_jni.INLEListenerVideoOutput;
import com.bytedance.ies.nle.editor_jni.INLEMediaRuntime;
import com.bytedance.ies.nle.editor_jni.INLEPlayer;
import com.bytedance.ies.nle.editor_jni.LogLevel;
import com.bytedance.ies.nle.editor_jni.NLEClipAlgorithmParam;
import com.bytedance.ies.nle.editor_jni.NLEEditor;
import com.bytedance.ies.nle.editor_jni.NLEEditorListener;
import com.bytedance.ies.nle.editor_jni.NLEGestureType;
import com.bytedance.ies.nle.editor_jni.NLELoggerListener;
import com.bytedance.ies.nle.editor_jni.NLEMVAudioInfo;
import com.bytedance.ies.nle.editor_jni.NLEMVInfoBean;
import com.bytedance.ies.nle.editor_jni.NLEMVResourceBean;
import com.bytedance.ies.nle.editor_jni.NLEMediaABConfig;
import com.bytedance.ies.nle.editor_jni.NLEMediaConfig;
import com.bytedance.ies.nle.editor_jni.NLEModel;
import com.bytedance.ies.nle.editor_jni.NLENode;
import com.bytedance.ies.nle.editor_jni.NLEPlayerState;
import com.bytedance.ies.nle.editor_jni.NLEResFillMode;
import com.bytedance.ies.nle.editor_jni.NLEResType;
import com.bytedance.ies.nle.editor_jni.NLEResizeAlgorithm;
import com.bytedance.ies.nle.editor_jni.NLEResourceAV;
import com.bytedance.ies.nle.editor_jni.NLEResourceNode;
import com.bytedance.ies.nle.editor_jni.NLESeekFlag;
import com.bytedance.ies.nle.editor_jni.NLESegment;
import com.bytedance.ies.nle.editor_jni.NLESegmentAudio;
import com.bytedance.ies.nle.editor_jni.NLESegmentImageSticker;
import com.bytedance.ies.nle.editor_jni.NLESegmentSticker;
import com.bytedance.ies.nle.editor_jni.NLESegmentVideo;
import com.bytedance.ies.nle.editor_jni.NLESetRangeMode;
import com.bytedance.ies.nle.editor_jni.NLETrack;
import com.bytedance.ies.nle.editor_jni.NLETrackSlot;
import com.bytedance.ies.nle.editor_jni.NLETrackType;
import com.bytedance.ies.nle.editor_jni.NLEVEGlobalConfig;
import com.bytedance.ies.nle.editor_jni.NLEVEUserConfig;
import com.bytedance.ies.nle.editor_jni.NLEVideoEncodeSettings;
import com.bytedance.ies.nle.mediapublic.NLEPlayerPublic;
import com.bytedance.ies.nle.mediapublic.nlesession.NLEMediaSessionPublic;
import com.bytedance.ies.nle.mediapublic.nlesession.runtimeapi.NLERhythmPointRuntimeImplPublic;
import com.bytedance.ies.nleeditor.NLE;
import com.bytedance.ies.nlemedia.NLESurfaceFlag;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ttve.model.MVInfoBean;
import com.ss.android.ttve.model.MVResourceBean;
import com.ss.android.ugc.asve.editor.NLEDropFrameParams;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import com.ss.android.ugc.tools.CukaieManifest;
import com.ss.android.ugc.tools.utils.FileUtils;
import com.ss.android.vesdk.LoudnessDetectResult;
import com.ss.android.vesdk.ROTATE_DEGREE;
import com.ss.android.vesdk.VECommonCallback;
import com.ss.android.vesdk.VEEditor;
import com.ss.android.vesdk.VEGestureType;
import com.ss.android.vesdk.VEListener;
import com.ss.android.vesdk.VEMVAudioInfo;
import com.ss.android.vesdk.VERecordData;
import com.ss.android.vesdk.VESize;
import com.ss.android.vesdk.VETimelineParams;
import com.ss.android.vesdk.VEUserConfig;
import com.ss.android.vesdk.VEVideoEncodeSettings;
import com.ss.android.vesdk.clipparam.VEAlgorithmPath;
import com.ss.android.vesdk.clipparam.VEClipAlgorithmParam;
import com.ss.android.vesdk.clipparam.VEClipTimelineParam;
import com.ss.android.vesdk.filterparam.VEBaseFilterParam;
import com.ss.android.vesdk.runtime.VEEditorResManager;
import java.io.BufferedOutputStream;
import java.io.File;
import java.io.FileOutputStream;
import java.io.OutputStream;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS848S0100000_17;
import kotlin.jvm.internal.ALambdaS856S0100000_25;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* renamed from: X.0f00, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public class C1114490f00 implements C0S1H {
    public final String LIZ;
    public final InterfaceC715140Ruf LIZIZ;
    public final C712520RqR LIZJ;
    public final NLEMediaSessionPublic LIZLLL;
    public Throwable LJ;
    public final C715260Rur LJFF;
    public boolean LJI;
    public final Lazy LJII;
    public final SurfaceView LJIIIIZZ;
    public final Rect LJIIIZ;
    public final List<InterfaceC1098280eZr> LJIIJ;
    public volatile int LJIIJJI;
    public final Lazy LJIIL;
    public final CopyOnWriteArrayList<InterfaceC730870Sew> LJIILIIL;
    public final C1096870eXa LJIILJJIL;
    public final CopyOnWriteArrayList<VECommonCallback> LJIILL;
    public final C1097400eYR LJIILLIIL;
    public final CopyOnWriteArrayList<VECommonCallback> LJIIZILJ;
    public final C1097410eYS LJIJ;
    public final CopyOnWriteArrayList<Function1<Surface, Unit>> LJIJI;

    @Override // X.C0S1H
    public final int LJJIJIIJI() {
        return -101;
    }

    @Override // X.C0S1H
    public final int LLIFFJFJJ(VEEditor.SCALE_MODE mode) {
        Intrinsics.checkNotNullParameter(mode, "mode");
        return 0;
    }

    @Override // X.C0S1H
    public final boolean LLIILII(int i, int i2, float f) {
        return true;
    }

    @Override // X.C0S1H
    public final int LLILII() {
        return -101;
    }

    @Override // X.C0S1H
    public final InterfaceC715270Rus LJJL() {
        return this.LJFF;
    }

    @Override // X.C0S1H
    public final List<VECommonCallback> LJJLIIIJJIZ() {
        return this.LJIIZILJ;
    }

    @Override // X.C0S1H
    public final SurfaceView getSurfaceView() {
        return this.LJIIIIZZ;
    }

    @Override // X.C0S1H
    public final String getWorkspace() {
        return this.LIZ;
    }

    @Override // X.C0S1H
    public final int LJIILLIIL() throws IllegalAccessException {
        LLJJJ();
        return -1;
    }

    @Override // X.C0S1H
    public final int LJJJJZI() throws IllegalAccessException {
        LLJJJ();
        return -1;
    }

    @Override // X.C0S1H
    public final void LJLJI() {
        LIZJ();
    }

    @Override // X.C0S1H
    public final NLEModel LJLLLLLL() {
        return NLEModel.LJJJJ(LJIIIZ().deepClone());
    }

    @Override // X.C0S1H
    public final VEEditorResManager LLIIIJ() throws IllegalAccessException {
        LLJJJ();
        return new VEEditorResManager(this.LIZ);
    }

    public final Handler LLJJI() {
        return (Handler) this.LJIIL.getValue();
    }

    public final NLEModel LLJJIII() {
        NLEModel nLEModelLJIIIZ = LJIIIZ();
        if (nLEModelLJIIIZ == null) {
            return new NLEModel();
        }
        return nLEModelLJIIIZ;
    }

    public final C712410RqG LLJJIJI() {
        return (C712410RqG) this.LJII.getValue();
    }

    @Override // X.C0S1H
    public final int LIZJ() {
        NLEMediaSessionPublic nLEMediaSessionPublic = this.LIZLLL;
        if (nLEMediaSessionPublic == null) {
            Intrinsics.throwUninitializedPropertyAccessException("nleSession");
            nLEMediaSessionPublic = null;
        }
        return ((NLERhythmPointRuntimeImplPublic) nLEMediaSessionPublic.LJIIJJI()).LLFZ();
    }

    @Override // X.C0S1H
    public final int LIZLLL() {
        NLEMediaSessionPublic nLEMediaSessionPublic = this.LIZLLL;
        if (nLEMediaSessionPublic == null) {
            Intrinsics.throwUninitializedPropertyAccessException("nleSession");
            nLEMediaSessionPublic = null;
        }
        return ((NLERhythmPointRuntimeImplPublic) nLEMediaSessionPublic.LJIIJJI()).LIZLLL();
    }

    @Override // X.C0S1H
    public final int LJFF() {
        NLEMediaSessionPublic nLEMediaSessionPublic = this.LIZLLL;
        if (nLEMediaSessionPublic == null) {
            Intrinsics.throwUninitializedPropertyAccessException("nleSession");
            nLEMediaSessionPublic = null;
        }
        return ((NLERhythmPointRuntimeImplPublic) nLEMediaSessionPublic.LJIIJJI()).LLII();
    }

    @Override // X.C0S1H
    public final int LJIIIIZZ() {
        NLEMediaSessionPublic nLEMediaSessionPublic = this.LIZLLL;
        if (nLEMediaSessionPublic == null) {
            Intrinsics.throwUninitializedPropertyAccessException("nleSession");
            nLEMediaSessionPublic = null;
        }
        return ((NLERhythmPointRuntimeImplPublic) nLEMediaSessionPublic.LJIIJJI()).LLFF();
    }

    @Override // X.C0S1H
    public final int LJIIIZ() {
        NLEMediaSessionPublic nLEMediaSessionPublic = this.LIZLLL;
        if (nLEMediaSessionPublic == null) {
            Intrinsics.throwUninitializedPropertyAccessException("nleSession");
            nLEMediaSessionPublic = null;
        }
        return ((C1114530f04) nLEMediaSessionPublic.LJIIL()).LJZI();
    }

    @Override // X.C0S1H
    public final int LJIIJJI() {
        NLEMediaSessionPublic nLEMediaSessionPublic = this.LIZLLL;
        if (nLEMediaSessionPublic == null) {
            Intrinsics.throwUninitializedPropertyAccessException("nleSession");
            nLEMediaSessionPublic = null;
        }
        return ((NLERhythmPointRuntimeImplPublic) nLEMediaSessionPublic.LJIIJJI()).LJIIJJI();
    }

    @Override // X.C0S1H
    public final boolean LJIILJJIL() {
        NLEMediaSessionPublic nLEMediaSessionPublic = this.LIZLLL;
        if (nLEMediaSessionPublic == null) {
            Intrinsics.throwUninitializedPropertyAccessException("nleSession");
            nLEMediaSessionPublic = null;
        }
        return ((C1114530f04) nLEMediaSessionPublic.LJIIL()).LLF();
    }

    @Override // X.C0S1H
    public final int LJIILL() {
        NLEMediaSessionPublic nLEMediaSessionPublic = this.LIZLLL;
        if (nLEMediaSessionPublic == null) {
            Intrinsics.throwUninitializedPropertyAccessException("nleSession");
            nLEMediaSessionPublic = null;
        }
        return ((C1114520f03) nLEMediaSessionPublic.LJI()).LJIILL();
    }

    @Override // X.C0S1H
    public final int LJIIZILJ() {
        NLEMediaSessionPublic nLEMediaSessionPublic = this.LIZLLL;
        if (nLEMediaSessionPublic == null) {
            Intrinsics.throwUninitializedPropertyAccessException("nleSession");
            nLEMediaSessionPublic = null;
        }
        return ((NLERhythmPointRuntimeImplPublic) nLEMediaSessionPublic.LJIIJJI()).LLFII();
    }

    @Override // X.C0S1H
    public final int LJIJI() {
        NLEMediaSessionPublic nLEMediaSessionPublic = this.LIZLLL;
        if (nLEMediaSessionPublic == null) {
            Intrinsics.throwUninitializedPropertyAccessException("nleSession");
            nLEMediaSessionPublic = null;
        }
        return ((C1114520f03) nLEMediaSessionPublic.LJI()).LJIJI();
    }

    @Override // X.C0S1H
    public final int LJIJJ() {
        NLEMediaSessionPublic nLEMediaSessionPublic = this.LIZLLL;
        if (nLEMediaSessionPublic == null) {
            Intrinsics.throwUninitializedPropertyAccessException("nleSession");
            nLEMediaSessionPublic = null;
        }
        return ((C1114530f04) nLEMediaSessionPublic.LJIIL()).LLII();
    }

    @Override // X.C0S1H
    public final Bitmap LJJI() {
        NLEMediaSessionPublic nLEMediaSessionPublic = this.LIZLLL;
        if (nLEMediaSessionPublic == null) {
            Intrinsics.throwUninitializedPropertyAccessException("nleSession");
            nLEMediaSessionPublic = null;
        }
        return ((C1114520f03) nLEMediaSessionPublic.LJI()).LJJIFFI(-1);
    }

    @Override // X.C0S1H
    public final boolean LJJIII() {
        NLEMediaSessionPublic nLEMediaSessionPublic = this.LIZLLL;
        if (nLEMediaSessionPublic == null) {
            Intrinsics.throwUninitializedPropertyAccessException("nleSession");
            nLEMediaSessionPublic = null;
        }
        return ((C1114520f03) nLEMediaSessionPublic.LJI()).LJJIII();
    }

    @Override // X.C0S1H
    public final int LJJIIJZLJL() {
        NLEMediaSessionPublic nleSession = this.LIZLLL;
        if (nleSession == null) {
            Intrinsics.throwUninitializedPropertyAccessException("nleSession");
            nleSession = null;
        }
        Intrinsics.checkNotNullParameter(nleSession, "nleSession");
        ((C1114540f05) nleSession.LJFF()).LJJIIJZLJL();
        return 0;
    }

    @Override // X.C0S1H
    public final int LJJJJI() {
        return (int) (C711700Rp7.LIZJ(getDuration() * 1000, this.LIZJ) / 1000);
    }

    @Override // X.C0S1H
    public final int LJJJJJL() {
        NLEMediaSessionPublic nLEMediaSessionPublic = this.LIZLLL;
        if (nLEMediaSessionPublic == null) {
            Intrinsics.throwUninitializedPropertyAccessException("nleSession");
            nLEMediaSessionPublic = null;
        }
        return ((C1114570f08) nLEMediaSessionPublic.LJ()).LJJIJ();
    }

    @Override // X.C0S1H
    public final String LJJLIIIJJI() {
        NLEMediaSessionPublic nleSession = this.LIZLLL;
        if (nleSession == null) {
            Intrinsics.throwUninitializedPropertyAccessException("nleSession");
            nleSession = null;
        }
        Intrinsics.checkNotNullParameter(nleSession, "nleSession");
        String strLLFF = ((C1114520f03) nleSession.LJI()).LLFF();
        Intrinsics.checkNotNullExpressionValue(strLLFF, "getUniqueKey(...)");
        return strLLFF;
    }

    @Override // X.C0S1H
    public final void LJJZZI() {
        NLEMediaSessionPublic nLEMediaSessionPublic = this.LIZLLL;
        if (nLEMediaSessionPublic == null) {
            Intrinsics.throwUninitializedPropertyAccessException("nleSession");
            nLEMediaSessionPublic = null;
        }
        ((C1114540f05) nLEMediaSessionPublic.LJFF()).LLFF();
    }

    @Override // X.C0S1H
    public final float LJL() {
        NLEMediaSessionPublic nLEMediaSessionPublic = this.LIZLLL;
        if (nLEMediaSessionPublic == null) {
            Intrinsics.throwUninitializedPropertyAccessException("nleSession");
            nLEMediaSessionPublic = null;
        }
        return ((C1114520f03) nLEMediaSessionPublic.LJI()).LLF();
    }

    @Override // X.C0S1H
    public final void LJLI() {
        NLEMediaSessionPublic nleSession = this.LIZLLL;
        if (nleSession == null) {
            Intrinsics.throwUninitializedPropertyAccessException("nleSession");
            nleSession = null;
        }
        Intrinsics.checkNotNullParameter(nleSession, "nleSession");
        ((C1114520f03) nleSession.LJI()).LJZL(Boolean.TRUE);
    }

    @Override // X.C0S1H
    public final int LJLJJI() {
        NLEMediaSessionPublic nLEMediaSessionPublic = this.LIZLLL;
        if (nLEMediaSessionPublic == null) {
            Intrinsics.throwUninitializedPropertyAccessException("nleSession");
            nLEMediaSessionPublic = null;
        }
        return ((C1114530f04) nLEMediaSessionPublic.LJIIL()).LL();
    }

    @Override // X.C0S1H
    public final void LJLL() {
        NLEMediaSessionPublic nLEMediaSessionPublic = this.LIZLLL;
        if (nLEMediaSessionPublic == null) {
            Intrinsics.throwUninitializedPropertyAccessException("nleSession");
            nLEMediaSessionPublic = null;
        }
        ((C1114540f05) nLEMediaSessionPublic.LJFF()).LLFII();
    }

    @Override // X.C0S1H
    public final void LJLLLL() {
        NLEMediaSessionPublic nLEMediaSessionPublic = this.LIZLLL;
        if (nLEMediaSessionPublic == null) {
            Intrinsics.throwUninitializedPropertyAccessException("nleSession");
            nLEMediaSessionPublic = null;
        }
        ((NLEPlayerPublic) nLEMediaSessionPublic.LJIIIIZZ()).LLILZ();
    }

    @Override // X.C0S1H
    public final int LLIIII() {
        NLEMediaSessionPublic nLEMediaSessionPublic = this.LIZLLL;
        if (nLEMediaSessionPublic == null) {
            Intrinsics.throwUninitializedPropertyAccessException("nleSession");
            nLEMediaSessionPublic = null;
        }
        return ((C1114540f05) nLEMediaSessionPublic.LJFF()).LLF();
    }

    @Override // X.C0S1H
    public final void LLIILZL() {
        NLEMediaSessionPublic nLEMediaSessionPublic = this.LIZLLL;
        if (nLEMediaSessionPublic == null) {
            Intrinsics.throwUninitializedPropertyAccessException("nleSession");
            nLEMediaSessionPublic = null;
        }
        ((C1114540f05) nLEMediaSessionPublic.LJFF()).LJZI();
    }

    @Override // X.C0S1H
    public final int LLIL() {
        NLEMediaSessionPublic nLEMediaSessionPublic = this.LIZLLL;
        if (nLEMediaSessionPublic == null) {
            Intrinsics.throwUninitializedPropertyAccessException("nleSession");
            nLEMediaSessionPublic = null;
        }
        return ((NLEPlayerPublic) nLEMediaSessionPublic.LJIIIIZZ()).LLIL();
    }

    @Override // X.C0S1H
    public int getCurPosition() {
        NLEMediaSessionPublic nLEMediaSessionPublic = this.LIZLLL;
        if (nLEMediaSessionPublic == null) {
            Intrinsics.throwUninitializedPropertyAccessException("nleSession");
            nLEMediaSessionPublic = null;
        }
        return (int) (((NLEPlayerPublic) nLEMediaSessionPublic.LJIIIIZZ()).getCurrentPosition() / 1000);
    }

    @Override // X.C0S1H
    public final VEEditor.VEState getState() {
        NLEMediaSessionPublic nLEMediaSessionPublic = this.LIZLLL;
        if (nLEMediaSessionPublic == null) {
            Intrinsics.throwUninitializedPropertyAccessException("nleSession");
            nLEMediaSessionPublic = null;
        }
        NLEPlayerState nLEPlayerStateState = ((NLEPlayerPublic) nLEMediaSessionPublic.LJIIIIZZ()).state();
        if (nLEPlayerStateState == null) {
            return null;
        }
        return C1IBC.LJII(nLEPlayerStateState);
    }

    @Override // X.C0S1H
    public final int pause() {
        NLEMediaSessionPublic nLEMediaSessionPublic = this.LIZLLL;
        if (nLEMediaSessionPublic == null) {
            Intrinsics.throwUninitializedPropertyAccessException("nleSession");
            nLEMediaSessionPublic = null;
        }
        return ((NLEPlayerPublic) nLEMediaSessionPublic.LJIIIIZZ()).pause();
    }

    @Override // X.C0S1H
    public final int prepare() {
        NLEMediaSessionPublic nLEMediaSessionPublic = this.LIZLLL;
        if (nLEMediaSessionPublic == null) {
            Intrinsics.throwUninitializedPropertyAccessException("nleSession");
            nLEMediaSessionPublic = null;
        }
        return ((NLEPlayerPublic) nLEMediaSessionPublic.LJIIIIZZ()).prepare();
    }

    @Override // X.C0S1H
    public final void stop() {
        NLEMediaSessionPublic nLEMediaSessionPublic = this.LIZLLL;
        if (nLEMediaSessionPublic == null) {
            Intrinsics.throwUninitializedPropertyAccessException("nleSession");
            nLEMediaSessionPublic = null;
        }
        ((NLEPlayerPublic) nLEMediaSessionPublic.LJIIIIZZ()).stop();
    }

    @Override // X.C0S1H
    public final VESize LJII() {
        NLEMediaSessionPublic nLEMediaSessionPublic = this.LIZLLL;
        if (nLEMediaSessionPublic == null) {
            Intrinsics.throwUninitializedPropertyAccessException("nleSession");
            nLEMediaSessionPublic = null;
        }
        Pair<Integer, Integer> pairLJII = ((C1114520f03) nLEMediaSessionPublic.LJI()).LJII();
        Integer first = pairLJII.getFirst();
        Intrinsics.checkNotNullExpressionValue(first, "<get-first>(...)");
        int iIntValue = first.intValue();
        Integer second = pairLJII.getSecond();
        Intrinsics.checkNotNullExpressionValue(second, "<get-second>(...)");
        return new VESize(iIntValue, second.intValue());
    }

    @Override // X.C0S1H
    public final VESize LJJ() {
        NLEMediaSessionPublic nLEMediaSessionPublic = this.LIZLLL;
        if (nLEMediaSessionPublic == null) {
            Intrinsics.throwUninitializedPropertyAccessException("nleSession");
            nLEMediaSessionPublic = null;
        }
        Pair<Integer, Integer> pairLJJ = ((C1114520f03) nLEMediaSessionPublic.LJI()).LJJ();
        Integer first = pairLJJ.getFirst();
        Intrinsics.checkNotNullExpressionValue(first, "<get-first>(...)");
        int iIntValue = first.intValue();
        Integer second = pairLJJ.getSecond();
        Intrinsics.checkNotNullExpressionValue(second, "<get-second>(...)");
        return new VESize(iIntValue, second.intValue());
    }

    @Override // X.C0S1H
    public final VEMVAudioInfo LJJJLL() {
        NLEMediaSessionPublic nLEMediaSessionPublic = this.LIZLLL;
        if (nLEMediaSessionPublic == null) {
            Intrinsics.throwUninitializedPropertyAccessException("nleSession");
            nLEMediaSessionPublic = null;
        }
        NLEMVAudioInfo nLEMVAudioInfoLJZL = ((C1114580f09) nLEMediaSessionPublic.LIZ()).LJZL();
        Intrinsics.checkNotNullExpressionValue(nLEMVAudioInfoLJZL, "getMVOriginalBackgroundAudio(...)");
        VEMVAudioInfo vEMVAudioInfo = new VEMVAudioInfo();
        if (nLEMVAudioInfoLJZL.LIZ() != null) {
            vEMVAudioInfo.path = nLEMVAudioInfoLJZL.LIZ();
        }
        vEMVAudioInfo.trimIn = C724850SOq.LIZ(nLEMVAudioInfoLJZL.LIZIZ());
        vEMVAudioInfo.trimOut = C724850SOq.LIZ(nLEMVAudioInfoLJZL.LIZJ());
        return vEMVAudioInfo;
    }

    @Override // X.C0S1H
    public final int LJLILLLLZI() {
        NLEMediaSessionPublic nLEMediaSessionPublic = this.LIZLLL;
        if (nLEMediaSessionPublic == null) {
            Intrinsics.throwUninitializedPropertyAccessException("nleSession");
            nLEMediaSessionPublic = null;
        }
        INLEPlayer iNLEPlayerLJIIIIZZ = nLEMediaSessionPublic.LJIIIIZZ();
        if (iNLEPlayerLJIIIIZZ == null) {
            return -1;
        }
        NLEPlayerPublic nLEPlayerPublic = (NLEPlayerPublic) iNLEPlayerLJIIIIZZ;
        if (nLEPlayerPublic.state() == NLEPlayerState.SEEKING) {
            return this.LJIIJJI;
        }
        return (int) (nLEPlayerPublic.getCurrentPosition() / 1000);
    }

    @Override // X.C0S1H
    public final boolean LLIIJLIL() {
        NLESegment nLESegmentLJJLIIIJILLIZJL;
        NLETrackSlot nLETrackSlotLJJLIIIJL;
        NLETrack nLETrackLJJJJZ = LLJJIII().LJJJJZ();
        String strLIZJ = null;
        if (nLETrackLJJJJZ != null && (nLETrackSlotLJJLIIIJL = nLETrackLJJJJZ.LJJLIIIJL(0)) != null) {
            nLESegmentLJJLIIIJILLIZJL = nLETrackSlotLJJLIIIJL.LJJLIIIJILLIZJL();
        } else {
            nLESegmentLJJLIIIJILLIZJL = null;
        }
        NLESegmentVideo nLESegmentVideoDynamicCast = NLESegmentVideo.dynamicCast((NLENode) nLESegmentLJJLIIIJILLIZJL);
        if (nLESegmentVideoDynamicCast == null || nLESegmentVideoDynamicCast.getCanvasStyle() == null) {
            return false;
        }
        if (nLETrackLJJJJZ != null) {
            strLIZJ = C712030Rpe.LIZJ(nLETrackLJJJJZ);
        }
        if (Intrinsics.areEqual(strLIZJ, "cutsame")) {
            return false;
        }
        return true;
    }

    @Override // X.C0S1H
    public final void destroy() {
        QmiHandler.removeMessages2(LLJJI(), 100);
        NLEMediaSessionPublic nLEMediaSessionPublic = this.LIZLLL;
        NLEMediaSessionPublic nLEMediaSessionPublic2 = null;
        if (nLEMediaSessionPublic == null) {
            Intrinsics.throwUninitializedPropertyAccessException("nleSession");
            nLEMediaSessionPublic = null;
        }
        ((C1114620f0D) nLEMediaSessionPublic.LIZLLL()).LJJJJZ();
        NLEMediaSessionPublic nLEMediaSessionPublic3 = this.LIZLLL;
        if (nLEMediaSessionPublic3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("nleSession");
        } else {
            nLEMediaSessionPublic2 = nLEMediaSessionPublic3;
        }
        ((NLEPlayerPublic) nLEMediaSessionPublic2.LJIIIIZZ()).destroy();
    }

    @Override // X.C0S1H
    public int getDuration() {
        C712410RqG nlePro = LLJJIJI();
        NLEMediaSessionPublic nleSession = this.LIZLLL;
        if (nleSession == null) {
            Intrinsics.throwUninitializedPropertyAccessException("nleSession");
            nleSession = null;
        }
        Intrinsics.checkNotNullParameter(nlePro, "nlePro");
        Intrinsics.checkNotNullParameter(nleSession, "nleSession");
        return ((InterfaceC712560RqV) nlePro.LJII.getValue()).getDuration();
    }

    @Override // X.C0S1H
    public final int play() {
        QmiHandler.removeMessages2(LLJJI(), 100);
        LLJJI().sendEmptyMessageDelayed(100, 100L);
        NLEMediaSessionPublic nLEMediaSessionPublic = this.LIZLLL;
        if (nLEMediaSessionPublic == null) {
            Intrinsics.throwUninitializedPropertyAccessException("nleSession");
            nLEMediaSessionPublic = null;
        }
        return ((NLEPlayerPublic) nLEMediaSessionPublic.LJIIIIZZ()).play();
    }

    public static void LLJJJ() throws IllegalAccessException {
        StackTraceElement stackTraceElement = ThreadMethodProxy.currentThread().getStackTrace()[2];
        if (!CukaieManifest.LIZJ()) {
            InterfaceC699930RQu interfaceC699930RQuLJFF = CukaieManifest.LJFF();
            StringBuilder sb = StringBuilderCache.get();
            sb.append("nle call ve, method: ");
            sb.append(stackTraceElement);
            sb.append(" : ");
            sb.append(Log.getStackTraceString(new Throwable()));
            interfaceC699930RQuLJFF.e(StringBuilderCache.release(sb));
            return;
        }
        throw new IllegalAccessException("nle call ve");
    }

    @Override // X.C0S1H
    public final List<VEClipAlgorithmParam> LJI() {
        NLEMediaSessionPublic nLEMediaSessionPublic = this.LIZLLL;
        if (nLEMediaSessionPublic == null) {
            Intrinsics.throwUninitializedPropertyAccessException("nleSession");
            nLEMediaSessionPublic = null;
        }
        ArrayList<NLEClipAlgorithmParam> arrayListLJI = ((NLERhythmPointRuntimeImplPublic) nLEMediaSessionPublic.LJIIJJI()).LJI();
        Intrinsics.checkNotNullExpressionValue(arrayListLJI, "getAllVideoRangeData(...)");
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayListLJI, 10));
        Iterator<NLEClipAlgorithmParam> it = arrayListLJI.iterator();
        while (it.hasNext()) {
            NLEClipAlgorithmParam next = it.next();
            Intrinsics.checkNotNull(next);
            Intrinsics.checkNotNullParameter(next, "<this>");
            VEClipAlgorithmParam vEClipAlgorithmParam = new VEClipAlgorithmParam();
            vEClipAlgorithmParam.index = next.LIZIZ();
            vEClipAlgorithmParam.bingoEffect = next.LIZ();
            vEClipAlgorithmParam.range = (int) next.LIZJ();
            vEClipAlgorithmParam.rotate = next.LIZLLL();
            vEClipAlgorithmParam.trimIn = (int) next.LJ();
            vEClipAlgorithmParam.trimOut = (int) next.LJFF();
            arrayList.add(vEClipAlgorithmParam);
        }
        return arrayList;
    }

    @Override // X.C0S1H
    public final int LLILZIL() {
        C712520RqR nleEditor = this.LIZJ;
        Intrinsics.checkNotNullParameter(nleEditor, "nleEditor");
        ArrayList<NLETrack> arrayListLJJLIIIJL = nleEditor.LJIIIZ().LJJLIIIJL();
        Intrinsics.checkNotNullExpressionValue(arrayListLJJLIIIJL, "getTracks(...)");
        Iterator<NLETrack> it = arrayListLJJLIIIJL.iterator();
        int iLIZJ = -1;
        while (it.hasNext()) {
            ArrayList<NLETrackSlot> arrayListLJJLIIIJLLLLLLLZ = it.next().LJJLIIIJLLLLLLLZ();
            Intrinsics.checkNotNullExpressionValue(arrayListLJJLIIIJLLLLLLLZ, "getSlots(...)");
            Iterator<NLETrackSlot> it2 = arrayListLJJLIIIJLLLLLLLZ.iterator();
            while (it2.hasNext()) {
                NLETrackSlot next = it2.next();
                if (NLESegmentSticker.LIZ(next.LJJLIIIJILLIZJL()) != null && next.LIZJ() > iLIZJ) {
                    iLIZJ = next.LIZJ();
                }
            }
        }
        return iLIZJ;
    }

    @Override // X.C0S1H
    public final String[] getVideoPaths() {
        NLEModel nLEModelLLJJIII = LLJJIII();
        ArrayList arrayList = new ArrayList();
        ArrayList<NLETrack> arrayListLJJLIIIJL = nLEModelLLJJIII.LJJLIIIJL();
        if (arrayListLJJLIIIJL != null) {
            Iterator<NLETrack> it = arrayListLJJLIIIJL.iterator();
            while (it.hasNext()) {
                NLETrack next = it.next();
                if (next.LJJLIIIJ()) {
                    ArrayList<NLETrackSlot> arrayListLJJLIIJ = next.LJJLIIJ();
                    Intrinsics.checkNotNullExpressionValue(arrayListLJJLIIJ, "getSortedSlots(...)");
                    Iterator<NLETrackSlot> it2 = arrayListLJJLIIJ.iterator();
                    while (it2.hasNext()) {
                        NLESegmentVideo nLESegmentVideoDynamicCast = NLESegmentVideo.dynamicCast((NLENode) it2.next().LJJLIIIJILLIZJL());
                        if (nLESegmentVideoDynamicCast != null) {
                            arrayList.add(nLESegmentVideoDynamicCast.getAVFile().LJ());
                        }
                    }
                }
            }
        }
        return (String[]) arrayList.toArray(new String[0]);
    }

    @Override // X.C0S1H
    public final MVInfoBean getMvInfo() {
        NLEMediaSessionPublic nLEMediaSessionPublic = this.LIZLLL;
        if (nLEMediaSessionPublic == null) {
            Intrinsics.throwUninitializedPropertyAccessException("nleSession");
            nLEMediaSessionPublic = null;
        }
        NLEMVInfoBean nLEMVInfoBeanLJZI = ((C1114580f09) nLEMediaSessionPublic.LIZ()).LJZI();
        Intrinsics.checkNotNullExpressionValue(nLEMVInfoBeanLJZI, "getMVInfo(...)");
        MVInfoBean mVInfoBean = new MVInfoBean();
        mVInfoBean.width = nLEMVInfoBeanLJZI.LIZLLL();
        mVInfoBean.height = nLEMVInfoBeanLJZI.LIZIZ();
        ArrayList<NLEMVResourceBean> resources = nLEMVInfoBeanLJZI.LIZJ();
        Intrinsics.checkNotNullExpressionValue(resources, "resources");
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(resources, 10));
        Iterator<NLEMVResourceBean> it = resources.iterator();
        while (it.hasNext()) {
            NLEMVResourceBean it2 = it.next();
            Intrinsics.checkNotNullExpressionValue(it2, "it");
            MVResourceBean mVResourceBean = new MVResourceBean();
            mVResourceBean.trimIn = C724850SOq.LIZ(it2.LJIIIIZZ());
            mVResourceBean.trimOut = C724850SOq.LIZ(it2.LJIIIZ());
            mVResourceBean.seqIn = C724850SOq.LIZ(it2.LJFF());
            mVResourceBean.seqOut = C724850SOq.LIZ(it2.LJI());
            mVResourceBean.content = it2.LIZIZ();
            mVResourceBean.type = it2.LJIIJ();
            mVResourceBean.rid = it2.LJ();
            mVResourceBean.trackIndex = it2.LJII();
            mVResourceBean.clipIndex = it2.LIZ();
            mVResourceBean.isLoop = it2.LIZJ();
            mVResourceBean.isMute = it2.LIZLLL();
            arrayList.add(mVResourceBean);
        }
        mVInfoBean.resources = new ArrayList<>(arrayList);
        mVInfoBean.fps = nLEMVInfoBeanLJZI.LIZ();
        return mVInfoBean;
    }

    @Override // X.C0S1H
    public final int LJJIZ(int i) throws IllegalAccessException {
        LLJJJ();
        return -1;
    }

    @Override // X.C0S1H
    public final int LLFFF(VEBaseFilterParam vEBaseFilterParam) throws IllegalAccessException {
        LLJJJ();
        return -1;
    }

    public /* synthetic */ C1114490f00(String str) {
        this(str, null, null, null, false, false);
    }

    @Override // X.C0S1H
    public final int LJJIJL(int i) {
        return (int) (C711700Rp7.LIZIZ(i * 1000, this.LIZJ) / 1000);
    }

    @Override // X.C0S1H
    public final int LJJJJLI(int i) {
        return (int) (C711700Rp7.LIZLLL(i * 1000, this.LIZJ) / 1000);
    }

    @Override // X.C0S1H
    public final int LJLIL(int[] filterIndexes) throws IllegalAccessException {
        Intrinsics.checkNotNullParameter(filterIndexes, "filterIndexes");
        LLJJJ();
        return -1;
    }

    @Override // X.C0S1H
    public final int LJZL(AbstractC717190Rxy param) throws IllegalAccessException {
        Intrinsics.checkNotNullParameter(param, "param");
        LLJJJ();
        return -1;
    }

    @Override // X.C0S1H
    public final void LLFII(String str) {
        if (str != null && (!StringsKt__StringsKt.isBlank(str))) {
            LJIILIIL(str);
        }
    }

    @Override // X.C0S1H
    public final int LLIIIILZ(boolean z) {
        LLJJIJI().LIZLLL().LJJJJ(z);
        return 0;
    }

    @Override // X.C0S1H
    public final void LLIIIZ(VECommonCallback callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        this.LJIIZILJ.remove(callback);
    }

    @Override // X.C0S1H
    public final int LLIZ(String json) throws IllegalAccessException {
        Intrinsics.checkNotNullParameter(json, "json");
        LLJJJ();
        return -1;
    }

    @Override // X.C0S1H
    public final int LLJI(int[] filterIndexes) throws IllegalAccessException {
        Intrinsics.checkNotNullParameter(filterIndexes, "filterIndexes");
        LLJJJ();
        return -1;
    }

    public static void LLJJIJIIJIL(OutputStream outputStream) {
        if (outputStream == null) {
            return;
        }
        try {
            outputStream.close();
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.as.ed.asn", "safclo", "java/lang/Throwable", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
        }
    }

    @Override // X.C0S1H
    public final float LIZ(String filterPath) {
        Intrinsics.checkNotNullParameter(filterPath, "filterPath");
        NLEMediaSessionPublic nLEMediaSessionPublic = this.LIZLLL;
        if (nLEMediaSessionPublic == null) {
            Intrinsics.throwUninitializedPropertyAccessException("nleSession");
            nLEMediaSessionPublic = null;
        }
        return ((C1114570f08) nLEMediaSessionPublic.LJ()).LIZ(filterPath);
    }

    @Override // X.C0S1H
    public final String LJIIJ(String key) {
        Intrinsics.checkNotNullParameter(key, "key");
        NLEMediaSessionPublic nLEMediaSessionPublic = this.LIZLLL;
        if (nLEMediaSessionPublic == null) {
            Intrinsics.throwUninitializedPropertyAccessException("nleSession");
            nLEMediaSessionPublic = null;
        }
        String strLJIIJ = ((C1114520f03) nLEMediaSessionPublic.LJI()).LJIIJ(key);
        Intrinsics.checkNotNullExpressionValue(strLJIIJ, "getMetadata(...)");
        return strLJIIJ;
    }

    @Override // X.C0S1H
    public final void LJIIL(boolean z) {
        NLEMediaSessionPublic nLEMediaSessionPublic = this.LIZLLL;
        if (nLEMediaSessionPublic == null) {
            Intrinsics.throwUninitializedPropertyAccessException("nleSession");
            nLEMediaSessionPublic = null;
        }
        ((C1114540f05) nLEMediaSessionPublic.LJFF()).LJIIL(z);
    }

    @Override // X.C0S1H
    public final int LJIILIIL(int i) {
        NLEMediaSessionPublic nLEMediaSessionPublic = this.LIZLLL;
        if (nLEMediaSessionPublic == null) {
            Intrinsics.throwUninitializedPropertyAccessException("nleSession");
            nLEMediaSessionPublic = null;
        }
        return ((C1114540f05) nLEMediaSessionPublic.LJFF()).LJIILIIL(i);
    }

    @Override // X.C0S1H
    public final void LJIJJLI(int i) {
        NLEMediaSessionPublic nLEMediaSessionPublic = this.LIZLLL;
        if (nLEMediaSessionPublic == null) {
            Intrinsics.throwUninitializedPropertyAccessException("nleSession");
            nLEMediaSessionPublic = null;
        }
        ((C1114540f05) nLEMediaSessionPublic.LJFF()).LJIJJLI(i);
    }

    @Override // X.C0S1H
    public final Bitmap LJJIFFI(int i) {
        NLEMediaSessionPublic nLEMediaSessionPublic = this.LIZLLL;
        if (nLEMediaSessionPublic == null) {
            Intrinsics.throwUninitializedPropertyAccessException("nleSession");
            nLEMediaSessionPublic = null;
        }
        return ((C1114520f03) nLEMediaSessionPublic.LJI()).LJJIFFI(i);
    }

    @Override // X.C0S1H
    public final int LJJII(int i) {
        NLEMediaSessionPublic nLEMediaSessionPublic = this.LIZLLL;
        if (nLEMediaSessionPublic == null) {
            Intrinsics.throwUninitializedPropertyAccessException("nleSession");
            nLEMediaSessionPublic = null;
        }
        return ((C1114560f07) nLEMediaSessionPublic.LIZJ()).LJJII(i);
    }

    @Override // X.C0S1H
    public final void LJJJJL(NLEModel nleModel) {
        Intrinsics.checkNotNullParameter(nleModel, "nleModel");
        LJIILLIIL(nleModel);
        LIZJ();
        LJFF();
    }

    @Override // X.C0S1H
    public final void LJJJLIIL(int i) {
        NLEMediaSessionPublic nLEMediaSessionPublic = this.LIZLLL;
        if (nLEMediaSessionPublic == null) {
            Intrinsics.throwUninitializedPropertyAccessException("nleSession");
            nLEMediaSessionPublic = null;
        }
        ((C1114540f05) nLEMediaSessionPublic.LJFF()).LLFFF(i);
    }

    @Override // X.C0S1H
    public final void LJJJLZIJ(final InterfaceC1114790f0U interfaceC1114790f0U) {
        this.LJI = true;
        NLEMediaSessionPublic nLEMediaSessionPublic = this.LIZLLL;
        if (nLEMediaSessionPublic == null) {
            Intrinsics.throwUninitializedPropertyAccessException("nleSession");
            nLEMediaSessionPublic = null;
        }
        ((C1114520f03) nLEMediaSessionPublic.LJI()).LLFZ(new INLEListenerEncoder() { // from class: X.0f0Q
            @Override // com.bytedance.ies.nle.editor_jni.INLEListenerEncoder
            public final int onEncoderDataAvailable(byte[] bArr, long j, int i, boolean z) {
                InterfaceC1114790f0U interfaceC1114790f0U2 = interfaceC1114790f0U;
                if (interfaceC1114790f0U2 != null) {
                    interfaceC1114790f0U2.onEncoderDataAvailable(bArr, j, i, z);
                    return 0;
                }
                return 0;
            }
        });
    }

    @Override // X.C0S1H
    public final int LJJLIIIJLJLI(String brushImagePath) {
        Intrinsics.checkNotNullParameter(brushImagePath, "brushImagePath");
        NLEMediaSessionPublic nLEMediaSessionPublic = this.LIZLLL;
        if (nLEMediaSessionPublic == null) {
            Intrinsics.throwUninitializedPropertyAccessException("nleSession");
            nLEMediaSessionPublic = null;
        }
        return ((C1114530f04) nLEMediaSessionPublic.LJIIL()).LJZL(brushImagePath);
    }

    @Override // X.C0S1H
    public final void LJJLJ(float f) {
        NLEMediaSessionPublic nLEMediaSessionPublic = this.LIZLLL;
        if (nLEMediaSessionPublic == null) {
            Intrinsics.throwUninitializedPropertyAccessException("nleSession");
            nLEMediaSessionPublic = null;
        }
        ((C1114520f03) nLEMediaSessionPublic.LJI()).LLI(f);
    }

    @Override // X.C0S1H
    public final int LJJLJLI(C1114550f06 paramData) {
        Intrinsics.checkNotNullParameter(paramData, "paramData");
        int length = paramData.LIZ.length;
        boolean[] zArr = new boolean[length];
        for (int i = 0; i < length; i++) {
            zArr[i] = true;
        }
        return LJZI(zArr, paramData);
    }

    @Override // X.C0S1H
    public final boolean LJJLL(VEVideoEncodeSettings settings) {
        Intrinsics.checkNotNullParameter(settings, "settings");
        NLEMediaSessionPublic nLEMediaSessionPublic = this.LIZLLL;
        if (nLEMediaSessionPublic == null) {
            Intrinsics.throwUninitializedPropertyAccessException("nleSession");
            nLEMediaSessionPublic = null;
        }
        return ((C1114420ezt) nLEMediaSessionPublic.LJIIJ()).LLFF(C1IBC.LJFF(settings));
    }

    @Override // X.C0S1H
    public final int LJLIIIL(int i) {
        NLEMediaSessionPublic nLEMediaSessionPublic = this.LIZLLL;
        if (nLEMediaSessionPublic == null) {
            Intrinsics.throwUninitializedPropertyAccessException("nleSession");
            nLEMediaSessionPublic = null;
        }
        return ((NLERhythmPointRuntimeImplPublic) nLEMediaSessionPublic.LJIIJJI()).LJZL(i);
    }

    @Override // X.C0S1H
    public final int LJLJJLL(String filePath) {
        Intrinsics.checkNotNullParameter(filePath, "filePath");
        NLEMediaSessionPublic nLEMediaSessionPublic = this.LIZLLL;
        if (nLEMediaSessionPublic == null) {
            Intrinsics.throwUninitializedPropertyAccessException("nleSession");
            nLEMediaSessionPublic = null;
        }
        return ((NLERhythmPointRuntimeImplPublic) nLEMediaSessionPublic.LJIIJJI()).LL(filePath);
    }

    @Override // X.C0S1H
    public final void LJLJL(Bitmap bitmap) {
        Intrinsics.checkNotNullParameter(bitmap, "bitmap");
        NLEMediaSessionPublic nLEMediaSessionPublic = this.LIZLLL;
        if (nLEMediaSessionPublic == null) {
            Intrinsics.throwUninitializedPropertyAccessException("nleSession");
            nLEMediaSessionPublic = null;
        }
        ((C1114520f03) nLEMediaSessionPublic.LJI()).LLII(bitmap);
    }

    @Override // X.C0S1H
    public final int LJLJLJ(float f) {
        NLEMediaSessionPublic nLEMediaSessionPublic = this.LIZLLL;
        if (nLEMediaSessionPublic == null) {
            Intrinsics.throwUninitializedPropertyAccessException("nleSession");
            nLEMediaSessionPublic = null;
        }
        return ((C1114530f04) nLEMediaSessionPublic.LJIIL()).LLFZ(f);
    }

    @Override // X.C0S1H
    public final void LJLJLLL(final C1096720eXL listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        NLEMediaSessionPublic nLEMediaSessionPublic = this.LIZLLL;
        if (nLEMediaSessionPublic == null) {
            Intrinsics.throwUninitializedPropertyAccessException("nleSession");
            nLEMediaSessionPublic = null;
        }
        ((NLEPlayerPublic) nLEMediaSessionPublic.LJIIIIZZ()).W0(new INLEListenerVideoOutput() { // from class: X.0f0S
            @Override // com.bytedance.ies.nle.editor_jni.INLEListenerVideoOutput
            public final void LLLILZLLLI(int i, long j) {
                listener.LIZ(i, (int) (j / 1000));
            }
        });
    }

    @Override // X.C0S1H
    public final void LLFZ(boolean z) {
        NLEMediaSessionPublic nLEMediaSessionPublic = this.LIZLLL;
        if (nLEMediaSessionPublic == null) {
            Intrinsics.throwUninitializedPropertyAccessException("nleSession");
            nLEMediaSessionPublic = null;
        }
        ((C1114540f05) nLEMediaSessionPublic.LJFF()).LJZL();
    }

    @Override // X.C0S1H
    public final int LLI(String filePath) {
        Intrinsics.checkNotNullParameter(filePath, "filePath");
        NLEMediaSessionPublic nLEMediaSessionPublic = this.LIZLLL;
        if (nLEMediaSessionPublic == null) {
            Intrinsics.throwUninitializedPropertyAccessException("nleSession");
            nLEMediaSessionPublic = null;
        }
        return ((NLERhythmPointRuntimeImplPublic) nLEMediaSessionPublic.LJIIJJI()).LLIIII(filePath);
    }

    @Override // X.C0S1H
    public final int LLIIL(int i) {
        NLEMediaSessionPublic nLEMediaSessionPublic = this.LIZLLL;
        if (nLEMediaSessionPublic == null) {
            Intrinsics.throwUninitializedPropertyAccessException("nleSession");
            nLEMediaSessionPublic = null;
        }
        return ((NLEPlayerPublic) nLEMediaSessionPublic.LJIIIIZZ()).T0(i);
    }

    @Override // X.C0S1H
    public final int LLILZLL(int i) {
        NLEMediaSessionPublic nLEMediaSessionPublic = this.LIZLLL;
        if (nLEMediaSessionPublic == null) {
            Intrinsics.throwUninitializedPropertyAccessException("nleSession");
            nLEMediaSessionPublic = null;
        }
        return ((C1114530f04) nLEMediaSessionPublic.LJIIL()).LLI(i);
    }

    @Override // X.C0S1H
    public final int LLJILJIL(int i) {
        NLEMediaSessionPublic nLEMediaSessionPublic = this.LIZLLL;
        if (nLEMediaSessionPublic == null) {
            Intrinsics.throwUninitializedPropertyAccessException("nleSession");
            nLEMediaSessionPublic = null;
        }
        return ((NLERhythmPointRuntimeImplPublic) nLEMediaSessionPublic.LJIIJJI()).LLIFFJFJJ(i);
    }

    @Override // X.C0S1H
    public final int LLJILLL(float f) {
        NLEMediaSessionPublic nLEMediaSessionPublic = this.LIZLLL;
        if (nLEMediaSessionPublic == null) {
            Intrinsics.throwUninitializedPropertyAccessException("nleSession");
            nLEMediaSessionPublic = null;
        }
        return ((C1114530f04) nLEMediaSessionPublic.LJIIL()).LLIFFJFJJ(f);
    }

    @Override // X.C0S1H
    public final void setAutoPrepare(boolean z) {
        NLEMediaSessionPublic nLEMediaSessionPublic = this.LIZLLL;
        if (nLEMediaSessionPublic == null) {
            Intrinsics.throwUninitializedPropertyAccessException("nleSession");
            nLEMediaSessionPublic = null;
        }
        ((C1114540f05) nLEMediaSessionPublic.LJFF()).LLD(z);
    }

    @Override // X.C0S1H
    public final void setBackgroundColor(int i) {
        NLEMediaSessionPublic nLEMediaSessionPublic = this.LIZLLL;
        if (nLEMediaSessionPublic == null) {
            Intrinsics.throwUninitializedPropertyAccessException("nleSession");
            nLEMediaSessionPublic = null;
        }
        ((C1114520f03) nLEMediaSessionPublic.LJI()).setBackgroundColor(i);
    }

    @Override // X.C0S1H
    public final void LJJIL(InterfaceC730870Sew firstFrameListener) {
        Intrinsics.checkNotNullParameter(firstFrameListener, "firstFrameListener");
        if (this.LJIILIIL.isEmpty()) {
            NLEMediaSessionPublic nLEMediaSessionPublic = this.LIZLLL;
            if (nLEMediaSessionPublic == null) {
                Intrinsics.throwUninitializedPropertyAccessException("nleSession");
                nLEMediaSessionPublic = null;
            }
            ((NLEPlayerPublic) nLEMediaSessionPublic.LJIIIIZZ()).X0(this.LJIILJJIL);
        }
        if (!LLJJ(this.LJIILIIL, firstFrameListener)) {
            this.LJIILIIL.add(firstFrameListener);
        }
    }

    @Override // X.C0S1H
    public final void LJJJI(VECommonCallback callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        if (this.LJIIZILJ.isEmpty()) {
            NLEMediaSessionPublic nLEMediaSessionPublic = this.LIZLLL;
            if (nLEMediaSessionPublic == null) {
                Intrinsics.throwUninitializedPropertyAccessException("nleSession");
                nLEMediaSessionPublic = null;
            }
            ((NLEPlayerPublic) nLEMediaSessionPublic.LJIIIIZZ()).P0(this.LJIJ);
        }
        if (!LLJJ(this.LJIIZILJ, callback)) {
            this.LJIIZILJ.add(callback);
        }
    }

    @Override // X.C0S1H
    public final int LJJJJJ(VEVideoEncodeSettings settings) {
        Intrinsics.checkNotNullParameter(settings, "settings");
        NLEMediaSessionPublic nleSession = this.LIZLLL;
        if (nleSession == null) {
            Intrinsics.throwUninitializedPropertyAccessException("nleSession");
            nleSession = null;
        }
        Intrinsics.checkNotNullParameter(nleSession, "nleSession");
        return ((C1114420ezt) nleSession.LJIIJ()).LJLJLJ(C1IBC.LJFF(settings));
    }

    @Override // X.C0S1H
    public final void LJJLIIIJ(C1FH7 c1fh7) {
        if (c1fh7 == null || ((ArrayList) this.LJIIJ).contains(c1fh7)) {
            return;
        }
        ((ArrayList) this.LJIIJ).add(c1fh7);
        QmiHandler.removeMessages2(LLJJI(), 100);
        LLJJI().sendEmptyMessageDelayed(100, 100L);
    }

    @Override // X.C0S1H
    public final void LL(VECommonCallback callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        if (this.LJIILL.isEmpty()) {
            NLEMediaSessionPublic nLEMediaSessionPublic = this.LIZLLL;
            if (nLEMediaSessionPublic == null) {
                Intrinsics.throwUninitializedPropertyAccessException("nleSession");
                nLEMediaSessionPublic = null;
            }
            ((NLEPlayerPublic) nLEMediaSessionPublic.LJIIIIZZ()).LLFII(this.LJIILLIIL);
            if (!LLJJ(this.LJIILL, callback)) {
                this.LJIILL.add(callback);
            }
        }
    }

    @Override // X.C0S1H
    public final int LLFF(VETimelineParams sceneTime) {
        Intrinsics.checkNotNullParameter(sceneTime, "sceneTime");
        C712520RqR nleEditor = this.LIZJ;
        NLEMediaSessionPublic nleSession = this.LIZLLL;
        if (nleSession == null) {
            Intrinsics.throwUninitializedPropertyAccessException("nleSession");
            nleSession = null;
        }
        Intrinsics.checkNotNullParameter(nleEditor, "nleEditor");
        Intrinsics.checkNotNullParameter(nleSession, "nleSession");
        int iLIZ = C717320RyB.LIZ(nleEditor, sceneTime);
        ((NLEPlayerPublic) nleSession.LJIIIIZZ()).LLFZ(0 * 1000, -2L, NLESetRangeMode.EDITOR_TIMERANGE_FLAG_AFTER_SPEED);
        return iLIZ;
    }

    @Override // X.C0S1H
    public final void LLIIIL(Function1<? super Surface, Unit> listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        if (this.LJIJI.isEmpty()) {
            NLEMediaSessionPublic nLEMediaSessionPublic = this.LIZLLL;
            if (nLEMediaSessionPublic == null) {
                Intrinsics.throwUninitializedPropertyAccessException("nleSession");
                nLEMediaSessionPublic = null;
            }
            final CopyOnWriteArrayList<Function1<Surface, Unit>> copyOnWriteArrayList = this.LJIJI;
            ((NLEPlayerPublic) nLEMediaSessionPublic.LJIIIIZZ()).LJIJI = new INLEListenerSurfaceStatus() { // from class: X.0H4M
                @Override // com.bytedance.ies.nle.editor_jni.INLEListenerSurfaceStatus
                public final void LIZ() {
                    Iterator<T> it = copyOnWriteArrayList.iterator();
                    while (it.hasNext()) {
                        ((Function1) it.next()).invoke(null);
                    }
                }
            };
        }
        if (!LLJJ(this.LJIJI, listener)) {
            this.LJIJI.add(listener);
        }
    }

    @Override // X.C0S1H
    public final void LLILL(C1FH7 c1fh7) {
        Handler handler = LLJJI();
        List<InterfaceC1098280eZr> callbackList = this.LJIIJ;
        Intrinsics.checkNotNullParameter(handler, "handler");
        Intrinsics.checkNotNullParameter(callbackList, "callbackList");
        if (c1fh7 == null) {
            ((ArrayList) callbackList).clear();
            QmiHandler.removeMessages2(handler, 100);
            return;
        }
        ArrayList arrayList = (ArrayList) callbackList;
        arrayList.remove(c1fh7);
        if (!arrayList.isEmpty()) {
            return;
        }
        QmiHandler.removeMessages2(handler, 100);
    }

    @Override // X.C0S1H
    public final void LLILLIZIL(SurfaceView surfaceView) {
        NLEMediaSessionPublic nLEMediaSessionPublic = this.LIZLLL;
        if (nLEMediaSessionPublic == null) {
            Intrinsics.throwUninitializedPropertyAccessException("nleSession");
            nLEMediaSessionPublic = null;
        }
        nLEMediaSessionPublic.LIZIZ = surfaceView;
        nLEMediaSessionPublic.LJIILIIL().LIZ().LLILLJJLI(NLESurfaceFlag.PREVIEW_DEFAULT);
        if (surfaceView != null) {
            nLEMediaSessionPublic.LJIILIIL().LIZ().LLILII(surfaceView, NLESurfaceFlag.PREVIEW_DEFAULT);
        }
    }

    @Override // X.C0S1H
    public final int LIZIZ(int i, int i2) throws IllegalAccessException {
        LLJJJ();
        return -1;
    }

    @Override // X.C0S1H
    public final int LJ(int i, float f) throws IllegalAccessException {
        LLJJJ();
        return -1;
    }

    @Override // X.C0S1H
    public final int LJJIIJ(int i, float f) throws IllegalAccessException {
        LLJJJ();
        return -1;
    }

    @Override // X.C0S1H
    public final int LJJLIIIIJ(int i, int i2) throws IllegalAccessException {
        LLJJJ();
        return -1;
    }

    @Override // X.C0S1H
    public final int LJLZ(int i, ByteBuffer byteBuffer) throws IllegalAccessException {
        LLJJJ();
        return -1;
    }

    @Override // X.C0S1H
    public final int LJIJ(String path, String params) throws IllegalAccessException {
        Intrinsics.checkNotNullParameter(path, "path");
        Intrinsics.checkNotNullParameter(params, "params");
        LLJJJ();
        return -1;
    }

    @Override // X.C0S1H
    public final int LJJJJ(int i, ROTATE_DEGREE rotate) throws IllegalAccessException {
        Intrinsics.checkNotNullParameter(rotate, "rotate");
        LLJJJ();
        return -1;
    }

    @Override // X.C0S1H
    public final int LJJLIIIJILLIZJL(int i, String json) throws IllegalAccessException {
        Intrinsics.checkNotNullParameter(json, "json");
        LLJJJ();
        return -1;
    }

    @Override // X.C0S1H
    public final int LJJZZIII(int i, ROTATE_DEGREE degree) throws IllegalAccessException {
        Intrinsics.checkNotNullParameter(degree, "degree");
        LLJJJ();
        return -1;
    }

    @Override // X.C0S1H
    public final int LLD(String path, String[] strArr) throws IllegalAccessException {
        Intrinsics.checkNotNullParameter(path, "path");
        LLJJJ();
        return -1;
    }

    @Override // X.C0S1H
    public final int LLF(int i, String fontPath) throws IllegalAccessException {
        Intrinsics.checkNotNullParameter(fontPath, "fontPath");
        LLJJJ();
        return -1;
    }

    @Override // X.C0S1H
    public final int LLII(String json, String initInfo) throws IllegalAccessException {
        Intrinsics.checkNotNullParameter(json, "json");
        Intrinsics.checkNotNullParameter(initInfo, "initInfo");
        LLJJJ();
        return -1;
    }

    @Override // X.C0S1H
    public final int LLIIZ(String file, int i) throws IllegalAccessException {
        Intrinsics.checkNotNullParameter(file, "file");
        LLJJJ();
        return -1;
    }

    @Override // X.C0S1H
    public final int LLJIJIL(int i, String srt) throws IllegalAccessException {
        Intrinsics.checkNotNullParameter(srt, "srt");
        LLJJJ();
        return -1;
    }

    @Override // X.C0S1H
    public final int updateTrackFilterParam(int i, VEBaseFilterParam param) throws IllegalAccessException {
        Intrinsics.checkNotNullParameter(param, "param");
        LLJJJ();
        return -1;
    }

    @Override // X.C0S1H
    public final int LJJJIL(String key, String value) {
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(value, "value");
        NLEMediaSessionPublic nLEMediaSessionPublic = this.LIZLLL;
        if (nLEMediaSessionPublic == null) {
            Intrinsics.throwUninitializedPropertyAccessException("nleSession");
            nLEMediaSessionPublic = null;
        }
        return ((C1114520f03) nLEMediaSessionPublic.LJI()).LJZI(key, value);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v2, types: [X.0f0R] */
    @Override // X.C0S1H
    public final int LJJLIL(int i, final InterfaceC1114780f0T interfaceC1114780f0T) {
        NLEMediaSessionPublic nLEMediaSessionPublic = this.LIZLLL;
        if (nLEMediaSessionPublic == null) {
            Intrinsics.throwUninitializedPropertyAccessException("nleSession");
            nLEMediaSessionPublic = null;
        }
        return ((NLERhythmPointRuntimeImplPublic) nLEMediaSessionPublic.LJIIJJI()).LJZI(i, new INLEListenerBeginVideoFrame() { // from class: X.0f0R
            @Override // com.bytedance.ies.nle.editor_jni.INLEListenerBeginVideoFrame
            public final void onProgress(float f) {
                InterfaceC1114780f0T interfaceC1114780f0T2 = interfaceC1114780f0T;
                if (interfaceC1114780f0T2 != null) {
                    interfaceC1114780f0T2.onProgress(f);
                }
            }
        });
    }

    @Override // X.C0S1H
    public final void LLILIL(int i, int i2) {
        NLEMediaSessionPublic nLEMediaSessionPublic = this.LIZLLL;
        if (nLEMediaSessionPublic == null) {
            Intrinsics.throwUninitializedPropertyAccessException("nleSession");
            nLEMediaSessionPublic = null;
        }
        ((C1114520f03) nLEMediaSessionPublic.LJI()).LLIFFJFJJ(i, i2);
    }

    public final boolean LLJJ(CopyOnWriteArrayList<?> copyOnWriteArrayList, Object obj) {
        Iterator<?> it = copyOnWriteArrayList.iterator();
        while (it.hasNext()) {
            if (it.next() == obj) {
                return true;
            }
        }
        return false;
    }

    @Override // X.C0S1H
    public final int[] checkComposerNodeExclusion(String str, String str2) {
        NLEMediaSessionPublic nLEMediaSessionPublic = this.LIZLLL;
        if (nLEMediaSessionPublic == null) {
            Intrinsics.throwUninitializedPropertyAccessException("nleSession");
            nLEMediaSessionPublic = null;
        }
        ArrayList arrayListLJZI = ((C1114570f08) nLEMediaSessionPublic.LJ()).LJZI(str, str2);
        if (arrayListLJZI == null) {
            return null;
        }
        return CollectionsKt___CollectionsKt.toIntArray(arrayListLJZI);
    }

    @Override // X.C0S1H
    public final VESize LJJJJLL(int i, int i2) {
        NLEMediaSessionPublic nLEMediaSessionPublic = this.LIZLLL;
        if (nLEMediaSessionPublic == null) {
            Intrinsics.throwUninitializedPropertyAccessException("nleSession");
            nLEMediaSessionPublic = null;
        }
        Pair<Integer, Integer> pairLL = ((C1114520f03) nLEMediaSessionPublic.LJI()).LL(i, i2);
        Integer first = pairLL.getFirst();
        Intrinsics.checkNotNullExpressionValue(first, "<get-first>(...)");
        int iIntValue = first.intValue();
        Integer second = pairLL.getSecond();
        Intrinsics.checkNotNullExpressionValue(second, "<get-second>(...)");
        return new VESize(iIntValue, second.intValue());
    }

    @Override // X.C0S1H
    public final int LJJJJZ(int i, VEEditor.SEEK_MODE flags) {
        Intrinsics.checkNotNullParameter(flags, "flags");
        QmiHandler.removeMessages2(LLJJI(), 100);
        LLJJI().sendEmptyMessage(100);
        this.LJIIJJI = i;
        NLESeekFlag nLESeekFlagLIZ = C731520Sfz.LIZ(flags);
        NLEMediaSessionPublic nLEMediaSessionPublic = this.LIZLLL;
        if (nLEMediaSessionPublic == null) {
            Intrinsics.throwUninitializedPropertyAccessException("nleSession");
            nLEMediaSessionPublic = null;
        }
        return ((NLEPlayerPublic) nLEMediaSessionPublic.LJIIIIZZ()).M0(i * 1000, nLESeekFlagLIZ);
    }

    @Override // X.C0S1H
    public final int LJJJZ(int i, int i2) {
        NLETrack nLETrack;
        NLETrackSlot nLETrackSlotLJJLIIIJL;
        NLESegment nLESegmentLJJLIIIJILLIZJL;
        NLESegmentVideo nLESegmentVideoDynamicCast;
        C712520RqR editor = this.LIZJ;
        NLEMediaSessionPublic session = this.LIZLLL;
        if (session == null) {
            Intrinsics.throwUninitializedPropertyAccessException("nleSession");
            session = null;
        }
        VEEditor.SET_RANGE_MODE mode = VEEditor.SET_RANGE_MODE.EDITOR_TIMERANGE_FLAG_BEFORE_SPEED;
        Intrinsics.checkNotNullParameter(editor, "editor");
        Intrinsics.checkNotNullParameter(session, "session");
        Intrinsics.checkNotNullParameter(mode, "mode");
        ArrayList<NLETrack> arrayListLJJLIIIJL = editor.LJIIIZ().LJJLIIIJL();
        if (arrayListLJJLIIIJL != null && (nLETrack = arrayListLJJLIIIJL.get(0)) != null && (nLETrackSlotLJJLIIIJL = nLETrack.LJJLIIIJL(0)) != null && (nLESegmentLJJLIIIJILLIZJL = nLETrackSlotLJJLIIIJL.LJJLIIIJILLIZJL()) != null && (nLESegmentVideoDynamicCast = NLESegmentVideo.dynamicCast((NLENode) nLESegmentLJJLIIIJILLIZJL)) != null) {
            nLESegmentVideoDynamicCast.setTimeClipStart(i * 1000);
            nLESegmentVideoDynamicCast.setTimeClipEnd(i2 * 1000);
            editor.LIZJ();
            return 0;
        }
        return -1;
    }

    @Override // X.C0S1H
    public final void LLILLL(int i, int i2) {
        boolean z;
        float f = i / i2;
        float fLJJJJLI = LJIIIZ().LJJJJLI();
        boolean z2 = false;
        if (f == fLJJJJLI) {
            z = true;
        } else {
            z = false;
        }
        boolean z3 = !z;
        NLEModel nLEModelLJIIIZ = LJIIIZ();
        Intrinsics.checkNotNullExpressionValue(nLEModelLJIIIZ, "getModel(...)");
        Integer numLIZLLL = C712030Rpe.LIZLLL(nLEModelLJIIIZ);
        if (numLIZLLL == null || numLIZLLL.intValue() != i) {
            z2 = true;
        }
        if (z3) {
            LJIIIZ().LJJLIIJ(f);
            InterfaceC715140Ruf interfaceC715140Ruf = this.LIZIZ;
            if (interfaceC715140Ruf != null) {
                interfaceC715140Ruf.LIZ(this, f, fLJJJJLI);
            }
        }
        if (z2) {
            NLEModel nLEModelLJIIIZ2 = LJIIIZ();
            Intrinsics.checkNotNullExpressionValue(nLEModelLJIIIZ2, "getModel(...)");
            nLEModelLJIIIZ2.setExtra("Canvas_Width", String.valueOf(i));
        }
        if (z3 || z2) {
            LIZJ();
        }
    }

    @Override // X.C0S1H
    public final boolean LJJLIIJ(String str, VEVideoEncodeSettings settings) throws Exception {
        String absolutePath;
        Intrinsics.checkNotNullParameter(settings, "settings");
        InterfaceC699930RQu interfaceC699930RQuLJFF = CukaieManifest.LJFF();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ASNLEEditor compile：outFilePath: ");
        sb.append(str);
        sb.append(", outWav: ");
        NLEMediaSessionPublic nLEMediaSessionPublic = null;
        sb.append((String) null);
        sb.append(", settings: ");
        sb.append(settings);
        sb.append(", enableUploadingWhileCompile: ");
        sb.append(this.LJI);
        interfaceC699930RQuLJFF.e(StringBuilderCache.release(sb));
        if (str != null && !Intrinsics.areEqual(StringsKt__StringsKt.trim((CharSequence) str).toString(), "")) {
            if (CukaieManifest.LIZJ()) {
                NLEMediaSessionPublic nLEMediaSessionPublic2 = this.LIZLLL;
                if (nLEMediaSessionPublic2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("nleSession");
                    nLEMediaSessionPublic2 = null;
                }
                INLEExporter iNLEExporterLJIIJ = nLEMediaSessionPublic2.LJIIJ();
                StringBuilder sb2 = StringBuilderCache.get();
                File fileCom_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getExternalFilesDir = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getExternalFilesDir(CukaieManifest.LIZ(), null);
                if (fileCom_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getExternalFilesDir != null) {
                    absolutePath = fileCom_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getExternalFilesDir.getAbsolutePath();
                } else {
                    absolutePath = null;
                }
                sb2.append(absolutePath);
                sb2.append("/nle_compile_dump");
                ((C1114420ezt) iNLEExporterLJIIJ).LLFFF(StringBuilderCache.release(sb2));
            }
            NLEVideoEncodeSettings nLEVideoEncodeSettingsLJFF = C1IBC.LJFF(settings);
            nLEVideoEncodeSettingsLJFF.LJJLIIIJILLIZJL(this.LJI);
            NLEMediaSessionPublic nLEMediaSessionPublic3 = this.LIZLLL;
            if (nLEMediaSessionPublic3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("nleSession");
            } else {
                nLEMediaSessionPublic = nLEMediaSessionPublic3;
            }
            return ((C1114420ezt) nLEMediaSessionPublic.LJIIJ()).LJZI(str, nLEVideoEncodeSettingsLJFF);
        }
        throw new Exception("outFilePath is invalid");
    }

    /* JADX WARN: Removed duplicated region for block: B:36:0x00f2  */
    @Override // X.C0S1H
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final int LJJIIZI(int r13, int r14) {
        /*
            Method dump skipped, instructions count: 265
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1114490f00.LJJIIZI(int, int):int");
    }

    @Override // X.C0S1H
    public final int LJZ(VERecordData vERecordData, boolean z) {
        NLEResType nLEResType;
        boolean z2;
        C712520RqR nleEditor = this.LIZJ;
        Intrinsics.checkNotNullParameter(nleEditor, "nleEditor");
        if (vERecordData == null) {
            return -1;
        }
        int size = vERecordData.getSegmentData().size();
        String[] strArr = new String[size];
        String[] strArr2 = new String[size];
        int[] iArr = new int[size];
        int[] iArr2 = new int[size];
        int[] iArr3 = new int[size];
        int[] iArr4 = new int[size];
        float[] fArr = new float[size];
        float[] fArr2 = new float[size];
        ROTATE_DEGREE[] rotate_degreeArr = new ROTATE_DEGREE[size];
        int i = 0;
        for (VERecordData.VERecordSegmentData vERecordSegmentData : vERecordData.getSegmentData()) {
            if (vERecordSegmentData.mEnable) {
                strArr[i] = vERecordSegmentData.mVideo;
                strArr2[i] = vERecordSegmentData.mAudio;
                long j = 1000;
                iArr[i] = (int) (vERecordSegmentData.getCutTrimIn() / j);
                iArr2[i] = (int) (vERecordSegmentData.getCutTrimOut() / j);
                float f = vERecordSegmentData.mSpeed;
                if (f == 0.0f) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                float f2 = 1.0f;
                if (z2) {
                    f = 1.0f;
                }
                fArr[i] = f;
                float f3 = vERecordSegmentData.mVideoSpeed;
                if (f3 != 0.0f) {
                    f2 = f3;
                }
                fArr2[i] = f2;
                rotate_degreeArr[i] = vERecordSegmentData.mRotate;
                float f4 = iArr[i];
                float f5 = fArr[i];
                iArr3[i] = (int) (f4 * f5);
                iArr4[i] = (int) (iArr2[i] * f5);
                i++;
            }
        }
        if (i == 0) {
            return -100;
        }
        Object[] objArrCopyOf = Arrays.copyOf(strArr, i);
        Intrinsics.checkNotNullExpressionValue(objArrCopyOf, "copyOf(...)");
        String[] strArr3 = (String[]) objArrCopyOf;
        String[] strArr4 = (String[]) Arrays.copyOf(strArr2, i);
        Intrinsics.checkNotNullExpressionValue(Arrays.copyOf(iArr, i), "copyOf(...)");
        Intrinsics.checkNotNullExpressionValue(Arrays.copyOf(iArr2, i), "copyOf(...)");
        int[] iArrCopyOf = Arrays.copyOf(iArr3, i);
        int[] iArrCopyOf2 = Arrays.copyOf(iArr4, i);
        float[] fArrCopyOf = Arrays.copyOf(fArr, i);
        float[] fArrCopyOf2 = Arrays.copyOf(fArr2, i);
        Intrinsics.checkNotNullExpressionValue(fArrCopyOf2, "copyOf(...)");
        Object[] objArrCopyOf2 = Arrays.copyOf(rotate_degreeArr, i);
        Intrinsics.checkNotNullExpressionValue(objArrCopyOf2, "copyOf(...)");
        if (vERecordData.isUseMusic()) {
            strArr4 = null;
            iArrCopyOf = null;
            iArrCopyOf2 = null;
            fArrCopyOf = null;
        }
        NLETrack nLETrack = new NLETrack();
        C1146840fqB.LJ(nLETrack);
        nLETrack.LJLIL(true);
        int length = strArr3.length;
        int i2 = 0;
        int i3 = 0;
        while (i2 < length) {
            String str = strArr3[i2];
            int i4 = i3 + 1;
            NLETrackSlot nLETrackSlot = new NLETrackSlot();
            NLESegmentVideo nLESegmentVideo = new NLESegmentVideo();
            NLEResourceAV nLEResourceAV = new NLEResourceAV();
            nLEResourceAV.LJIILJJIL(str);
            nLESegmentVideo.setTimeClipStart(r14[i3] * 1000);
            nLESegmentVideo.setTimeClipEnd(r11[i3] * 1000);
            if (FileUtils.LJIILJJIL(str)) {
                nLEResType = NLEResType.IMAGE;
            } else {
                nLEResType = NLEResType.VIDEO;
            }
            nLEResourceAV.LJIJ(nLEResType);
            nLESegmentVideo.setAVFile(nLEResourceAV);
            nLESegmentVideo.setSpeed(fArrCopyOf2[i3]);
            nLETrackSlot.LJLIIL(nLESegmentVideo);
            ROTATE_DEGREE rotate_degree = ((ROTATE_DEGREE[]) objArrCopyOf2)[i3];
            if (rotate_degree != null) {
                nLETrackSlot.LJJIJIL(C1IBC.LIZJ(rotate_degree));
            }
            nLETrack.LJJJJ(nLETrackSlot);
            i2++;
            i3 = i4;
        }
        nleEditor.LJIIIZ().LJJJI(nLETrack);
        if (strArr4 != null && iArrCopyOf != null && iArrCopyOf2 != null && fArrCopyOf != null) {
            Intrinsics.checkNotNull(strArr4);
            int length2 = strArr4.length;
            int i5 = 0;
            int i6 = 0;
            while (i5 < length2) {
                String str2 = strArr4[i5];
                NLETrack nLETrack2 = new NLETrack();
                NLETrackSlot nLETrackSlot2 = new NLETrackSlot();
                NLESegmentAudio nLESegmentAudio = new NLESegmentAudio();
                NLEResourceAV nLEResourceAV2 = new NLEResourceAV();
                nLEResourceAV2.LJIILJJIL(str2);
                Intrinsics.checkNotNull(iArrCopyOf);
                nLESegmentAudio.setTimeClipStart(iArrCopyOf[i6] * 1000);
                Intrinsics.checkNotNull(iArrCopyOf2);
                nLESegmentAudio.setTimeClipEnd(iArrCopyOf2[i6] * 1000);
                nLESegmentAudio.setAVFile(nLEResourceAV2);
                Intrinsics.checkNotNull(fArrCopyOf);
                nLESegmentAudio.setSpeed(fArrCopyOf[i6]);
                nLETrackSlot2.LJLIIL(nLESegmentAudio);
                C1146840fqB.LJ(nLETrack2);
                nLETrack2.LJJJJ(nLETrackSlot2);
                nleEditor.LJIIIZ().LJJJI(nLETrack2);
                i5++;
                i6++;
            }
        }
        nleEditor.LIZJ();
        return 0;
    }

    /* JADX WARN: Removed duplicated region for block: B:157:0x03bc  */
    /* JADX WARN: Removed duplicated region for block: B:168:0x03ea  */
    /* JADX WARN: Removed duplicated region for block: B:171:0x03f4  */
    /* JADX WARN: Removed duplicated region for block: B:174:0x0409  */
    @Override // X.C0S1H
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final int LJZI(boolean[] r23, X.C1114550f06 r24) {
        /*
            Method dump skipped, instructions count: 1321
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1114490f00.LJZI(boolean[], X.0f06):int");
    }

    @Override // X.C0S1H
    public final int LJIL(int i, float f, float f2) throws IllegalAccessException {
        LLJJJ();
        return -1;
    }

    @Override // X.C0S1H
    public final int LJJIJ(int i, int i2, int i3) throws IllegalAccessException {
        LLJJJ();
        return -1;
    }

    @Override // X.C0S1H
    public final int LJJIJIIJIL(int i, String str, String str2) throws IllegalAccessException {
        LLJJJ();
        return -1;
    }

    @Override // X.C0S1H
    public final LoudnessDetectResult[] LJJIJLIJ(String[] strArr, int[] iArr, int[] iArr2) {
        return VEEditor.detectAudioLoudness(strArr, iArr, iArr2);
    }

    @Override // X.C0S1H
    public final int updateTrackFilterTime(int i, int i2, int i3) throws IllegalAccessException {
        LLJJJ();
        return -1;
    }

    @Override // X.C0S1H
    public final int LJJIJIL(String audioFilePath, int i, VEAlgorithmPath veAlgorithmPath) throws IllegalAccessException {
        Intrinsics.checkNotNullParameter(audioFilePath, "audioFilePath");
        Intrinsics.checkNotNullParameter(veAlgorithmPath, "veAlgorithmPath");
        LLJJJ();
        return -1;
    }

    @Override // X.C0S1H
    public final int LJLLI(int i, int[] clipIndexes, VEClipTimelineParam[] clipTimelineParams) throws IllegalAccessException {
        Intrinsics.checkNotNullParameter(clipIndexes, "clipIndexes");
        Intrinsics.checkNotNullParameter(clipTimelineParams, "clipTimelineParams");
        LLJJJ();
        return -1;
    }

    @Override // X.C0S1H
    public final int LLILZ(VEBaseFilterParam param, int i, int i2) throws IllegalAccessException {
        Intrinsics.checkNotNullParameter(param, "param");
        LLJJJ();
        return -1;
    }

    public static void LLJJIJIL(Bitmap.CompressFormat compressFormat, Bitmap bitmap, File file) throws Throwable {
        BufferedOutputStream bufferedOutputStream;
        BufferedOutputStream bufferedOutputStream2 = null;
        try {
            try {
                if (bitmap.isRecycled()) {
                    return;
                }
                bufferedOutputStream = new BufferedOutputStream(new FileOutputStream(file));
                try {
                    Intrinsics.checkNotNull(compressFormat);
                    bitmap.compress(compressFormat, 100, bufferedOutputStream);
                    bufferedOutputStream.flush();
                    LLJJIJIIJIL(bufferedOutputStream);
                } catch (Exception e) {
                    e = e;
                    bufferedOutputStream2 = bufferedOutputStream;
                    CatcherTrace.reportThrowable(e, "c.s.a.u.as.ed.asn", "saimbit", "java/lang/Exception", ProfileManager.VERSION);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                    LLJJIJIIJIL(bufferedOutputStream2);
                } catch (Throwable th) {
                    th = th;
                    LLJJIJIIJIL(bufferedOutputStream);
                    throw th;
                }
            } catch (Throwable th2) {
                th = th2;
                bufferedOutputStream = bufferedOutputStream2;
            }
        } catch (Exception e2) {
            e = e2;
        }
    }

    @Override // X.C0S1H
    public final int LJJJ(VETimelineParams sceneTime, int i, int i2) {
        Intrinsics.checkNotNullParameter(sceneTime, "sceneTime");
        C712520RqR nleEditor = this.LIZJ;
        NLEMediaSessionPublic nleSession = this.LIZLLL;
        if (nleSession == null) {
            Intrinsics.throwUninitializedPropertyAccessException("nleSession");
            nleSession = null;
        }
        Intrinsics.checkNotNullParameter(nleEditor, "nleEditor");
        Intrinsics.checkNotNullParameter(nleSession, "nleSession");
        int iLIZ = C717320RyB.LIZ(nleEditor, sceneTime);
        ((NLEPlayerPublic) nleSession.LJIIIIZZ()).LLFZ(i * 1000, i2 * 1000, NLESetRangeMode.EDITOR_TIMERANGE_FLAG_AFTER_SPEED);
        return iLIZ;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v3, types: [X.0f0G] */
    @Override // X.C0S1H
    public final int LJJJJIZL(int i, int i2, final C1AQA listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.LJIIJJI = i;
        NLEMediaSessionPublic nLEMediaSessionPublic = this.LIZLLL;
        if (nLEMediaSessionPublic == null) {
            Intrinsics.throwUninitializedPropertyAccessException("nleSession");
            nLEMediaSessionPublic = null;
        }
        return ((NLEPlayerPublic) nLEMediaSessionPublic.LJIIIIZZ()).LLFFF(i * 1000, i2, new INLEListenerGetImage() { // from class: X.0f0G
            @Override // com.bytedance.ies.nle.editor_jni.INLEListenerGetImage
            public final int LIZ(byte[] bArr, int i3, int i4, int i5, float f) {
                return listener.LIZ(bArr, i3, i4, i5, f);
            }
        });
    }

    @Override // X.C0S1H
    public final int LJJZ(float f, float f2, VEGestureType gestureType) {
        Intrinsics.checkNotNullParameter(gestureType, "gestureType");
        NLEMediaSessionPublic nLEMediaSessionPublic = this.LIZLLL;
        if (nLEMediaSessionPublic == null) {
            Intrinsics.throwUninitializedPropertyAccessException("nleSession");
            nLEMediaSessionPublic = null;
        }
        return ((C1114530f04) nLEMediaSessionPublic.LJIIL()).LLFFF(f, f2, NLEGestureType.valueOf(gestureType.name()));
    }

    @Override // X.C0S1H
    public final int LLIZLLLIL(int i, VEEditor.SEEK_MODE flags, final InterfaceC730860Sev interfaceC730860Sev) {
        Intrinsics.checkNotNullParameter(flags, "flags");
        this.LJIIJJI = i;
        NLEMediaSessionPublic nleSession = this.LIZLLL;
        if (nleSession == null) {
            Intrinsics.throwUninitializedPropertyAccessException("nleSession");
            nleSession = null;
        }
        Intrinsics.checkNotNullParameter(nleSession, "nleSession");
        return ((NLEPlayerPublic) nleSession.LJIIIIZZ()).R0(i * 1000, C731520Sfz.LIZ(flags), new INLEListenerSeek() { // from class: X.0f0V
            @Override // com.bytedance.ies.nle.editor_jni.INLEListenerSeek
            public final void LIZ(int i2) {
                InterfaceC730860Sev interfaceC730860Sev2 = interfaceC730860Sev;
                if (interfaceC730860Sev2 != null) {
                    interfaceC730860Sev2.LIZ(i2);
                }
            }
        });
    }

    @Override // X.C0S1H
    public final int LLJ(float f, float f2, VEGestureType gestureType) {
        Intrinsics.checkNotNullParameter(gestureType, "gestureType");
        NLEMediaSessionPublic nLEMediaSessionPublic = this.LIZLLL;
        if (nLEMediaSessionPublic == null) {
            Intrinsics.throwUninitializedPropertyAccessException("nleSession");
            nLEMediaSessionPublic = null;
        }
        return ((C1114530f04) nLEMediaSessionPublic.LJIIL()).LLFII(f, f2, NLEGestureType.valueOf(gestureType.name()));
    }

    /* JADX WARN: Removed duplicated region for block: B:28:0x00e2  */
    @Override // X.C0S1H
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final int LJLIIL(int r13, java.util.ArrayList r14, java.util.ArrayList r15) {
        /*
            Method dump skipped, instructions count: 240
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1114490f00.LJLIIL(int, java.util.ArrayList, java.util.ArrayList):int");
    }

    @Override // X.C0S1H
    public final int LLIIJI(String path, float f, float f2) {
        Intrinsics.checkNotNullParameter(path, "path");
        float width = 1 / f2;
        float fLJJJJLI = LJIIIZ().LJJJJLI();
        if (Math.abs(width - fLJJJJLI) > 0.01d) {
            Bitmap bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_decodeFile = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_decodeFile(path);
            int width2 = (int) (bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_decodeFile.getWidth() / fLJJJJLI);
            if (bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_decodeFile.getWidth() > 0 && bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_decodeFile.getHeight() > 0 && bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_decodeFile.getHeight() > width2) {
                try {
                    Bitmap bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_decodeFile, 0, (bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_decodeFile.getHeight() - width2) / 2, bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_decodeFile.getWidth(), width2);
                    Intrinsics.checkNotNullExpressionValue(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap, "createBitmap(...)");
                    LLJJIJIL(Bitmap.CompressFormat.PNG, bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap, new File(path));
                    width = bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap.getWidth() / bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap.getHeight();
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.s.a.u.as.ed.asn", "aimstiwrat1", "java/lang/Throwable", ProfileManager.VERSION);
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("addImageStickerWithRatio()-> croppedBitmap generation error:");
                    sb.append(th);
                    StringBuilderCache.release(sb);
                }
            }
        }
        float f3 = (fLJJJJLI * f) / width;
        C712520RqR nleEditor = this.LIZJ;
        float f4 = 2;
        float f5 = (((f / f4) + 0.0f) - 0.5f) * f4;
        float fLIZ = C713790RsU.LIZ(0.0f + (f3 / f4));
        Intrinsics.checkNotNullParameter(nleEditor, "nleEditor");
        NLETrackSlot nLETrackSlot = new NLETrackSlot();
        nLETrackSlot.LJJIL(f5);
        nLETrackSlot.LJJIZ(fLIZ);
        nLETrackSlot.LJJIJIIJIL(f);
        nLETrackSlot.LJJIJIIJI(f3);
        NLESegmentImageSticker nLESegmentImageSticker = new NLESegmentImageSticker();
        NLEResourceNode nLEResourceNode = new NLEResourceNode();
        nLEResourceNode.LJIILJJIL(path);
        nLEResourceNode.LJIJ(NLEResType.IMAGE_STICKER);
        nLESegmentImageSticker.LJIIJJI(nLEResourceNode);
        nLETrackSlot.LJLIIL(nLESegmentImageSticker);
        NLETrack nLETrack = new NLETrack();
        nLETrack.LJLIIL(NLETrackType.STICKER);
        nLETrack.LJJJJ(nLETrackSlot);
        nleEditor.LJIIIZ().LJJJI(nLETrack);
        nleEditor.LIZJ();
        return 0;
    }

    @Override // X.C0S1H
    public final int LJJLI(int i, boolean z, String inPath, int i2) throws IllegalAccessException {
        Intrinsics.checkNotNullParameter(inPath, "inPath");
        LLJJJ();
        return -1;
    }

    @Override // X.C0S1H
    public final int LJJLIIIJLLLLLLLZ(String file, int i, int i2, int i3) throws IllegalAccessException {
        Intrinsics.checkNotNullParameter(file, "file");
        LLJJJ();
        return -1;
    }

    @Override // X.C0S1H
    public final void LJJLIIIJL(int i, int i2, int i3, int i4) {
        NLEMediaSessionPublic nLEMediaSessionPublic = this.LIZLLL;
        if (nLEMediaSessionPublic == null) {
            Intrinsics.throwUninitializedPropertyAccessException("nleSession");
            nLEMediaSessionPublic = null;
        }
        ((C1114540f05) nLEMediaSessionPublic.LJFF()).LLFZ(i, i2, NLEResFillMode.swigToEnum(i3), NLEResizeAlgorithm.swigToEnum(i4));
    }

    @Override // X.C0S1H
    public final void LJLLJ(int i, int i2, int i3, int i4) {
        this.LJIIIZ.set(i, i2, i3, i4);
        NLEMediaSessionPublic nLEMediaSessionPublic = this.LIZLLL;
        if (nLEMediaSessionPublic == null) {
            Intrinsics.throwUninitializedPropertyAccessException("nleSession");
            nLEMediaSessionPublic = null;
        }
        ((C1114520f03) nLEMediaSessionPublic.LJI()).LLFII(i, i2, i3, i4);
    }

    @Override // X.C0S1H
    public final int LJLLL(float f, float f2, float f3, float f4) {
        NLEMediaSessionPublic nLEMediaSessionPublic = this.LIZLLL;
        if (nLEMediaSessionPublic == null) {
            Intrinsics.throwUninitializedPropertyAccessException("nleSession");
            nLEMediaSessionPublic = null;
        }
        return ((C1114530f04) nLEMediaSessionPublic.LJIIL()).LLFF(f, f2, f3, f4);
    }

    @Override // X.C0S1H
    public final boolean LJLLILLLL(String str, String str2, VEVideoEncodeSettings settings, final VEListener.VEEditorCompileListener vEEditorCompileListener) {
        String absolutePath;
        Intrinsics.checkNotNullParameter(settings, "settings");
        INLEListenerCompile iNLEListenerCompile = new INLEListenerCompile() { // from class: X.0vgQ
            @Override // com.bytedance.ies.nle.editor_jni.INLEListenerCompile
            public final void onCompileDone() {
                VEListener.VEEditorCompileListener vEEditorCompileListener2 = vEEditorCompileListener;
                if (vEEditorCompileListener2 != null) {
                    vEEditorCompileListener2.onCompileDone();
                }
            }

            @Override // com.bytedance.ies.nle.editor_jni.INLEListenerCompile
            public final void onCompileProgress(float f) {
                VEListener.VEEditorCompileListener vEEditorCompileListener2 = vEEditorCompileListener;
                if (vEEditorCompileListener2 != null) {
                    vEEditorCompileListener2.onCompileProgress(f);
                }
            }

            @Override // com.bytedance.ies.nle.editor_jni.INLEListenerCompile
            public final void onCompileError(int i, int i2, float f, String str3) {
                VEListener.VEEditorCompileListener vEEditorCompileListener2 = vEEditorCompileListener;
                if (vEEditorCompileListener2 != null) {
                    vEEditorCompileListener2.onCompileError(i, i2, f, str3);
                }
            }
        };
        NLEMediaSessionPublic nLEMediaSessionPublic = null;
        if (CukaieManifest.LIZJ()) {
            NLEMediaSessionPublic nLEMediaSessionPublic2 = this.LIZLLL;
            if (nLEMediaSessionPublic2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("nleSession");
                nLEMediaSessionPublic2 = null;
            }
            INLEExporter iNLEExporterLJIIJ = nLEMediaSessionPublic2.LJIIJ();
            StringBuilder sb = StringBuilderCache.get();
            File fileCom_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getExternalFilesDir = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getExternalFilesDir(CukaieManifest.LIZ(), null);
            if (fileCom_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getExternalFilesDir != null) {
                absolutePath = fileCom_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getExternalFilesDir.getAbsolutePath();
            } else {
                absolutePath = null;
            }
            sb.append(absolutePath);
            sb.append("/nle_compile_dump");
            ((C1114420ezt) iNLEExporterLJIIJ).LLFFF(StringBuilderCache.release(sb));
        }
        NLEVideoEncodeSettings nLEVideoEncodeSettingsLJFF = C1IBC.LJFF(settings);
        nLEVideoEncodeSettingsLJFF.LJJLIIIJILLIZJL(this.LJI);
        if (str2 != null && !Intrinsics.areEqual(StringsKt__StringsKt.trim((CharSequence) str2).toString(), "")) {
            NLEMediaSessionPublic nLEMediaSessionPublic3 = this.LIZLLL;
            if (nLEMediaSessionPublic3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("nleSession");
            } else {
                nLEMediaSessionPublic = nLEMediaSessionPublic3;
            }
            return ((C1114420ezt) nLEMediaSessionPublic.LJIIJ()).LJZL(str, str2, nLEVideoEncodeSettingsLJFF, iNLEListenerCompile);
        }
        NLEMediaSessionPublic nLEMediaSessionPublic4 = this.LIZLLL;
        if (nLEMediaSessionPublic4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("nleSession");
        } else {
            nLEMediaSessionPublic = nLEMediaSessionPublic4;
        }
        return ((C1114420ezt) nLEMediaSessionPublic.LJIIJ()).LJJLIIIJLJLI(str, nLEVideoEncodeSettingsLJFF, iNLEListenerCompile);
    }

    @Override // X.C0S1H
    public final int LLJILJILJ(int i, int i2, int i3, int i4, boolean z) throws IllegalAccessException {
        LLJJJ();
        return -1;
    }

    @Override // X.C0S1H
    public final int addImageSticker(String path, float f, float f2, float f3, float f4) throws IllegalAccessException {
        Intrinsics.checkNotNullParameter(path, "path");
        LLJJJ();
        return -1;
    }

    @Override // X.C0S1H
    public final void LJJIIZ(float f, float f2, float f3, int i, int i2) {
        NLEMediaSessionPublic nLEMediaSessionPublic = this.LIZLLL;
        if (nLEMediaSessionPublic == null) {
            Intrinsics.throwUninitializedPropertyAccessException("nleSession");
            nLEMediaSessionPublic = null;
        }
        ((C1114520f03) nLEMediaSessionPublic.LJI()).LJJIIZ(f, f2, f3, i, i2);
    }

    @Override // X.C0S1H
    public final int LJLJJL(int[] timeStamps, int i, int i2, VEEditor.GET_FRAMES_FLAGS flags, final InterfaceC730850Seu listener) {
        Intrinsics.checkNotNullParameter(timeStamps, "timeStamps");
        Intrinsics.checkNotNullParameter(flags, "flags");
        Intrinsics.checkNotNullParameter(listener, "listener");
        NLEMediaSessionPublic nLEMediaSessionPublic = this.LIZLLL;
        if (nLEMediaSessionPublic == null) {
            Intrinsics.throwUninitializedPropertyAccessException("nleSession");
            nLEMediaSessionPublic = null;
        }
        INLEMediaRuntime iNLEMediaRuntimeLJI = nLEMediaSessionPublic.LJI();
        ArrayList arrayList = new ArrayList(timeStamps.length);
        for (int i3 : timeStamps) {
            arrayList.add(Long.valueOf(i3 * 1000));
        }
        return ((C1114520f03) iNLEMediaRuntimeLJI).LJJLIIIJJIZ(new ArrayList<>(arrayList), i, i2, C1IBC.LIZIZ(flags), new INLEListenerGetImage() { // from class: X.0f0K
            @Override // com.bytedance.ies.nle.editor_jni.INLEListenerGetImage
            public final int LIZ(byte[] bArr, int i4, int i5, int i6, float f) {
                return listener.LIZ(bArr, i4, i5, i6, f);
            }
        });
    }

    @Override // X.C0S1H
    public final int[] LLILLJJLI(int[] seqIns, int[] seqOuts, String[] effectPaths, int[] stickerIds, int[] reqIds, String[] effectTags) throws IllegalAccessException {
        Intrinsics.checkNotNullParameter(seqIns, "seqIns");
        Intrinsics.checkNotNullParameter(seqOuts, "seqOuts");
        Intrinsics.checkNotNullParameter(effectPaths, "effectPaths");
        Intrinsics.checkNotNullParameter(stickerIds, "stickerIds");
        Intrinsics.checkNotNullParameter(reqIds, "reqIds");
        Intrinsics.checkNotNullParameter(effectTags, "effectTags");
        LLJJJ();
        return new int[1];
    }

    /* JADX WARN: Type inference failed for: r0v14, types: [X.0eXa] */
    /* JADX WARN: Type inference failed for: r0v16, types: [X.0eYR] */
    /* JADX WARN: Type inference failed for: r0v18, types: [X.0eYS] */
    /* JADX WARN: Type inference failed for: r3v0, types: [X.0RqR, com.bytedance.ies.nle.editor_jni.NLEEditor] */
    public C1114490f00(String workSpace, SurfaceView surfaceView, InterfaceC715140Ruf interfaceC715140Ruf, VEUserConfig vEUserConfig, boolean z, boolean z2) {
        VEUserConfig.VEUserConfigItem<?>[] configItems;
        NLEVEUserConfig nLEVEUserConfigLJII;
        Intrinsics.checkNotNullParameter(workSpace, "workSpace");
        C0SRF.LIZ(2);
        NLE nle = NLE.LIZ;
        NLE.LJ(new NLELoggerListener() { // from class: X.0f0A
            @Override // com.bytedance.ies.nle.editor_jni.NLELoggerListener
            public final void onLog(LogLevel logLevel, String str) {
                int i;
                if (logLevel == null) {
                    i = -1;
                } else {
                    i = C1097840eZ9.LIZ[logLevel.ordinal()];
                    if (i == 1) {
                        return;
                    }
                }
                if (i != 2) {
                    if (i != 3) {
                        if (i != 4) {
                            if (i == 5) {
                                InterfaceC699930RQu interfaceC699930RQuLJFF = CukaieManifest.LJFF();
                                StringBuilder sb = StringBuilderCache.get();
                                sb.append("NLE ");
                                sb.append(str);
                                interfaceC699930RQuLJFF.e(StringBuilderCache.release(sb));
                                return;
                            }
                            return;
                        }
                        InterfaceC699930RQu interfaceC699930RQuLJFF2 = CukaieManifest.LJFF();
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("NLE ");
                        sb2.append(str);
                        interfaceC699930RQuLJFF2.w(StringBuilderCache.release(sb2));
                        return;
                    }
                    InterfaceC699930RQu interfaceC699930RQuLJFF3 = CukaieManifest.LJFF();
                    StringBuilder sb3 = StringBuilderCache.get();
                    sb3.append("NLE ");
                    sb3.append(str);
                    interfaceC699930RQuLJFF3.i(StringBuilderCache.release(sb3));
                    return;
                }
                InterfaceC699930RQu interfaceC699930RQuLJFF4 = CukaieManifest.LJFF();
                StringBuilder sb4 = StringBuilderCache.get();
                sb4.append("NLE ");
                sb4.append(str);
                interfaceC699930RQuLJFF4.d(StringBuilderCache.release(sb4));
            }
        });
        NLE.LIZLLL(LogLevel.LEVEL_DEBUG);
        ?? r3 = new NLEEditor() { // from class: X.0RqR
            @Override // com.bytedance.ies.nle.editor_jni.NLEEditor
            public final boolean LIZJ() throws Throwable {
                Throwable th = this.LIZJ.LJ;
                if (th == null) {
                    return super.LIZJ();
                }
                throw th;
            }
        };
        this.LIZJ = r3;
        this.LJFF = new C715260Rur(new ALambdaS856S0100000_25(this, 118));
        this.LJII = LazyKt__LazyJVMKt.lazy(new ALambdaS848S0100000_17(this, 3));
        this.LJIIIZ = new Rect();
        this.LJIIJ = new ArrayList();
        this.LJIIJJI = -1;
        this.LJIIL = LazyKt__LazyJVMKt.lazy(new ALambdaS856S0100000_25(this, 119));
        this.LJIILIIL = new CopyOnWriteArrayList<>();
        this.LJIILJJIL = new INLEListenerFirstFrame() { // from class: X.0eXa
            @Override // com.bytedance.ies.nle.editor_jni.INLEListenerFirstFrame
            public final void LJIILLIIL() {
                this.a.getClass();
                Iterator<InterfaceC730870Sew> it = this.a.LJIILIIL.iterator();
                while (it.hasNext()) {
                    it.next().LJIILLIIL();
                }
            }
        };
        this.LJIILL = new CopyOnWriteArrayList<>();
        this.LJIILLIIL = new INLEListenerCommon() { // from class: X.0eYR
            @Override // com.bytedance.ies.nle.editor_jni.INLEListenerCommon
            public final void LLIIIL(int i, long j, float f, String str) {
                Iterator<VECommonCallback> it = this.a.LJIILL.iterator();
                while (it.hasNext()) {
                    it.next().onCallback(i, (int) j, f, str);
                }
            }
        };
        this.LJIIZILJ = new CopyOnWriteArrayList<>();
        this.LJIJ = new INLEListenerCommon() { // from class: X.0eYS
            @Override // com.bytedance.ies.nle.editor_jni.INLEListenerCommon
            public final void LLIIIL(int i, long j, float f, String str) {
                Iterator<VECommonCallback> it = this.a.LJIIZILJ.iterator();
                while (it.hasNext()) {
                    it.next().onCallback(i, (int) j, f, str);
                }
            }
        };
        this.LJIJI = new CopyOnWriteArrayList<>();
        this.LIZ = workSpace;
        this.LJIIIIZZ = surfaceView;
        this.LIZIZ = interfaceC715140Ruf;
        NLEMediaConfig nLEMediaConfig = new NLEMediaConfig();
        nLEMediaConfig.LJIIZILJ(workSpace);
        NLEMediaABConfig nLEMediaABConfigLJFF = nLEMediaConfig.LJFF();
        if (nLEMediaABConfigLJFF != null) {
            nLEMediaABConfigLJFF.LIZLLL();
        }
        NLEMediaABConfig nLEMediaABConfigLJFF2 = nLEMediaConfig.LJFF();
        if (nLEMediaABConfigLJFF2 != null) {
            nLEMediaABConfigLJFF2.LIZ(C714990RuQ.LJ);
        }
        nLEMediaConfig.LJIIIZ(C714990RuQ.LIZ);
        nLEMediaConfig.LJIILL();
        nLEMediaConfig.LJIIIIZZ(z);
        NLEVEGlobalConfig nLEVEGlobalConfigLJI = nLEMediaConfig.LJI();
        if (nLEVEGlobalConfigLJI != null) {
            nLEVEGlobalConfigLJI.LIZIZ();
        }
        nLEMediaConfig.LJIIJ(C714990RuQ.LIZLLL);
        if (C714990RuQ.LJFF) {
            nLEMediaConfig.LJIIJJI();
        }
        if (vEUserConfig != null && (configItems = vEUserConfig.getConfigItems()) != null) {
            for (VEUserConfig.VEUserConfigItem<?> vEUserConfigItem : configItems) {
                Object value = vEUserConfigItem.getValue();
                if (value instanceof Boolean) {
                    NLEVEUserConfig nLEVEUserConfigLJII2 = nLEMediaConfig.LJII();
                    if (nLEVEUserConfigLJII2 != null) {
                        nLEVEUserConfigLJII2.LIZIZ(vEUserConfigItem.id.value(), ((Boolean) value).booleanValue());
                    }
                } else if ((value instanceof Integer) && (nLEVEUserConfigLJII = nLEMediaConfig.LJII()) != null) {
                    nLEVEUserConfigLJII.LIZ(((Number) value).intValue(), vEUserConfigItem.id.value());
                }
            }
        }
        NLEMediaSessionPublic nLEMediaSessionPublicLIZ = C756850Tfk.LIZ(nLEMediaConfig, surfaceView, r3);
        this.LIZLLL = nLEMediaSessionPublicLIZ;
        ((C1114540f05) nLEMediaSessionPublicLIZ.LJFF()).LJLJLLL(z2);
        addConsumer(new NLEEditorListener() { // from class: X.0TpG
            @Override // com.bytedance.ies.nle.editor_jni.NLEEditorListener
            public final void onChanged() {
                try {
                    NLEMediaSessionPublic nLEMediaSessionPublic = this.LIZ.LIZLLL;
                    if (nLEMediaSessionPublic == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("nleSession");
                        nLEMediaSessionPublic = null;
                    }
                    nLEMediaSessionPublic.LJIIIZ(this.LIZ.LLJJIII());
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.s.a.u.as.ed.ASNLEEditor$4", "ocha1", "java/lang/Throwable", ProfileManager.VERSION);
                    NLELoggerListener nLELoggerListener = NLE.LIZIZ;
                    if (nLELoggerListener != null) {
                        nLELoggerListener.onLog(LogLevel.LEVEL_DEBUG, "NLEEditor callback: " + th);
                    }
                    this.LIZ.LJ = th;
                }
            }
        });
        NLEDropFrameParams nLEDropFrameParams = C714990RuQ.LIZIZ;
        if (nLEDropFrameParams.isSetParams()) {
            ((C1114540f05) nLEMediaSessionPublicLIZ.LJFF()).LJLLL(nLEDropFrameParams.getMaxDropCount(), nLEDropFrameParams.getDelayTime());
        }
    }
}
