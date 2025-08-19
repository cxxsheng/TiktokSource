package X;

import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0lyZ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes24.dex */
public final class C1382680lyZ extends C1382710lyc {

    @SerializedName("send_draft_info")
    public final C418601dF LIZIZ;

    public C1382680lyZ() {
        this("", new C418601dF(""));
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1382680lyZ(String action, C418601dF draftJsonInfo) {
        super(action);
        Intrinsics.checkNotNullParameter(action, "action");
        Intrinsics.checkNotNullParameter(draftJsonInfo, "draftJsonInfo");
        this.LIZIZ = draftJsonInfo;
    }
}
