package X;

import android.media.AudioRecord;
import com.bytedance.android.live.core.setting.LiveInfraSettingKeys;
import com.bytedance.bpea.cert.token.TokenCert;
import com.bytedance.bpea.entry.api.audiorecord.AudioRecordEntry;
import com.bytedance.helios.statichook.api.ExtraInfo;
import com.bytedance.helios.statichook.api.HeliosApiHook;
import com.bytedance.helios.statichook.api.HeliosOptimize;
import com.bytedance.helios.statichook.api.Result;
import com.xiaomi.push.BuildConfig;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0QFi, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C671470QFi {
    @JvmStatic
    public static final void LIZ(AudioRecord audioRecord, TokenCert tokenCert) {
        Intrinsics.checkNotNullParameter(audioRecord, "audioRecord");
        if (LiveInfraSettingKeys.LIVE_BPEA_SWITCH.getValue().booleanValue()) {
            AudioRecordEntry.Companion.release(audioRecord, tokenCert);
            return;
        }
        if (!HeliosOptimize.shouldSkip(100403, audioRecord)) {
            Object[] objArr = new Object[0];
            if (!HeliosOptimize.shouldSkip(100403, audioRecord, objArr)) {
                HeliosApiHook heliosApiHook = new HeliosApiHook();
                ExtraInfo extraInfo = new ExtraInfo(false, "()V");
                extraInfo.setHashTokenValue(-1248003587);
                extraInfo.psm = 0;
                Result resultPreInvoke = heliosApiHook.preInvoke(100403, "android/media/AudioRecord", BuildConfig.BUILD_TYPE, audioRecord, objArr, "void", extraInfo);
                if (resultPreInvoke.isIntercept()) {
                    heliosApiHook.postInvoke(100403, "android/media/AudioRecord", BuildConfig.BUILD_TYPE, audioRecord, objArr, resultPreInvoke.getReturnValue(), extraInfo, false);
                    return;
                } else {
                    audioRecord.release();
                    heliosApiHook.postInvoke(100403, "android/media/AudioRecord", BuildConfig.BUILD_TYPE, audioRecord, objArr, null, extraInfo, true);
                    return;
                }
            }
        }
        audioRecord.release();
    }

    @JvmStatic
    public static final void LIZIZ(AudioRecord audioRecord, TokenCert tokenCert) {
        Intrinsics.checkNotNullParameter(audioRecord, "audioRecord");
        if (LiveInfraSettingKeys.LIVE_BPEA_SWITCH.getValue().booleanValue()) {
            AudioRecordEntry.Companion.startRecording(audioRecord, tokenCert);
            return;
        }
        if (!HeliosOptimize.shouldSkip(100400, audioRecord)) {
            Object[] objArr = new Object[0];
            if (!HeliosOptimize.shouldSkip(100400, audioRecord, objArr)) {
                HeliosApiHook heliosApiHook = new HeliosApiHook();
                ExtraInfo extraInfo = new ExtraInfo(false, "()V");
                extraInfo.setHashTokenValue(-1699382875);
                extraInfo.psm = 0;
                Result resultPreInvoke = heliosApiHook.preInvoke(100400, "android/media/AudioRecord", "startRecording", audioRecord, objArr, "void", extraInfo);
                if (resultPreInvoke.isIntercept()) {
                    heliosApiHook.postInvoke(100400, "android/media/AudioRecord", "startRecording", audioRecord, objArr, resultPreInvoke.getReturnValue(), extraInfo, false);
                    return;
                } else {
                    audioRecord.startRecording();
                    heliosApiHook.postInvoke(100400, "android/media/AudioRecord", "startRecording", audioRecord, objArr, null, extraInfo, true);
                    return;
                }
            }
        }
        audioRecord.startRecording();
    }

    @JvmStatic
    public static final void LIZJ(AudioRecord audioRecord, TokenCert tokenCert) throws IllegalStateException {
        Intrinsics.checkNotNullParameter(audioRecord, "audioRecord");
        if (LiveInfraSettingKeys.LIVE_BPEA_SWITCH.getValue().booleanValue()) {
            AudioRecordEntry.Companion.stop(audioRecord, tokenCert);
            return;
        }
        if (!HeliosOptimize.shouldSkip(100401, audioRecord)) {
            Object[] objArr = new Object[0];
            if (!HeliosOptimize.shouldSkip(100401, audioRecord, objArr)) {
                HeliosApiHook heliosApiHook = new HeliosApiHook();
                ExtraInfo extraInfo = new ExtraInfo(false, "()V");
                extraInfo.setHashTokenValue(1959909880);
                extraInfo.psm = 0;
                Result resultPreInvoke = heliosApiHook.preInvoke(100401, "android/media/AudioRecord", "stop", audioRecord, objArr, "void", extraInfo);
                if (resultPreInvoke.isIntercept()) {
                    heliosApiHook.postInvoke(100401, "android/media/AudioRecord", "stop", audioRecord, objArr, resultPreInvoke.getReturnValue(), extraInfo, false);
                    return;
                } else {
                    audioRecord.stop();
                    heliosApiHook.postInvoke(100401, "android/media/AudioRecord", "stop", audioRecord, objArr, null, extraInfo, true);
                    return;
                }
            }
        }
        audioRecord.stop();
    }
}
