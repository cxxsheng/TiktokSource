package X;

import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1ICM, reason: invalid class name */
/* loaded from: classes49.dex */
public final class C1ICM extends C1ICK implements InterfaceC745740T6z {

    @SerializedName("pack_info")
    public final List<C0TQU> LJ;

    @SerializedName("by_user")
    public final Boolean LJFF;

    @SerializedName("from")
    public final Integer LJI;

    @Override // X.InterfaceC745740T6z
    public final List<C0TQU> LIZ() {
        return this.LJ;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1ICM(String creationId, C0TQQ c0tqq, List<C0TQU> packInfo, Boolean bool, Integer num) {
        super(creationId, "restore_draft", c0tqq);
        Intrinsics.checkNotNullParameter(creationId, "creationId");
        Intrinsics.checkNotNullParameter(packInfo, "packInfo");
        this.LJ = packInfo;
        this.LJFF = bool;
        this.LJI = num;
    }
}
