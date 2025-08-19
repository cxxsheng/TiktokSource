package X;

import O.O;
import Y.AObjectS329S0200000_17;
import Y.AObjectS497S0100000_17;
import android.util.Pair;
import android.view.SurfaceView;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LifecycleRegistry;
import androidx.lifecycle.MutableLiveData;
import com.bytedance.common.utility.Lists;
import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.nle.editor_jni.NLEImageTemplateEffectUtil;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.draft.DraftMonitorLog;
import com.ss.android.ugc.aweme.editSticker.interact.ext.StickerItemModelExtKt;
import com.ss.android.ugc.aweme.editSticker.model.InfoStickerModel;
import com.ss.android.ugc.aweme.editSticker.model.StickerItemModel;
import com.ss.android.ugc.aweme.effect.EffectPointModel;
import com.ss.android.ugc.aweme.shortvideo.StoryBoomModel;
import com.ss.android.ugc.aweme.shortvideo.edit.VideoPublishEditModel;
import com.ss.android.ugc.aweme.shortvideo.edit.audioeffect.AudioEffectParam;
import com.ss.android.ugc.aweme.shortvideo.edit.model.EditPageModelExtension;
import com.ss.android.ugc.aweme.videoquality.processor.PublishStageAllSceneOutputSizeProcessor;
import com.ss.android.ugc.aweme.videoquality.processor2.EditStageAllSceneVideoSizeProcessor;
import dmt.av.video.VEPreviewParams;
import dmt.av.video.editorfactory.VEVideoEditor;
import java.io.File;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Ref;

/* renamed from: X.0S4w, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C719710S4w implements LifecycleOwner {
    public static int[] f;
    public static final List<Object> g = new ArrayList();
    public final LifecycleRegistry a = new LifecycleRegistry(this);
    public final List<String> b = new ArrayList();
    public final int c;
    public C752830TYg d;
    public C752770TYa e;

    public static int[] LIZ(int i, int i2, int i3) {
        double d = (i2 * 1.0d) / i;
        return i2 >= i ? new int[]{i3, (int) (i3 * d)} : new int[]{(int) (i3 / d), i3};
    }

    @Override // androidx.lifecycle.LifecycleOwner
    public final Lifecycle getLifecycle() {
        return this.a;
    }

    public static int[] LJII(VideoPublishEditModel videoPublishEditModel) {
        return new PublishStageAllSceneOutputSizeProcessor(new C719740S4z(videoPublishEditModel)).LIZ();
    }

    public C719710S4w(int i) {
        this.c = -1;
        this.a.markState(Lifecycle.State.STARTED);
        this.c = i;
    }

    public static boolean LIZIZ(InterfaceC744940T3x interfaceC744940T3x) {
        if (!interfaceC744940T3x.Om().isFastImport() || SettingsManager.getInstance().getBooleanValue("ve_fast_import_ignore_recode", false)) {
            return false;
        }
        return true;
    }

    public static int[] LJIIIIZZ(VideoPublishEditModel videoPublishEditModel) {
        int[] iArrLJII = LJII(videoPublishEditModel);
        if (iArrLJII[0] > 0 && iArrLJII[1] > 0) {
            return iArrLJII;
        }
        return new int[]{videoPublishEditModel.videoWidth(), videoPublishEditModel.videoHeight()};
    }

    public static void LJIIJ(String str) {
        C0GHI c0ghi = C0GHI.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("VECompiler");
        sb.append(str);
        C1G59.LJIILIIL(c0ghi, StringBuilderCache.release(sb));
    }

    public static VEPreviewParams LJFF(VideoPublishEditModel videoPublishEditModel) {
        StoryBoomModel storyBoomModel;
        VEPreviewParams vEPreviewParamsLJIIIZ = EditPageModelExtension.LJIIIZ(videoPublishEditModel, 3, -1);
        String[] strArr = vEPreviewParamsLJIIIZ.mVideoPaths;
        boolean z = false;
        if (strArr != null) {
            for (String str : strArr) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("[createFromVideoPublishEditModel]: segment.videoPath = ");
                sb.append(str);
                DraftMonitorLog.LIZIZ(StringBuilderCache.release(sb));
                C545560LLb c545560LLb = C545560LLb.LIZJ;
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("createFromVideoPublishEditModel: segment.videoPath = ");
                sb2.append(str);
                sb2.append(" size=");
                sb2.append(new File(str).length());
                c545560LLb.LJIIJ(StringBuilderCache.release(sb2));
            }
        }
        String[] strArr2 = vEPreviewParamsLJIIIZ.mAudioPaths;
        if (strArr2 != null) {
            for (String str2 : strArr2) {
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append("[createFromVideoPublishEditModel]: segment.audioPath = ");
                sb3.append(str2);
                DraftMonitorLog.LIZIZ(StringBuilderCache.release(sb3));
                C545560LLb c545560LLb2 = C545560LLb.LIZJ;
                StringBuilder sb4 = StringBuilderCache.get();
                sb4.append("createFromVideoPublishEditModel: segment.audioPath = ");
                sb4.append(str2);
                sb4.append(" size=");
                sb4.append(new File(str2).length());
                c545560LLb2.LJIIJ(StringBuilderCache.release(sb4));
            }
        }
        if (videoPublishEditModel.getEditContextModel().getShootMode() == 6 && (storyBoomModel = videoPublishEditModel.storyBoomModel) != null) {
            vEPreviewParamsLJIIIZ.mAudioPaths = null;
            vEPreviewParamsLJIIIZ.mFps = storyBoomModel.getFps();
            String[] videoList = storyBoomModel.getVideoList();
            vEPreviewParamsLJIIIZ.mVideoPaths = videoList;
            if (videoList != null) {
                for (String str3 : videoList) {
                    C545560LLb c545560LLb3 = C545560LLb.LIZJ;
                    StringBuilder sb5 = StringBuilderCache.get();
                    sb5.append("createFromVideoPublishEditModel: boomModel.videoPath = ");
                    sb5.append(str3);
                    sb5.append(" size=");
                    sb5.append(new File(str3).length());
                    c545560LLb3.LJIIJ(StringBuilderCache.release(sb5));
                }
            }
        }
        AudioEffectParam audioEffectParam = videoPublishEditModel.veAudioEffectParam;
        if (audioEffectParam != null) {
            vEPreviewParamsLJIIIZ.mVeAudioEffectParam = audioEffectParam;
        }
        if (videoPublishEditModel.getEditContextModel().getVideoType() == 9) {
            vEPreviewParamsLJIIIZ.mVTrimIn = new int[]{0};
            vEPreviewParamsLJIIIZ.mVTrimOut = new int[]{C3167014o.LIZ()};
        }
        if (videoPublishEditModel.isRealDraft() && videoPublishEditModel.getAdvanceEditorModel().isAdvancedEditDraft()) {
            z = true;
        }
        vEPreviewParamsLJIIIZ.setUseVEPublic(z);
        return vEPreviewParamsLJIIIZ;
    }

    /* JADX WARN: Removed duplicated region for block: B:61:0x0172  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static int LJIIIZ(X.InterfaceC744940T3x r17) {
        /*
            Method dump skipped, instructions count: 402
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C719710S4w.LJIIIZ(X.0T3x):int");
    }

    public static InfoStickerModel LJ(VideoPublishEditModel videoPublishEditModel, SurfaceView surfaceView) {
        InfoStickerModel infoStickerModel;
        if (surfaceView == null && (infoStickerModel = videoPublishEditModel.infoStickerModel) != null && Lists.notEmpty(infoStickerModel.stickers) && C719720S4x.LIZ(videoPublishEditModel)) {
            InfoStickerModel infoStickerModelM824clone = videoPublishEditModel.infoStickerModel.m824clone();
            for (StickerItemModel stickerItemModel : infoStickerModelM824clone.stickers) {
                if (!stickerItemModel.isImageStickerLayer && (videoPublishEditModel.notUseCanvasSize() || (!stickerItemModel.isLyric() && !StickerItemModelExtKt.LIZJ(stickerItemModel)))) {
                    float[] fArrLIZ = C719730S4y.LIZ(stickerItemModel.currentOffsetX, stickerItemModel.currentOffsetY, videoPublishEditModel.mVideoCanvasWidth, videoPublishEditModel.mVideoCanvasHeight, videoPublishEditModel.getTranscodingModel().getOutputWidth(), videoPublishEditModel.getTranscodingModel().getOutputHeight());
                    stickerItemModel.currentOffsetX = fArrLIZ[0];
                    stickerItemModel.currentOffsetY = fArrLIZ[1];
                }
            }
            return infoStickerModelM824clone;
        }
        return videoPublishEditModel.infoStickerModel;
    }

    public static int LJI(VideoPublishEditModel videoPublishEditModel, boolean z) {
        EditStageAllSceneVideoSizeProcessor editStageAllSceneVideoSizeProcessorLJJIIJZLJL = C2268221DjV.LIZ().LJIIZILJ().LJJIIJZLJL(videoPublishEditModel, z);
        if (editStageAllSceneVideoSizeProcessorLJJIIJZLJL.getCanvasVideoHeight() != 0 && editStageAllSceneVideoSizeProcessorLJJIIJZLJL.getCanvasVideoWidth() != 0) {
            float outputWidth = videoPublishEditModel.getTranscodingModel().getOutputWidth() / editStageAllSceneVideoSizeProcessorLJJIIJZLJL.getCanvasVideoWidth();
            float outputHeight = videoPublishEditModel.getTranscodingModel().getOutputHeight() / editStageAllSceneVideoSizeProcessorLJJIIJZLJL.getCanvasVideoHeight();
            if (outputWidth != 1.0f && outputHeight != 1.0f && outputWidth == outputHeight) {
                return 1;
            }
            if ((editStageAllSceneVideoSizeProcessorLJJIIJZLJL.getCompileVideoHeight() != editStageAllSceneVideoSizeProcessorLJJIIJZLJL.getCanvasVideoHeight() || editStageAllSceneVideoSizeProcessorLJJIIJZLJL.getCompileVideoWidth() != editStageAllSceneVideoSizeProcessorLJJIIJZLJL.getCanvasVideoWidth()) && videoPublishEditModel.getTranscodingModel().getOutputWidth() != editStageAllSceneVideoSizeProcessorLJJIIJZLJL.getCanvasVideoWidth()) {
                return 2;
            }
        }
        return 0;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static C0S1E LIZLLL(VideoPublishEditModel videoPublishEditModel, LifecycleOwner lifecycleOwner, int i) {
        C715310Ruw.LJ("createFromVideoPublishEditModel#generateNLEModel", new AObjectS497S0100000_17(videoPublishEditModel, 18));
        C908020Zcz c908020Zcz = new C908020Zcz();
        VEPreviewParams vEPreviewParamsLJFF = LJFF(videoPublishEditModel);
        MutableLiveData mutableLiveData = new MutableLiveData();
        mutableLiveData.setValue(vEPreviewParamsLJFF);
        MutableLiveData mutableLiveData2 = new MutableLiveData();
        mutableLiveData2.setValue(new C713010RrE(videoPublishEditModel.autoEnhanceOn, videoPublishEditModel.autoEnhanceType, true, C720780S8z.LIZ(), C720780S8z.LIZIZ(), C720770S8y.LIZIZ(videoPublishEditModel.autoEnhanceType)));
        MutableLiveData mutableLiveData3 = new MutableLiveData();
        LJIIJ("init previewMusicParamsLiveData finish");
        MutableLiveData<InfoStickerModel> mutableLiveData4 = new MutableLiveData<>();
        MutableLiveData<Pair<Integer, Integer>> mutableLiveData5 = null;
        mutableLiveData4.setValue(LJ(videoPublishEditModel, null));
        LJIIJ("init infoStickersLiveData finish");
        MutableLiveData mutableLiveData6 = new MutableLiveData();
        if (videoPublishEditModel.getTuningData() != null) {
            mutableLiveData6.setValue(videoPublishEditModel.getTuningData());
        }
        if (videoPublishEditModel.getEditContextModel().isClassicMvMode() && vEPreviewParamsLJFF.mMvCreateVideoData != null && !C0TA7.LIZLLL(videoPublishEditModel)) {
            vEPreviewParamsLJFF.mMvCreateVideoData.resRatio = 0;
        }
        C0S1J<C714970RuO> c0s1j = new C0S1J<>();
        MutableLiveData<Boolean> mutableLiveData7 = new MutableLiveData<>();
        C0S1J<C715160Ruh> c0s1j2 = new C0S1J<>();
        int[] iArr = f;
        if (iArr != null && iArr.length == 2) {
            MutableLiveData<Pair<Integer, Integer>> mutableLiveData8 = new MutableLiveData<>();
            mutableLiveData8.setValue(new Pair<>(Integer.valueOf(f[0]), Integer.valueOf(f[1])));
            f = null;
            mutableLiveData5 = mutableLiveData8;
        }
        Ref.ObjectRef objectRef = new Ref.ObjectRef();
        if (videoPublishEditModel.getSlideImageTemplateModel().getUseImageTemplate()) {
            C1766520vxf.LIZ.LIZ();
            NLEImageTemplateEffectUtil.LIZ(C772280UBb.LIZLLL);
        }
        C715310Ruw.LJ("VECompiler#Constructor", new AObjectS329S0200000_17(videoPublishEditModel, objectRef, 4));
        C0S1E c0s1e = (C0S1E) objectRef.element;
        LJIIJ("init presenter finish");
        c0s1e.LJFF(i);
        C715310Ruw.LJ("VECompiler#setInfoStickerRestoreMode", new AObjectS329S0200000_17(c0s1e, videoPublishEditModel, 5));
        ArrayList<EffectPointModel> arrayList = new ArrayList<>();
        VEVideoEditor vEVideoEditor = c0s1e.LJJIIZI;
        vEVideoEditor.LJFF = arrayList;
        vEVideoEditor.LIZJ = mutableLiveData7;
        c0s1e.LJIILIIL = new MutableLiveData();
        c0s1e.LJIILJJIL = new MutableLiveData();
        c0s1e.LJIIJ = c0s1j;
        LJIIJ("init setupTimeEffectOpSource finish");
        c0s1e.LJIIJJI = c0s1j2;
        c0s1e.LJJIIZI.LJ = new MutableLiveData<>();
        c0s1e.LJIIL = new MutableLiveData();
        LJIIJ("init setupVolumeChangeOpSource finish");
        c0s1e.LJIIIZ = c908020Zcz;
        c0s1e.LJIIIIZZ = new MutableLiveData();
        c0s1e.LJIIZILJ = mutableLiveData4;
        LJIIJ("init setupInfoStickerItemsWithSubtitleSource finish");
        c0s1e.LJII = new MutableLiveData();
        c0s1e.LJI = mutableLiveData3;
        c0s1e.LJIJ = mutableLiveData2;
        c0s1e.LJFF = mutableLiveData;
        c0s1e.LJIILLIIL = mutableLiveData5;
        LJIIJ("init setupVideoSource finish");
        try {
            c0s1e.LIZLLL(null, lifecycleOwner, null, false, false, videoPublishEditModel);
        } catch (Throwable th) {
            C1G59.LJIIIIZZ(C0GHI.LIZIZ, "VECompiler", th);
        }
        LJIIJ("init onActivityCreated finish");
        C545560LLb.LIZJ.LJIIJ(O.C("VECompile params=", vEPreviewParamsLJFF.toString()));
        return c0s1e;
    }
}
