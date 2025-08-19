package X;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import com.GlobalProxyLancet;
import com.bytedance.bdp.appbase.base.bdptask.BdpPool;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.appbase.core.IAppInfo;
import com.bytedance.bdp.bdpbase.util.IOUtils;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.minigame.merge.appbase.base.info.HostAppInfoUtil;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.minigame.merge.miniapp.feedback.entrance.FAQActivity;
import com.minigame.merge.miniapp.feedback.entrance.vo.FeedbackParam;
import com.minigame.merge.miniapp.util.DateUtils;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.tt.miniapphost.util.StorageUtil;
import java.io.File;
import java.io.IOException;

/* renamed from: X.0JED, reason: invalid class name */
/* loaded from: classes4.dex */
public final class C0JED {
    public static String LIZIZ(Object... objArr) {
        StringBuilder sb = new StringBuilder();
        sb.append(DateUtils.LIZ(System.currentTimeMillis()));
        sb.append(" ");
        for (Object obj : objArr) {
            sb.append(" ");
            if (obj != null) {
                sb.append(obj);
            } else {
                sb.append("null");
            }
        }
        sb.append("\n");
        return sb.toString();
    }

    public static String LIZJ(Context context, String str) {
        return new File(new File(StorageUtil.getExternalCacheDir(context), "bdp/feedback/tmg"), str).getAbsolutePath();
    }

    public static Intent LIZ(Context context, BdpAppContext bdpAppContext) {
        FeedbackParam feedbackParam = new FeedbackParam();
        IAppInfo appInfo = bdpAppContext.getAppInfo();
        if (appInfo.getType() == 2) {
            feedbackParam.n = 2;
            feedbackParam.k = "1234567891";
            feedbackParam.f8301m = "microgame-android";
            feedbackParam.l = "microgame";
        } else if (appInfo.getType() == 7) {
            feedbackParam.n = 7;
            feedbackParam.k = "1234567891";
            feedbackParam.f8301m = "microgame-android";
            feedbackParam.l = "microgame";
        } else {
            feedbackParam.n = 1;
            feedbackParam.l = "microapp";
            feedbackParam.k = "1234567890";
            feedbackParam.f8301m = "microapp-android";
        }
        feedbackParam.p = appInfo.getTtId();
        feedbackParam.q = appInfo.getLaunchFrom();
        feedbackParam.o = appInfo.getVersionType();
        feedbackParam.d = appInfo.getAppId();
        feedbackParam.a = appInfo.getAppName();
        feedbackParam.e = HostAppInfoUtil.getInstance().getInstallId();
        feedbackParam.b = HostAppInfoUtil.getInstance().getChannel();
        feedbackParam.c = HostAppInfoUtil.getInstance().getDeviceId();
        feedbackParam.g = HostAppInfoUtil.getInstance().getAppId();
        feedbackParam.h = HostAppInfoUtil.getInstance().getAppName();
        feedbackParam.f = HostAppInfoUtil.getInstance().getFeedbackKey();
        feedbackParam.i = HostAppInfoUtil.getInstance().getVersionCode();
        feedbackParam.j = HostAppInfoUtil.getInstance().getUpdateVersionCode();
        String uniqueId = bdpAppContext.getUniqueId();
        Intent intent = new Intent(context, (Class<?>) FAQActivity.class);
        intent.putExtra("key_request_param", feedbackParam);
        intent.putExtra("key_unique_id", uniqueId);
        final Activity activity = (Activity) context;
        StringBuilder sb = StringBuilderCache.get();
        sb.append(System.currentTimeMillis());
        sb.append(C491500J9d.LJII());
        final String strRelease = StringBuilderCache.release(sb);
        intent.putExtra("snapshot_file_path", new File(C491500J9d.LJFF(activity), strRelease).getAbsolutePath());
        BdpPool.postIOQuickly(new Runnable() { // from class: X.0J9f
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                byte[] bArrLIZIZ = C491500J9d.LIZIZ(C491500J9d.LJI(activity));
                if (bArrLIZIZ == null) {
                    BdpLogger.e("FeedbackUtil", "screenshot failed");
                }
                Activity activity2 = activity;
                String str = strRelease;
                if (activity2 != null && bArrLIZIZ != null) {
                    try {
                        IOUtils.writeBytesToFile(new File(C491500J9d.LJFF(activity2), str).getAbsolutePath(), bArrLIZIZ);
                        return;
                    } catch (IOException e) {
                        CatcherTrace.reportThrowable(e, "c.mi.me.m.man.SnapshotManager", "saveSnapshotFile", "java/io/IOException", ProfileManager.VERSION);
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                    }
                }
                BdpLogger.e("FeedbackUtil", "screenshot file save failed");
            }
        });
        return intent;
    }
}
