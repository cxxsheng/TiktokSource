package X;

import android.app.Activity;
import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.ui.masklayer2.ActionsManager;
import com.ss.android.ugc.aweme.feed.ui.masklayer2.action.OptionAction;
import com.ss.android.ugc.aweme.im.IMProxy;
import com.ss.android.ugc.aweme.im.sdk.service.ImAwemeDetailService;
import com.ss.android.ugc.aweme.refactor.douyin.share.impl.ShareUtilImpl;
import com.ss.android.ugc.aweme.share.ShareExtService;
import com.ss.android.ugc.aweme.share.ShareProxyService;
import com.ss.android.ugc.aweme.share.improve.action.DownloadAction;
import com.ss.android.ugc.aweme.sharer.ui.SharePackage;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0eNc, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1090690eNc extends OptionAction {
    public final SharePackage h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1090690eNc(ActionsManager actionsManager) {
        super(actionsManager);
        Intrinsics.checkNotNullParameter(actionsManager, "actionsManager");
        this.h = actionsManager.n;
    }

    @Override // com.ss.android.ugc.aweme.feed.ui.masklayer2.action.OptionAction
    public final void LIZ(View v) {
        Intrinsics.checkNotNullParameter(v, "v");
        if (C21629519e6.LJJIZ(this.b)) {
            ((ImAwemeDetailService) IMProxy.get().getAwemeDetailService()).LIZ(this.b, "long_press");
            EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
            eventMapBuilderNewBuilder.appendParam("chat_type", this.h.getExtras().getString("chat_type"));
            eventMapBuilderNewBuilder.appendParam("click_type", "download");
            eventMapBuilderNewBuilder.appendParam("enter_method", this.d);
            TrackerAttributionWrapper.mobClickHelperOnEventV3("click_share_album_content_more_panel", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.feed.ui.masklayer2.action.DownloadAction", "com.ss.android.ugc.aweme.feed.ui.masklayer2.action.DownloadAction", "mobClickShareAlbumContentMorePanel", "()V", "0");
            return;
        }
        C1086980eHd.LIZ = "long_press_download";
        String str = this.d;
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        C1086980eHd.LIZJ = str;
        String str2 = this.c;
        Intrinsics.checkNotNullParameter(str2, "<set-?>");
        C1086980eHd.LIZIZ = str2;
        Aweme aweme = this.b;
        if (aweme != null) {
            ShareExtService shareExtServiceExtService = ShareProxyService.extService();
            Context context = v.getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            Activity activityLIZIZ = C1280360jJX.LIZIZ(context);
            String str3 = this.c;
            String str4 = C1086980eHd.LIZJ;
            if (TextUtils.isEmpty(str4) || Intrinsics.areEqual(str4, "long_press")) {
                ShareUtilImpl.LJJJLIIL().LJJJJIZL();
                str4 = "long_press_download";
            }
            DownloadAction downloadActionLJIJJ = shareExtServiceExtService.LJIJJ(activityLIZIZ, aweme, str3, str4, null);
            if (downloadActionLJIJJ != null) {
                Context context2 = v.getContext();
                Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
                downloadActionLJIJJ.execute(context2, this.h);
            }
        }
    }
}
