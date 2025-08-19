package Y;

import X.C0GHI;
import X.C0TH7;
import X.C0TV9;
import X.C1G59;
import X.InterfaceC751100TRp;
import bolts.Continuation;
import bolts.Task;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.base.TerminalMonitor;
import com.ss.android.ugc.aweme.shortvideo.edit.VideoPublishEditModel;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationData;
import com.ss.android.ugc.aweme.tools.extract.UploadFrameMonitorHelper;
import com.ss.android.ugc.aweme.tools.extract.upload.VideoFramesUploadService;
import com.ss.android.ugc.aweme.tools.policysecurity.OriginalSoundUploadTask;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes11.dex */
public class AContinuationS667S0100000_18 implements Continuation {
    public final int $t;
    public Object l0;

    @Override // bolts.Continuation
    public final Object then(Task task) {
        switch (this.$t) {
            case 0:
                return then$0(this, task);
            case 1:
                return then$1(this, task);
            case 2:
                return then$2(this, task);
            case 3:
                return then$3(this, task);
            case 4:
                return then$4(this, task);
            case 5:
                return then$5(this, task);
            case 6:
                return then$6(this, task);
            default:
                return null;
        }
    }

    public AContinuationS667S0100000_18(Object obj, int i) {
        this.$t = i;
        this.l0 = obj;
    }

    public static final Object then$0(AContinuationS667S0100000_18 aContinuationS667S0100000_18, Task task) {
        C0TH7 c0th7 = (C0TH7) aContinuationS667S0100000_18.l0;
        c0th7.getClass();
        C0GHI c0ghi = C0GHI.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("VideoPublish finishPrepareEffectPlatform:");
        sb.append(c0th7.L);
        C1G59.LJIILIIL(c0ghi, StringBuilderCache.release(sb));
        c0th7.LLLJL();
        return null;
    }

    public static final Object then$1(AContinuationS667S0100000_18 aContinuationS667S0100000_18, Task task) throws JSONException {
        int iIntValue;
        Pair pair;
        Object second;
        String str;
        Pair pair2;
        Pair pair3;
        if (task != null && (pair3 = (Pair) task.getResult()) != null) {
            iIntValue = ((Number) pair3.getFirst()).intValue();
        } else {
            iIntValue = -1;
        }
        Object obj = "";
        if (iIntValue != -1) {
            CreationData creationData = (CreationData) aContinuationS667S0100000_18.l0;
            if (task == null || (pair2 = (Pair) task.getResult()) == null || (str = (String) pair2.getSecond()) == null) {
                str = "";
            }
            UploadFrameMonitorHelper.LJIILIIL(creationData, iIntValue, str, false, false);
        }
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("error_code", iIntValue);
        if (task != null && (pair = (Pair) task.getResult()) != null && (second = pair.getSecond()) != null) {
            obj = second;
        }
        jSONObject.put("error_msg", obj);
        UploadFrameMonitorHelper.LIZIZ();
        return Unit.INSTANCE;
    }

    public static final Object then$2(AContinuationS667S0100000_18 aContinuationS667S0100000_18, Task task) throws JSONException {
        int iIntValue;
        Pair pair;
        Object second;
        String str;
        Pair pair2;
        Pair pair3;
        if (task != null && (pair3 = (Pair) task.getResult()) != null) {
            iIntValue = ((Number) pair3.getFirst()).intValue();
        } else {
            iIntValue = -1;
        }
        Object obj = "";
        if (iIntValue != -1) {
            VideoPublishEditModel videoPublishEditModel = (VideoPublishEditModel) aContinuationS667S0100000_18.l0;
            if (task == null || (pair2 = (Pair) task.getResult()) == null || (str = (String) pair2.getSecond()) == null) {
                str = "";
            }
            UploadFrameMonitorHelper.LJIIL(videoPublishEditModel, iIntValue, str, false, false);
        }
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("error_code", iIntValue);
        if (task != null && (pair = (Pair) task.getResult()) != null && (second = pair.getSecond()) != null) {
            obj = second;
        }
        jSONObject.put("error_msg", obj);
        UploadFrameMonitorHelper.LIZIZ();
        return Unit.INSTANCE;
    }

    public static final Object then$3(AContinuationS667S0100000_18 aContinuationS667S0100000_18, Task task) throws JSONException {
        int iIntValue;
        Pair pair;
        Object second;
        String str;
        Pair pair2;
        Pair pair3;
        if (task != null && (pair3 = (Pair) task.getResult()) != null) {
            iIntValue = ((Number) pair3.getFirst()).intValue();
        } else {
            iIntValue = -1;
        }
        Object obj = "";
        if (iIntValue != -1) {
            CreationData creationData = (CreationData) aContinuationS667S0100000_18.l0;
            if (task == null || (pair2 = (Pair) task.getResult()) == null || (str = (String) pair2.getSecond()) == null) {
                str = "";
            }
            UploadFrameMonitorHelper.LJIILIIL(creationData, iIntValue, str, true, false);
        }
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("error_code", iIntValue);
        if (task != null && (pair = (Pair) task.getResult()) != null && (second = pair.getSecond()) != null) {
            obj = second;
        }
        jSONObject.put("error_msg", obj);
        UploadFrameMonitorHelper.LIZIZ();
        return Unit.INSTANCE;
    }

    public static final Object then$4(AContinuationS667S0100000_18 aContinuationS667S0100000_18, Task task) throws JSONException {
        int iIntValue;
        Pair pair;
        Object second;
        String str;
        Pair pair2;
        Pair pair3;
        if (task != null && (pair3 = (Pair) task.getResult()) != null) {
            iIntValue = ((Number) pair3.getFirst()).intValue();
        } else {
            iIntValue = -1;
        }
        Object obj = "";
        if (iIntValue != -1) {
            VideoPublishEditModel videoPublishEditModel = (VideoPublishEditModel) aContinuationS667S0100000_18.l0;
            if (task == null || (pair2 = (Pair) task.getResult()) == null || (str = (String) pair2.getSecond()) == null) {
                str = "";
            }
            UploadFrameMonitorHelper.LJIIL(videoPublishEditModel, iIntValue, str, true, false);
        }
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("error_code", iIntValue);
        if (task != null && (pair = (Pair) task.getResult()) != null && (second = pair.getSecond()) != null) {
            obj = second;
        }
        jSONObject.put("error_msg", obj);
        UploadFrameMonitorHelper.LIZIZ();
        return Unit.INSTANCE;
    }

    public static final Object then$5(AContinuationS667S0100000_18 aContinuationS667S0100000_18, Task task) {
        ((VideoFramesUploadService) aContinuationS667S0100000_18.l0).getClass();
        if (task.isFaulted()) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("PublishOpt ");
            sb.append("VideoFramesUploadService");
            sb.append("failed total:");
            sb.append(task.getError().getMessage());
            UploadFrameMonitorHelper.LIZJ(StringBuilderCache.release(sb), true);
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("failed on VideoFramesUploadService with failed total:");
            sb2.append(task.getError().getMessage());
            VideoFramesUploadService.LJII(17, StringBuilderCache.release(sb2));
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(task.getError());
            return null;
        }
        return null;
    }

    public static final Object then$6(AContinuationS667S0100000_18 aContinuationS667S0100000_18, Task task) {
        if (task.isFaulted()) {
            OriginalSoundUploadTask originalSoundUploadTask = (OriginalSoundUploadTask) aContinuationS667S0100000_18.l0;
            try {
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("success", "0");
                jSONObject.put("success_mid", originalSoundUploadTask.b);
                jSONObject.put("aweme_id", originalSoundUploadTask.a);
                Exception error = task.getError();
                Intrinsics.checkNotNullExpressionValue(error, "getError(...)");
                jSONObject.put("errorDesc", C0TV9.LIZ(error));
                TerminalMonitor.monitorDuration("aweme_movie_publish_log", new JSONObject().put("duration", 0), jSONObject);
                Result.m1866constructorimpl(Unit.INSTANCE);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.t.pol1.OriginalSoundUploadService$processPendingTasks$4$uploadTask$3", "the2", "java/lang/Throwable", ProfileManager.VERSION);
                Result.m1866constructorimpl(ResultKt.createFailure(th));
            }
        } else {
            OriginalSoundUploadTask originalSoundUploadTask2 = (OriginalSoundUploadTask) aContinuationS667S0100000_18.l0;
            try {
                JSONObject jSONObject2 = new JSONObject();
                jSONObject2.put("success", ProfileManager.VERSION);
                jSONObject2.put("success_mid", originalSoundUploadTask2.b);
                jSONObject2.put("aweme_id", originalSoundUploadTask2.a);
                TerminalMonitor.monitorDuration("aweme_movie_publish_log", new JSONObject().put("duration", 0), jSONObject2);
                Result.m1866constructorimpl(Unit.INSTANCE);
            } catch (Throwable th2) {
                CatcherTrace.reportThrowable(th2, "c.s.a.u.aw.t.pol1.OriginalSoundUploadService$processPendingTasks$4$uploadTask$3", "the2", "java/lang/Throwable", ProfileManager.VERSION);
                Result.m1866constructorimpl(ResultKt.createFailure(th2));
            }
        }
        return Unit.INSTANCE;
    }

    public AContinuationS667S0100000_18(Object obj, InterfaceC751100TRp interfaceC751100TRp, int i) {
        this.$t = i;
        this.l0 = obj;
    }
}
