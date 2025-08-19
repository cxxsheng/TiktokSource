package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.08hb, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes45.dex */
public final class C2229208hb {
    public static final /* synthetic */ int LIZ = 0;

    @JvmStatic
    public static final void LIZ(String reason) {
        Intrinsics.checkNotNullParameter(reason, "reason");
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("qr_code_url_to_bitmap_failure_reason", reason);
        eventMapBuilderNewBuilder.appendParam("qr_code_url_to_bitmap_failure_source", "qr_code_url_to_bitmap_use_lighten");
        TrackerAttributionWrapper.mobClickHelperOnEventV3("qr_code_url_to_bitmap_failure", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.qrcode.logic.QRCodeMonitor", "com.ss.android.ugc.aweme.qrcode.logic.QRCodeMonitor", "mobQRCodeUrl2BitmapFailure", "(Ljava/lang/String;Ljava/lang/String;)V", ProfileManager.VERSION);
    }
}
