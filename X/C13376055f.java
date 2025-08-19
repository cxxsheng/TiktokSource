package X;

import com.bytedance.dux.panel.DuxBasicPanel;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;

/* renamed from: X.055f, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes23.dex */
public final class C13376055f {
    public static final C13376055f LIZ = new C13376055f();
    public static DuxBasicPanel LIZIZ;

    public static void LIZ(String str) {
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("click_action", str);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("click_qy_invite_window", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.profile.guide.ProfileUlikeInvitationDialog", "com.ss.android.ugc.aweme.profile.guide.ProfileUlikeInvitationDialog", "mobDialogClick", "(Ljava/lang/String;)V", "0");
    }
}
