package X;

import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0lya, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes24.dex */
public final class C1382690lya extends C1382710lyc {

    @SerializedName("send_draft_info")
    public final C802502y4 LIZIZ;

    public C1382690lya() {
        this("", new C802502y4(false));
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1382690lya(String action, C802502y4 endInfo) {
        super(action);
        Intrinsics.checkNotNullParameter(action, "action");
        Intrinsics.checkNotNullParameter(endInfo, "endInfo");
        this.LIZIZ = endInfo;
    }
}
