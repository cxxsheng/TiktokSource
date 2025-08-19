package X;

import androidx.lifecycle.MutableLiveData;
import com.bytedance.creativex.editor.preview.IAudioEffectParam;
import com.ss.android.ugc.asve.editor.nlepro.operate.audio.AudioParams;
import com.ss.android.ugc.aweme.services.video.VEVolumeChangeOp;
import com.ss.android.ugc.aweme.shortvideo.edit.VideoPublishEditModel;
import com.ss.android.ugc.aweme.shortvideo.edit.audioeffect.AudioEffectManager;
import com.ss.android.ugc.aweme.shortvideo.edit.audioeffect.AudioEffectParam;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import dmt.av.video.editorfactory.VEVideoEditor;
import kotlin.Lazy;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Rzs, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C718370Rzs {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZJ(VideoPublishEditModel publishEditModel, InterfaceC716520Rwt editPreviewApi) {
        C0S1H c0s1hLJIJI;
        C712410RqG c712410RqGLIZ;
        InterfaceC713430Rru interfaceC713430RruLJFF;
        AudioParams.Type type;
        AudioParams audioParamsLJIILL;
        Intrinsics.checkNotNullParameter(editPreviewApi, "editPreviewApi");
        Intrinsics.checkNotNullParameter(publishEditModel, "publishEditModel");
        VEVideoEditor vEVideoEditorSA = editPreviewApi.sA();
        if (vEVideoEditorSA != null && (c0s1hLJIJI = vEVideoEditorSA.LJIJI()) != null && (c712410RqGLIZ = C713250Rrc.LIZ(c0s1hLJIJI)) != null && (interfaceC713430RruLJFF = c712410RqGLIZ.LJFF()) != null && (audioParamsLJIILL = interfaceC713430RruLJFF.LJIILL((type = AudioParams.Type.ORIGIN_VOICE_CONVERSION))) != null) {
            interfaceC713430RruLJFF.LJJI(type);
            VEVolumeChangeOp vEVolumeChangeOpOfVoice = VEVolumeChangeOp.ofVoice(audioParamsLJIILL.LJII);
            Intrinsics.checkNotNullExpressionValue(vEVolumeChangeOpOfVoice, "ofVoice(...)");
            editPreviewApi.XL0(vEVolumeChangeOpOfVoice);
            publishEditModel.veAudioEffectParam = null;
            LIZLLL(null, false, "", editPreviewApi);
        }
    }

    public static void LIZ(String path, Effect effect, InterfaceC716520Rwt editPreviewApi, VideoPublishEditModel publishEditModel) {
        C0S1H c0s1hLJIJI;
        C712410RqG c712410RqGLIZ;
        InterfaceC713430Rru interfaceC713430RruLJFF;
        Intrinsics.checkNotNullParameter(path, "path");
        Intrinsics.checkNotNullParameter(editPreviewApi, "editPreviewApi");
        Intrinsics.checkNotNullParameter(publishEditModel, "publishEditModel");
        VEVideoEditor vEVideoEditorSA = editPreviewApi.sA();
        if (vEVideoEditorSA != null && (c0s1hLJIJI = vEVideoEditorSA.LJIJI()) != null && (c712410RqGLIZ = C713250Rrc.LIZ(c0s1hLJIJI)) != null && (interfaceC713430RruLJFF = c712410RqGLIZ.LJFF()) != null) {
            if (interfaceC713430RruLJFF.LJIILL(AudioParams.Type.ORIGIN_VOICE_CONVERSION) == null) {
                LIZIZ(editPreviewApi, effect, interfaceC713430RruLJFF, path, publishEditModel);
            } else {
                LIZJ(publishEditModel, editPreviewApi);
                LIZIZ(editPreviewApi, effect, interfaceC713430RruLJFF, path, publishEditModel);
            }
        }
    }

    public static void LIZLLL(Effect effect, boolean z, String vcPath, InterfaceC716520Rwt editPreviewApi) {
        MutableLiveData<IAudioEffectParam> mutableLiveData;
        C0S1H c0s1h;
        MutableLiveData<IAudioEffectParam> mutableLiveData2;
        Intrinsics.checkNotNullParameter(vcPath, "vcPath");
        Intrinsics.checkNotNullParameter(editPreviewApi, "editPreviewApi");
        byte[] bArr = null;
        if (effect != null) {
            String effectId = effect.getEffectId();
            String strLIZ = C718380Rzt.LIZ(effect);
            String unzipPath = effect.getUnzipPath();
            MutableLiveData mutableLiveDataLl = editPreviewApi.Ll();
            if (mutableLiveDataLl != null && (c0s1h = (C0S1H) mutableLiveDataLl.getValue()) != null) {
                int duration = c0s1h.getDuration();
                Lazy<AudioEffectManager> lazy = AudioEffectManager.LIZ;
                C0SK6.LIZ().getClass();
                if (unzipPath != null) {
                    bArr = AudioEffectManager.LIZJ.getValue().LIZ.get(unzipPath);
                }
                AudioEffectParam audioEffectParam = new AudioEffectParam(effectId, 0, 0, unzipPath, strLIZ, 0, duration, bArr, null, z ? 1 : 0, vcPath, "");
                VEVideoEditor vEVideoEditorSA = editPreviewApi.sA();
                if (vEVideoEditorSA != null && (mutableLiveData2 = vEVideoEditorSA.LJ) != null) {
                    mutableLiveData2.setValue(audioEffectParam);
                    return;
                }
                return;
            }
            return;
        }
        VEVideoEditor vEVideoEditorSA2 = editPreviewApi.sA();
        if (vEVideoEditorSA2 == null || (mutableLiveData = vEVideoEditorSA2.LJ) == null) {
            return;
        }
        mutableLiveData.setValue(null);
    }

    public static final void LIZIZ(InterfaceC716520Rwt interfaceC716520Rwt, Effect effect, InterfaceC713430Rru interfaceC713430Rru, String str, VideoPublishEditModel videoPublishEditModel) {
        long duration;
        VEVideoEditor vEVideoEditorSA = interfaceC716520Rwt.sA();
        if (vEVideoEditorSA != null) {
            vEVideoEditorSA.LJJ().pause();
        }
        float f = 0.0f;
        VEVolumeChangeOp vEVolumeChangeOpOfVoice = VEVolumeChangeOp.ofVoice(0.0f);
        Intrinsics.checkNotNullExpressionValue(vEVolumeChangeOpOfVoice, "ofVoice(...)");
        interfaceC716520Rwt.XL0(vEVolumeChangeOpOfVoice);
        VEVideoEditor vEVideoEditorSA2 = interfaceC716520Rwt.sA();
        if (vEVideoEditorSA2 != null) {
            AudioParams audioParams = new AudioParams(AudioParams.Type.ORIGIN_VOICE_CONVERSION);
            audioParams.LIZIZ = str;
            long duration2 = 0;
            audioParams.LIZLLL = 0L;
            C0S1H c0s1hLJIJI = vEVideoEditorSA2.LJIJI();
            if (c0s1hLJIJI != null) {
                duration = c0s1hLJIJI.getDuration();
            } else {
                duration = 0;
            }
            audioParams.LJ = duration;
            audioParams.LJFF = 0L;
            C0S1H c0s1hLJIJI2 = vEVideoEditorSA2.LJIJI();
            if (c0s1hLJIJI2 != null) {
                duration2 = c0s1hLJIJI2.getDuration();
            }
            audioParams.LJI = duration2;
            if (videoPublishEditModel != null) {
                f = videoPublishEditModel.voiceVolume;
            }
            audioParams.LJII = f;
            interfaceC713430Rru.LJIL(audioParams, true);
        }
        VEVideoEditor vEVideoEditorSA3 = interfaceC716520Rwt.sA();
        if (vEVideoEditorSA3 != null) {
            vEVideoEditorSA3.LJJ().play();
        }
        if (effect != null) {
            LIZLLL(effect, true, str, interfaceC716520Rwt);
        }
    }
}
