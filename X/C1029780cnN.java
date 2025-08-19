package X;

import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.JsonSyntaxException;
import com.ss.android.ugc.aweme.comment.param.VideoCommentPageParam;
import com.ss.android.ugc.aweme.comment.root.CommentRoot;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.poi.model.PoiTradeGoodsLifeComment;
import com.ss.android.ugc.aweme.utils.GsonUtil;
import com.ss.ugc.aweme.CommonAnchorBasicInfoStruct;
import com.ss.ugc.aweme.CommonAnchorStruct;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0cnN, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1029780cnN {
    @JvmStatic
    public static final Aweme LIZIZ(C1031970cqu serviceParam) {
        Intrinsics.checkNotNullParameter(serviceParam, "serviceParam");
        CommentRoot<?> commentRoot = serviceParam.LIZ;
        if (commentRoot != null) {
            return C1052020dNF.LIZIZ(commentRoot);
        }
        return null;
    }

    @JvmStatic
    public static final String LIZJ(C1031970cqu serviceParam) {
        VideoCommentPageParam videoCommentPageParam;
        Intrinsics.checkNotNullParameter(serviceParam, "serviceParam");
        InterfaceC1028790clm interfaceC1028790clm = serviceParam.LIZJ;
        if (!(interfaceC1028790clm instanceof VideoCommentPageParam) || (videoCommentPageParam = (VideoCommentPageParam) interfaceC1028790clm) == null) {
            return null;
        }
        return videoCommentPageParam.getEventType();
    }

    @JvmStatic
    public static final PoiTradeGoodsLifeComment LIZ(CommonAnchorStruct anchorInfo) {
        String str;
        Intrinsics.checkNotNullParameter(anchorInfo, "anchorInfo");
        try {
            CommonAnchorBasicInfoStruct commonAnchorBasicInfoStruct = anchorInfo.basicInfo;
            if (commonAnchorBasicInfoStruct != null) {
                str = commonAnchorBasicInfoStruct.extra;
            } else {
                str = null;
            }
            return (PoiTradeGoodsLifeComment) GsonUtil.fromJson(str, PoiTradeGoodsLifeComment.class);
        } catch (JsonSyntaxException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.p.an.ut.com354", "gancd", "com/google/gson/JsonSyntaxException", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            return null;
        }
    }
}
