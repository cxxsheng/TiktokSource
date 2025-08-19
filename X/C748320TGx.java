package X;

import android.app.Activity;
import android.content.Context;
import android.os.Bundle;
import android.os.SystemClock;
import androidx.fragment.app.FragmentActivity;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.autoretry.RetryFakeCreationData;
import com.ss.android.ugc.aweme.base.TerminalMonitor;
import com.ss.android.ugc.aweme.draft.model.AwemeDraft;
import com.ss.android.ugc.aweme.feed.mapmode.utils.MapModeKtxKt;
import com.ss.android.ugc.aweme.port.internal.MainActivityCallback;
import com.ss.android.ugc.aweme.scheduler.PublishScheduler;
import com.ss.android.ugc.aweme.shortvideo.edit.VideoPublishEditModel;
import com.ss.android.ugc.aweme.shortvideo.monitor.CreativeMonitorExperiment;
import com.ss.android.ugc.aweme.shortvideo.publish.PublishExtKt;
import com.ss.android.ugc.aweme.shortvideo.publish.RealStartPublishServiceFrom;
import com.ss.android.ugc.aweme.shortvideo.util.ToolsLogUtil;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.ALambdaS143S1100000_18;
import kotlin.jvm.internal.ALambdaS16S1001000_18;
import kotlin.jvm.internal.ALambdaS835S0100000_4;
import kotlin.jvm.internal.ALambdaS902S0100000_18;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.0TGx, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C748320TGx {
    public static final C748320TGx LIZ = new C748320TGx();

    public static void LIZ(String str) {
        C0GHI c0ghi = C0GHI.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("RetryController | ");
        sb.append(str);
        C1G59.LJIILIIL(c0ghi, StringBuilderCache.release(sb));
    }

    @JvmStatic
    public static final C748340TGz LIZIZ(RealStartPublishServiceFrom from, AwemeDraft draft, boolean z, Context context) {
        AwemeDraft awemeDraftLIZIZ;
        Intrinsics.checkNotNullParameter(from, "from");
        Intrinsics.checkNotNullParameter(draft, "draft");
        Bundle bundle = new Bundle();
        if (draft.LLJILLL()) {
            RetryFakeCreationData retryFakeCreationData = new RetryFakeCreationData();
            retryFakeCreationData.getPublishMobData().setRetryPublish(true);
            bundle.putParcelable("extra_infini_publish_args", retryFakeCreationData);
            bundle.putInt("video_type", C749690TMe.LIZ(retryFakeCreationData));
            bundle.putString("shoot_way", draft.LJLZ());
            awemeDraftLIZIZ = null;
        } else {
            VideoPublishEditModel videoPublishEditModelLJJJI = C2268221DjV.LIZ().LJIIZILJ().LJJJI(draft, null, "PublishServiceImpl");
            if (C2268221DjV.LIZ().LJIIZILJ().LJJJJ(videoPublishEditModelLJJJI, false) && context != null) {
                C2268221DjV.LIZ().LJIIZILJ().LJJJJI(context, videoPublishEditModelLJJJI);
                awemeDraftLIZIZ = PublishExtKt.LIZIZ(videoPublishEditModelLJJJI, "to_publish");
            } else {
                awemeDraftLIZIZ = null;
            }
            videoPublishEditModelLJJJI.userClickPublishTime = SystemClock.uptimeMillis();
            videoPublishEditModelLJJJI.isRetryPublish = true;
            bundle.putInt("video_type", 0);
            bundle.putSerializable("extra_video_publish_args", videoPublishEditModelLJJJI);
            bundle.putString("shoot_way", videoPublishEditModelLJJJI.getEditReportModel().getShootWay());
        }
        bundle.putBoolean("parallel_synthesize_upload", true);
        CreativeMonitorExperiment.LJII("performance_publish", new ALambdaS16S1001000_18(draft.LJJIII(), 1, 0));
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("video_type", 0);
            jSONObject.put("retry_publish", 1);
            jSONObject.put("video_upload_type", 1);
            TerminalMonitor.monitorStatusRate("user_publish_success_rate_parallel", -1, jSONObject);
            Result.m1866constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.aut4.ret4", "mdrpub", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th));
        }
        bundle.putBoolean("publish_retry", true);
        C748330TGy c748330TGy = new C748330TGy(bundle, awemeDraftLIZIZ);
        Bundle bundle2 = c748330TGy.LIZ;
        AwemeDraft awemeDraft = c748330TGy.LIZIZ;
        if (awemeDraft != null) {
            draft = awemeDraft;
        }
        String strAddPublishTask = PublishScheduler.addPublishTask(from, bundle2, draft, z);
        PublishScheduler.startCacheTask(false);
        if (strAddPublishTask == null) {
            LIZ("Already In publish, can not start new");
            return null;
        }
        return new C748340TGz(strAddPublishTask, bundle2);
    }

    public final String LIZJ(RealStartPublishServiceFrom from, AwemeDraft draft, Activity activity, String enterFrom, boolean z, boolean z2) {
        boolean z3;
        Intrinsics.checkNotNullParameter(from, "from");
        Intrinsics.checkNotNullParameter(draft, "draft");
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        C749650TMa.LIZ.getClass();
        ArrayList<String> publishingDraftKey = PublishScheduler.getPublishingDraftKey();
        Intrinsics.checkNotNullExpressionValue(publishingDraftKey, "getPublishingDraftKey(...)");
        if ((publishingDraftKey instanceof Collection) && publishingDraftKey.isEmpty()) {
            z3 = false;
        } else {
            Iterator<String> it = publishingDraftKey.iterator();
            while (it.hasNext()) {
                if (Intrinsics.areEqual(it.next(), draft.LJJIJIIJI())) {
                    z3 = true;
                    break;
                }
            }
            z3 = false;
        }
        String str = null;
        if (z3) {
            LIZ("RetryFailed draft id is publishing");
            return null;
        }
        C748340TGz c748340TGzLIZIZ = LIZIZ(from, draft, z, activity);
        if (c748340TGzLIZIZ != null) {
            str = c748340TGzLIZIZ.LIZ;
        }
        LIZ("retryPublish enterFrom:" + enterFrom + " draftCreationId:" + draft.LJJIII() + " publishId:" + str + " hostActivity:" + activity);
        if (z2 && str != null) {
            C2268221DjV.LIZ().LJJJJIZL().getClass();
            if (MainActivityCallback.isProgressHostActivity(activity)) {
                ToolsLogUtil.LIZ("PublishService bindProgressHost direct bind");
                ArrayList arrayList = new ArrayList();
                arrayList.add(str);
                new MainActivityCallback((FragmentActivity) activity, arrayList);
            } else {
                ToolsLogUtil.LIZ("PublishService bindProgressHost post retry event");
                EventBusWrapper.postSticky(new C0TH0(str));
            }
        }
        if (activity instanceof FragmentActivity) {
            MapModeKtxKt.runOnUiThread(this, 0L, new ALambdaS835S0100000_4(activity, 133));
        }
        CreativeMonitorExperiment.LJII("publish_retry", new ALambdaS143S1100000_18(draft, enterFrom, 2));
        CreativeMonitorExperiment.LJII("republish", new ALambdaS902S0100000_18(draft, 12));
        return str;
    }
}
