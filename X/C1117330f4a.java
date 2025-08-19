package X;

import android.os.Bundle;
import com.bytedance.android.ug.expore.widget.PublishGuideWidgetManager;
import com.example.ug.explore.api.widget.AppWidgetKey;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.profile.ProfileServiceImpl;
import com.ss.android.ugc.aweme.profile.model.User;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0f4a, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1117330f4a extends AbstractC1022380cbR {
    public static C856600XcF a;

    @Override // X.InterfaceC549150LYw
    public final void runAsyncTask(C112J context) {
        Intrinsics.checkNotNullParameter(context, "context");
        C549160LYx.LIZ(this, true);
    }

    @Override // X.InterfaceC1022390cbS
    public final boolean canShowByAppEnvironment(C112J context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return ProfileServiceImpl.LIZ().willShowTab(AccountProxyService.userService().getCurUser(), 0);
    }

    @Override // X.InterfaceC1022400cbT
    public final boolean canShowBySync(C112J context) {
        Intrinsics.checkNotNullParameter(context, "context");
        ALog.d("PublishGuideWidget", "ProfilePublishGuideWidgetTask canShowBySync");
        PublishGuideWidgetManager publishGuideWidgetManager = PublishGuideWidgetManager.LIZ;
        if (!PublishGuideWidgetManager.LJII()) {
            return false;
        }
        User curUser = AccountProxyService.userService().getCurUser();
        if (curUser != null && curUser.getAwemeCount() > 0) {
            if (!ProfileServiceImpl.LIZ().willShowTab(AccountProxyService.userService().getCurUser(), 0)) {
                ALog.d("PublishGuideWidget", "ProfilePublishGuideWidgetTask no under profile tab");
                return false;
            }
            return true;
        }
        ALog.d("PublishGuideWidget", "ProfilePublishGuideWidgetTask no personal amewe");
        return false;
    }

    @Override // X.InterfaceC19820312Zy
    public final void showPopView(C112J context, final C856600XcF wrapper) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(wrapper, "wrapper");
        a = wrapper;
        if (context.LIZ == null) {
            wrapper.LIZIZ();
        }
        Bundle bundle = new Bundle();
        bundle.putString("widget_type", "props_post");
        bundle.putString("pop_type", "add_pop");
        bundle.putString("show_from", "personal_homepage_post");
        C464620I3t.LIZIZ(context.LIZ, AppWidgetKey.PUBLISH_GUIDE_WIDGET, bundle, new InterfaceC464650I3w() { // from class: X.0f4b
            @Override // X.InterfaceC464650I3w
            public final void onDismiss() {
            }

            @Override // X.InterfaceC464650I3w
            public final void onSuccess() {
            }

            @Override // X.InterfaceC464650I3w
            public final void onFailed() {
                ALog.d("PublishGuideWidget", "ProfilePublishGuideWidgetTask onFailed");
                C856600XcF c856600XcF = wrapper;
                if (c856600XcF != null) {
                    c856600XcF.LIZIZ();
                }
            }
        });
    }
}
