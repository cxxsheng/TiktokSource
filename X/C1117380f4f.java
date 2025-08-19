package X;

import android.os.Bundle;
import androidx.fragment.app.FragmentActivity;
import com.bytedance.android.ug.expore.widget.PublishGuideWidgetManager;
import com.example.ug.explore.api.widget.AppWidgetKey;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.ability.EzHomePage;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.api.tab.ability.ITopTabAbility;
import com.ss.android.ugc.aweme.location.SimpleLocationHelper;
import com.ss.android.ugc.aweme.service.MainActivityTabServiceImpl;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0f4f, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1117380f4f extends AbstractC1022380cbR {
    public static C856600XcF a;

    @Override // X.InterfaceC1022390cbS
    public final boolean canShowByAppEnvironment(C112J context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return true;
    }

    @Override // X.AbstractC19821912aE, X.C11DT
    public final boolean canShowWithOtherTriggerPop() {
        return false;
    }

    @Override // X.InterfaceC549150LYw
    public final void runAsyncTask(C112J context) {
        Intrinsics.checkNotNullParameter(context, "context");
        C549160LYx.LIZ(this, true);
    }

    @Override // X.InterfaceC1022400cbT
    public final boolean canShowBySync(C112J context) {
        String strCurrentShowTab;
        Intrinsics.checkNotNullParameter(context, "context");
        ALog.d("PublishGuideWidget", "AfterPublishGuideWidgetTask canShowBySync");
        PublishGuideWidgetManager publishGuideWidgetManager = PublishGuideWidgetManager.LIZ;
        if (!PublishGuideWidgetManager.LJII()) {
            return false;
        }
        FragmentActivity fragmentActivityLIZJ = context.LIZJ();
        if (fragmentActivityLIZJ != null) {
            boolean zIsUnderMainTab = MainActivityTabServiceImpl.LJI().isUnderMainTab(fragmentActivityLIZJ);
            ITopTabAbility topTabAbility = EzHomePage.getTopTabAbility();
            if (topTabAbility != null) {
                strCurrentShowTab = topTabAbility.currentShowTab();
            } else {
                strCurrentShowTab = null;
            }
            if (zIsUnderMainTab && Intrinsics.areEqual(strCurrentShowTab, "homepage_follow")) {
                if (C19343610fH.LIZIZ.LIZIZ().LIZLLL() != 3) {
                    ALog.d("PublishGuideWidget", "AfterPublishGuideWidgetTask no contact permission");
                    return false;
                }
                if (!SimpleLocationHelper.Companion.isLocationPermissionsGranted()) {
                    ALog.d("PublishGuideWidget", "AfterPublishGuideWidgetTask no location permission");
                    return false;
                }
                if (!AccountProxyService.userService().getCurUser().nicknameUpdateReminder() && !AccountProxyService.userService().getCurUser().avatarUpdateReminder()) {
                    return true;
                }
                ALog.d("PublishGuideWidget", "AfterPublishGuideWidgetTask no nick");
                return false;
            }
        }
        ALog.d("PublishGuideWidget", "AfterPublishGuideWidgetTask not isUnderFollowTab");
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
        bundle.putString("show_from", "homepage_follow_after_post");
        C464620I3t.LIZIZ(context.LIZ, AppWidgetKey.PUBLISH_GUIDE_WIDGET, bundle, new InterfaceC464650I3w() { // from class: X.0f4e
            @Override // X.InterfaceC464650I3w
            public final void onDismiss() {
            }

            @Override // X.InterfaceC464650I3w
            public final void onSuccess() {
            }

            @Override // X.InterfaceC464650I3w
            public final void onFailed() {
                ALog.d("PublishGuideWidget", "AfterPublishGuideWidgetTask onFailed");
                C856600XcF c856600XcF = wrapper;
                if (c856600XcF != null) {
                    c856600XcF.LIZIZ();
                }
            }
        });
    }
}
