package com.byted.mgl.merge.dep.privacy.audio;

import android.media.AudioRecord;
import com.byted.mgl.merge.service.api.privacy.audio.IPrivacyAudio;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.helios.statichook.api.ExtraInfo;
import com.bytedance.helios.statichook.api.HeliosApiHook;
import com.bytedance.helios.statichook.api.HeliosOptimize;
import com.bytedance.helios.statichook.api.Result;
import com.bytedance.memoryx.StringBuilderCache;
import com.xiaomi.push.BuildConfig;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes8.dex */
public final class PrivacyAudioImpl implements IPrivacyAudio {
    public static final PrivacyAudioImpl INSTANCE = new PrivacyAudioImpl();

    public static void com_byted_mgl_merge_dep_privacy_audio_PrivacyAudioImpl_1370386508_android_media_AudioRecord_startRecording(AudioRecord audioRecord) throws IllegalStateException {
        if (HeliosOptimize.shouldSkip(100400, audioRecord)) {
            audioRecord.startRecording();
            return;
        }
        Object[] objArr = new Object[0];
        if (HeliosOptimize.shouldSkip(100400, audioRecord, objArr)) {
            audioRecord.startRecording();
            return;
        }
        HeliosApiHook heliosApiHook = new HeliosApiHook();
        ExtraInfo extraInfo = new ExtraInfo(false, "()V");
        extraInfo.setHashTokenValue(1370386508);
        extraInfo.psm = 0;
        Result resultPreInvoke = heliosApiHook.preInvoke(100400, "android/media/AudioRecord", "startRecording", audioRecord, objArr, "void", extraInfo);
        if (resultPreInvoke.isIntercept()) {
            heliosApiHook.postInvoke(100400, "android/media/AudioRecord", "startRecording", audioRecord, objArr, resultPreInvoke.getReturnValue(), extraInfo, false);
        } else {
            audioRecord.startRecording();
            heliosApiHook.postInvoke(100400, "android/media/AudioRecord", "startRecording", audioRecord, objArr, null, extraInfo, true);
        }
    }

    public static void com_byted_mgl_merge_dep_privacy_audio_PrivacyAudioImpl_1821765796_android_media_AudioRecord_release(AudioRecord audioRecord) {
        if (HeliosOptimize.shouldSkip(100403, audioRecord)) {
            audioRecord.release();
            return;
        }
        Object[] objArr = new Object[0];
        if (HeliosOptimize.shouldSkip(100403, audioRecord, objArr)) {
            audioRecord.release();
            return;
        }
        HeliosApiHook heliosApiHook = new HeliosApiHook();
        ExtraInfo extraInfo = new ExtraInfo(false, "()V");
        extraInfo.setHashTokenValue(1821765796);
        extraInfo.psm = 0;
        Result resultPreInvoke = heliosApiHook.preInvoke(100403, "android/media/AudioRecord", BuildConfig.BUILD_TYPE, audioRecord, objArr, "void", extraInfo);
        if (resultPreInvoke.isIntercept()) {
            heliosApiHook.postInvoke(100403, "android/media/AudioRecord", BuildConfig.BUILD_TYPE, audioRecord, objArr, resultPreInvoke.getReturnValue(), extraInfo, false);
        } else {
            audioRecord.release();
            heliosApiHook.postInvoke(100403, "android/media/AudioRecord", BuildConfig.BUILD_TYPE, audioRecord, objArr, null, extraInfo, true);
        }
    }

    public static void com_byted_mgl_merge_dep_privacy_audio_PrivacyAudioImpl_734711967_android_media_AudioRecord_stop(AudioRecord audioRecord) throws IllegalStateException {
        if (HeliosOptimize.shouldSkip(100401, audioRecord)) {
            audioRecord.stop();
            return;
        }
        Object[] objArr = new Object[0];
        if (HeliosOptimize.shouldSkip(100401, audioRecord, objArr)) {
            audioRecord.stop();
            return;
        }
        HeliosApiHook heliosApiHook = new HeliosApiHook();
        ExtraInfo extraInfo = new ExtraInfo(false, "()V");
        extraInfo.setHashTokenValue(734711967);
        extraInfo.psm = 0;
        Result resultPreInvoke = heliosApiHook.preInvoke(100401, "android/media/AudioRecord", "stop", audioRecord, objArr, "void", extraInfo);
        if (resultPreInvoke.isIntercept()) {
            heliosApiHook.postInvoke(100401, "android/media/AudioRecord", "stop", audioRecord, objArr, resultPreInvoke.getReturnValue(), extraInfo, false);
        } else {
            audioRecord.stop();
            heliosApiHook.postInvoke(100401, "android/media/AudioRecord", "stop", audioRecord, objArr, null, extraInfo, true);
        }
    }

    @Override // com.byted.mgl.merge.service.api.privacy.audio.IPrivacyAudio
    public void release(AudioRecord audioRecord, String token) {
        Intrinsics.checkNotNullParameter(token, "token");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("release() called with token = ");
        sb.append(token);
        BdpLogger.d("privacy.def.audio", StringBuilderCache.release(sb));
        if (audioRecord != null) {
            com_byted_mgl_merge_dep_privacy_audio_PrivacyAudioImpl_1821765796_android_media_AudioRecord_release(audioRecord);
        }
    }

    @Override // com.byted.mgl.merge.service.api.privacy.audio.IPrivacyAudio
    public void startRecording(AudioRecord audioRecord, String token) throws IllegalStateException {
        Intrinsics.checkNotNullParameter(token, "token");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("startRecording() called with token = ");
        sb.append(token);
        BdpLogger.d("privacy.def.audio", StringBuilderCache.release(sb));
        if (audioRecord != null) {
            com_byted_mgl_merge_dep_privacy_audio_PrivacyAudioImpl_1370386508_android_media_AudioRecord_startRecording(audioRecord);
        }
    }

    @Override // com.byted.mgl.merge.service.api.privacy.audio.IPrivacyAudio
    public void stop(AudioRecord audioRecord, String token) throws IllegalStateException {
        Intrinsics.checkNotNullParameter(token, "token");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("stop() called with token = ");
        sb.append(token);
        BdpLogger.d("privacy.def.audio", StringBuilderCache.release(sb));
        if (audioRecord != null) {
            com_byted_mgl_merge_dep_privacy_audio_PrivacyAudioImpl_734711967_android_media_AudioRecord_stop(audioRecord);
        }
    }
}
