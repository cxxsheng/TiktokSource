package X;

import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1ICI, reason: invalid class name */
/* loaded from: classes49.dex */
public final class C1ICI extends C1ICF {

    @SerializedName("shoot_type")
    public final String LJ;

    @SerializedName("effect_info")
    public final C702230RZq LJFF;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1ICI(String creationId, C0TQS c0tqs, String str, C702230RZq c702230RZq) {
        super(creationId, "start_shoot", c0tqs);
        Intrinsics.checkNotNullParameter(creationId, "creationId");
        this.LJ = str;
        this.LJFF = c702230RZq;
    }
}
