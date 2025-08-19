package X;

import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.MiPushMessage;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.04dj, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes23.dex */
public final class C1186004dj {

    @SerializedName(MiPushMessage.KEY_CONTENT)
    public final String LIZ;

    public C1186004dj() {
        this("");
    }

    public C1186004dj(String content) {
        Intrinsics.checkNotNullParameter(content, "content");
        this.LIZ = content;
    }
}
