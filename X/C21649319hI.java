package X;

import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.panel.BaseListFragmentPanel;
import com.ss.android.ugc.aweme.pad_impl.multi_screen.multi_screen.genre.user_profile.split_config.UserProfileContainerCallback;
import com.ss.android.ugc.aweme.pad_impl.utils.PadUiUtil;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.19hI, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes40.dex */
public final class C21649319hI {
    public static String LIZ = "";
    public static String LIZIZ = "";

    public static void LIZIZ(FragmentActivity fragmentActivity, InterfaceC2266061Dg1 interfaceC2266061Dg1) {
        Aweme currentAweme;
        String eventType;
        String strP0;
        if (!(interfaceC2266061Dg1 instanceof UserProfileContainerCallback) && !(interfaceC2266061Dg1 instanceof C21649019hF) && !(interfaceC2266061Dg1 instanceof C21649419hJ)) {
            return;
        }
        BaseListFragmentPanel baseListFragmentPanelLIZJ = C21600419Yp.LIZJ(fragmentActivity);
        Fragment fragmentX = null;
        if (baseListFragmentPanelLIZJ != null) {
            currentAweme = baseListFragmentPanelLIZJ.getCurrentAweme();
        } else {
            currentAweme = null;
        }
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        if (baseListFragmentPanelLIZJ != null) {
            eventType = baseListFragmentPanelLIZJ.getEventType();
        } else {
            eventType = null;
        }
        eventMapBuilderNewBuilder.appendParam("enter_from", eventType);
        eventMapBuilderNewBuilder.appendParam("group_id", C16EO.LIZIZ(currentAweme));
        eventMapBuilderNewBuilder.appendParam("author_id", C16EO.LIZJ(currentAweme));
        eventMapBuilderNewBuilder.appendParam("enter_method", LIZ);
        eventMapBuilderNewBuilder.appendParam("is_pad_landscape", PadUiUtil.LIZIZ() ? 1 : 0);
        C21626719de c21626719de = C21626719de.LIZIZ;
        if (interfaceC2266061Dg1 != null) {
            fragmentX = interfaceC2266061Dg1.X();
        }
        eventMapBuilderNewBuilder.appendParam("level", c21626719de.LIZIZ(fragmentX));
        if (interfaceC2266061Dg1 == null || (strP0 = interfaceC2266061Dg1.p0()) == null) {
            strP0 = "";
        }
        eventMapBuilderNewBuilder.appendParam("split_screen_type", strP0);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("enter_personal_page_split_screen", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.pad_impl.multi_screen.comment_split.event.PadProfileSplitEvent", "com.ss.android.ugc.aweme.pad_impl.multi_screen.comment_split.event.PadProfileSplitEvent", "onEnterPersonalPageSplitScreen", "(Landroidx/fragment/app/FragmentActivity;Lcom/ss/android/ugc/aweme/pad_api/multi_screen/multi_screen/interfaces/ContainerCallback;)V", "0");
    }

    public static void LIZ(FragmentActivity fragmentActivity, Fragment fragment, InterfaceC2266021Dfx interfaceC2266021Dfx, Boolean bool) {
        Boolean boolValueOf;
        C21626719de c21626719de;
        int iLIZIZ;
        Aweme currentAweme;
        if (!(fragment instanceof InterfaceC19384410lr)) {
            return;
        }
        String eventType = null;
        if (interfaceC2266021Dfx != null) {
            boolValueOf = Boolean.valueOf(interfaceC2266021Dfx.LLLLLL());
        } else {
            boolValueOf = null;
        }
        if (!Intrinsics.areEqual(boolValueOf, Boolean.FALSE)) {
            Intrinsics.areEqual(boolValueOf, Boolean.TRUE);
        }
        if (interfaceC2266021Dfx != null) {
            interfaceC2266021Dfx.LLLLJ();
        }
        String strLIZ = LIZIZ;
        LIZIZ = "";
        if (bool == null) {
            if (interfaceC2266021Dfx != null) {
                bool = Boolean.valueOf(interfaceC2266021Dfx.LLLLJ());
            } else {
                bool = null;
            }
        }
        if (Intrinsics.areEqual(bool, Boolean.TRUE) && !Intrinsics.areEqual(strLIZ, "slide_left")) {
            return;
        }
        if (strLIZ.length() == 0) {
            strLIZ = C2265941Dfp.LIZ(true);
        }
        if (strLIZ.length() == 0 || (iLIZIZ = (c21626719de = C21626719de.LIZIZ).LIZIZ(fragment)) <= 0) {
            return;
        }
        BaseListFragmentPanel baseListFragmentPanelLIZJ = C21600419Yp.LIZJ(fragmentActivity);
        if (baseListFragmentPanelLIZJ != null) {
            currentAweme = baseListFragmentPanelLIZJ.getCurrentAweme();
        } else {
            currentAweme = null;
        }
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("close_method", strLIZ);
        if (baseListFragmentPanelLIZJ != null) {
            eventType = baseListFragmentPanelLIZJ.getEventType();
        }
        eventMapBuilderNewBuilder.appendParam("enter_from", eventType);
        eventMapBuilderNewBuilder.appendParam("group_id", C16EO.LIZIZ(currentAweme));
        eventMapBuilderNewBuilder.appendParam("author_id", C16EO.LIZJ(currentAweme));
        eventMapBuilderNewBuilder.appendParam("duration", c21626719de.LIZJ(fragment));
        eventMapBuilderNewBuilder.appendParam("stay_time", c21626719de.LJ(fragment));
        eventMapBuilderNewBuilder.appendParam("is_pad_landscape", PadUiUtil.LIZIZ() ? 1 : 0);
        eventMapBuilderNewBuilder.appendParam("level", iLIZIZ);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("close_personal_page_split_screen", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.pad_impl.multi_screen.comment_split.event.PadProfileSplitEvent", "com.ss.android.ugc.aweme.pad_impl.multi_screen.comment_split.event.PadProfileSplitEvent", "onClosePersonalPageSplitScreen", "(Landroidx/fragment/app/FragmentActivity;Landroidx/fragment/app/Fragment;Lcom/ss/android/ugc/aweme/pad_impl/multi_screen/multi_screen/base/view/IPadMultiScreenDrawerLayout;Ljava/lang/Boolean;)V", "0");
    }
}
