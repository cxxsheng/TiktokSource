package X;

import android.content.Context;
import android.widget.ImageView;
import android.widget.TextView;
import com.bytedance.ies.dmt.ui.toast.DmtToast;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.experiment.DetailVideoAnalyzeLinkSchemaExperiment;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.sharePlatformApi.ChannelKey;
import com.ss.android.ugc.aweme.sharer.ui.SharePackage;
import com.ss.android.ugc.aweme.sharer.ui.SheetAction;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0eG0, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1085970eG0 implements SheetAction {
    public final Aweme a;
    public final String b;
    public final String c;

    @Override // com.ss.android.ugc.aweme.sharer.ui.SheetAction
    public final boolean badge() {
        return false;
    }

    @Override // com.ss.android.ugc.aweme.sharer.ui.SheetAction
    public final boolean dismissForDisableAction() {
        return false;
    }

    @Override // com.ss.android.ugc.aweme.sharer.ui.SheetAction
    public final int labelId() {
        return R.string.__res_0x7f1166d7;
    }

    @Override // com.ss.android.ugc.aweme.sharer.ui.SheetAction
    public final String labelText() {
        return "";
    }

    @Override // com.ss.android.ugc.aweme.sharer.ui.SheetAction
    public final boolean enable() {
        return C02EA.LIZ(this.a);
    }

    @Override // com.ss.android.ugc.aweme.sharer.ui.SheetAction
    public final String key() {
        return ChannelKey.dataAnalysis.getValue();
    }

    @Override // com.ss.android.ugc.aweme.sharer.ui.SheetAction
    public final int thinIconId() {
        return iconId();
    }

    @Override // com.ss.android.ugc.aweme.sharer.ui.SheetAction
    public final int iconId() {
        if (C1083510eC2.LIZ) {
            return R.drawable.__res_0x7f0859bf;
        }
        return R.drawable.__res_0x7f0859a3;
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
        Intrinsics.checkNotNullParameter(context, "context");
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        String aid = this.a.getAid();
        if (aid == null) {
            aid = "";
        }
        eventMapBuilderNewBuilder.appendParam("group_id", aid);
        eventMapBuilderNewBuilder.appendParam("enter_from", this.b);
        eventMapBuilderNewBuilder.appendParam("is_daily", this.a.isStory() ? 1 : 0);
        eventMapBuilderNewBuilder.appendParam("type", "inside_button");
        TrackerAttributionWrapper.mobClickHelperOnEventV3("show_data_analysis", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.share.improve.action.DataAnalysisAction", "com.ss.android.ugc.aweme.share.improve.action.DataAnalysisAction", "onFirstVisibleToUser", "(Landroid/content/Context;)V", "0");
    }

    public C1085970eG0(Aweme aweme, String enterFrom) {
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        this.a = aweme;
        this.b = enterFrom;
        this.c = DetailVideoAnalyzeLinkSchemaExperiment.LIZ(aweme.getAid(), "video_share_panel");
    }

    @Override // com.ss.android.ugc.aweme.sharer.ui.SheetAction
    public final void execute(Context context, SharePackage sharePackage) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(sharePackage, "sharePackage");
        if (!C02EA.LIZ(this.a)) {
            DmtToast.makeNeutralToast(context, context.getResources().getString(R.string.__res_0x7f118002, Integer.valueOf(C02EA.LIZIZ()))).show();
            return;
        }
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        String aid = this.a.getAid();
        if (aid == null) {
            aid = "";
        }
        eventMapBuilderNewBuilder.appendParam("group_id", aid);
        eventMapBuilderNewBuilder.appendParam("enter_from", this.b);
        eventMapBuilderNewBuilder.appendParam("is_daily", this.a.isStory() ? 1 : 0);
        eventMapBuilderNewBuilder.appendParam("type", "inside_button");
        TrackerAttributionWrapper.mobClickHelperOnEventV3("click_data_analysis", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.share.improve.action.DataAnalysisAction", "com.ss.android.ugc.aweme.share.improve.action.DataAnalysisAction", "execute", "(Landroid/content/Context;Lcom/ss/android/ugc/aweme/sharer/ui/SharePackage;)V", "0");
        EventMapBuilder eventMapBuilder = new EventMapBuilder();
        eventMapBuilder.appendParam("enter_from", this.b);
        eventMapBuilder.appendParam("enter_method", "entrance");
        eventMapBuilder.appendParam("groud_id", this.a.getAid());
        TrackerAttributionWrapper.mobClickHelperOnEventV3("enter_dashboard_item_detail", eventMapBuilder.builder(), "com.ss.android.ugc.aweme.share.improve.action.DataAnalysisAction", "com.ss.android.ugc.aweme.share.improve.action.DataAnalysisAction", "execute", "(Landroid/content/Context;Lcom/ss/android/ugc/aweme/sharer/ui/SharePackage;)V", "0");
        C2249061Cth.LIZLLL();
        C2249061Cth.LJFF.LJIIIZ(this.c);
    }
}
