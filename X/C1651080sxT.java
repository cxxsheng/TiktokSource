package X;

import com.bytedance.android.livesdk.gift.model.GiftExtraInfo;
import com.bytedance.revenue.platform.api.core.List_jvmAndroidSharedKt;
import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0sxT, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1651080sxT {

    @SerializedName("extras")
    public List<? extends GiftExtraInfo> LIZ = List_jvmAndroidSharedKt.kmpListOf(new GiftExtraInfo[0]);

    public final void LIZ(List<? extends GiftExtraInfo> list) {
        Intrinsics.checkNotNullParameter(list, "<set-?>");
        this.LIZ = list;
    }
}
