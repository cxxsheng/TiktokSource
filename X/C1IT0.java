package X;

import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.MiPushMessage;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1IT0, reason: invalid class name */
/* loaded from: classes49.dex */
public final class C1IT0 {

    @SerializedName("button")
    public final String LIZ;

    @SerializedName(MiPushMessage.KEY_TITLE)
    public final String LIZIZ;

    public C1IT0() {
        this("同意并继续", "授权协议");
    }

    public C1IT0(String button, String title) {
        Intrinsics.checkNotNullParameter(button, "button");
        Intrinsics.checkNotNullParameter(title, "title");
        this.LIZ = button;
        this.LIZIZ = title;
    }
}
