package X;

import android.app.Activity;
import android.content.Context;
import android.os.Looper;
import com.GlobalProxyLancet;
import com.bytedance.im.core.utils.IHandle;
import com.bytedance.im.core.utils.IHostUtils;
import com.bytedance.im.core.utils.IIMModuleTag;
import com.bytedance.im.core.utils.IImHandler;
import com.google.gson.Gson;
import com.im.platform.PlatformAbility;
import com.ss.android.ugc.aweme.im.async.MainThreadMonitor2Kt;
import com.ss.android.ugc.aweme.im.monitor.ImExceptionMonitor;
import com.ss.android.ugc.aweme.im.sdk.abtest.ImNetMonitorPageReportSettings;
import com.ss.android.ugc.aweme.im.sdk.abtest.ImNetMonitorReportSettings;
import com.ss.android.ugc.aweme.im.sdk.utils.GsonUtil;
import com.ss.android.ugc.aweme.im.sdk.utils.TimeUtils;
import com.ss.android.ugc.aweme.im.sdk.utils.report.ImNetSceneTagUtil;
import com.ss.android.ugc.aweme.im.service.utils.IMLog2;
import com.ss.android.ugc.aweme.im.thread.CoroutineExecutor;
import com.ss.android.ugc.aweme.im.thread.ImHandler;
import com.ss.android.ugc.aweme.im.thread.ImTask;
import com.ss.android.ugc.aweme.im.thread.ImThreadManager;
import com.ss.android.ugc.aweme.im.thread.ImThreadPoolExecutor;
import com.ss.android.ugc.aweme.utils.ActivityStack;
import com.xiaomi.mipush.sdk.Constants;
import java.io.Serializable;
import java.util.Map;
import java.util.concurrent.BlockingQueue;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import kotlin.Lazy;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.14cy, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes37.dex */
public final class C20348514cy implements IHostUtils {
    public static final C20348514cy LIZ = new C20348514cy();
    public static long LIZIZ;

    @Override // com.bytedance.im.core.utils.IHostUtils
    public final boolean needCheckSecurityVerify(long j) {
        return j == 8405;
    }

    @Override // com.bytedance.im.core.utils.IHostUtils
    public final String getBizTag() {
        return "im";
    }

    @Override // com.bytedance.im.core.utils.IHostUtils
    public final InterfaceC788040Uox getExceptionMonitor() {
        return ImExceptionMonitor.LIZ;
    }

    @Override // com.bytedance.im.core.utils.IHostUtils
    public final ExecutorService getImCoroutineExecutorService() {
        ImThreadManager imThreadManager = ImThreadManager.LIZ;
        return new CoroutineExecutor();
    }

    @Override // com.bytedance.im.core.utils.IHostUtils
    public final long getPageTime() {
        return ImNetSceneTagUtil.LIZIZ();
    }

    @Override // com.bytedance.im.core.utils.IHostUtils
    public final String getSceneTag() {
        return ImNetSceneTagUtil.LIZ();
    }

    @Override // com.bytedance.im.core.utils.IHostUtils
    public final boolean isNetMonitorOpen() {
        return ImNetMonitorReportSettings.LIZ();
    }

    @Override // com.bytedance.im.core.utils.IHostUtils
    public final long getColdBootTs() {
        return PlatformAbility.LIZIZ.getBootLog().LIZIZ();
    }

    @Override // com.bytedance.im.core.utils.IHostUtils
    public final Gson getGson() {
        GsonUtil.LIZ.getClass();
        return GsonUtil.LIZJ();
    }

    @Override // com.bytedance.im.core.utils.IHostUtils
    public final boolean isNetPageMonitorOpen() {
        return ((Boolean) ImNetMonitorPageReportSettings.LIZ.getValue()).booleanValue();
    }

    @Override // com.bytedance.im.core.utils.IHostUtils
    public final String getCurrentActivity() {
        Activity activityLJ = C1740710vI2.LJ();
        if (activityLJ != null) {
            return activityLJ.getClass().getSimpleName();
        }
        return "";
    }

    @Override // com.bytedance.im.core.utils.IHostUtils
    public final long getFirstInstallAppTime() {
        long j = LIZIZ;
        if (j > 0) {
            return j;
        }
        long firstInstallAppTime = PlatformAbility.LIZIZ.getStorage().getFirstInstallAppTime();
        LIZIZ = firstInstallAppTime;
        return firstInstallAppTime;
    }

    @Override // com.bytedance.im.core.utils.IHostUtils
    public final int getMemorySize(Serializable serializable) {
        return C1268210izw.LIZ(0, serializable, false);
    }

    @Override // com.bytedance.im.core.utils.IHostUtils
    public final int getNetWorkType(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return C453660Hjt.LIZ(context, "bpea-im_sdk_ws_ack_network_type");
    }

    @Override // com.bytedance.im.core.utils.IHostUtils
    public final String stampToDate(long j) {
        String strStampToDate = TimeUtils.stampToDate(j);
        Intrinsics.checkNotNullExpressionValue(strStampToDate, "stampToDate(...)");
        return strStampToDate;
    }

    @Override // com.bytedance.im.core.utils.IHostUtils
    public final <T> T monitorTask(String taskName, Function0<? extends T> block) {
        Intrinsics.checkNotNullParameter(taskName, "taskName");
        Intrinsics.checkNotNullParameter(block, "block");
        return (T) C1753510vcg.LIZ(taskName, block);
    }

    @Override // com.bytedance.im.core.utils.IHostUtils
    public final void postTaskAfterBootFinish(String taskName, Function0<?> function0) {
        Intrinsics.checkNotNullParameter(taskName, "taskName");
        ImTask.postTaskAfterBootFinish(taskName, function0);
    }

    @Override // com.bytedance.im.core.utils.IHostUtils
    public final void checkSecurityVerify(String decisionConf, final Function1<? super Boolean, Unit> callback) {
        Intrinsics.checkNotNullParameter(decisionConf, "decisionConf");
        Intrinsics.checkNotNullParameter(callback, "callback");
        Activity validTopActivity = ActivityStack.getValidTopActivity();
        Intrinsics.checkNotNullExpressionValue(validTopActivity, "getValidTopActivity(...)");
        C825540WJx.LIZ(validTopActivity, decisionConf, new C0WJB() { // from class: X.08Bw
            @Override // X.C0WJB
            public final void LIZ(int i, JSONObject jSONObject) {
                callback.invoke(Boolean.FALSE);
            }

            @Override // X.C0WJB
            public final void onSuccess(int i, JSONObject jSONObject) {
                callback.invoke(Boolean.TRUE);
            }
        });
    }

    @Override // com.bytedance.im.core.utils.IHostUtils
    public final void monitorMainThreadOp(String taskName, String str) {
        Intrinsics.checkNotNullParameter(taskName, "taskName");
        Lazy lazy = MainThreadMonitor2Kt.LIZ;
        if (((Boolean) MainThreadMonitor2Kt.LIZIZ.getValue()).booleanValue() && str != null) {
            StringBuilder sb = (StringBuilder) MainThreadMonitor2Kt.LIZ.getValue();
            sb.append(taskName);
            sb.append(Constants.COLON_SEPARATOR);
            sb.append(str);
            sb.append("\n");
        }
    }

    @Override // com.bytedance.im.core.utils.IHostUtils
    public final IImHandler getHandler(Looper looper, IHandle iHandle, boolean z) {
        if (looper == null) {
            looper = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper();
        }
        Intrinsics.checkNotNull(looper);
        return new ImHandler(looper, iHandle, z);
    }

    @Override // com.bytedance.im.core.utils.IHostUtils
    public final void logD(IIMModuleTag tag, String message, Map<String, ? extends Object> map) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        Intrinsics.checkNotNullParameter(message, "message");
        IMLog2.LIZ(tag, message, map);
    }

    @Override // com.bytedance.im.core.utils.IHostUtils
    public final void logI(IIMModuleTag tag, String message, Map<String, ? extends Object> map) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        Intrinsics.checkNotNullParameter(message, "message");
        IMLog2.LJIIJ(tag, message, map);
    }

    @Override // com.bytedance.im.core.utils.IHostUtils
    public final void logE(IIMModuleTag tag, String msg, Throwable th) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        Intrinsics.checkNotNullParameter(msg, "msg");
        if (th != null) {
            IMLog2.LIZLLL(tag, msg, th);
        } else {
            IMLog2.LIZJ(tag, msg);
        }
    }

    @Override // com.bytedance.im.core.utils.IHostUtils
    public final ThreadPoolExecutor getImThreadPoolExecutor(int i, int i2, long j, TimeUnit timeUnit, BlockingQueue<Runnable> blockingQueue, ThreadFactory threadFactory) {
        ImThreadManager imThreadManager = ImThreadManager.LIZ;
        return new ImThreadPoolExecutor(i, i2, j, timeUnit, blockingQueue, threadFactory, ImThreadManager.LIZIZ);
    }
}
