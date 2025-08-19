package X;

import android.content.Context;
import android.net.Uri;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.router.SmartRouter;
import com.ss.android.ugc.aweme.poi.model.feed.PoiUgcFeedItem;
import com.ss.android.ugc.aweme.poi.model.feed.ReplyGroup;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.08Rk, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes45.dex */
public final class C2159708Rk {
    public static void LIZ(Context context, PoiUgcFeedItem poiUgcFeedItem) {
        String replyListScheme;
        boolean z;
        String str;
        String mobParams;
        Object objCreateFailure;
        ReplyGroup replyGroup;
        Long replyCntNum;
        ReplyGroup replyGroup2;
        ReplyGroup replyGroup3;
        Intrinsics.checkNotNullParameter(context, "context");
        String replyListScheme2 = null;
        if (poiUgcFeedItem != null && (replyGroup3 = poiUgcFeedItem.getReplyGroup()) != null) {
            replyListScheme = replyGroup3.getReplyListScheme();
        } else {
            replyListScheme = null;
        }
        if (C041T.LIZ(replyListScheme)) {
            if (poiUgcFeedItem != null && (replyGroup2 = poiUgcFeedItem.getReplyGroup()) != null) {
                replyListScheme2 = replyGroup2.getReplyListScheme();
            }
            Uri.Builder builderBuildUpon = Uri.parse(replyListScheme2).buildUpon();
            if (poiUgcFeedItem != null && (replyGroup = poiUgcFeedItem.getReplyGroup()) != null && (replyCntNum = replyGroup.getReplyCntNum()) != null && replyCntNum.longValue() == 0) {
                z = true;
            } else {
                z = false;
            }
            if (z) {
                str = ProfileManager.VERSION;
            } else {
                str = "0";
            }
            builderBuildUpon.appendQueryParameter("show_keyboard", str);
            if (poiUgcFeedItem != null && (mobParams = poiUgcFeedItem.getMobParams()) != null && mobParams.length() != 0) {
                try {
                    objCreateFailure = builderBuildUpon.appendQueryParameter("mob_params", Uri.encode(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(new JSONObject(mobParams))));
                    Result.m1866constructorimpl(objCreateFailure);
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.s.a.u.aw.p.ui.de.com3.poi160", "oprep2di", "java/lang/Throwable", ProfileManager.VERSION);
                    objCreateFailure = ResultKt.createFailure(th);
                    Result.m1866constructorimpl(objCreateFailure);
                }
                Result.m1865boximpl(objCreateFailure);
            }
            SmartRouter.buildRoute(context, builderBuildUpon.build().toString()).open();
        }
    }
}
