package X;

import Y.AOSubscribeS32S1000000_9;
import android.content.Context;
import android.graphics.Bitmap;
import android.view.SurfaceView;
import android.view.ViewGroup;
import android.widget.ImageView;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.nle.editor_jni.INLEListenerCommon;
import com.bytedance.ies.nle.editor_jni.INLEListenerFirstFrame;
import com.bytedance.ies.nle.editor_jni.LogLevel;
import com.bytedance.ies.nle.editor_jni.NLEEditor;
import com.bytedance.ies.nle.editor_jni.NLEEditorListener;
import com.bytedance.ies.nle.editor_jni.NLELoggerListener;
import com.bytedance.ies.nle.editor_jni.NLEMediaConfig;
import com.bytedance.ies.nle.editor_jni.NLEModel;
import com.bytedance.ies.nle.editor_jni.NLEPlayerState;
import com.bytedance.ies.nle.editor_jni.NLEResType;
import com.bytedance.ies.nle.editor_jni.NLEResourceAV;
import com.bytedance.ies.nle.editor_jni.NLESegmentAudio;
import com.bytedance.ies.nle.editor_jni.NLESegmentVideo;
import com.bytedance.ies.nle.editor_jni.NLETrack;
import com.bytedance.ies.nle.editor_jni.NLETrackSlot;
import com.bytedance.ies.nle.mediapublic.NLEPlayerPublic;
import com.bytedance.ies.nle.mediapublic.nlesession.NLEMediaSessionPublic;
import com.bytedance.ies.nleeditor.NLE;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.services.camera.MomentShootInfo;
import com.ss.android.ugc.aweme.services.social.closefriends.IMomentEdit;
import com.ss.android.vesdk.VEUtils;
import io.reactivex.Observable;
import java.util.concurrent.TimeUnit;
import kotlin.Result;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.SafeContinuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsJvmKt;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugProbesKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0f0d, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1114880f0d implements IMomentEdit {
    public NLEMediaSessionPublic LIZ;
    public final NLEEditor LIZIZ;
    public C1114890f0e LIZJ;
    public Function1<? super Boolean, Unit> LIZLLL;

    public C1114880f0d() {
        int i = C1114820f0X.LIZ;
        NLEEditor nLEEditor = new NLEEditor();
        nLEEditor.LJIIIZ().LJJLIIJ(0.75f);
        nLEEditor.LJIIIZ().LJJLIIJ(0.75f);
        this.LIZIZ = nLEEditor;
    }

    @Override // com.ss.android.ugc.aweme.services.social.closefriends.IMomentEdit
    public final void destroy() {
        NLEMediaSessionPublic nLEMediaSessionPublic = this.LIZ;
        if (nLEMediaSessionPublic != null) {
            C1771850w6G.LJI("Moment_Edit", "destroy");
            ((NLEPlayerPublic) nLEMediaSessionPublic.LJIIIIZZ()).destroy();
        }
    }

    @Override // com.ss.android.ugc.aweme.services.social.closefriends.IMomentEdit
    public final void pause() {
        NLEMediaSessionPublic nLEMediaSessionPublic = this.LIZ;
        if (nLEMediaSessionPublic != null) {
            C1771850w6G.LJI("Moment_Edit", "pause");
            ((NLEPlayerPublic) nLEMediaSessionPublic.LJIIIIZZ()).pause();
        }
    }

    @Override // com.ss.android.ugc.aweme.services.social.closefriends.IMomentEdit
    public final void stop() {
        NLEMediaSessionPublic nLEMediaSessionPublic = this.LIZ;
        if (nLEMediaSessionPublic != null) {
            C1771850w6G.LJI("Moment_Edit", "stop");
            ((NLEPlayerPublic) nLEMediaSessionPublic.LJIIIIZZ()).stop();
            ((NLEPlayerPublic) nLEMediaSessionPublic.LJIIIIZZ()).LLILZ();
        }
    }

    @Override // com.ss.android.ugc.aweme.services.social.closefriends.IMomentEdit
    public final void replay() {
        NLEMediaSessionPublic nLEMediaSessionPublic = this.LIZ;
        if (nLEMediaSessionPublic != null && ((NLEPlayerPublic) nLEMediaSessionPublic.LJIIIIZZ()).state() == NLEPlayerState.PAUSED) {
            C1771850w6G.LJI("Moment_Edit", "replay");
            ((NLEPlayerPublic) nLEMediaSessionPublic.LJIIIIZZ()).play();
        }
    }

    @Override // com.ss.android.ugc.aweme.services.social.closefriends.IMomentEdit
    public final Observable<Bitmap> getVideoCoverBitmap(String videoFilePath) {
        Intrinsics.checkNotNullParameter(videoFilePath, "videoFilePath");
        Observable<Bitmap> observableCreate = Observable.create(new AOSubscribeS32S1000000_9(videoFilePath, 0));
        Intrinsics.checkNotNullExpressionValue(observableCreate, "create(...)");
        return observableCreate;
    }

    /* JADX WARN: Type inference failed for: r0v8, types: [X.0f0e] */
    @Override // com.ss.android.ugc.aweme.services.social.closefriends.IMomentEdit
    public final void init(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        C1771850w6G.LJI("Moment_Edit", "init");
        C1795780wir.LIZ().LJFF().initVESDK();
        NLE.LIZ.LIZIZ(false);
        LogLevel logLevel = LogLevel.LEVEL_DEBUG;
        NLE.LIZLLL(logLevel);
        NLE.LJ(new NLELoggerListener() { // from class: X.0f0g
            @Override // com.bytedance.ies.nle.editor_jni.NLELoggerListener
            public final void onLog(LogLevel logLevel2, String str) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("msg ");
                sb.append(str);
                C1771850w6G.LJI("Moment_Edit", StringBuilderCache.release(sb));
            }
        });
        int i = C1101150eeU.LIZ;
        Intrinsics.checkNotNullParameter(logLevel, "<set-?>");
        this.LIZJ = new NLEEditorListener() { // from class: X.0f0e
            @Override // com.bytedance.ies.nle.editor_jni.NLEEditorListener
            public final void onChanged() {
                Float fValueOf;
                try {
                    C1114880f0d c1114880f0d = this.LIZ;
                    NLEMediaSessionPublic nLEMediaSessionPublic = c1114880f0d.LIZ;
                    if (nLEMediaSessionPublic != null) {
                        nLEMediaSessionPublic.LJIIIZ(c1114880f0d.LIZIZ.LJIIIZ());
                        StringBuilder sb = new StringBuilder("onChanged:  ");
                        NLEModel nLEModelLJIIIZ = c1114880f0d.LIZIZ.LJIIIZ();
                        if (nLEModelLJIIIZ != null) {
                            fValueOf = Float.valueOf(nLEModelLJIIIZ.LJJJJLI());
                        } else {
                            fValueOf = null;
                        }
                        sb.append(fValueOf);
                        C1771850w6G.LJI("Moment_Edit", sb.toString());
                    }
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.b.all1.t.now.cam1.ed.NowEdit$init$1", "ocha1", "java/lang/Throwable", ProfileManager.VERSION);
                    C1771850w6G.LJI("Moment_Edit", "NLEEditorListener exception: " + th);
                }
            }
        };
    }

    @Override // com.ss.android.ugc.aweme.services.social.closefriends.IMomentEdit
    public final Object saveBrushToPng(String str, Continuation<? super Boolean> continuation) {
        SafeContinuation safeContinuation = new SafeContinuation(IntrinsicsKt__IntrinsicsJvmKt.intercepted(continuation));
        Boolean boolBoxBoolean = Boxing.boxBoolean(false);
        Result.m1866constructorimpl(boolBoxBoolean);
        safeContinuation.resumeWith(boolBoxBoolean);
        Object orThrow = safeContinuation.getOrThrow();
        if (orThrow == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            DebugProbesKt.probeCoroutineSuspended(continuation);
        }
        return orThrow;
    }

    @Override // com.ss.android.ugc.aweme.services.social.closefriends.IMomentEdit
    public final String saveToSystemAlbumFile(String str, String str2, boolean z) {
        return C1795780wir.LIZ().LIZJ().saveToSystemAlbumFile(str, str2, z);
    }

    @Override // com.ss.android.ugc.aweme.services.social.closefriends.IMomentEdit
    public final void play(MomentShootInfo shootInfo, SurfaceView surfaceView, ViewGroup surfaceParent, ImageView imageView, Function1<? super Boolean, Unit> function1) {
        float fIntValue;
        VEUtils.VEVideoFileInfo videoFileInfo;
        Integer numValueOf;
        Intrinsics.checkNotNullParameter(shootInfo, "shootInfo");
        Intrinsics.checkNotNullParameter(surfaceView, "surfaceView");
        Intrinsics.checkNotNullParameter(surfaceParent, "surfaceParent");
        VEUtils.VEAudioFileInfo audioFileInfo = null;
        if (this.LIZ == null) {
            C1771850w6G.LJI("Moment_Edit", "new NLEMediaSessionPublic");
            NLEMediaConfig nLEMediaConfig = new NLEMediaConfig();
            nLEMediaConfig.LJIIZILJ("moment");
            this.LIZ = C756850Tfk.LIZ(nLEMediaConfig, surfaceView, null);
        }
        this.LIZLLL = function1;
        final NLEMediaSessionPublic nLEMediaSessionPublic = this.LIZ;
        if (nLEMediaSessionPublic != null) {
            NLEEditor nLEEditor = this.LIZIZ;
            ((NLEPlayerPublic) nLEMediaSessionPublic.LJIIIIZZ()).P0(new INLEListenerCommon() { // from class: X.0eaB
                @Override // com.bytedance.ies.nle.editor_jni.INLEListenerCommon
                public final void LLIIIL(int i, long j, float f, String str) {
                    if (i == 4116) {
                        ((C1114540f05) nLEMediaSessionPublic.LJFF()).LJIIL(true);
                        ((NLEPlayerPublic) nLEMediaSessionPublic.LJIIIIZZ()).play();
                    }
                }
            });
            ((NLEPlayerPublic) nLEMediaSessionPublic.LJIIIIZZ()).X0(new INLEListenerFirstFrame() { // from class: X.0f0i
                @Override // com.bytedance.ies.nle.editor_jni.INLEListenerFirstFrame
                public final void LJIILLIIL() {
                    C1771850w6G.LJI("Moment_Edit", "first frame played");
                    Function1<? super Boolean, Unit> function12 = this.a.LIZLLL;
                    if (function12 != null) {
                        function12.invoke(Boolean.TRUE);
                    }
                }
            });
            nLEEditor.LJIIIZ().LJJLIIJ(1.0f);
            Integer canvasWidth = shootInfo.getCanvasWidth();
            float fIntValue2 = 1080.0f;
            if (canvasWidth != null) {
                fIntValue = canvasWidth.intValue();
            } else {
                fIntValue = 1080.0f;
            }
            Integer canvasHeight = shootInfo.getCanvasHeight();
            if (canvasHeight != null) {
                fIntValue2 = canvasHeight.intValue();
            }
            nLEEditor.LJIIIZ().LJJLIIJ(fIntValue / fIntValue2);
            nLEEditor.LJIIIZ().setExtra("Canvas_Width", String.valueOf(fIntValue));
            StringBuilder sb = StringBuilderCache.get();
            sb.append("play: ");
            sb.append(nLEEditor.LJIIIZ().LJJJJLI());
            sb.append(", surface width : ");
            sb.append(surfaceView.getWidth());
            sb.append(", surface height : ");
            sb.append(surfaceView.getHeight());
            C1771850w6G.LJI("Moment_Edit", StringBuilderCache.release(sb));
            C1114890f0e c1114890f0e = this.LIZJ;
            if (c1114890f0e != null) {
                nLEEditor.addConsumer(c1114890f0e);
            }
            String videoPath = shootInfo.getVideoPath();
            if (videoPath != null) {
                videoFileInfo = VEUtils.getVideoFileInfo(videoPath);
            } else {
                videoFileInfo = null;
            }
            NLETrackSlot nLETrackSlot = new NLETrackSlot();
            NLESegmentVideo nLESegmentVideo = new NLESegmentVideo();
            NLEResourceAV nLEResourceAV = new NLEResourceAV();
            nLEResourceAV.LJIJ(NLEResType.VIDEO);
            if (videoFileInfo != null) {
                nLEResourceAV.LJIIJJI(TimeUnit.MILLISECONDS.toMicros(videoFileInfo.duration));
                nLEResourceAV.LJIILIIL(videoFileInfo.height);
                nLEResourceAV.LJIJI(videoFileInfo.width);
                nLEResourceAV.LJIILJJIL(shootInfo.getVideoPath());
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("video height : ");
                sb2.append(videoFileInfo.height);
                sb2.append(" , width : ");
                sb2.append(videoFileInfo.width);
                sb2.append(", videoPath: ");
                sb2.append(nLEResourceAV.LJ());
                C1771850w6G.LJI("Moment_Edit", StringBuilderCache.release(sb2));
            }
            nLESegmentVideo.setAVFile(nLEResourceAV);
            nLESegmentVideo.setTimeClipStart(0L);
            if (videoFileInfo != null) {
                nLESegmentVideo.setTimeClipEnd(TimeUnit.MILLISECONDS.toMicros(videoFileInfo.duration));
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append("video duration :");
                sb3.append(videoFileInfo.duration);
                C1771850w6G.LJI("Moment_Edit", StringBuilderCache.release(sb3));
            }
            nLESegmentVideo.setKeepTone(true);
            nLETrackSlot.LJLIIL(nLESegmentVideo);
            nLETrackSlot.LJJIJLIJ(0L);
            NLETrack nLETrack = new NLETrack();
            nLETrack.LJLIL(true);
            nLETrack.LJJJJ(nLETrackSlot);
            nLEEditor.LJIIIZ().LJJJIL();
            nLEEditor.LJIIIZ().LJJJI(nLETrack);
            NLEModel nLEModelLJIIIZ = nLEEditor.LJIIIZ();
            if (videoFileInfo != null) {
                numValueOf = Integer.valueOf(videoFileInfo.width);
            } else {
                numValueOf = null;
            }
            nLEModelLJIIIZ.setExtra("Canvas_Width", String.valueOf(numValueOf));
            String audioPath = shootInfo.getAudioPath();
            if (audioPath != null) {
                audioFileInfo = VEUtils.getAudioFileInfo(audioPath);
            }
            NLETrackSlot nLETrackSlot2 = new NLETrackSlot();
            NLESegmentAudio nLESegmentAudio = new NLESegmentAudio();
            NLEResourceAV nLEResourceAV2 = new NLEResourceAV();
            nLEResourceAV2.LJIJ(NLEResType.AUDIO);
            if (audioFileInfo != null) {
                nLEResourceAV2.LJIIJJI(TimeUnit.MILLISECONDS.toMicros(audioFileInfo.duration));
                nLEResourceAV2.LJIILJJIL(shootInfo.getAudioPath());
                StringBuilder sb4 = StringBuilderCache.get();
                sb4.append("audioPath: ");
                sb4.append(nLEResourceAV2.LJ());
                C1771850w6G.LJI("Moment_Edit", StringBuilderCache.release(sb4));
            }
            nLESegmentAudio.setAVFile(nLEResourceAV2);
            nLESegmentAudio.setTimeClipStart(0L);
            if (audioFileInfo != null) {
                nLESegmentAudio.setTimeClipEnd(TimeUnit.MILLISECONDS.toMicros(audioFileInfo.duration));
                StringBuilder sb5 = StringBuilderCache.get();
                sb5.append("audio duration :");
                sb5.append(audioFileInfo.duration);
                C1771850w6G.LJI("Moment_Edit", StringBuilderCache.release(sb5));
            }
            nLESegmentAudio.setKeepTone(true);
            nLETrackSlot2.LJLIIL(nLESegmentAudio);
            nLETrackSlot2.LJJIJLIJ(0L);
            NLETrack nLETrack2 = new NLETrack();
            nLETrack2.LJLIL(false);
            nLETrack2.LJJJJ(nLETrackSlot2);
            nLEEditor.LJIIIZ().LJJJI(nLETrack2);
            nLEEditor.LIZJ();
            ((C1114520f03) nLEMediaSessionPublic.LJI()).LJJJLZIJ();
            ((NLEPlayerPublic) nLEMediaSessionPublic.LJIIIIZZ()).prepare();
        }
    }
}
