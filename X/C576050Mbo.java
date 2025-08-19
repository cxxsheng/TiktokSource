package X;

import android.os.Bundle;
import android.view.View;
import com.bytedance.commerce.base.string.StringUtilKt;
import com.bytedance.ies.ugc.aha.util.AhaUtil;
import com.bytedance.im.core.model.Message;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.emoji.model.IMUrlModel;
import com.ss.android.ugc.aweme.im.sdk.chat.model.BaseContent;
import com.ss.android.ugc.aweme.im.sdk.chat.model.RefContent;
import com.ss.android.ugc.aweme.im.sdk.chat.refactor.ref.model.RefMsgHint;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* renamed from: X.0Mbo, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes6.dex */
public class C576050Mbo {
    public final RefContent LIZ;
    public final Message LIZIZ;
    public final View LIZJ;
    public final int LIZLLL;
    public final int LJ;

    public int LIZIZ() {
        return this.LIZLLL;
    }

    public int LIZJ() {
        return this.LJ;
    }

    public Bundle LIZLLL() {
        String str;
        String commentId;
        IMUrlModel coverUrl;
        List<String> urlList;
        Map<String, String> extra;
        RefContent refContent = this.LIZ;
        String commentId2 = null;
        if (refContent != null && (extra = refContent.getExtra()) != null) {
            str = extra.get("image_index");
        } else {
            str = null;
        }
        if (C1748690vUu.LIZ(str)) {
            Bundle bundle = new Bundle();
            RefContent refContent2 = this.LIZ;
            if (refContent2 != null && (coverUrl = refContent2.getCoverUrl()) != null && (urlList = coverUrl.getUrlList()) != null && urlList.size() > 0) {
                bundle.putSerializable("cover_model_url", coverUrl);
            }
            return bundle;
        }
        RefContent refContent3 = this.LIZ;
        if (refContent3 != null && (commentId = refContent3.getCommentId()) != null && StringUtilKt.isNotNullOrEmpty(commentId)) {
            if (LJ()) {
                Bundle bundle2 = new Bundle();
                RefContent refContent4 = this.LIZ;
                if (refContent4 != null) {
                    commentId2 = refContent4.getCommentId();
                }
                bundle2.putString("cid", commentId2);
                bundle2.putInt("comment_list_tab", 1);
                return bundle2;
            }
            View view = this.LIZJ;
            if (view != null) {
                TimonTransmit.android_view_View_postDelayed(view, new Runnable() { // from class: X.0LVA
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        C1745020vOz.LJII(C1740710vI2.LIZJ(), R.string.__res_0x7f11443f, 0, 12);
                    }
                }, 1000L);
                return null;
            }
        }
        return null;
    }

    public final boolean LJ() {
        RefContent refContent;
        Integer commentType;
        String localExtValue;
        String commentContent;
        RefContent refContent2 = this.LIZ;
        String commentId = null;
        if (refContent2 != null) {
            commentId = refContent2.getCommentId();
        }
        if (commentId == null || commentId.length() == 0) {
            return false;
        }
        RefContent refContent3 = this.LIZ;
        if ((refContent3 == null || (commentContent = refContent3.getCommentContent()) == null || commentContent.length() == 0) && (refContent = this.LIZ) != null && (commentType = refContent.getCommentType()) != null && commentType.intValue() == 1) {
            return false;
        }
        Message message = this.LIZIZ;
        if (message == null || (localExtValue = message.getLocalExtValue("is_show_comment")) == null || localExtValue.length() == 0 || Boolean.parseBoolean(localExtValue)) {
            return true;
        }
        return false;
    }

    public String LIZ(RefMsgHint refMsgHint) {
        RefContent refContent;
        Message currentMsg;
        Intrinsics.checkNotNullParameter(refMsgHint, "refMsgHint");
        BaseContent refMsgContent = refMsgHint.getRefMsgContent();
        if (!(refMsgContent instanceof RefContent) || (refContent = (RefContent) refMsgContent) == null || (currentMsg = refMsgHint.getCurrentMsg()) == null || !C1732790v5G.LJIIIIZZ(currentMsg)) {
            return null;
        }
        if (C1748690vUu.LIZ(refContent.getCommentId())) {
            if (LJ()) {
                Integer commentType = refContent.getCommentType();
                if (commentType != null) {
                    if (commentType.intValue() == 4) {
                        String strLJFF = C817760Vvn.LJFF(R.string.__res_0x7f114441);
                        Intrinsics.checkNotNullExpressionValue(strLJFF, "getString(...)");
                        return strLJFF;
                    }
                    if (commentType.intValue() == 3) {
                        String strLJFF2 = C817760Vvn.LJFF(R.string.__res_0x7f11443d);
                        Intrinsics.checkNotNullExpressionValue(strLJFF2, "getString(...)");
                        return strLJFF2;
                    }
                    if (commentType.intValue() == 2) {
                        String strLJFF3 = C817760Vvn.LJFF(R.string.__res_0x7f114440);
                        Intrinsics.checkNotNullExpressionValue(strLJFF3, "getString(...)");
                        return strLJFF3;
                    }
                }
                String commentContent = refContent.getCommentContent();
                if (commentContent != null) {
                    return commentContent;
                }
                return "";
            }
            return C817760Vvn.LJFF(R.string.__res_0x7f11443f);
        }
        if (refContent.getSceneType() != 9) {
            return null;
        }
        return refContent.getTitle();
    }

    public C576050Mbo(RefContent refContent, Message message, View view) {
        this.LIZ = refContent;
        this.LIZIZ = message;
        this.LIZJ = view;
        AhaUtil.Companion.getClass();
        this.LIZLLL = C1865690yXc.LIZ(122.0f);
        this.LJ = C1865690yXc.LIZ(91.5f);
    }
}
