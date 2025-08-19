package X;

import Y.ACallableS414S0100000_27;
import android.app.ActivityManager;
import android.app.ApplicationExitInfo;
import android.content.Context;
import android.os.Build;
import android.os.Process;
import bolts.Task;
import com.bytedance.android.live.core.monitor.LiveTracingMonitor;
import com.bytedance.android.livesdk.config.SSettingKey;
import com.bytedance.android.livesdk.crash.TombstoneProtos;
import com.bytedance.android.livesdk.sharedpref.LivePluginProperties;
import com.bytedance.android.livesdk.sharedpref.PluginProperty;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.crash.CrashType;
import com.bytedance.crash.ICrashCallback;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.protobuf.ProtocolStringList;
import com.ss.android.common.util.ToolUtils;
import com.xiaomi.mipush.sdk.MiPushCommandMessage;
import java.io.BufferedReader;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.Reader;
import java.util.List;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.io.ByteStreamsKt;
import kotlin.io.CloseableKt;
import kotlin.io.TextStreamsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Charsets;
import org.json.JSONObject;

/* renamed from: X.1Htu, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes49.dex */
public final class C2376591Htu implements ICrashCallback {
    public static Boolean b;
    public static final C2376591Htu a = new C2376591Htu();
    public static final AtomicBoolean c = new AtomicBoolean(true);

    public static void LIZIZ(Context context) {
        if (context != null && Build.VERSION.SDK_INT >= 30 && ToolUtils.isMainProcess(context)) {
            if (b == null) {
                b = new SSettingKey<Boolean>() { // from class: X.0OkN
                    {
                        Boolean bool = Boolean.FALSE;
                    }
                }.getValue();
            }
            if (Intrinsics.areEqual(b, Boolean.TRUE) && c.getAndSet(false)) {
                Task.callInBackground(new ACallableS414S0100000_27(context.getApplicationContext(), 0));
            }
        }
    }

    public static void LIZ(Context context) throws Throwable {
        ActivityManager activityManager;
        ApplicationExitInfo applicationExitInfo;
        InputStream traceInputStream;
        PluginProperty<Integer> pluginProperty = LivePluginProperties.LJJIJ;
        Integer numLIZ = pluginProperty.LIZ();
        C289910BHu.LJ(pluginProperty, Integer.valueOf(Process.myPid()));
        if (numLIZ.intValue() <= 0) {
            return;
        }
        Object systemService = context.getSystemService("activity");
        Throwable th = null;
        if ((systemService instanceof ActivityManager) && (activityManager = (ActivityManager) systemService) != null) {
            String packageName = context.getPackageName();
            Intrinsics.checkNotNull(numLIZ);
            List<ApplicationExitInfo> historicalProcessExitReasons = activityManager.getHistoricalProcessExitReasons(packageName, numLIZ.intValue(), 1);
            Intrinsics.checkNotNullExpressionValue(historicalProcessExitReasons, "getHistoricalProcessExitReasons(...)");
            if (historicalProcessExitReasons.isEmpty() || (applicationExitInfo = historicalProcessExitReasons.get(0)) == null) {
                return;
            }
            JSONObject jSONObject = new JSONObject();
            jSONObject.put(MiPushCommandMessage.KEY_REASON, applicationExitInfo.getReason());
            JSONObject jSONObject2 = new JSONObject();
            int reason = applicationExitInfo.getReason();
            jSONObject2.put("status", applicationExitInfo.getStatus());
            jSONObject2.put("timestamp", applicationExitInfo.getTimestamp());
            jSONObject2.put("desc", applicationExitInfo.getDescription());
            jSONObject2.put("pss", applicationExitInfo.getPss());
            jSONObject2.put("rss", applicationExitInfo.getRss());
            jSONObject2.put("importance", applicationExitInfo.getImportance());
            if (reason == 6) {
                InputStream traceInputStream2 = applicationExitInfo.getTraceInputStream();
                if (traceInputStream2 != null) {
                    Reader inputStreamReader = new InputStreamReader(traceInputStream2, Charsets.UTF_8);
                    if (!(inputStreamReader instanceof BufferedReader)) {
                        inputStreamReader = new BufferedReader(inputStreamReader, 8192);
                    }
                    try {
                        jSONObject2.put("anr_info", TextStreamsKt.readText(inputStreamReader));
                        CloseableKt.closeFinally(inputStreamReader, null);
                    } catch (Throwable th2) {
                        try {
                            CatcherTrace.reportThrowable(th2, "c.b.a.li.cr.cra7", "pac1i", "java/lang/Throwable", ProfileManager.VERSION);
                        } catch (Throwable th3) {
                            th = th3;
                        }
                        try {
                            throw th2;
                        } catch (Throwable th4) {
                            th = th4;
                            th = th2;
                            CloseableKt.closeFinally(inputStreamReader, th);
                            throw th;
                        }
                    }
                }
            } else if (reason == 5 && Build.VERSION.SDK_INT >= 31 && (traceInputStream = applicationExitInfo.getTraceInputStream()) != null) {
                try {
                    byte[] bytes = ByteStreamsKt.readBytes(traceInputStream);
                    CloseableKt.closeFinally(traceInputStream, null);
                    try {
                        TombstoneProtos.Tombstone from = TombstoneProtos.Tombstone.parseFrom(bytes);
                        StringBuilder sb = new StringBuilder();
                        sb.append("Build fingerprint: ");
                        sb.append(from.getBuildFingerprint());
                        sb.append('\n');
                        ProtocolStringList commandLineList = from.getCommandLineList();
                        if (commandLineList != null) {
                            for (String str : commandLineList) {
                                sb.append("cmd: ");
                                sb.append(str);
                                sb.append('\n');
                            }
                        }
                        TombstoneProtos.Signal signalInfo = from.getSignalInfo();
                        sb.append("signal ");
                        sb.append(signalInfo.getNumber());
                        sb.append(" (");
                        sb.append(signalInfo.getName());
                        sb.append("), code ");
                        sb.append(signalInfo.getCode());
                        sb.append(" (");
                        sb.append(signalInfo.getCodeName());
                        sb.append("), fault addr ");
                        if (signalInfo.getHasFaultAddress()) {
                            sb.append("0x");
                            sb.append(Long.toHexString(signalInfo.getFaultAddress()));
                        } else {
                            sb.append("---");
                        }
                        sb.append('\n');
                        List<TombstoneProtos.Cause> causesList = from.getCausesList();
                        if (causesList != null) {
                            for (TombstoneProtos.Cause cause : causesList) {
                                sb.append("Cause: ");
                                sb.append(cause.getHumanReadable());
                                sb.append('\n');
                            }
                        }
                        String abortMessage = from.getAbortMessage();
                        if (abortMessage != null) {
                            sb.append("abort message: ");
                            sb.append(abortMessage);
                            sb.append('\n');
                        }
                        sb.append("pid: ");
                        sb.append(from.getPid());
                        sb.append(", tid: ");
                        sb.append(from.getTid());
                        sb.append('\n');
                        sb.append("thread count: ");
                        sb.append(from.getThreadsCount());
                        sb.append('\n');
                        TombstoneProtos.Thread thread = from.getThreadsMap().get(Integer.valueOf(from.getTid()));
                        if (thread != null) {
                            sb.append("crash thread name: ");
                            sb.append(thread.getName());
                            sb.append('\n');
                            List<TombstoneProtos.BacktraceFrame> currentBacktraceList = thread.getCurrentBacktraceList();
                            if (currentBacktraceList != null) {
                                for (TombstoneProtos.BacktraceFrame backtraceFrame : currentBacktraceList) {
                                    sb.append(" pc ");
                                    sb.append(Long.toHexString(backtraceFrame.getRelPc()));
                                    sb.append("  ");
                                    sb.append(backtraceFrame.getFileName());
                                    sb.append(" (");
                                    sb.append(backtraceFrame.getFunctionName());
                                    sb.append('+');
                                    sb.append(backtraceFrame.getFunctionOffset());
                                    sb.append(") (BuildId: ");
                                    sb.append(backtraceFrame.getBuildId());
                                    sb.append(")\n");
                                }
                            }
                        } else {
                            sb.append("crash thread not found!\n");
                        }
                        sb.append("\nopen fd count: ");
                        sb.append(from.getOpenFdsCount());
                        sb.append('\n');
                        List<TombstoneProtos.FD> openFdsList = from.getOpenFdsList();
                        if (openFdsList != null) {
                            for (TombstoneProtos.FD fd : openFdsList) {
                                sb.append("fd ");
                                sb.append(fd.getFd());
                                sb.append(": ");
                                sb.append(fd.getPath());
                                sb.append(" (");
                                sb.append(fd.getOwner());
                                sb.append(")\n");
                            }
                        }
                        String string = sb.toString();
                        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
                        jSONObject2.put("tombstone", string);
                    } catch (Throwable th5) {
                        CatcherTrace.reportThrowable(th5, "c.b.a.li.cr.cra7", "pac1i", "java/lang/Throwable", ProfileManager.VERSION);
                    }
                } catch (Throwable th6) {
                    try {
                        CatcherTrace.reportThrowable(th6, "c.b.a.li.cr.cra7", "pac1i", "java/lang/Throwable", ProfileManager.VERSION);
                    } catch (Throwable th7) {
                        th = th7;
                    }
                    try {
                        throw th6;
                    } catch (Throwable th8) {
                        th = th8;
                        th = th6;
                        CloseableKt.closeFinally(traceInputStream, th);
                        throw th;
                    }
                }
            }
            LiveTracingMonitor.LJII("ttlive_last_crash_info", jSONObject, new JSONObject(), jSONObject2);
        }
    }

    @Override // com.bytedance.crash.ICrashCallback
    public final void onCrash(CrashType type, String str, Thread thread) {
        Intrinsics.checkNotNullParameter(type, "type");
        PluginProperty<Integer> pluginProperty = LivePluginProperties.LJJIJ;
        pluginProperty.getClass();
        C289910BHu.LJ(pluginProperty, 0);
    }
}
