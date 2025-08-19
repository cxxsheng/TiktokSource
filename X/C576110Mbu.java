package X;

import android.os.Bundle;
import com.bytedance.commerce.base.string.StringUtilKt;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.aha.util.AhaUtil;
import com.bytedance.im.core.model.Message;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.utils.ThreadUtils;
import com.ss.android.ugc.aweme.emoji.model.IMUrlModel;
import com.ss.android.ugc.aweme.im.sdk.chat.model.ExternalRefInfo;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Mbu, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes6.dex */
public class C576110Mbu {
    public static final /* synthetic */ int LJ = 0;
    public final Message LIZ;
    public final ExternalRefInfo LIZIZ;
    public final int LIZJ;
    public final int LIZLLL;

    public int LIZIZ() {
        return this.LIZJ;
    }

    public int LIZJ() {
        return this.LIZLLL;
    }

    public final boolean LJ() {
        ExternalRefInfo externalRefInfo;
        Integer commentType;
        String localExtValue;
        String commentContent;
        ExternalRefInfo externalRefInfo2 = this.LIZIZ;
        String commentId = null;
        if (externalRefInfo2 != null) {
            commentId = externalRefInfo2.getCommentId();
        }
        if (commentId == null || commentId.length() == 0) {
            return false;
        }
        ExternalRefInfo externalRefInfo3 = this.LIZIZ;
        if ((externalRefInfo3 == null || (commentContent = externalRefInfo3.getCommentContent()) == null || commentContent.length() == 0) && (externalRefInfo = this.LIZIZ) != null && (commentType = externalRefInfo.getCommentType()) != null && commentType.intValue() == 1) {
            return false;
        }
        Message message = this.LIZ;
        if (message == null || (localExtValue = message.getLocalExtValue("is_show_comment")) == null || localExtValue.length() == 0 || Boolean.parseBoolean(localExtValue)) {
            return true;
        }
        return false;
    }

    public String LIZ() {
        boolean zLJIIIIZZ;
        String commentId;
        ExternalRefInfo externalRefInfo;
        String commentContent;
        Message message = this.LIZ;
        if (message != null) {
            zLJIIIIZZ = C1732790v5G.LJIIIIZZ(message);
        } else {
            zLJIIIIZZ = false;
        }
        Integer commentType = null;
        if (!zLJIIIIZZ) {
            return null;
        }
        ExternalRefInfo externalRefInfo2 = this.LIZIZ;
        if (externalRefInfo2 != null) {
            commentId = externalRefInfo2.getCommentId();
        } else {
            commentId = null;
        }
        if (C1748690vUu.LIZ(commentId)) {
            if (LJ()) {
                ExternalRefInfo externalRefInfo3 = this.LIZIZ;
                if (externalRefInfo3 != null) {
                    commentType = externalRefInfo3.getCommentType();
                }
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
                if (externalRefInfo3 != null && (commentContent = externalRefInfo3.getCommentContent()) != null) {
                    return commentContent;
                }
                return "";
            }
            return C817760Vvn.LJFF(R.string.__res_0x7f11443f);
        }
        ExternalRefInfo externalRefInfo4 = this.LIZIZ;
        if (externalRefInfo4 == null || externalRefInfo4.getSceneType() != 9 || (externalRefInfo = this.LIZIZ) == null) {
            return null;
        }
        return externalRefInfo.getTitle();
    }

    public Bundle LIZLLL() {
        String str;
        List<String> urlList;
        Map<String, String> extra;
        String str2;
        String commentId;
        Map<String, String> extra2;
        ExternalRefInfo externalRefInfo = this.LIZIZ;
        IMUrlModel coverUrl = null;
        String commentId2 = null;
        if (externalRefInfo != null && (extra2 = externalRefInfo.getExtra()) != null) {
            str = extra2.get("image_index");
        } else {
            str = null;
        }
        int size = 0;
        if (C1748690vUu.LIZ(str)) {
            try {
                ExternalRefInfo externalRefInfo2 = this.LIZIZ;
                if (externalRefInfo2 != null && (extra = externalRefInfo2.getExtra()) != null && (str2 = extra.get("image_index")) != null) {
                    Integer.parseInt(str2);
                }
            } catch (NumberFormatException e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.bu.cha.msgcell.ref4.sir.ut.ext31", "ggotdetfebun", "java/lang/NumberFormatException", ProfileManager.VERSION);
            }
            Bundle bundle = new Bundle();
            ExternalRefInfo externalRefInfo3 = this.LIZIZ;
            if (externalRefInfo3 != null) {
                coverUrl = externalRefInfo3.getCoverUrl();
            }
            if (coverUrl != null && (urlList = coverUrl.getUrlList()) != null) {
                size = urlList.size();
            }
            if (size > 0) {
                bundle.putSerializable("cover_model_url", coverUrl);
            }
            return bundle;
        }
        ExternalRefInfo externalRefInfo4 = this.LIZIZ;
        if (externalRefInfo4 != null && (commentId = externalRefInfo4.getCommentId()) != null && StringUtilKt.isNotNullOrEmpty(commentId)) {
            size = 1;
        }
        if (size == 0) {
            return null;
        }
        if (LJ()) {
            Bundle bundle2 = new Bundle();
            ExternalRefInfo externalRefInfo5 = this.LIZIZ;
            if (externalRefInfo5 != null) {
                commentId2 = externalRefInfo5.getCommentId();
            }
            bundle2.putString("cid", commentId2);
            bundle2.putInt("comment_list_tab", 1);
            return bundle2;
        }
        ThreadUtils.LIZJ(1000L, new Runnable() { // from class: X.0LV7
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                C1745020vOz.LJII(C1740710vI2.LIZJ(), R.string.__res_0x7f11443f, 0, 12);
            }
        });
        return null;
    }

    public C576110Mbu(Message message, ExternalRefInfo externalRefInfo) {
        this.LIZ = message;
        this.LIZIZ = externalRefInfo;
        AhaUtil.Companion.getClass();
        this.LIZJ = C1865690yXc.LIZ(122.0f);
        this.LIZLLL = C1865690yXc.LIZ(91.5f);
    }
}
