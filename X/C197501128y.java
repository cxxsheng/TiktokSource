package X;

import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.Constants;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.128y, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes35.dex */
public final class C197501128y {

    @SerializedName(Constants.PACKAGE_NAME)
    public final String LIZ;

    @SerializedName("sub_channel")
    public final String LIZIZ;

    @SerializedName("log_id")
    public final String LIZJ;

    public C197501128y() {
        this("", "", "");
    }

    public C197501128y(String packageName, String subChannel, String launchLogId) {
        Intrinsics.checkNotNullParameter(packageName, "packageName");
        Intrinsics.checkNotNullParameter(subChannel, "subChannel");
        Intrinsics.checkNotNullParameter(launchLogId, "launchLogId");
        this.LIZ = packageName;
        this.LIZIZ = subChannel;
        this.LIZJ = launchLogId;
    }
}
