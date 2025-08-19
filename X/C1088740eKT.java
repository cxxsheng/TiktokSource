package X;

import android.content.Context;
import android.text.TextUtils;
import android.widget.ImageView;
import android.widget.TextView;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.account.service.AccountService;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.closefriends.service.MomentService;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.familiar.feed.api.FeedPinchService;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feedliveshare.api.service.IManageRoomService;
import com.ss.android.ugc.aweme.sharePlatformApi.ChannelKey;
import com.ss.android.ugc.aweme.sharer.ui.SharePackage;
import com.ss.android.ugc.aweme.sharer.ui.SheetAction;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0eKT, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1088740eKT implements SheetAction {
    public static final String d = ChannelKey.playRemote.getValue();
    public final String a;
    public final Aweme b;
    public String c;

    @Override // com.ss.android.ugc.aweme.sharer.ui.SheetAction
    public final boolean badge() {
        return false;
    }

    @Override // com.ss.android.ugc.aweme.sharer.ui.SheetAction
    public final boolean dismissForDisableAction() {
        return false;
    }

    @Override // com.ss.android.ugc.aweme.sharer.ui.SheetAction
    public final String labelText() {
        return "";
    }

    @Override // com.ss.android.ugc.aweme.sharer.ui.SheetAction
    public final String key() {
        return d;
    }

    @Override // com.ss.android.ugc.aweme.sharer.ui.SheetAction
    public final int thinIconId() {
        return iconId();
    }

    @Override // com.ss.android.ugc.aweme.sharer.ui.SheetAction
    public final int iconId() {
        if (C1083510eC2.LIZ) {
            return R.drawable.__res_0x7f0859ce;
        }
        return R.drawable.__res_0x7f08598f;
    }

    @Override // com.ss.android.ugc.aweme.sharer.ui.SheetAction
    public final int labelId() {
        if (C1083510eC2.LIZ) {
            return R.string.__res_0x7f118111;
        }
        return R.string.__res_0x7f1180bc;
    }

    @Override // com.ss.android.ugc.aweme.sharer.ui.SheetAction
    public final boolean enable() {
        if (!C1694890u68.LIZIZ(this.b) && !this.b.isPaidSeries() && !this.b.isLimitedFreeSeries()) {
            return true;
        }
        return false;
    }

    @Override // com.ss.android.ugc.aweme.sharer.ui.SheetAction
    public final void setLabel(TextView textView) {
        C0M60.LIZ(this, textView);
    }

    @Override // com.ss.android.ugc.aweme.sharer.ui.SheetAction
    public final void onIconViewAttachedToWindow(ImageView iconView) {
        Intrinsics.checkNotNullParameter(iconView, "iconView");
    }

    @Override // com.ss.android.ugc.aweme.sharer.ui.SheetAction
    public final void onFirstVisibleToUser(Context context) {
        String str;
        Intrinsics.checkNotNullParameter(context, "context");
        String curUserId = AccountService.LIZLLL().userService().getCurUserId();
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        if (TextUtils.equals(this.a, "chat")) {
            str = "chat_video";
        } else {
            str = this.a;
            if (str == null) {
                str = "";
            }
        }
        eventMapBuilderNewBuilder.appendParam("enter_from", str);
        eventMapBuilderNewBuilder.appendParam("function_type", "co_play_watch");
        eventMapBuilderNewBuilder.appendParam("anchor_id", curUserId);
        eventMapBuilderNewBuilder.appendParam("event_page", this.c);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("livesdk_co_play_icon_show", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.share.improve.action.FlsEntranceAction", "com.ss.android.ugc.aweme.share.improve.action.FlsEntranceAction", "onFirstVisibleToUser", "(Landroid/content/Context;)V", "0");
    }

    public C1088740eKT(String str, Aweme mAweme) {
        Intrinsics.checkNotNullParameter(mAweme, "mAweme");
        this.a = str;
        this.b = mAweme;
        this.c = "share_panel";
    }

    @Override // com.ss.android.ugc.aweme.sharer.ui.SheetAction
    public final void execute(Context context, SharePackage sharePackage) {
        String str;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(sharePackage, "sharePackage");
        IManageRoomService iManageRoomServiceLJIIJJI = C14BS.LIZIZ.LJIIJJI();
        C14K2 c14k2 = new C14K2();
        if (C21629519e6.LJIJI(this.b)) {
            MomentService.INSTANCE.LJJJI().LIZIZ();
        } else {
            c14k2.LIZJ = sharePackage.getExtras().getString("aid");
            Aweme aweme = this.b;
            c14k2.LJ = aweme;
            c14k2.LIZLLL = Integer.valueOf(aweme.getAwemeType());
        }
        c14k2.LIZ = TextUtils.equals(this.a, "chat");
        C19273510Lq c19273510Lq = new C19273510Lq();
        c19273510Lq.LIZ = this.a;
        String str2 = "trans_layer";
        if (Intrinsics.areEqual(sharePackage.getExtras().getString("enter_method", ""), "long_press")) {
            str = "trans_layer";
        } else {
            str = "share_panel";
        }
        c19273510Lq.LIZIZ = str;
        c19273510Lq.LJ = "homepage_hot";
        c14k2.LIZIZ = c19273510Lq;
        iManageRoomServiceLJIIJJI.LIZJ(context, c14k2);
        String curUserId = AccountService.LIZLLL().userService().getCurUserId();
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("enter_from", this.a);
        eventMapBuilderNewBuilder.appendParam("function_type", "co_play_watch");
        eventMapBuilderNewBuilder.appendParam("anchor_id", curUserId);
        if (!Intrinsics.areEqual(sharePackage.getExtras().getString("enter_method", ""), "long_press")) {
            str2 = "share_panel";
        }
        eventMapBuilderNewBuilder.appendParam("event_page", str2);
        eventMapBuilderNewBuilder.appendParam("tab_name", "");
        eventMapBuilderNewBuilder.appendParam("pinch_zoom", FeedPinchService.INSTANCE.isFromPinchStableView(context, this.a, this.b));
        TrackerAttributionWrapper.mobClickHelperOnEventV3("livesdk_co_play_icon_click", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.share.improve.action.FlsEntranceAction", "com.ss.android.ugc.aweme.share.improve.action.FlsEntranceAction", "execute", "(Landroid/content/Context;Lcom/ss/android/ugc/aweme/sharer/ui/SharePackage;)V", "0");
    }
}
