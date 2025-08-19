package X;

import X.RunnableC1353440lDP;
import com.bytedance.android.format.asr.FormatASRHelper$asrListener$1;
import com.bytedance.android.format.live.rips.interaction.cleanscreen.audio.FormatLiveAudioLogic$formatASRHelper$1;
import com.bytedance.android.format.utils.FormatUtil;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.JSONArrayProtectorUtils;
import com.bytedance.mt.protector.impl.JSONObjectProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.speech.speechengine.SpeechEngine;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.internal.ALambdaS21S0202000_49;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.1E2L, reason: invalid class name */
/* loaded from: classes46.dex */
public final class C1E2L {
    public final C1E2M LIZ;
    public int LIZIZ;
    public final FormatASRHelper$asrListener$1 LIZJ;

    /* JADX WARN: Type inference failed for: r0v1, types: [com.bytedance.android.format.asr.FormatASRHelper$asrListener$1] */
    public C1E2L(FormatLiveAudioLogic$formatASRHelper$1 asrResultListener) {
        Intrinsics.checkNotNullParameter(asrResultListener, "asrResultListener");
        this.LIZ = asrResultListener;
        this.LIZJ = new SpeechEngine.SpeechListener() { // from class: com.bytedance.android.format.asr.FormatASRHelper$asrListener$1
            @Override // com.bytedance.speech.speechengine.SpeechEngine.SpeechListener
            public final void onSpeechMessage(int i, byte[] bArr, int i2) {
                TransmitHandler transmitHandler = FormatUtil.LIZ;
                FormatUtil.LIZ.post(new RunnableC1353440lDP(new ALambdaS21S0202000_49(bArr, this.LIZ, i, i2, 0)));
            }
        };
    }

    public final void LIZIZ(String str) {
        Object objCreateFailure;
        int iIntValue = 0;
        if (str.length() != 0) {
            try {
                objCreateFailure = Integer.valueOf(JSONObjectProtectorUtils.getInt(new JSONObject(str), "err_code"));
                Result.m1866constructorimpl(objCreateFailure);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.a.for.asr.FormatASRHelper", "gercod", "java/lang/Throwable", ProfileManager.VERSION);
                objCreateFailure = ResultKt.createFailure(th);
                Result.m1866constructorimpl(objCreateFailure);
            }
            if (Result.m1872isFailureimpl(objCreateFailure)) {
                objCreateFailure = 0;
            }
            iIntValue = ((Number) objCreateFailure).intValue();
        }
        this.LIZIZ = iIntValue;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onEngineError： ");
        sb.append(str);
        sb.append(", errorCode: ");
        sb.append(this.LIZIZ);
        ALogger.e("FormatASRHelper", StringBuilderCache.release(sb));
        this.LIZ.onSpeechRecognize("", true, this.LIZIZ);
    }

    public static String LIZ(String str) {
        boolean z;
        Object objCreateFailure;
        int i;
        boolean z2;
        if (str.length() == 0) {
            z = true;
        } else {
            z = false;
        }
        Object obj = "";
        if (z) {
            ALogger.i("FormatASRHelper", "no info");
            return "";
        }
        try {
            String string = JSONObjectProtectorUtils.getString(JSONArrayProtectorUtils.getJSONObject(JSONObjectProtectorUtils.getJSONArray(new JSONObject(str), "result"), 0), "text");
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            int length = string.length() - 1;
            int i2 = 0;
            boolean z3 = false;
            while (i2 <= length) {
                if (!z3) {
                    i = i2;
                } else {
                    i = length;
                }
                if (Intrinsics.compare((int) string.charAt(i), 32) <= 0) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                if (!z3) {
                    if (!z2) {
                        z3 = true;
                    } else {
                        i2++;
                    }
                } else {
                    if (!z2) {
                        break;
                    }
                    length--;
                }
            }
            objCreateFailure = string.subSequence(i2, length + 1).toString();
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.for.asr.FormatASRHelper", "gtefj", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        if (!Result.m1872isFailureimpl(objCreateFailure)) {
            obj = objCreateFailure;
        }
        return (String) obj;
    }
}
