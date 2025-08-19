package X;

import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0lyT, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes24.dex */
public final class C1382620lyT extends C1382710lyc {

    @SerializedName("send_draft_info")
    public final C960860b0D LIZIZ;

    public final C960860b0D LIZIZ() {
        return this.LIZIZ;
    }

    public C1382620lyT() {
        this("", new C960860b0D(0));
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1382620lyT(String action, C960860b0D retrySendInfo) {
        super(action);
        Intrinsics.checkNotNullParameter(action, "action");
        Intrinsics.checkNotNullParameter(retrySendInfo, "retrySendInfo");
        this.LIZIZ = retrySendInfo;
    }
}
