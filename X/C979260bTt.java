package X;

import com.bytedance.locallife.aweme.groupon.bizmodule.common.uicomponent.GrouponUIComponentStateManager;
import kotlin.jvm.internal.Intrinsics;
import org.greenrobot.eventbus.Subscribe;

/* renamed from: X.0bTt, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C979260bTt {
    public final GrouponUIComponentStateManager LIZ;

    public C979260bTt(GrouponUIComponentStateManager stateManager) {
        Intrinsics.checkNotNullParameter(stateManager, "stateManager");
        this.LIZ = stateManager;
    }

    @Subscribe
    public final void c2Gesture(C960380azR event) {
        Intrinsics.checkNotNullParameter(event, "event");
        LIZ("dialog", "gesture_dialog", event.LIZ);
    }

    @Subscribe
    public final void handleLocationShowStatus(C0US8 event) {
        Intrinsics.checkNotNullParameter(event, "event");
        LIZ("dialog", "location_dialog", event.LIZ);
    }

    @Subscribe
    public final void handleStateChange(C978570bSm event) {
        Intrinsics.checkNotNullParameter(event, "event");
        LIZ(event.LIZ, event.LIZIZ, event.LIZJ);
    }

    @Subscribe
    public final void switchCityDialogDismiss(C787900Uoj event) {
        Intrinsics.checkNotNullParameter(event, "event");
        LIZ("dialog", "city_dialog", false);
    }

    @Subscribe
    public final void switchCityDialogShow(C08DC event) {
        Intrinsics.checkNotNullParameter(event, "event");
        LIZ("dialog", "city_dialog", true);
    }

    public final void LIZ(String str, String str2, boolean z) {
        if (z) {
            this.LIZ.LIZJ(Boolean.FALSE, str, str2);
        } else {
            this.LIZ.LIZ(str, str2);
        }
    }
}
