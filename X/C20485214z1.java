package X;

import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.ug.sdk.luckydog.api.callback.IExecuteCallback;
import com.bytedance.ug.sdk.luckydog.api.log.LuckyDogLogger;
import com.bytedance.ug.sdk.luckydog.api.model.ActionTaskModel;
import com.bytedance.ug.sdk.luckydog.api.task.taskmanager.ActionTaskManager;
import com.bytedance.ug.sdk.luckydog.api.task.taskmanager.ExtsKt;
import com.bytedance.ug.sdk.luckydog.task.tasktimer.executor.NormalTimerTaskExecutor;
import com.ss.android.ugc.aweme.lego.experiment.PageSessionHandleDelay;
import com.ss.android.ugc.aweme.setting.UserPublishActiveness;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.Map;
import kotlin.Pair;
import org.json.JSONObject;

/* renamed from: X.14z1, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes37.dex */
public final class C20485214z1 implements InterfaceC20471914ws {
    public final /* synthetic */ NormalTimerTaskExecutor LIZ;
    public final /* synthetic */ int LIZIZ;
    public final /* synthetic */ int LIZJ;
    public final /* synthetic */ long LIZLLL;
    public final /* synthetic */ int LJ;

    /* JADX WARN: Removed duplicated region for block: B:20:0x0070  */
    @Override // X.InterfaceC20471914ws
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onSuccess() {
        /*
            Method dump skipped, instructions count: 349
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C20485214z1.onSuccess():void");
    }

    @Override // X.InterfaceC20471914ws
    public final void onFail(int i, String str) {
        String strLIZ;
        JSONObject jSONObject;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("reportProgress fail, progress = ");
        sb.append(this.LIZIZ);
        sb.append(", currentTimes = ");
        sb.append(this.LIZJ);
        sb.append(", uniqueId = ");
        sb.append(this.LIZLLL);
        LuckyDogLogger.i("NormalTimerTaskExecutor", StringBuilderCache.release(sb));
        if (!this.LIZ.LJIIIZ.contains(Integer.valueOf(this.LIZJ))) {
            this.LIZ.LJIIIZ.put(Integer.valueOf(this.LIZJ), new Pair<>(Integer.valueOf(this.LIZIZ), Long.valueOf(this.LIZLLL)));
        }
        if (i == 19011 || (this.LIZ.LIZJ.get() >= this.LJ && this.LIZ.LJIIIZ.size() > 0)) {
            C20486614zF c20486614zF = this.LIZ.LJ;
            if (c20486614zF != null) {
                strLIZ = c20486614zF.LIZ();
            } else {
                strLIZ = null;
            }
            NormalTimerTaskExecutor.LJIILJJIL(strLIZ);
            TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
            QmiHandler.setName2(transmitHandler, "NormalTimerTaskExecutor$reportProgress$1_onFail");
            transmitHandler.postDelayed(new Runnable() { // from class: X.14z5
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    this.a.LIZ.LIZLLL();
                    ActionTaskManager.INSTANCE.LJJIJL(this.a.LIZ.getSelfActionModel().getGlobalTaskId());
                }
            }, PageSessionHandleDelay.DEFAULT);
            NormalTimerTaskExecutor normalTimerTaskExecutor = this.LIZ;
            IExecuteCallback iExecuteCallback = normalTimerTaskExecutor.LJIIIIZZ;
            if (iExecuteCallback != null) {
                iExecuteCallback.onFailure(normalTimerTaskExecutor.getSelfActionModel(), "timing_upload_request_failed");
            }
            ActionTaskModel selfActionModel = this.LIZ.getSelfActionModel();
            int size = this.LIZ.LJIIIZ.size();
            int iIntValue = UserPublishActiveness.INVALID_VALUE;
            boolean z = false;
            for (Map.Entry<Integer, Pair<Integer, Long>> entry : this.LIZ.LJIIIZ.entrySet()) {
                if (iIntValue < entry.getKey().intValue()) {
                    iIntValue = entry.getKey().intValue();
                    z = true;
                }
            }
            int iOptInt = -1;
            if (!z) {
                iIntValue = -1;
            }
            try {
                JSONObject jSONObject2 = new JSONObject();
                if (selfActionModel != null && (jSONObject = selfActionModel.LJII) != null) {
                    iOptInt = jSONObject.optInt("remaining_report_count");
                }
                jSONObject2.put("remaining_report_count", iOptInt);
                jSONObject2.put("failed_pool_size", size);
                jSONObject2.put("first_failed_req", iIntValue);
                C20486414zD.LIZJ(selfActionModel, "luckydog_countdown_report_failed", jSONObject2);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.ug.sd.luc.ta.tasktimer.LuckyTimerTaskEvent", "luckyDogCountdownReportFailedEvent", "java/lang/Throwable", ProfileManager.VERSION);
                LuckyDogLogger.e("LuckyTimerTaskEvent", ExtsKt.LIZ("luckyDogCountdownReportFailedEvent", th.getLocalizedMessage()), th);
            }
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("reportProgress fail toast reportSuccessCount =  ");
            sb2.append(this.LIZ.LIZIZ.get());
            sb2.append(", errCode = ");
            sb2.append(i);
            sb2.append(" totalCount = ");
            sb2.append(this.LJ);
            LuckyDogLogger.i("NormalTimerTaskExecutor", StringBuilderCache.release(sb2));
        }
    }

    public C20485214z1(NormalTimerTaskExecutor normalTimerTaskExecutor, int i, int i2, long j, int i3) {
        this.LIZ = normalTimerTaskExecutor;
        this.LIZIZ = i;
        this.LIZJ = i2;
        this.LIZLLL = j;
        this.LJ = i3;
    }
}
