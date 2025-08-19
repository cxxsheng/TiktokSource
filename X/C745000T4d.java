package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.ss.android.ugc.aweme.app.event.EventJsonBuilder;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0T4d, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C745000T4d {
    public static final void LIZ(InterfaceC744940T3x dataProvider, EventJsonBuilder builder) {
        String str;
        Intrinsics.checkNotNullParameter(dataProvider, "dataProvider");
        Intrinsics.checkNotNullParameter(builder, "builder");
        boolean zIsSilentPublish = dataProvider.getEditReportModel().isSilentPublish();
        String str2 = ProfileManager.VERSION;
        if (!zIsSilentPublish) {
            str = "0";
        } else {
            str = ProfileManager.VERSION;
        }
        builder.addValuePair("is_silent_publish", str);
        if (!dataProvider.getEditContextModel().isVideoComposerCreation()) {
            str2 = "0";
        }
        builder.addValuePair("is_parameterized_creation", str2);
    }
}
