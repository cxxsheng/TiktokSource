package X;

import com.google.gson.annotations.SerializedName;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0lyS, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes24.dex */
public final class C1382610lyS extends C1382710lyc {

    @SerializedName("send_draft_info")
    public final C01GZ LIZIZ;

    public C1382610lyS() {
        this("", new C01GZ("", MapsKt__MapsKt.emptyMap()));
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1382610lyS(String action, C01GZ draftFileInfo) {
        super(action);
        Intrinsics.checkNotNullParameter(action, "action");
        Intrinsics.checkNotNullParameter(draftFileInfo, "draftFileInfo");
        this.LIZIZ = draftFileInfo;
    }
}
