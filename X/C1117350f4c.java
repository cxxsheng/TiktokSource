package X;

import android.os.Bundle;
import androidx.fragment.app.FragmentActivity;
import com.bytedance.android.ug.expore.widget.PublishGuideWidgetManager;
import com.example.ug.explore.api.widget.AppWidgetKey;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.ability.EzHomePage;
import com.ss.android.ugc.aweme.api.tab.ability.ITopTabAbility;
import com.ss.android.ugc.aweme.service.HomepageCommonService;
import com.ss.android.ugc.aweme.service.MainActivityTabServiceImpl;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0f4c, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1117350f4c extends AbstractC1022380cbR {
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
        ALog.d("PublishGuideWidget", "BackRecordPublishGuideWidgetTask canShowBySync");
        PublishGuideWidgetManager publishGuideWidgetManager = PublishGuideWidgetManager.LIZ;
        if (!PublishGuideWidgetManager.LJII()) {
            return false;
        }
        if (HomepageCommonService.LJII().LJIJJLI()) {
            ALog.d("PublishGuideWidget", "BackRecordPublishGuideWidgetTask homepage dialog showing");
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
            if (zIsUnderMainTab && (Intrinsics.areEqual(strCurrentShowTab, "homepage_hot") || Intrinsics.areEqual(strCurrentShowTab, "homepage_follow") || Intrinsics.areEqual(strCurrentShowTab, "homepage_video_hotsoon"))) {
                return true;
            }
        }
        ALog.d("PublishGuideWidget", "BackRecordPublishGuideWidgetTask isUnderMatchTab false");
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
        bundle.putString("show_from", "back_from_publish");
        C464620I3t.LIZIZ(context.LIZ, AppWidgetKey.PUBLISH_GUIDE_WIDGET, bundle, new InterfaceC464650I3w() { // from class: X.0f4d
            @Override // X.InterfaceC464650I3w
            public final void onDismiss() {
            }

            @Override // X.InterfaceC464650I3w
            public final void onSuccess() {
            }

            @Override // X.InterfaceC464650I3w
            public final void onFailed() {
                ALog.d("PublishGuideWidget", "BackRecordPublishGuideWidgetTask onFailed");
                C856600XcF c856600XcF = wrapper;
                if (c856600XcF != null) {
                    c856600XcF.LIZIZ();
                }
            }
        });
    }
}
