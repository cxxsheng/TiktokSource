package X;

import android.app.Activity;
import android.content.Context;
import android.net.Uri;
import android.widget.ImageView;
import android.widget.TextView;
import com.bytedance.ies.ugc.aweme.category.utils.CommonUtilsKt;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.bytedance.router.SmartRouter;
import com.google.gson.Gson;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.Video;
import com.ss.android.ugc.aweme.hubble.api.ab.HubbleAiNoteExp;
import com.ss.android.ugc.aweme.hubble.api.ab.HubbleAiNoteSharePanelExp;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.sharePlatformApi.ChannelKey;
import com.ss.android.ugc.aweme.sharer.ui.SharePackage;
import com.ss.android.ugc.aweme.sharer.ui.SheetAction;
import java.util.LinkedHashMap;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0e7s, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1080930e7s implements SheetAction {
    public final Activity a;
    public final Aweme b;
    public final String c;
    public final String d = (String) HubbleAiNoteSharePanelExp.LIZ.getValue();
    public final Gson e = new Gson();

    @Override // com.ss.android.ugc.aweme.sharer.ui.SheetAction
    public final boolean badge() {
        return false;
    }

    @Override // com.ss.android.ugc.aweme.sharer.ui.SheetAction
    public final boolean dismissForDisableAction() {
        return false;
    }

    @Override // com.ss.android.ugc.aweme.sharer.ui.SheetAction
    public final int iconId() {
        return R.drawable.__res_0x7f085383;
    }

    @Override // com.ss.android.ugc.aweme.sharer.ui.SheetAction
    public final int labelId() {
        return R.string.__res_0x7f117ffd;
    }

    @Override // com.ss.android.ugc.aweme.sharer.ui.SheetAction
    public final String labelText() {
        return "";
    }

    @Override // com.ss.android.ugc.aweme.sharer.ui.SheetAction
    public final int thinIconId() {
        return R.drawable.__res_0x7f085383;
    }

    @Override // com.ss.android.ugc.aweme.sharer.ui.SheetAction
    public final String key() {
        return ChannelKey.aiNote.getValue();
    }

    @Override // com.ss.android.ugc.aweme.sharer.ui.SheetAction
    public final boolean enable() {
        if (((Boolean) HubbleAiNoteExp.LIZ.getValue()).booleanValue() && !C1020003s3.LIZIZ((String) HubbleAiNoteSharePanelExp.LIZ.getValue())) {
            return true;
        }
        return false;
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
    public final void execute(Context context, SharePackage sharePackage) {
        String aid;
        String desc;
        String str;
        String nickname;
        User author;
        User author2;
        UrlModel avatarMedium;
        Video video;
        UrlModel cover;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(sharePackage, "sharePackage");
        Uri.Builder builderBuildUpon = Uri.parse(this.d).buildUpon();
        Intrinsics.checkNotNull(builderBuildUpon);
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        Aweme aweme = this.b;
        String str2 = "";
        if (aweme == null || (aid = aweme.getAid()) == null) {
            aid = "";
        }
        linkedHashMap.put("aweme_id", aid);
        Aweme aweme2 = this.b;
        if (aweme2 != null && (video = aweme2.getVideo()) != null && (cover = video.getCover()) != null) {
            String json = GsonProtectorUtils.toJson(this.e, cover);
            Intrinsics.checkNotNullExpressionValue(json, "toJson(...)");
            linkedHashMap.put("cover", json);
        }
        Aweme aweme3 = this.b;
        if (aweme3 == null || (desc = aweme3.getDesc()) == null) {
            desc = "";
        }
        linkedHashMap.put("desc", desc);
        Aweme aweme4 = this.b;
        if (aweme4 == null || (str = aweme4.previewTitle) == null) {
            str = "";
        }
        linkedHashMap.put("preview_title", str);
        Aweme aweme5 = this.b;
        if (aweme5 != null && (author2 = aweme5.getAuthor()) != null && (avatarMedium = author2.getAvatarMedium()) != null) {
            String json2 = GsonProtectorUtils.toJson(this.e, avatarMedium);
            Intrinsics.checkNotNullExpressionValue(json2, "toJson(...)");
            linkedHashMap.put("avatar", json2);
        }
        Aweme aweme6 = this.b;
        if (aweme6 == null || (author = aweme6.getAuthor()) == null || (nickname = author.getNickname()) == null) {
            nickname = "";
        }
        linkedHashMap.put("nickname", nickname);
        String str3 = this.c;
        if (str3 != null) {
            str2 = str3;
        }
        linkedHashMap.put("enter_from", str2);
        CommonUtilsKt.LIZLLL(builderBuildUpon, linkedHashMap);
        SmartRouter.buildRoute(this.a, builderBuildUpon.build().toString()).open();
    }

    public C1080930e7s(Activity activity, Aweme aweme, String str) {
        this.a = activity;
        this.b = aweme;
        this.c = str;
    }
}
