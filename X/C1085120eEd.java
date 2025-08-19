package X;

import android.content.Context;
import android.widget.ImageView;
import android.widget.TextView;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.commercialize.log.AdLogService;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAdExtensions;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.sharePlatformApi.ChannelKey;
import com.ss.android.ugc.aweme.sharer.ui.SharePackage;
import com.ss.android.ugc.aweme.sharer.ui.SheetAction;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0eEd, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1085120eEd implements SheetAction {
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
    public final int iconId() {
        return R.drawable.__res_0x7f0830a0;
    }

    @Override // com.ss.android.ugc.aweme.sharer.ui.SheetAction
    public final int labelId() {
        return R.string.__res_0x7f118083;
    }

    @Override // com.ss.android.ugc.aweme.sharer.ui.SheetAction
    public final String labelText() {
        return "";
    }

    @Override // com.ss.android.ugc.aweme.sharer.ui.SheetAction
    public final int thinIconId() {
        return R.drawable.__res_0x7f0830a0;
    }

    @Override // com.ss.android.ugc.aweme.sharer.ui.SheetAction
    public final String key() {
        return ChannelKey.searchDislike.getValue();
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

    public C1085120eEd(Aweme aweme, String tag) {
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        Intrinsics.checkNotNullParameter(tag, "tag");
        this.a = aweme;
        this.b = tag;
    }

    @Override // com.ss.android.ugc.aweme.sharer.ui.SheetAction
    public final void execute(Context context, SharePackage sharePackage) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(sharePackage, "sharePackage");
        C1IUN.LIZJ.LLLLLLZ(context, this.a, "ad_dislike", this.b);
        if (this.a.isAd()) {
            String uid = null;
            C19818112Zc c19818112ZcLJ = AdLogService.LJI().LJ(this.b, AwemeRawAdExtensions.LIZIZ(this.a), "otherclick", null);
            c19818112ZcLJ.LIZLLL("dislike_share", "refer");
            User author = this.a.getAuthor();
            if (author != null) {
                uid = author.getUid();
            }
            c19818112ZcLJ.LIZJ(uid, "author_id");
            c19818112ZcLJ.LJIIIZ();
        }
    }
}
