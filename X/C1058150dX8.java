package X;

import android.content.Context;
import com.bytedance.dux.toast.DuxToast;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.bytedance.router.SmartRoute;
import com.bytedance.router.SmartRouter;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.model.TextExtraStruct;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0dX8, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1058150dX8 {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZ(Context context, TextExtraStruct textExtraStruct, String eventType, String str) {
        String link;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(eventType, "eventType");
        if (!AccountProxyService.userService().isLogin()) {
            AccountProxyService.showLogin(context, "group_chat_share", "group_share_span_click", null);
            return;
        }
        if (C14BS.LIZIZ.LJII().LLLIILIL(AppMonitor.INSTANCE.getCurrentActivity())) {
            DuxToast.showText(context, R.string.__res_0x7f111c5f);
            return;
        }
        if (textExtraStruct != null && (link = textExtraStruct.getLink()) != null) {
            SmartRoute smartRouteBuildRoute = SmartRouter.buildRoute(context, link);
            smartRouteBuildRoute.withParam("group_apply_enter_from", eventType);
            smartRouteBuildRoute.withParam("group_apply_enter_method", "click_comment_group_link");
            smartRouteBuildRoute.withParam("group_id", str);
            smartRouteBuildRoute.open();
        }
    }
}
