package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0WBi, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes14.dex */
public final class C823310WBi {
    public static final void LIZ(String str, EventMapBuilder eventMapBuilder) {
        Intrinsics.checkNotNullParameter(eventMapBuilder, "<this>");
        TrackerAttributionWrapper.mobClickHelperOnEventV3(str, eventMapBuilder.builder(), "com.ss.android.ugc.aweme.socialnotice.utils.MobExtensionKt", "com.ss.android.ugc.aweme.socialnotice.utils.MobExtensionKt", "onEventV3", "(Lcom/ss/android/ugc/aweme/app/event/EventMapBuilder;Ljava/lang/String;)V", ProfileManager.VERSION);
    }
}
