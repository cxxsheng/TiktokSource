package X;

import android.app.Activity;
import android.content.Context;
import android.widget.ImageView;
import android.widget.TextView;
import com.bytedance.ies.dmt.ui.toast.DmtToast;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.services.MainServiceImpl;
import com.ss.android.ugc.aweme.sharer.ui.SharePackage;
import com.ss.android.ugc.aweme.sharer.ui.SheetAction;
import com.ss.android.ugc.aweme.sharer.ui.utils.ExtraKey;
import com.ss.ugc.aweme.MusicEditButton;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0eN4, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1090350eN4 implements SheetAction {
    public final Aweme a;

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
        return R.drawable.__res_0x7f0830ba;
    }

    @Override // com.ss.android.ugc.aweme.sharer.ui.SheetAction
    public final String key() {
        return "edit_music";
    }

    @Override // com.ss.android.ugc.aweme.sharer.ui.SheetAction
    public final int labelId() {
        return R.string.__res_0x7f118096;
    }

    @Override // com.ss.android.ugc.aweme.sharer.ui.SheetAction
    public final String labelText() {
        return "";
    }

    @Override // com.ss.android.ugc.aweme.sharer.ui.SheetAction
    public final int thinIconId() {
        return R.drawable.__res_0x7f0830ba;
    }

    @Override // com.ss.android.ugc.aweme.sharer.ui.SheetAction
    public final boolean enable() {
        return C763740Tqr.LIZ();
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

    public C1090350eN4(Aweme aweme) {
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        this.a = aweme;
    }

    @Override // com.ss.android.ugc.aweme.sharer.ui.SheetAction
    public final void execute(Context context, SharePackage sharePackage) {
        String str;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(sharePackage, "sharePackage");
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("group_id", this.a.getAid());
        eventMapBuilderNewBuilder.appendParam("author_id", this.a.getAuthorUid());
        String str2 = "";
        String string = sharePackage.getExtras().getString(ExtraKey.enterFrom.getValue(), "");
        if (string == null) {
            string = "";
        }
        eventMapBuilderNewBuilder.appendParam("enter_from", string);
        eventMapBuilderNewBuilder.appendParam("if_can_click", Boolean.valueOf(C763740Tqr.LIZ()));
        if (C763740Tqr.LIZ()) {
            if (C1347480l3n.LJFF(this.a)) {
                str = "music_drop";
            } else {
                str = "multi_replace";
            }
            eventMapBuilderNewBuilder.appendParam("type", str);
        }
        TrackerAttributionWrapper.mobClickHelperOnEventV3("click_modify_music", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.share.improve.action.EditMusicAction", "com.ss.android.ugc.aweme.share.improve.action.EditMusicAction", "mobClickModifyMusic", "(Lcom/ss/android/ugc/aweme/sharer/ui/SharePackage;)V", "0");
        if (this.a.getMusicEditStatus() == 2) {
            DmtToast.makeNeutralToast(context, R.string.__res_0x7f110bff).show();
            return;
        }
        if (!C1347480l3n.LJFF(this.a)) {
            MusicEditButton musicEditButton = this.a.musicEditButton;
            if (musicEditButton != null) {
                if (!musicEditButton.inMusicEditExpire) {
                    String str3 = musicEditButton.exceedExpireReason;
                    if (str3 != null) {
                        str2 = str3;
                    }
                }
            }
            DmtToast.makeNeutralToast(context, str2).show();
            return;
        }
        MainServiceImpl.createIMainServicebyMonsterPlugin(false).changeBanMusic(this.a, (Activity) context, true, "click_share");
    }
}
