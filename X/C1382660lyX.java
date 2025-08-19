package X;

import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0lyX, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes24.dex */
public final class C1382660lyX extends C1382710lyc {

    @SerializedName("receive_draft_info")
    public final C409801bp LIZIZ;

    public final C409801bp LIZIZ() {
        return this.LIZIZ;
    }

    public C1382660lyX() {
        this("", new C409801bp("", 0, ""));
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1382660lyX(String action, C409801bp draftEndInfo) {
        super(action);
        Intrinsics.checkNotNullParameter(action, "action");
        Intrinsics.checkNotNullParameter(draftEndInfo, "draftEndInfo");
        this.LIZIZ = draftEndInfo;
    }
}
