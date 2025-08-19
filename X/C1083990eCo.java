package X;

import android.content.Context;
import android.widget.ImageView;
import android.widget.TextView;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.share.ShareProxyService;
import com.ss.android.ugc.aweme.sharer.ui.SharePackage;
import com.ss.android.ugc.aweme.sharer.ui.SheetAction;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0eCo, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1083990eCo implements SheetAction {
    public C1084000eCp a;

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
        return R.drawable.__res_0x7f0859e9;
    }

    @Override // com.ss.android.ugc.aweme.sharer.ui.SheetAction
    public final String key() {
        return "copy_command";
    }

    @Override // com.ss.android.ugc.aweme.sharer.ui.SheetAction
    public final int labelId() {
        return R.string.__res_0x7f118072;
    }

    @Override // com.ss.android.ugc.aweme.sharer.ui.SheetAction
    public final String labelText() {
        return "";
    }

    @Override // com.ss.android.ugc.aweme.sharer.ui.SheetAction
    public final int thinIconId() {
        return R.drawable.__res_0x7f0859e9;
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
        String authorUid;
        String groupIdForMob;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(sharePackage, "sharePackage");
        String string = context.getString(R.string.__res_0x7f11804d);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        C1084000eCp c1084000eCp = this.a;
        if (c1084000eCp != null) {
            EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
            String str = c1084000eCp.LJIILJJIL;
            String str2 = "";
            if (str == null) {
                str = "";
            }
            eventMapBuilderNewBuilder.appendParam("enter_from", str);
            eventMapBuilderNewBuilder.appendParam("enter_method", "click_to_share");
            Aweme aweme = c1084000eCp.LJIIL;
            if (aweme == null || (authorUid = aweme.getAuthorUid()) == null) {
                authorUid = "";
            }
            eventMapBuilderNewBuilder.appendParam("author_id", authorUid);
            Aweme aweme2 = c1084000eCp.LJIIL;
            if (aweme2 != null && (groupIdForMob = aweme2.getGroupIdForMob()) != null) {
                str2 = groupIdForMob;
            }
            eventMapBuilderNewBuilder.appendParam("group_id", str2);
            String str3 = c1084000eCp.LJIILL;
            if (str3 != null) {
                if (Intrinsics.areEqual(str3, "normal_share") || Intrinsics.areEqual(str3, "click_share_button")) {
                    str3 = "more_button";
                }
                eventMapBuilderNewBuilder.appendParam("enter_type", str3);
            }
            TrackerAttributionWrapper.mobClickHelperOnEventV3("copy_code", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.share.socialpanel.actions.CopyCommandAction", "com.ss.android.ugc.aweme.share.socialpanel.actions.CopyCommandAction", "mobCopyCode", "(Ljava/lang/String;Lcom/ss/android/ugc/aweme/backflow/CommandShareData;)V", "0");
            ShareProxyService.shareService().startCommandShare(c1084000eCp, string);
        }
    }
}
