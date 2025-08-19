package X;

import android.app.Activity;
import android.graphics.BitmapFactory;
import bolts.Task;
import com.GlobalProxyLancet;
import com.bytedance.ies.nle.editor_jni.INLEExporter;
import com.bytedance.ies.nle.editor_jni.INLEListenerCompile;
import com.bytedance.ies.nle.editor_jni.INLEPlayer;
import com.bytedance.ies.nle.editor_jni.LogLevel;
import com.bytedance.ies.nle.editor_jni.NLECanvasType;
import com.bytedance.ies.nle.editor_jni.NLEEditor;
import com.bytedance.ies.nle.editor_jni.NLEEditorListener;
import com.bytedance.ies.nle.editor_jni.NLELoggerListener;
import com.bytedance.ies.nle.editor_jni.NLEMediaConfig;
import com.bytedance.ies.nle.editor_jni.NLEModel;
import com.bytedance.ies.nle.editor_jni.NLEResType;
import com.bytedance.ies.nle.editor_jni.NLEResourceAV;
import com.bytedance.ies.nle.editor_jni.NLEResourceNode;
import com.bytedance.ies.nle.editor_jni.NLESegmentTextSticker;
import com.bytedance.ies.nle.editor_jni.NLESegmentVideo;
import com.bytedance.ies.nle.editor_jni.NLEStyCanvas;
import com.bytedance.ies.nle.editor_jni.NLEStyText;
import com.bytedance.ies.nle.editor_jni.NLETrack;
import com.bytedance.ies.nle.editor_jni.NLETrackSlot;
import com.bytedance.ies.nle.editor_jni.NLEVideoEncodeSettings;
import com.bytedance.ies.nle.editor_jni.NLE_COMPILE_TYPE;
import com.bytedance.ies.nle.mediapublic.NLEPlayerPublic;
import com.bytedance.ies.nle.mediapublic.nlesession.NLEMediaSessionPublic;
import com.bytedance.ies.nleeditor.NLE;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.closefriends.service.MomentService;
import com.ss.android.ugc.aweme.im.camera.IMStartEditPageParam;
import com.ss.android.ugc.aweme.mediachoose.helper.MediaModel;
import com.ss.android.ugc.aweme.services.composer.flow.result.InfiniIMShareModel;
import com.ss.android.ugc.aweme.services.external.IIMService;
import com.ss.android.ugc.aweme.services.external.SynthesisPhotoCallBack;
import com.ss.android.ugc.aweme.services.external.SynthesisTextConfig;
import com.ss.android.ugc.aweme.shortvideo.util.UploadInfoHelper;
import com.ss.android.ugc.aweme.story.shootvideo.edit.IMEditUtils;
import com.ss.android.ugc.tools.utils.FileAdapterUtils;
import com.ss.android.vesdk.VEUtils;
import java.util.List;
import java.util.Map;
import java.util.concurrent.Callable;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0eZW, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1098070eZW implements IIMService {
    public static final C1098070eZW LIZ = new C1098070eZW();
    public static NLEEditor LIZIZ;
    public static NLEMediaSessionPublic LIZJ;
    public static boolean LIZLLL;

    @Override // com.ss.android.ugc.aweme.services.external.IIMService
    public final void preloadAvEnv() {
        C2317371Fga.LJ();
    }

    @Override // com.ss.android.ugc.aweme.services.external.IIMService
    public final void destory() {
        NLEModel nLEModelLJIIIZ;
        INLEExporter iNLEExporterLJIIJ;
        INLEPlayer iNLEPlayerLJIIIIZZ;
        NLEMediaSessionPublic nLEMediaSessionPublic = LIZJ;
        if (nLEMediaSessionPublic != null && (iNLEPlayerLJIIIIZZ = nLEMediaSessionPublic.LJIIIIZZ()) != null) {
            ((NLEPlayerPublic) iNLEPlayerLJIIIIZZ).destroy();
        }
        NLEMediaSessionPublic nLEMediaSessionPublic2 = LIZJ;
        if (nLEMediaSessionPublic2 != null && (iNLEExporterLJIIJ = nLEMediaSessionPublic2.LJIIJ()) != null) {
            ((C1114420ezt) iNLEExporterLJIIJ).LJLLJ();
        }
        NLEEditor nLEEditor = LIZIZ;
        if (nLEEditor != null && (nLEModelLJIIIZ = nLEEditor.LJIIIZ()) != null) {
            nLEModelLJIIIZ.LJJJIL();
        }
        LIZIZ = null;
        LIZJ = null;
    }

    @Override // com.ss.android.ugc.aweme.services.external.IIMService
    public final String getMediaPropList(String str) {
        if (FileAdapterUtils.LJIJ(str, true)) {
            return UploadInfoHelper.LJIIIZ(str);
        }
        return UploadInfoHelper.LJIIZILJ(str);
    }

    @Override // com.ss.android.ugc.aweme.services.external.IIMService
    public final void startMediaMessageEdit(Activity activity, InfiniIMShareModel imageList) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(imageList, "imageList");
        IMEditUtils.LJIIIIZZ(activity, imageList);
    }

    @Override // com.ss.android.ugc.aweme.services.external.IIMService
    public final void startMediaMessageEditForSolid(Activity activity, IMStartEditPageParam param) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(param, "param");
        IMEditUtils.LIZ.LJIIIZ(activity, param);
    }

    @Override // com.ss.android.ugc.aweme.services.external.IIMService
    public final String appendUrlParamForMomentMemory(String str, String str2, String shootWay) {
        Intrinsics.checkNotNullParameter(shootWay, "shootWay");
        return MomentService.INSTANCE.appendUrlParamForMomentMemory(str, str2, shootWay);
    }

    @Override // com.ss.android.ugc.aweme.services.external.IIMService
    public final void startEmojiEdit(Activity activity, boolean z, List<MediaModel> imageList, Map<String, String> map) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(imageList, "imageList");
        IMEditUtils.LJFF(activity, z, imageList, map);
    }

    @Override // com.ss.android.ugc.aweme.services.external.IIMService
    public final void synthesisGif(String gifPath, String outputPath, SynthesisTextConfig textConfig, final SynthesisPhotoCallBack callBack) {
        INLEExporter iNLEExporterLJIIJ;
        NLEModel nLEModelLJIIIZ;
        NLEModel nLEModelLJIIIZ2;
        NLEModel nLEModelLJIIIZ3;
        NLEModel nLEModelLJIIIZ4;
        INLEExporter iNLEExporterLJIIJ2;
        Intrinsics.checkNotNullParameter(gifPath, "gifPath");
        Intrinsics.checkNotNullParameter(outputPath, "outputPath");
        Intrinsics.checkNotNullParameter(textConfig, "textConfig");
        Intrinsics.checkNotNullParameter(callBack, "callBack");
        if (!LIZLLL) {
            NLE.LIZ.LIZIZ(false);
            C1766520vxf.LIZ.LIZ();
            NLE.LIZLLL(LogLevel.LEVEL_VERBOSE);
            NLE.LJ(new NLELoggerListener() { // from class: X.0eUy
                @Override // com.bytedance.ies.nle.editor_jni.NLELoggerListener
                public final void onLog(LogLevel logLevel, String str) {
                    if (logLevel != null) {
                        int[] iArr = C1097760eZ1.LIZ;
                        logLevel.ordinal();
                    }
                }
            });
            LIZLLL = true;
        }
        if (LIZIZ == null || LIZJ == null) {
            LIZIZ = new NLEEditor();
            NLEMediaConfig nLEMediaConfig = new NLEMediaConfig();
            nLEMediaConfig.LJI().LIZ();
            LIZJ = C756850Tfk.LIZ(nLEMediaConfig, null, null);
            NLEEditor nLEEditor = LIZIZ;
            if (nLEEditor != null) {
                nLEEditor.addConsumer(new NLEEditorListener() { // from class: X.0eY9
                    @Override // com.bytedance.ies.nle.editor_jni.NLEEditorListener
                    public final void onChanged() {
                        NLEModel nLEModelLJIIIZ5;
                        NLEMediaSessionPublic nLEMediaSessionPublic;
                        NLEEditor nLEEditor2 = C1098070eZW.LIZIZ;
                        if (nLEEditor2 != null && (nLEModelLJIIIZ5 = nLEEditor2.LJIIIZ()) != null) {
                            Intrinsics.checkNotNullExpressionValue(nLEModelLJIIIZ5.LJJLIIIJL(), "getTracks(...)");
                            if ((!r1.isEmpty()) && (nLEMediaSessionPublic = C1098070eZW.LIZJ) != null) {
                                nLEMediaSessionPublic.LJIIIZ(nLEModelLJIIIZ5);
                            }
                        }
                    }
                });
            }
        }
        if (!Intrinsics.areEqual("image/gif", VEUtils.getMimeType(gifPath))) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("file's mediaType is ");
            sb.append(VEUtils.getMimeType(gifPath));
            callBack.onFail(StringBuilderCache.release(sb));
            return;
        }
        NLEMediaSessionPublic nLEMediaSessionPublic = LIZJ;
        if (nLEMediaSessionPublic != null && (iNLEExporterLJIIJ2 = nLEMediaSessionPublic.LJIIJ()) != null) {
            ((C1114420ezt) iNLEExporterLJIIJ2).LJLLJ();
        }
        NLEEditor nLEEditor2 = LIZIZ;
        if (nLEEditor2 != null && (nLEModelLJIIIZ4 = nLEEditor2.LJIIIZ()) != null) {
            nLEModelLJIIIZ4.LJJJIL();
        }
        NLETrack nLETrack = new NLETrack();
        nLETrack.LJLIL(true);
        NLETrackSlot nLETrackSlot = new NLETrackSlot();
        NLESegmentVideo nLESegmentVideo = new NLESegmentVideo();
        NLEStyCanvas nLEStyCanvas = new NLEStyCanvas();
        nLEStyCanvas.LJIJJ(NLECanvasType.COLOR);
        nLEStyCanvas.LJIILLIIL(4294967295L);
        nLESegmentVideo.setCanvasStyle(nLEStyCanvas);
        new BitmapFactory.Options().inJustDecodeBounds = true;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_decodeFile(gifPath);
        NLEResourceAV nLEResourceAV = new NLEResourceAV();
        nLEResourceAV.LJIJ(NLEResType.VIDEO);
        nLEResourceAV.LJIIJJI(textConfig.getDuration());
        nLEResourceAV.LJIILJJIL(gifPath);
        nLESegmentVideo.setAVFile(nLEResourceAV);
        NLEEditor nLEEditor3 = LIZIZ;
        if (nLEEditor3 != null && (nLEModelLJIIIZ3 = nLEEditor3.LJIIIZ()) != null) {
            nLEModelLJIIIZ3.LJJLIIJ(1.0f);
        }
        nLETrackSlot.LJLIIL(nLESegmentVideo);
        nLETrack.LJJJJ(nLETrackSlot);
        NLEEditor nLEEditor4 = LIZIZ;
        if (nLEEditor4 != null && (nLEModelLJIIIZ2 = nLEEditor4.LJIIIZ()) != null) {
            nLEModelLJIIIZ2.LJJJI(nLETrack);
        }
        NLETrack nLETrack2 = new NLETrack();
        NLETrackSlot nLETrackSlot2 = new NLETrackSlot();
        nLETrackSlot2.LJJIJLIJ(0L);
        nLETrackSlot2.LJJII(textConfig.getDuration());
        NLESegmentTextSticker nLESegmentTextSticker = new NLESegmentTextSticker();
        nLESegmentTextSticker.LJIIL(textConfig.getText());
        NLEStyText nLEStyText = new NLEStyText();
        String fontFilePath = textConfig.getFontFilePath();
        if (fontFilePath != null) {
            NLEResourceNode nLEResourceNode = new NLEResourceNode();
            nLEResourceNode.LJIILJJIL(fontFilePath);
            nLEResourceNode.LJIJ(NLEResType.FONT);
            nLEStyText.LJJIZ(nLEResourceNode);
        }
        nLEStyText.LJJJI(textConfig.getOutlineEnable());
        nLEStyText.LJJJJ(textConfig.getOutlineSize());
        nLEStyText.LJJJIL(textConfig.getOutlineColor());
        nLEStyText.LJJJ((long) textConfig.getTextSize());
        nLEStyText.LJJJJI(textConfig.getTextColor());
        nLESegmentTextSticker.LJIILJJIL(nLEStyText);
        nLETrackSlot2.LJLIIL(nLESegmentTextSticker);
        nLETrackSlot2.LJJIZ(textConfig.getTransformY());
        nLETrackSlot2.LJJIL(textConfig.getTransformX());
        nLETrack2.LJJJJ(nLETrackSlot2);
        NLEEditor nLEEditor5 = LIZIZ;
        if (nLEEditor5 != null && (nLEModelLJIIIZ = nLEEditor5.LJIIIZ()) != null) {
            nLEModelLJIIIZ.LJJJI(nLETrack2);
        }
        NLEEditor nLEEditor6 = LIZIZ;
        if (nLEEditor6 != null) {
            nLEEditor6.LIZJ();
        }
        NLEVideoEncodeSettings nLEVideoEncodeSettings = new NLEVideoEncodeSettings();
        nLEVideoEncodeSettings.LJJLIIIJLLLLLLLZ(10);
        nLEVideoEncodeSettings.LJLJLJ(new Pair<>(Integer.valueOf(textConfig.getOutputWidth()), Integer.valueOf(textConfig.getOutputHeight())));
        nLEVideoEncodeSettings.LJLLI(2);
        nLEVideoEncodeSettings.LJJJJJL(NLE_COMPILE_TYPE.COMPILE_TYPE_GIF);
        NLEMediaSessionPublic nLEMediaSessionPublic2 = LIZJ;
        if (nLEMediaSessionPublic2 != null && (iNLEExporterLJIIJ = nLEMediaSessionPublic2.LJIIJ()) != null) {
            ((C1114420ezt) iNLEExporterLJIIJ).LJJLIIIJLJLI(outputPath, nLEVideoEncodeSettings, new INLEListenerCompile() { // from class: X.0eZX
                @Override // com.bytedance.ies.nle.editor_jni.INLEListenerCompile
                public final void onCompileProgress(float f) {
                }

                @Override // com.bytedance.ies.nle.editor_jni.INLEListenerCompile
                public final void onCompileDone() {
                    callBack.onSuccess();
                }

                @Override // com.bytedance.ies.nle.editor_jni.INLEListenerCompile
                public final void onCompileError(int i, int i2, float f, String str) {
                    callBack.onFail(str);
                }
            });
        }
    }

    @Override // com.ss.android.ugc.aweme.services.external.IIMService
    public final void decryptVideo(final String inputPath, final String outputPath, final String decryptKey, final Function0<Unit> onComplete, final Function1<? super String, Unit> onError) {
        Intrinsics.checkNotNullParameter(inputPath, "inputPath");
        Intrinsics.checkNotNullParameter(outputPath, "outputPath");
        Intrinsics.checkNotNullParameter(decryptKey, "decryptKey");
        Intrinsics.checkNotNullParameter(onComplete, "onComplete");
        Intrinsics.checkNotNullParameter(onError, "onError");
        Task.callInBackground(new Callable() { // from class: X.0G09
            @Override // java.util.concurrent.Callable
            public final Object call() {
                int iDecryptVideo = VEUtils.decryptVideo(inputPath, outputPath, decryptKey);
                if (iDecryptVideo == 0) {
                    onComplete.invoke();
                } else {
                    Function1<String, Unit> function1 = onError;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("decrypt error result = ");
                    sb.append(iDecryptVideo);
                    function1.invoke(StringBuilderCache.release(sb));
                }
                return Unit.INSTANCE;
            }
        });
    }
}
