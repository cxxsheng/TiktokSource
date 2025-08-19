package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.Gson;
import com.ss.android.ecom.pigeon.base.utils.TimeSyncHelper;
import com.ss.android.ecom.pigeon.imcloudproxy.IMProxyReceiveMsgExtra;
import com.ss.android.ecom.pigeon.imcloudproxy.IMProxyReceiveMsgTraceConstants;
import com.ss.android.ecom.pigeon.message.model.IMessageModel;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringNumberConversionsKt;

/* renamed from: X.0edk, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1100690edk {
    public static final /* synthetic */ int LJII = 0;
    public final Map<String, Long> LIZ = new LinkedHashMap();
    public IMessageModel LIZIZ;
    public Integer LIZJ;
    public IMProxyReceiveMsgExtra LIZLLL;
    public long LJ;
    public long LJFF;
    public long LJI;

    public final Map<String, Long> LIZ() {
        IMProxyReceiveMsgExtra iMProxyReceiveMsgExtra;
        Integer num;
        Object objCreateFailure;
        long jLongValue;
        long j;
        Long longOrNull;
        IMessageModel iMessageModel = this.LIZIZ;
        if (iMessageModel != null && (iMProxyReceiveMsgExtra = this.LIZLLL) != null && (num = this.LIZJ) != null && num.intValue() == 0) {
            try {
                Object objFromJson = new Gson().fromJson(iMessageModel.getOriginalExtValue("track_info"), new C1100300ed7().getType());
                Intrinsics.checkNotNullExpressionValue(objFromJson, "Gson().fromJson(trackStr, TypeTokenMap().type)");
                objCreateFailure = (String) ((Map) objFromJson).get("send_time");
                Result.m1866constructorimpl(objCreateFailure);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.eco.pig.ba.TraceMonitor", "cal2", "java/lang/Throwable", ProfileManager.VERSION);
                objCreateFailure = ResultKt.createFailure(th);
                Result.m1866constructorimpl(objCreateFailure);
            }
            if (Result.m1872isFailureimpl(objCreateFailure)) {
                objCreateFailure = null;
            }
            String str = (String) objCreateFailure;
            if (str != null && (longOrNull = StringsKt__StringNumberConversionsKt.toLongOrNull(str)) != null) {
                jLongValue = longOrNull.longValue();
            } else {
                jLongValue = 0;
            }
            long metrics = iMProxyReceiveMsgExtra.getMetrics(IMProxyReceiveMsgTraceConstants.LJIIJ);
            if (metrics > 0) {
                TimeSyncHelper.INSTANCE.getClass();
                j = metrics + TimeSyncHelper.LIZLLL;
            } else {
                j = 0;
            }
            long j2 = 1000;
            long metrics2 = iMProxyReceiveMsgExtra.getMetrics(IMProxyReceiveMsgTraceConstants.LJIIJJI) / j2;
            long metrics3 = iMProxyReceiveMsgExtra.getMetrics(IMProxyReceiveMsgTraceConstants.LJIILLIIL) / j2;
            long metrics4 = iMProxyReceiveMsgExtra.getMetrics(IMProxyReceiveMsgTraceConstants.LJIIL) / j2;
            long metrics5 = iMProxyReceiveMsgExtra.getMetrics(IMProxyReceiveMsgTraceConstants.LJIILIIL) / j2;
            long metrics6 = iMProxyReceiveMsgExtra.getMetrics(IMProxyReceiveMsgTraceConstants.LJIILJJIL) / j2;
            long metrics7 = iMProxyReceiveMsgExtra.getMetrics(IMProxyReceiveMsgTraceConstants.LJIILL) / j2;
            long metrics8 = iMProxyReceiveMsgExtra.getMetrics(IMProxyReceiveMsgTraceConstants.LIZ);
            long metrics9 = iMProxyReceiveMsgExtra.getMetrics(IMProxyReceiveMsgTraceConstants.LIZIZ);
            long metrics10 = iMProxyReceiveMsgExtra.getMetrics(IMProxyReceiveMsgTraceConstants.LJI);
            long metrics11 = iMProxyReceiveMsgExtra.getMetrics(IMProxyReceiveMsgTraceConstants.LJII);
            long metrics12 = iMProxyReceiveMsgExtra.getMetrics(IMProxyReceiveMsgTraceConstants.LIZJ);
            long metrics13 = iMProxyReceiveMsgExtra.getMetrics(IMProxyReceiveMsgTraceConstants.LIZLLL);
            long metrics14 = iMProxyReceiveMsgExtra.getMetrics(IMProxyReceiveMsgTraceConstants.LJ);
            long metrics15 = iMProxyReceiveMsgExtra.getMetrics(IMProxyReceiveMsgTraceConstants.LJFF);
            long metrics16 = iMProxyReceiveMsgExtra.getMetrics(IMProxyReceiveMsgTraceConstants.LJIIIIZZ);
            long metrics17 = iMProxyReceiveMsgExtra.getMetrics(IMProxyReceiveMsgTraceConstants.LJIIIZ);
            if (metrics2 > 0 && jLongValue > 0) {
                long j3 = metrics2 - jLongValue;
                this.LIZ.put("duration_sender_total", Long.valueOf(j3));
                this.LIZ.put("duration_sender_total_cumulative", Long.valueOf(j3));
            }
            if (metrics3 > 0 && metrics2 > 0) {
                this.LIZ.put("duration_imcloud_server_total", Long.valueOf(metrics3 - metrics2));
                this.LIZ.put("duration_imcloud_server_total_cumulative", Long.valueOf(metrics3 - jLongValue));
            }
            if (metrics4 > 0 && metrics5 > 0) {
                this.LIZ.put("duration_imcloud_server_conv", Long.valueOf(metrics5 - metrics4));
            }
            if (metrics6 > 0 && metrics7 > 0) {
                this.LIZ.put("duration_imcloud_server_user", Long.valueOf(metrics7 - metrics6));
            }
            if (metrics3 > 0 && j > 0) {
                this.LIZ.put("duration_imcloud_download", Long.valueOf(j - metrics3));
                this.LIZ.put("duration_imcloud_download_cumulative", Long.valueOf(j - jLongValue));
            }
            if (j > 0) {
                long j4 = this.LJI;
                if (j4 > 0) {
                    this.LIZ.put("duration_receiver_total", Long.valueOf(j4 - j));
                }
            }
            if (metrics11 > 0 && metrics8 > 0) {
                this.LIZ.put("duration_imcloud_total", Long.valueOf((metrics11 - metrics8) / 1000000));
            }
            if (metrics > 0 && jLongValue > 0) {
                this.LIZ.put("duration_imcloud_ws_receive", Long.valueOf(j - jLongValue));
            }
            if (metrics8 > 0 && metrics9 > 0) {
                this.LIZ.put("duration_imcloud_parse_pb", Long.valueOf((metrics9 - metrics8) / 1000000));
            }
            if (metrics10 > 0 && metrics9 > 0) {
                this.LIZ.put("duration_imcloud_to_handler", Long.valueOf((metrics10 - metrics9) / 1000000));
            }
            if (metrics11 > 0 && metrics10 > 0) {
                this.LIZ.put("imcloud_handler_all", Long.valueOf((metrics11 - metrics10) / 1000000));
            }
            if (metrics12 > 0 && metrics13 > 0) {
                this.LIZ.put("duration_imcloud_handler_save_msg", Long.valueOf((metrics13 - metrics12) / 1000000));
            }
            if (metrics17 > 0 && metrics16 > 0) {
                this.LIZ.put("duration_imcloud_handler_get_conv", Long.valueOf((metrics17 - metrics16) / 1000000));
            }
            if (metrics14 > 0 && metrics15 > 0) {
                this.LIZ.put("duration_imcloud_handler_update_conv", Long.valueOf((metrics15 - metrics14) / 1000000));
            }
            if (metrics11 > 0) {
                long j5 = this.LJ;
                if (j5 > 0) {
                    this.LIZ.put("duration_imsdk_get_msg", Long.valueOf((j5 - metrics11) / 1000000));
                }
            }
            long j6 = this.LJFF;
            if (j6 > 0) {
                long j7 = this.LJ;
                if (j7 > 0 && this.LJI > 0) {
                    this.LIZ.put("duration_imsdk_get_msg_process", Long.valueOf((j6 - j7) / 1000000));
                    this.LIZ.put("duration_imsdk_cummulative", Long.valueOf(this.LJI - jLongValue));
                }
            }
            Map<String, Long> map = this.LIZ;
            TimeSyncHelper.INSTANCE.getClass();
            map.put("ntp_delta", Long.valueOf(TimeSyncHelper.LIZJ));
            this.LIZ.put("ntp_delta_last", Long.valueOf(TimeSyncHelper.LIZLLL));
        }
        return this.LIZ;
    }
}
