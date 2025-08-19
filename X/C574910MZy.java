package X;

import android.app.Activity;
import android.content.Context;
import android.os.Bundle;
import android.view.View;
import com.bytedance.im.core.model.Message;
import com.bytedance.im.core.utils.MsgExtKt;
import com.bytedance.memoryx.StringBuilderCache;
import com.im.platform.PlatformAbility;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.im.abtest.IMVideoPlayCacheOnCardClick;
import com.ss.android.ugc.aweme.im.compatible.CommonExtKt;
import com.ss.android.ugc.aweme.im.sdk.abtest.ImCommentShareSetting;
import com.ss.android.ugc.aweme.im.sdk.chat.SessionInfo;
import com.ss.android.ugc.aweme.im.sdk.chat.model.BaseContent;
import com.ss.android.ugc.aweme.im.sdk.chat.model.CommentShareContent;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0MZy, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C574910MZy {
    public static final boolean LIZIZ(UrlModel urlModel) {
        List<String> urlList;
        String uri = null;
        if (urlModel != null) {
            uri = urlModel.getUri();
        }
        if ((uri == null || uri.length() == 0) && (urlModel == null || (urlList = urlModel.getUrlList()) == null || urlList.isEmpty())) {
            return false;
        }
        return true;
    }

    public static final void LIZJ(Message message, String str) {
        String strLIZ;
        C1847680y4Z c1847680y4Z = C1847680y4Z.LIZIZ;
        if (message != null) {
            strLIZ = C1712170uY0.LIZ(message);
        } else {
            strLIZ = null;
        }
        c1847680y4Z.LJIIJJI("chat", "click_share_comment", strLIZ, message, Boolean.TRUE, str, "");
    }

    public static final void LIZ(final Message message, SessionInfo sessionInfo, View view, AbstractC1714740uc9 abstractC1714740uc9, List<Message> messageList) {
        CommentShareContent commentShareContent;
        String str;
        Intrinsics.checkNotNullParameter(message, "<this>");
        Intrinsics.checkNotNullParameter(messageList, "messageList");
        if (sessionInfo == null || view == null) {
            return;
        }
        if (!C1732790v5G.LJIIIIZZ(message)) {
            LIZJ(message, "aweme_invalid");
            return;
        }
        if (!message.isRecalled() && !message.isDeleted()) {
            BaseContent baseContentLIZ = C576640Mcl.LIZ(message);
            if ((baseContentLIZ instanceof CommentShareContent) && (commentShareContent = (CommentShareContent) baseContentLIZ) != null) {
                if (((Boolean) ImCommentShareSetting.LIZJ.getValue()).booleanValue()) {
                    if (abstractC1714740uc9 == null && !MsgExtKt.LIZIZ(message)) {
                        return;
                    }
                    if (IMVideoPlayCacheOnCardClick.LIZ()) {
                        PlatformAbility.LIZIZ.getCommonFeed().LJIJJLI(message, "click_Comment");
                    }
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append(message.getIndex());
                    sb.append("");
                    String strRelease = StringBuilderCache.release(sb);
                    Bundle bundle = new Bundle();
                    bundle.putString("cid", commentShareContent.getCommentId());
                    bundle.putInt("comment_list_tab", 1);
                    PlatformAbility.LIZIZ.getDetailFeed().LJFF();
                    bundle.putInt("comment_unvisible", !CommonExtKt.LJIL(message) ? 1 : 0);
                    C1732450v4i c1732450v4i = new C1732450v4i();
                    c1732450v4i.LIZJ = new InterfaceC1732470v4k() { // from class: X.0Ma0
                        @Override // X.InterfaceC1732470v4k
                        public final void onFailed(String reason) {
                            Intrinsics.checkNotNullParameter(reason, "reason");
                            C574910MZy.LIZJ(message, reason);
                        }
                    };
                    C1732430v4g.LJFF(view, message, strRelease, true, abstractC1714740uc9, sessionInfo, messageList, bundle, false, false, c1732450v4i);
                    return;
                }
                if (sessionInfo.getChatType() == 3) {
                    str = "group";
                } else {
                    str = "private";
                }
                IMLog.i("im_video_play", "enter detail from comment");
                PlatformAbility platformAbility = PlatformAbility.LIZIZ;
                InterfaceC1754250vds legacy = platformAbility.getLegacy();
                Context context = view.getContext();
                Intrinsics.checkNotNull(context, "null cannot be cast to non-null type android.app.Activity");
                InterfaceC1754250vds legacy2 = platformAbility.getLegacy();
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("aweme://aweme/detail/");
                sb2.append(commentShareContent.getAwemeId());
                C0MIK c0mikLJJIJIIJIL = legacy2.LJJIJIIJIL(StringBuilderCache.release(sb2));
                c0mikLJJIJIIJIL.LIZ.LIZIZ("refer", "chat");
                c0mikLJJIJIIJIL.LIZ.LIZIZ("video_from", "from_chat");
                c0mikLJJIJIIJIL.LIZ.LIZIZ("extra_key_im_chat_type", str);
                c0mikLJJIJIIJIL.LIZ.LIZIZ("cid", commentShareContent.getCommentId());
                legacy.LJJIL((Activity) context, c0mikLJJIJIIJIL.LIZIZ());
                return;
            }
            return;
        }
        LIZJ(message, "recalled_or_deleted");
    }
}
