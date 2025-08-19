package X;

import com.google.gson.annotations.SerializedName;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0lyR, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes24.dex */
public final class C1382600lyR extends C1382710lyc {

    @SerializedName("drafts")
    public final List<C421540GYb> LIZIZ;

    public final List<C421540GYb> LIZIZ() {
        return this.LIZIZ;
    }

    public C1382600lyR() {
        this("", new ArrayList());
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1382600lyR(String action, List<C421540GYb> drafts) {
        super(action);
        Intrinsics.checkNotNullParameter(action, "action");
        Intrinsics.checkNotNullParameter(drafts, "drafts");
        this.LIZIZ = drafts;
    }
}
