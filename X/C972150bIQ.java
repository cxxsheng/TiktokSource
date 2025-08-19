package X;

import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0bIQ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C972150bIQ {

    @SerializedName("conv_info")
    public final C1014190cOE LIZ;

    @SerializedName("set_widget_status")
    public final String LIZIZ;

    public C972150bIQ(C1014190cOE convInfo, String widgetStatus) {
        Intrinsics.checkNotNullParameter(convInfo, "convInfo");
        Intrinsics.checkNotNullParameter(widgetStatus, "widgetStatus");
        this.LIZ = convInfo;
        this.LIZIZ = widgetStatus;
    }
}
