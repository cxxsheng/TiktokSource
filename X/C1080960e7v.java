package X;

import android.app.Activity;
import android.content.Context;
import android.os.Bundle;
import android.widget.ImageView;
import android.widget.TextView;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.comment.CommentServiceImpl;
import com.ss.android.ugc.aweme.comment.services.CommentService;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.sharer.ui.SharePackage;
import com.ss.android.ugc.aweme.sharer.ui.SheetAction;
import java.util.LinkedHashMap;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0e7v, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1080960e7v implements SheetAction {
    public final Aweme a;
    public final String b;

    @Override // com.ss.android.ugc.aweme.sharer.ui.SheetAction
    public final boolean badge() {
        return false;
    }

    @Override // com.ss.android.ugc.aweme.sharer.ui.SheetAction
    public final boolean dismissForDisableAction() {
        return false;
    }

    @Override // com.ss.android.ugc.aweme.sharer.ui.SheetAction
    public final boolean enable() {
        return true;
    }

    @Override // com.ss.android.ugc.aweme.sharer.ui.SheetAction
    public final String key() {
        return "reward";
    }

    @Override // com.ss.android.ugc.aweme.sharer.ui.SheetAction
    public final int labelId() {
        return R.string.__res_0x7f1176ad;
    }

    @Override // com.ss.android.ugc.aweme.sharer.ui.SheetAction
    public final String labelText() {
        return "";
    }

    @Override // com.ss.android.ugc.aweme.sharer.ui.SheetAction
    public final int thinIconId() {
        return iconId();
    }

    @Override // com.ss.android.ugc.aweme.sharer.ui.SheetAction
    public final int iconId() {
        if (C1083510eC2.LIZ) {
            return R.drawable.__res_0x7f081467;
        }
        return R.drawable.__res_0x7f0859b5;
    }

    @Override // com.ss.android.ugc.aweme.sharer.ui.SheetAction
    public final void setLabel(TextView textView) {
        C0M60.LIZ(this, textView);
    }

    @Override // com.ss.android.ugc.aweme.sharer.ui.SheetAction
    public final void onFirstVisibleToUser(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
    }

    @Override // com.ss.android.ugc.aweme.sharer.ui.SheetAction
    public final void onIconViewAttachedToWindow(ImageView iconView) {
        Intrinsics.checkNotNullParameter(iconView, "iconView");
    }

    @Override // com.ss.android.ugc.aweme.sharer.ui.SheetAction
    public final void execute(final Context context, final SharePackage sharePackage) {
        boolean z;
        long jLongValue;
        String str;
        UrlModel avatarThumb;
        List<String> urlList;
        UrlModel avatarThumb2;
        List<String> urlList2;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(sharePackage, "sharePackage");
        if (!AccountProxyService.userService().isLogin()) {
            Activity currentActivity = AppMonitor.INSTANCE.getCurrentActivity();
            String str2 = this.b;
            C0VSS c0vss = new C0VSS();
            c0vss.LIZ.putString("group_id", this.a.getAid());
            AccountProxyService.showLogin(currentActivity, str2, "click_share_button", c0vss.LIZ, new AccountProxyService.OnLoginCallback() { // from class: X.0e7w
                @Override // com.ss.android.ugc.aweme.account.AccountProxyService.OnLoginCallback
                public final /* synthetic */ void onResultCancelled(Bundle bundle) {
                    AccountProxyService.OnLoginCallback.CC.$default$onResultCancelled(this, bundle);
                }

                @Override // com.ss.android.ugc.aweme.account.AccountProxyService.OnLoginCallback
                public final void onResultOK() {
                    this.a.execute(context, sharePackage);
                }
            });
            return;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("author_id", this.a.getSecAuthorUid());
        linkedHashMap.put("item_id", this.a.getAid());
        User author = this.a.getAuthor();
        if (author != null && (avatarThumb2 = author.getAvatarThumb()) != null && (urlList2 = avatarThumb2.getUrlList()) != null && !urlList2.isEmpty()) {
            z = true;
        } else {
            z = false;
        }
        String nickname = null;
        if (z) {
            User author2 = this.a.getAuthor();
            if (author2 != null && (avatarThumb = author2.getAvatarThumb()) != null && (urlList = avatarThumb.getUrlList()) != null) {
                str = urlList.get(0);
            } else {
                str = null;
            }
            linkedHashMap.put("avatar", str);
        }
        User author3 = this.a.getAuthor();
        if (author3 != null) {
            nickname = author3.getNickname();
        }
        linkedHashMap.put("username", nickname);
        linkedHashMap.put("enter_from", this.b);
        linkedHashMap.put("enter_method", "click_share_button");
        CommentService.LIZ.getClass();
        CommentServiceImpl.LLLL().LLJJLIIIJLLLLLLLZ(linkedHashMap);
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        String aid = this.a.getAid();
        if (aid == null) {
            aid = "";
        }
        eventMapBuilderNewBuilder.appendParam("group_id", aid);
        Long l = this.a.authorUserId;
        if (l != null) {
            jLongValue = l.longValue();
        } else {
            jLongValue = 0;
        }
        eventMapBuilderNewBuilder.appendParam("author_id", jLongValue);
        eventMapBuilderNewBuilder.appendParam("enter_from", this.b);
        eventMapBuilderNewBuilder.appendParam("enter_method", "click_share_button");
        TrackerAttributionWrapper.mobClickHelperOnEventV3("click_zanshang_entrance", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.share.improve.action.RewardAction", "com.ss.android.ugc.aweme.share.improve.action.RewardAction", "execute", "(Landroid/content/Context;Lcom/ss/android/ugc/aweme/sharer/ui/SharePackage;)V", "0");
    }

    public C1080960e7v(Activity activity, Aweme aweme, String enterFrom) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        this.a = aweme;
        this.b = enterFrom;
    }
}
