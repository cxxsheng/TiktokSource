package X;

import android.text.SpannableString;
import android.text.TextPaint;
import android.text.method.LinkMovementMethod;
import android.text.style.ClickableSpan;
import android.util.TypedValue;
import android.view.View;
import androidx.lifecycle.MutableLiveData;
import com.GlobalProxyLancet;
import com.bytedance.android.ug.UGFileUtilsKt;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.comment.constants.CommentColorMode;
import com.ss.android.ugc.aweme.comment.experiment.CommentGuideConfigExp;
import com.ss.android.ugc.aweme.comment.model.CommentZeroPanelInfo;
import com.ss.android.ugc.aweme.comment.param.VideoCommentPageParam;
import com.ss.android.ugc.aweme.comment.root.CommentRoot;
import com.ss.android.ugc.aweme.comment.settings.CommentControlUtil;
import com.ss.android.ugc.aweme.comment.ui.commentlist.CommentListStatus;
import com.ss.android.ugc.aweme.comment.util.CommentColorUtil;
import java.util.List;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;

/* renamed from: X.0d9y, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1043790d9y {
    public static final /* synthetic */ int LIZ = 0;

    public static boolean LIZLLL(C1043750d9u c1043750d9u) {
        CommentListStatus commentListStatus;
        MutableLiveData<C1043270d98> mutableLiveData;
        C1043270d98 value;
        if (CommentGuideConfigExp.LIZ()) {
            if (c1043750d9u != null && (mutableLiveData = c1043750d9u.d) != null && (value = mutableLiveData.getValue()) != null) {
                commentListStatus = value.LIZ;
            } else {
                commentListStatus = null;
            }
            if (commentListStatus == CommentListStatus.PUBLISH_GUIDE) {
                return true;
            }
            return false;
        }
        return false;
    }

    public static boolean LIZIZ(VideoCommentPageParam videoCommentPageParam, CommentRoot commentRoot) {
        if (CommentGuideConfigExp.LIZ() && CommentControlUtil.LJ(commentRoot) && !C1047100dFJ.LJFF(videoCommentPageParam, commentRoot) && AccountProxyService.userService().isLogin()) {
            return true;
        }
        return false;
    }

    public static boolean LIZJ(C1043750d9u c1043750d9u, CommentRoot commentRoot, VideoCommentPageParam videoCommentPageParam) {
        CommentZeroPanelInfo commentZeroPanelInfo;
        Integer num;
        if (c1043750d9u != null) {
            commentZeroPanelInfo = c1043750d9u.V;
        } else {
            commentZeroPanelInfo = null;
        }
        if (commentZeroPanelInfo == null || (num = c1043750d9u.W) == null || num.intValue() != 2 || !CommentControlUtil.LJ(commentRoot) || C1047100dFJ.LJFF(videoCommentPageParam, commentRoot)) {
            return false;
        }
        List<Integer> list = C1043220d93.LIZ;
        Integer num2 = c1043750d9u.Z;
        List<Integer> list2 = C1043220d93.LIZ;
        if (CollectionsKt___CollectionsKt.contains(list2, num2)) {
            Integer num3 = c1043750d9u.Z;
            if (!CollectionsKt___CollectionsKt.contains(list2, num3) || num3 == null || num3.intValue() != 1) {
                return false;
            }
        }
        return true;
    }

    public static void LIZ(C1044910dBm configData, String footerText, final CommentColorMode colorMode, final Function0 onClick) {
        Intrinsics.checkNotNullParameter(configData, "configData");
        Intrinsics.checkNotNullParameter(footerText, "footerText");
        Intrinsics.checkNotNullParameter(colorMode, "colorMode");
        Intrinsics.checkNotNullParameter(onClick, "onClick");
        StringBuilder sb = StringBuilderCache.get();
        sb.append(footerText);
        sb.append("点击评论");
        SpannableString spannableString = new SpannableString(StringBuilderCache.release(sb));
        ClickableSpan clickableSpan = new ClickableSpan() { // from class: X.0X2j
            @Override // android.text.style.ClickableSpan
            public final void onClick(View widget) {
                Intrinsics.checkNotNullParameter(widget, "widget");
                onClick.invoke();
            }

            @Override // android.text.style.ClickableSpan, android.text.style.CharacterStyle
            public final void updateDrawState(TextPaint ds) {
                Intrinsics.checkNotNullParameter(ds, "ds");
                ds.setColor(CommentColorUtil.LIZ(UGFileUtilsKt.getContext(), R.color.__res_0x7f0601f2, colorMode));
            }
        };
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_SetSpanLancet_setSpan(spannableString, new C2217808fl(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 10, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), Integer.valueOf(CommentColorUtil.LIZ(UGFileUtilsKt.getContext(), R.color.__res_0x7f0601f2, colorMode)), false, 0.0f), spannableString.length() - 4, spannableString.length(), 34);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_SetSpanLancet_setSpan(spannableString, clickableSpan, spannableString.length() - 4, spannableString.length(), 34);
        configData.LIZIZ = spannableString;
        configData.LJ = LinkMovementMethod.getInstance();
    }
}
