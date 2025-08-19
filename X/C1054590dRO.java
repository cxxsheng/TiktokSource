package X;

import android.app.Activity;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.awemeservice.AwemeService;
import com.ss.android.ugc.aweme.comment.model.Comment;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.play.EventTrackingUtils;
import com.ss.android.ugc.aweme.singlecreation.SingleCreationIgnoreTag;
import com.ss.aweme.paas.AwemePaasTargetUtilsKt;
import com.ss.aweme.paas.CallResult;
import com.ss.aweme.paas.CallScope;
import java.util.HashMap;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

@SingleCreationIgnoreTag
/* renamed from: X.0dRO, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1054590dRO {
    public static final /* synthetic */ int LIZ = 0;

    /* JADX WARN: Multi-variable type inference failed */
    public static String LIZJ() {
        CallScope callScope = new CallScope();
        AwemePaasTargetUtilsKt.getCurrentAppTarget();
        if (!callScope.getHasMatched()) {
            callScope.getCallResult().value = "cancel_like_comment";
        }
        return (String) callScope.getCallResult().value;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static String LIZIZ() {
        T t2;
        CallScope callScope = new CallScope();
        AwemePaasTargetUtilsKt.getCurrentAppTarget();
        if (!callScope.getHasMatched()) {
            CallResult callResult = callScope.getCallResult();
            if (AccountProxyService.userService().isLogin()) {
                t2 = "dislike_comment";
            } else {
                t2 = "unlogin_dislike_comment";
            }
            callResult.value = t2;
        }
        return (String) callScope.getCallResult().value;
    }

    public static boolean LJFF(Comment comment) {
        if (comment != null && comment.getText() != null) {
            String text = comment.getText();
            Intrinsics.checkNotNull(text);
            if (text.length() > 100) {
                return true;
            }
            return false;
        }
        return false;
    }

    public static boolean LJI(Comment comment) {
        if (comment.getCommentType() != 304 && comment.getCommentType() != 305 && comment.getCommentType() != 306) {
            return false;
        }
        return true;
    }

    /* JADX WARN: Removed duplicated region for block: B:131:0x02b3  */
    @kotlin.jvm.JvmStatic
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void LJII(X.C1054640dRT r12) {
        /*
            Method dump skipped, instructions count: 747
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1054590dRO.LJII(X.0dRT):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:114:0x0226 A[PHI: r7
      0x0226: PHI (r7v7 android.app.Activity) = (r7v6 android.app.Activity), (r7v9 android.app.Activity) binds: [B:111:0x0218, B:113:0x0224] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:116:0x022f  */
    /* JADX WARN: Removed duplicated region for block: B:120:0x024d  */
    /* JADX WARN: Removed duplicated region for block: B:123:0x0264  */
    /* JADX WARN: Removed duplicated region for block: B:130:0x0282  */
    /* JADX WARN: Removed duplicated region for block: B:133:0x029b  */
    /* JADX WARN: Removed duplicated region for block: B:139:0x02d2  */
    /* JADX WARN: Removed duplicated region for block: B:140:0x02d4  */
    /* JADX WARN: Removed duplicated region for block: B:143:0x0306  */
    /* JADX WARN: Removed duplicated region for block: B:146:0x0311  */
    /* JADX WARN: Removed duplicated region for block: B:149:0x0325  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x0090  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x00d5  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x00f1 A[PHI: r1
      0x00f1: PHI (r1v9 java.lang.String) = (r1v8 java.lang.String), (r1v50 java.lang.String) binds: [B:54:0x00d3, B:64:0x00eb] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:68:0x00f9  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x00fe  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x0117  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x011f  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x01b0  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x01cd A[LOOP:0: B:90:0x01c7->B:92:0x01cd, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:93:0x01e3  */
    /* JADX WARN: Removed duplicated region for block: B:94:0x01e5  */
    /* JADX WARN: Removed duplicated region for block: B:95:0x01e7  */
    /* JADX WARN: Removed duplicated region for block: B:96:0x01ea  */
    @kotlin.jvm.JvmStatic
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void LJIIIZ(X.C1054610dRQ r13) {
        /*
            Method dump skipped, instructions count: 807
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1054590dRO.LJIIIZ(X.0dRQ):void");
    }

    public static EventMapBuilder LIZ(String str, String str2) {
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("enter_from", str);
        eventMapBuilderNewBuilder.appendParam("group_id", str2);
        Aweme awemeById = AwemeService.LJIJI().getAwemeById(str2);
        if (awemeById != null) {
            eventMapBuilderNewBuilder.appendParam("author_id", awemeById.getAuthorUid());
        }
        Intrinsics.checkNotNull(eventMapBuilderNewBuilder);
        return eventMapBuilderNewBuilder;
    }

    public static String LIZLLL(Aweme aweme, String str) {
        try {
            if (Intrinsics.areEqual(str, "compilation_play")) {
                str = "general_search";
            }
            if (aweme != null) {
                return (String) ((HashMap) C0YR2.LIZLLL(aweme, "click_progress_bar", str)).get("search_params");
            }
            return null;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com4.sta1.com365", "gseap", "java/lang/Exception", ProfileManager.VERSION);
            return null;
        }
    }

    public static String LJ(Aweme aweme, String str) {
        Activity currentActivity = AppMonitor.INSTANCE.getCurrentActivity();
        String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = null;
        if (currentActivity == null) {
            return null;
        }
        JSONObject searchParamsFromPipeline = EventTrackingUtils.getSearchParamsFromPipeline(aweme, currentActivity);
        if (searchParamsFromPipeline != null) {
            strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(searchParamsFromPipeline);
        }
        if ((strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString == null || strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString.length() == 0) && str != null && str.length() != 0) {
            return LIZLLL(aweme, str);
        }
        return strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString;
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:112:0x0291  */
    /* JADX WARN: Type inference failed for: r0v63, types: [T, kotlin.Unit] */
    @kotlin.jvm.JvmStatic
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void LJIIIIZZ(boolean r6, java.lang.String r7, com.ss.android.ugc.aweme.comment.root.CommentRoot<?> r8, com.ss.android.ugc.aweme.comment.model.Comment r9, com.ss.android.ugc.aweme.comment.param.VideoCommentPageParam r10, java.lang.String r11) {
        /*
            Method dump skipped, instructions count: 692
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1054590dRO.LJIIIIZZ(boolean, java.lang.String, com.ss.android.ugc.aweme.comment.root.CommentRoot, com.ss.android.ugc.aweme.comment.model.Comment, com.ss.android.ugc.aweme.comment.param.VideoCommentPageParam, java.lang.String):void");
    }
}
