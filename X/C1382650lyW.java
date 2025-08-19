package X;

import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0lyW, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes24.dex */
public final class C1382650lyW extends C1382710lyc {

    @SerializedName("receive_draft_info")
    public final C0UYU LIZIZ;

    public final C0UYU LIZIZ() {
        return this.LIZIZ;
    }

    public C1382650lyW() {
        this("", new C0UYU("", false));
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1382650lyW(String action, C0UYU draftBeginInfo) {
        super(action);
        Intrinsics.checkNotNullParameter(action, "action");
        Intrinsics.checkNotNullParameter(draftBeginInfo, "draftBeginInfo");
        this.LIZIZ = draftBeginInfo;
    }
}
