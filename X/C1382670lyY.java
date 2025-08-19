package X;

import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0lyY, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes24.dex */
public final class C1382670lyY extends C1382710lyc {

    @SerializedName("send_draft_info")
    public final C403820Flh LIZIZ;

    public final C403820Flh LIZIZ() {
        return this.LIZIZ;
    }

    public C1382670lyY() {
        this("", new C403820Flh(""));
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1382670lyY(String action, C403820Flh draftEndInfo) {
        super(action);
        Intrinsics.checkNotNullParameter(action, "action");
        Intrinsics.checkNotNullParameter(draftEndInfo, "draftEndInfo");
        this.LIZIZ = draftEndInfo;
    }
}
