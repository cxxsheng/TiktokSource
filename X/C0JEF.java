package X;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.graphics.Bitmap;
import android.os.Build;
import com.bytedance.bdp.app.miniapp.se.feedback.entrance.FAQActivity;
import com.bytedance.bdp.app.miniapp.se.feedback.entrance.FeedbackParam;
import com.bytedance.bdp.appbase.base.bdptask.BdpTask;
import com.bytedance.bdp.appbase.base.info.BdpAppInfoUtil;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.appbase.core.IAppInfo;
import com.bytedance.bdp.bdpbase.manager.BdpManager;
import com.bytedance.bdp.bdpbase.util.DateUtils;
import com.bytedance.bdp.serviceapi.defaults.snapshot.BdpSnapshotService;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.tt.miniapp.component.nativeview.video.VideoComponentExistsChecker;
import com.tt.miniapp.debug.console.ConsoleService;
import com.tt.miniapp.manager.SnapshotManager;
import com.tt.miniapp.page.MiniAppViewService;
import com.tt.miniapp.util.PageUtil;
import com.tt.miniapphost.util.StorageUtil;
import java.io.File;
import java.util.ArrayList;

/* renamed from: X.0JEF, reason: invalid class name */
/* loaded from: classes4.dex */
public final class C0JEF {
    public static String LIZIZ(Object... objArr) {
        StringBuilder sb = new StringBuilder();
        sb.append(DateUtils.parseDateToSecond(System.currentTimeMillis()));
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
        return new File(new File(StorageUtil.getExternalCacheDir(context), "bdp/feedback/tma"), str).getAbsolutePath();
    }

    public static Intent LIZ(Context context, final BdpAppContext bdpAppContext, final boolean z) {
        final Activity currentActivity;
        FeedbackParam feedbackParam = new FeedbackParam();
        IAppInfo appInfo = bdpAppContext.getAppInfo();
        if (appInfo.getType() == 2) {
            feedbackParam.n = 2;
            feedbackParam.k = "1234567891";
            feedbackParam.f7425m = "microgame-android";
            feedbackParam.l = "microgame";
        } else {
            feedbackParam.n = 1;
            feedbackParam.l = "microapp";
            feedbackParam.k = "1234567890";
            feedbackParam.f7425m = "microapp-android";
        }
        feedbackParam.p = appInfo.getTtId();
        feedbackParam.q = appInfo.getLaunchFrom();
        String[] pathAndQuery = PageUtil.getPathAndQuery(((MiniAppViewService) bdpAppContext.getService(MiniAppViewService.class)).getViewWindowRoot().getCurrentPageUrl());
        feedbackParam.r = pathAndQuery[0];
        feedbackParam.s = pathAndQuery[1];
        feedbackParam.o = appInfo.getVersionType();
        feedbackParam.d = appInfo.getAppId();
        feedbackParam.a = appInfo.getAppName();
        feedbackParam.e = BdpAppInfoUtil.getInstance().getInstallId();
        feedbackParam.b = BdpAppInfoUtil.getInstance().getChannel();
        feedbackParam.c = BdpAppInfoUtil.getInstance().getDeviceId(bdpAppContext.getAppInfo().getAppId());
        feedbackParam.g = BdpAppInfoUtil.getInstance().getAppId();
        feedbackParam.h = BdpAppInfoUtil.getInstance().getAppName();
        feedbackParam.f = BdpAppInfoUtil.getInstance().getFeedbackKey();
        feedbackParam.i = BdpAppInfoUtil.getInstance().getVersionCode();
        feedbackParam.j = BdpAppInfoUtil.getInstance().getUpdateVersionCode();
        String uniqueId = bdpAppContext.getUniqueId();
        Intent intent = new Intent(context, (Class<?>) FAQActivity.class);
        intent.putExtra("key_request_param", feedbackParam);
        intent.putExtra("key_unique_id", uniqueId);
        VideoComponentExistsChecker videoComponentExistsChecker = VideoComponentExistsChecker.INSTANCE;
        boolean zIsTopPageHasVideo = videoComponentExistsChecker.isTopPageHasVideo(bdpAppContext);
        intent.putExtra("has_video", zIsTopPageHasVideo);
        if (zIsTopPageHasVideo) {
            videoComponentExistsChecker.reportVideoPlayStateBeforeFeedback(bdpAppContext);
        }
        if (context instanceof Activity) {
            currentActivity = (Activity) context;
        } else {
            currentActivity = bdpAppContext.getCurrentActivity();
        }
        if (currentActivity != null && Build.VERSION.SDK_INT >= 26) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("createFeedBackSnapshot");
            sb.append(System.currentTimeMillis());
            final String strRelease = StringBuilderCache.release(sb);
            intent.putExtra("snapshot_id", strRelease);
            BdpTask.Builder builder = new BdpTask.Builder();
            builder.onIO();
            builder.runnable(new Runnable() { // from class: X.0J9g
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    ArrayList arrayList;
                    final ConsoleService consoleService = (ConsoleService) bdpAppContext.getService(ConsoleService.class);
                    if (z && consoleService.getEnable()) {
                        arrayList = new ArrayList(1);
                        arrayList.add(new BdpSnapshotService.AbsSnapshotProcessor() { // from class: X.0J9i
                            @Override // com.bytedance.bdp.serviceapi.defaults.snapshot.BdpSnapshotService.AbsSnapshotProcessor
                            public final void beforeSnapshot() {
                                consoleService.onShowConsole();
                            }

                            @Override // com.bytedance.bdp.serviceapi.defaults.snapshot.BdpSnapshotService.AbsSnapshotProcessor
                            public final Bitmap afterSnapshot(Bitmap bitmap) {
                                consoleService.onHideConsole();
                                super.afterSnapshot(bitmap);
                                return bitmap;
                            }
                        });
                    } else {
                        arrayList = null;
                    }
                    BdpSnapshotService.SnapshotResponse snapshotResponseRequestWindowSnapshot = ((BdpSnapshotService) BdpManager.getInst().getService(BdpSnapshotService.class)).requestWindowSnapshot(true, currentActivity.getWindow(), new BdpSnapshotService.SnapshotRequest(Bitmap.Config.ARGB_8888, arrayList));
                    if (snapshotResponseRequestWindowSnapshot.getSuccess()) {
                        byte[] bArrCompressSnapshotPng = SnapshotManager.compressSnapshotPng(snapshotResponseRequestWindowSnapshot.getBitmap());
                        if (bArrCompressSnapshotPng == null) {
                            BdpLogger.e("FeedbackUtil", "requestWindowSnapshot error, compressSnapshotPng failed");
                            return;
                        } else {
                            SnapshotManager.saveSnapshotFile(currentActivity, strRelease, bArrCompressSnapshotPng);
                            return;
                        }
                    }
                    BdpLogger.e("FeedbackUtil", snapshotResponseRequestWindowSnapshot.getErrorMsg());
                }
            });
            builder.start();
        }
        return intent;
    }
}
