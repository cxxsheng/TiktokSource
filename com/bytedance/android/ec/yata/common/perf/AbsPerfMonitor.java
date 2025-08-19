package com.bytedance.android.ec.yata.common.perf;

import X.C0E62;
import com.bytedance.android.ec.yata.common.log.YaTaLog;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.scene.Scene;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS105S1000000_7;
import kotlin.jvm.internal.ALambdaS183S1100000_7;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes53.dex */
public abstract class AbsPerfMonitor implements Serializable {

    @SerializedName("is_error")
    public boolean isError;

    @SerializedName("net_monitor_info")
    public Map<String, ? extends Object> netMonitorInfo;

    @SerializedName(Scene.SCENE_SERVICE)
    public String scene;

    @SerializedName("nodes")
    public final ConcurrentHashMap<String, TimingNode> timingNodes = new ConcurrentHashMap<>();

    @SerializedName("trigger_source")
    public final PerfTriggerSource triggerSource;

    @SerializedName("trigger_start_time")
    public long triggerStartTime;

    public void beforeReport(Map<String, ? extends Object> map) {
    }

    public abstract String getLogTag();

    public abstract Map<String, Object> getOtherEventData();

    public void updateEventInfo(C0E62 c0e62) {
    }

    public final String getScene$yata_store_release() {
        return this.scene;
    }

    public final long getTriggerStartTime() {
        return this.triggerStartTime;
    }

    public final void setNetMonitorInfo$yata_store_release(Map<String, ? extends Object> map) {
        this.netMonitorInfo = map;
    }

    public final void setTriggerStartTime(long j) {
        this.triggerStartTime = j;
    }

    public final void setScene(String str) {
        String str2 = this.scene;
        if (str2 != null && !StringsKt__StringsKt.isBlank(str2)) {
            YaTaLog yaTaLog = YaTaLog.INSTANCE;
            String logTag = getLogTag();
            ALambdaS183S1100000_7 aLambdaS183S1100000_7 = new ALambdaS183S1100000_7(this, str, 7);
            yaTaLog.getClass();
            YaTaLog.LIZJ(logTag, aLambdaS183S1100000_7);
        }
        this.scene = str;
        YaTaLog.INSTANCE.d(getLogTag(), new ALambdaS105S1000000_7(str, 39));
    }

    /* JADX WARN: Code restructure failed: missing block: B:26:0x014f, code lost:
    
        r19.isError = true;
        r5 = com.bytedance.android.ec.yata.common.log.YaTaLog.INSTANCE;
        r1 = getLogTag();
        r0 = new com.bytedance.android.ec.yata.common.perf.AbsPerfMonitor$checkAndTransformTrackMap$2$1(r4, r3, r2);
        r5.getClass();
        com.bytedance.android.ec.yata.common.log.YaTaLog.LIZJ(r1, r0);
        r2 = new X.C0E6R();
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void report(com.bytedance.android.ec.yata.common.biz.IYaTaInstance r20) {
        /*
            Method dump skipped, instructions count: 499
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.ec.yata.common.perf.AbsPerfMonitor.report(com.bytedance.android.ec.yata.common.biz.IYaTaInstance):void");
    }

    public AbsPerfMonitor(long j, PerfTriggerSource perfTriggerSource) {
        this.triggerStartTime = j;
        this.triggerSource = perfTriggerSource;
    }

    public final void recodeEnd(final YataPerfNode yataPerfNode, final long j) {
        try {
            final String str = yataPerfNode.LIZ;
            final String str2 = yataPerfNode.LIZIZ;
            final TimingNode timingNode = this.timingNodes.get(str);
            if (timingNode == null) {
                YaTaLog yaTaLog = YaTaLog.INSTANCE;
                String logTag = getLogTag();
                Function0<String> function0 = new Function0<String>() { // from class: com.bytedance.android.ec.yata.common.perf.AbsPerfMonitor$recodeEnd$1$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(0);
                    }

                    @Override // kotlin.jvm.functions.Function0
                    public /* bridge */ /* synthetic */ String invoke() {
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("异常 缺少start node=(");
                        sb.append(str);
                        sb.append(',');
                        sb.append(str2);
                        sb.append(") ");
                        return StringBuilderCache.release(sb);
                    }
                };
                yaTaLog.getClass();
                YaTaLog.LIZJ(logTag, function0);
                this.isError = true;
                return;
            }
            timingNode.setEnd(Long.valueOf(j));
            YaTaLog.INSTANCE.d(getLogTag(), new Function0<String>() { // from class: com.bytedance.android.ec.yata.common.perf.AbsPerfMonitor$recodeEnd$$inlined$runCatching$lambda$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(0);
                }

                @Override // kotlin.jvm.functions.Function0
                public /* bridge */ /* synthetic */ String invoke() {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("结束 name=");
                    sb.append(str2);
                    sb.append("  time=");
                    sb.append(j);
                    sb.append("  duration=");
                    sb.append(timingNode.getDuration());
                    return StringBuilderCache.release(sb);
                }
            });
            Result.m1866constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.e.y.com.per1.AbsPerfMonitor", "recodeEnd", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th));
        }
    }

    public final void recodeStart(final YataPerfNode yataPerfNode, final long j) {
        try {
            final String str = yataPerfNode.LIZ;
            final String str2 = yataPerfNode.LIZIZ;
            if (this.timingNodes.containsKey(str)) {
                YaTaLog yaTaLog = YaTaLog.INSTANCE;
                String logTag = getLogTag();
                Function0<String> function0 = new Function0<String>() { // from class: com.bytedance.android.ec.yata.common.perf.AbsPerfMonitor$recodeStart$1$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(0);
                    }

                    @Override // kotlin.jvm.functions.Function0
                    public /* bridge */ /* synthetic */ String invoke() {
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("异常 重复添加节点 node=(");
                        sb.append(str);
                        sb.append(',');
                        sb.append(str2);
                        sb.append(") ");
                        return StringBuilderCache.release(sb);
                    }
                };
                yaTaLog.getClass();
                YaTaLog.LIZJ(logTag, function0);
                this.isError = true;
            }
            this.timingNodes.put(str, new TimingNode(str, str2, Long.valueOf(j), null));
            YaTaLog.INSTANCE.d(getLogTag(), new Function0<String>() { // from class: com.bytedance.android.ec.yata.common.perf.AbsPerfMonitor$recodeStart$$inlined$runCatching$lambda$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(0);
                }

                @Override // kotlin.jvm.functions.Function0
                public /* bridge */ /* synthetic */ String invoke() {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("开始 ");
                    sb.append(str2);
                    sb.append("  time:");
                    sb.append(j);
                    return StringBuilderCache.release(sb);
                }
            });
            Result.m1866constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.e.y.com.per1.AbsPerfMonitor", "recodeStart", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th));
        }
    }

    public static /* synthetic */ void recodeEnd$default(AbsPerfMonitor absPerfMonitor, YataPerfNode yataPerfNode, long j, int i, Object obj) {
        if (obj == null) {
            if ((i & 2) != 0) {
                j = System.currentTimeMillis();
            }
            absPerfMonitor.recodeEnd(yataPerfNode, j);
            return;
        }
        throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: recodeEnd");
    }

    public static /* synthetic */ void recodeStart$default(AbsPerfMonitor absPerfMonitor, YataPerfNode yataPerfNode, long j, int i, Object obj) {
        if (obj == null) {
            if ((i & 2) != 0) {
                j = System.currentTimeMillis();
            }
            absPerfMonitor.recodeStart(yataPerfNode, j);
            return;
        }
        throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: recodeStart");
    }
}
