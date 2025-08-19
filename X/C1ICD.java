package X;

import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1ICD, reason: invalid class name */
/* loaded from: classes49.dex */
public final class C1ICD extends C1ICF {

    @SerializedName("business_data")
    public final C750610TPs LJ;

    @SerializedName("where")
    public final String LJFF;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1ICD(String creationId, C0TQS c0tqs, C750610TPs c750610TPs, String str) {
        super(creationId, "goto_page", c0tqs);
        Intrinsics.checkNotNullParameter(creationId, "creationId");
        this.LJ = c750610TPs;
        this.LJFF = str;
    }
}
