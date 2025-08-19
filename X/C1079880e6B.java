package X;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import android.text.TextUtils;
import androidx.fragment.app.FragmentActivity;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.comment.model.Comment;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.im.IMProxy;
import com.ss.android.ugc.aweme.im.sdk.providedservices.ExternalIMServiceImpl;
import com.ss.android.ugc.aweme.im.service.model.IMUser;
import com.ss.android.ugc.aweme.im.service.model.UIParams;
import com.ss.android.ugc.aweme.im.service.service.IExternalShareService;
import com.ss.android.ugc.aweme.im.service.share.callback.SimpleImShareCallback;
import com.ss.android.ugc.aweme.interaction.mention.feed.ui.widget.quick.MentionFeedBottomMessageV3EmojiPresenter$bindFastEmoji$1$callback$1;
import com.ss.android.ugc.aweme.music.model.Music;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.services.IExternalService;
import com.ss.android.ugc.aweme.userservice.api.UserNameUtils;
import java.io.Serializable;
import java.util.HashMap;
import java.util.Map;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.ALambdaS497S0200000_24;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0e6B, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1079880e6B {
    public static final /* synthetic */ int LIZJ = 0;
    public InterfaceC1659530tB6 LIZ;
    public final IExternalShareService LIZIZ;

    public C1079880e6B() {
        IExternalShareService shareService = IMProxy.get().getShareService();
        Intrinsics.checkNotNullExpressionValue(shareService, "<get-shareService>(...)");
        this.LIZIZ = shareService;
    }

    public final void LIZ(Comment comment, Aweme aweme, User user) {
        String string;
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        Intrinsics.checkNotNullParameter(user, "user");
        Intent intent = new Intent();
        intent.putExtra("shoot_way", "im_story");
        intent.putExtra("to_user_id", user.getUid());
        UrlModel avatarThumb = user.getAvatarThumb();
        if (avatarThumb == null) {
            avatarThumb = new UrlModel();
        }
        intent.putExtra("send_to_user_head", (Serializable) avatarThumb);
        String str = "";
        intent.putExtra("conversation_show_name", UserNameUtils.LIZIZ(user, ""));
        intent.putExtra("enter_from", "mention_feed");
        intent.putExtra("conversation_id", ExternalIMServiceImpl.createIIMServicebyMonsterPlugin(false).getConversationService().LJIJJ(user.getUid()));
        intent.putExtra("finish_activity", false);
        intent.putExtra("is_need_share_complete", true);
        String aid = aweme.getAid();
        if (aid == null) {
            aid = "";
        }
        intent.putExtra("aid", aid);
        String uid = user.getUid();
        if (uid == null) {
            uid = "";
        }
        intent.putExtra("reply_user_uid", uid);
        intent.putExtra("extra_launch_type", 1);
        if (comment != null) {
            String cid = comment.getCid();
            if (cid != null) {
                str = cid;
            }
            intent.putExtra("reply_comment_id", str);
        }
        Music music = aweme.getMusic();
        if (music != null && music.getId() > 0) {
            Music music2 = aweme.getMusic();
            if (music2 != null) {
                string = Long.valueOf(music2.getId()).toString();
            } else {
                string = null;
            }
            intent.putExtra("music_id", string);
        }
        IExternalService.Companion.loadPluginWithDouyinOS().then(new ALambdaS497S0200000_24(this, intent, 122));
    }

    public final void LIZJ(Aweme aweme, User user, SimpleImShareCallback simpleImShareCallback, Map<String, String> logMap, int i) {
        Intrinsics.checkNotNullParameter(logMap, "logMap");
        if (user != null) {
            LIZLLL(aweme, user, null, logMap, i, simpleImShareCallback);
        }
    }

    public final void LIZLLL(Aweme aweme, User user, Comment comment, Map<String, String> logMap, int i, SimpleImShareCallback simpleImShareCallback) {
        Activity activityP;
        FragmentActivity fragmentActivity;
        InterfaceC1733310v66 interfaceC1733310v66LJZL;
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        Intrinsics.checkNotNullParameter(user, "user");
        Intrinsics.checkNotNullParameter(logMap, "logMap");
        InterfaceC1659530tB6 interfaceC1659530tB6 = this.LIZ;
        String text = null;
        if (interfaceC1659530tB6 != null) {
            activityP = interfaceC1659530tB6.getActivityP();
        } else {
            activityP = null;
        }
        if ((activityP instanceof FragmentActivity) && (fragmentActivity = (FragmentActivity) activityP) != null) {
            Bundle bundle = new Bundle();
            if (i == 12) {
                if (comment != null) {
                    text = comment.getText();
                }
                if (!TextUtils.isEmpty(text)) {
                    bundle.putSerializable("comment_data", comment);
                }
            }
            bundle.putSerializable("mob_param_send_message", new HashMap(logMap));
            bundle.putSerializable("mob_param_send_message_response", new HashMap(logMap));
            IMUser iMUserFromUser = IMUser.Companion.fromUser(user);
            UIParams uIParamsLJIIIIZZ = IMProxy.get().getFeedService().LJIIIIZZ(fragmentActivity, aweme);
            if (uIParamsLJIIIIZZ == null || (interfaceC1733310v66LJZL = IMProxy.get().getShareService().LJZL(1)) == null) {
                return;
            }
            C1752380var c1752380var = new C1752380var(interfaceC1733310v66LJZL, i, 5);
            IExternalShareService iExternalShareService = this.LIZIZ;
            C1848030y58 c1848030y58 = new C1848030y58(aweme, uIParamsLJIIIIZZ, c1752380var);
            c1848030y58.LJFF = logMap;
            c1848030y58.LJ = bundle;
            Map<String, String> mutableMap = c1848030y58.LJIIJ;
            if (mutableMap != null) {
                mutableMap.putAll(logMap);
            } else {
                mutableMap = MapsKt__MapsKt.toMutableMap(logMap);
            }
            c1848030y58.LJIIJ = mutableMap;
            iExternalShareService.LJJLIIIJILLIZJL(fragmentActivity, c1848030y58, iMUserFromUser, simpleImShareCallback);
        }
    }

    public final void LIZIZ(Aweme aweme, String content, User user, Comment comment, Map logMap, int i, MentionFeedBottomMessageV3EmojiPresenter$bindFastEmoji$1$callback$1 mentionFeedBottomMessageV3EmojiPresenter$bindFastEmoji$1$callback$1) {
        Activity activityP;
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        Intrinsics.checkNotNullParameter(content, "content");
        Intrinsics.checkNotNullParameter(user, "user");
        Intrinsics.checkNotNullParameter(logMap, "logMap");
        InterfaceC1659530tB6 interfaceC1659530tB6 = this.LIZ;
        String text = null;
        if (interfaceC1659530tB6 != null) {
            activityP = interfaceC1659530tB6.getActivityP();
        } else {
            activityP = null;
        }
        if ((activityP instanceof FragmentActivity) && activityP != null) {
            Bundle bundle = new Bundle();
            if (i == 12) {
                if (comment != null) {
                    text = comment.getText();
                }
                if (!TextUtils.isEmpty(text)) {
                    bundle.putSerializable("comment_data", comment);
                }
            }
            bundle.putSerializable("mob_param_send_message", new HashMap(logMap));
            bundle.putSerializable("mob_param_send_message_response", new HashMap(logMap));
            UIParams uIParamsLJIIIIZZ = IMProxy.get().getFeedService().LJIIIIZZ(activityP, aweme);
            if (uIParamsLJIIIIZZ != null) {
                uIParamsLJIIIIZZ.setEditHintStr(content);
                uIParamsLJIIIIZZ.setEditTextStr(content);
                InterfaceC1733310v66 interfaceC1733310v66LJZL = IMProxy.get().getShareService().LJZL(1);
                if (interfaceC1733310v66LJZL == null) {
                    return;
                }
                C1848030y58 c1848030y58 = new C1848030y58(aweme, uIParamsLJIIIIZZ, new C1752380var(interfaceC1733310v66LJZL, i, 5));
                c1848030y58.LJFF = logMap;
                c1848030y58.LJ = bundle;
                c1848030y58.LJIIJJI = new C1838710xq6(0);
                c1848030y58.LJIIJ = logMap;
                this.LIZIZ.LJJZZI(c1848030y58, IMUser.Companion.fromUser(user), mentionFeedBottomMessageV3EmojiPresenter$bindFastEmoji$1$callback$1);
            }
        }
    }
}
