package X;

import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0lyV, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes24.dex */
public final class C1382640lyV extends C1382710lyc {

    @SerializedName("send_draft_info")
    public final C403210Fki LIZIZ;

    public final C403210Fki LIZIZ() {
        return this.LIZIZ;
    }

    public C1382640lyV() {
        this("", new C403210Fki("", 0L));
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1382640lyV(String action, C403210Fki draftBeginInfo) {
        super(action);
        Intrinsics.checkNotNullParameter(action, "action");
        Intrinsics.checkNotNullParameter(draftBeginInfo, "draftBeginInfo");
        this.LIZIZ = draftBeginInfo;
    }
}
