package X;

import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.MiPushMessage;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1ISz, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes49.dex */
public final class C2387901ISz {

    @SerializedName("button")
    public final String LIZ;

    @SerializedName(MiPushMessage.KEY_TITLE)
    public final String LIZIZ;

    public C2387901ISz() {
        this("立即关联", "关联抖音，使用更多直播功能");
    }

    public C2387901ISz(String button, String title) {
        Intrinsics.checkNotNullParameter(button, "button");
        Intrinsics.checkNotNullParameter(title, "title");
        this.LIZ = button;
        this.LIZIZ = title;
    }
}
