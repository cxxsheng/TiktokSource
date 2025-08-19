package X;

import com.bytedance.ugc.glue.monitor.UGCMonitor;
import com.ss.android.ugc.aweme.shortvideo.ShortVideoContext;
import com.ss.android.ugc.aweme.shortvideo.model.CommentUtils;
import com.ss.android.ugc.aweme.shortvideo.monitor.CreativeMonitorExperiment;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.ALambdaS893S0100000_9;
import kotlin.jvm.internal.ALambdaS900S0100000_16;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0RJE, reason: invalid class name */
/* loaded from: classes9.dex */
public final class C0RJE {
    public static final /* synthetic */ int LIZ = 0;

    @JvmStatic
    public static final void LIZ(ShortVideoContext shortVideoContext) {
        if (shortVideoContext == null) {
            return;
        }
        if (Intrinsics.areEqual("push", shortVideoContext.getEditReportModel().getShootWay())) {
            CreativeMonitorExperiment.LJFF("shoot", C0T61.LIZIZ(shortVideoContext), new ALambdaS893S0100000_9(shortVideoContext, 580));
        }
        if (Intrinsics.areEqual(UGCMonitor.TYPE_WENDA_ANSWER, shortVideoContext.getEditReportModel().getShootWay()) || Intrinsics.areEqual(UGCMonitor.TYPE_WENDA_QUESTION, shortVideoContext.getEditReportModel().getShootWay())) {
            if (CommentUtils.LIZIZ(shortVideoContext.s)) {
                CreativeMonitorExperiment.LJFF("shoot", C0T61.LIZIZ(shortVideoContext), new ALambdaS900S0100000_16(shortVideoContext, 750));
            } else if (shortVideoContext.f12359t != null) {
                CreativeMonitorExperiment.LJFF("shoot", C0T61.LIZIZ(shortVideoContext), new ALambdaS900S0100000_16(shortVideoContext, 751));
            }
        }
        if ((Intrinsics.areEqual("comment_reply", shortVideoContext.getEditReportModel().getShootWay()) || Intrinsics.areEqual("video_reply", shortVideoContext.getEditReportModel().getShootWay())) && CommentUtils.LIZIZ(shortVideoContext.s)) {
            CreativeMonitorExperiment.LJFF("shoot", C0T61.LIZIZ(shortVideoContext), new ALambdaS900S0100000_16(shortVideoContext, 752));
        }
        if (Intrinsics.areEqual("music_list", shortVideoContext.getEditReportModel().getShootWay()) || Intrinsics.areEqual("musician_personal_homepage", shortVideoContext.getEditReportModel().getShootWay())) {
            CreativeMonitorExperiment.LJFF("shoot", C0T61.LIZIZ(shortVideoContext), new ALambdaS893S0100000_9(shortVideoContext, 581));
        }
        if (C701330RWe.LJJIII(shortVideoContext, true) || (Intrinsics.areEqual("direct_shoot", shortVideoContext.getEditReportModel().getShootWay()) && Intrinsics.areEqual(shortVideoContext.d5, "fast_direct_now"))) {
            CreativeMonitorExperiment.LJFF("shoot", C0T61.LIZIZ(shortVideoContext), new ALambdaS893S0100000_9(shortVideoContext, 582));
        }
    }
}
