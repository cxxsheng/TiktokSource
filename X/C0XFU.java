package X;

import com.ss.android.ugc.aweme.ability.EzHomePage;
import com.ss.android.ugc.aweme.api.tab.ability.ITopTabAbility;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0XFU, reason: invalid class name */
/* loaded from: classes14.dex */
public final class C0XFU {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZ(String enterMethod, String moduleName, String enterFrom) {
        String aid;
        Aweme selectedAwemeInCurTab;
        String authorUid;
        Aweme selectedAwemeInCurTab2;
        Intrinsics.checkNotNullParameter(enterMethod, "enterMethod");
        Intrinsics.checkNotNullParameter(moduleName, "moduleName");
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        String str = "";
        if (Intrinsics.areEqual(enterFrom, "")) {
            ITopTabAbility topTabAbility = EzHomePage.getTopTabAbility();
            if (topTabAbility != null) {
                enterFrom = topTabAbility.currentShowTab(true);
            } else {
                enterFrom = null;
            }
        }
        eventMapBuilderNewBuilder.appendParam("enter_from", enterFrom);
        EzHomePage ezHomePage = EzHomePage.INSTANCE;
        InterfaceC21628319du mainPageAbility = ezHomePage.getMainPageAbility();
        if (mainPageAbility == null || (selectedAwemeInCurTab2 = mainPageAbility.getSelectedAwemeInCurTab()) == null || (aid = selectedAwemeInCurTab2.getAid()) == null) {
            aid = "";
        }
        eventMapBuilderNewBuilder.appendParam("group_id", aid);
        InterfaceC21628319du mainPageAbility2 = ezHomePage.getMainPageAbility();
        if (mainPageAbility2 != null && (selectedAwemeInCurTab = mainPageAbility2.getSelectedAwemeInCurTab()) != null && (authorUid = selectedAwemeInCurTab.getAuthorUid()) != null) {
            str = authorUid;
        }
        eventMapBuilderNewBuilder.appendParam("author_id", str);
        eventMapBuilderNewBuilder.appendParam("enter_method", enterMethod);
        eventMapBuilderNewBuilder.appendParam("mode_name", moduleName);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("control_mode_click", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.homepage.controller.HomePageControllerMobHelper", "com.ss.android.ugc.aweme.homepage.controller.HomePageControllerMobHelper", "mobControllerModuleClick", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "0");
    }
}
