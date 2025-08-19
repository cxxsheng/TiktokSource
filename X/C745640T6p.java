package X;

import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0T6p, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C745640T6p extends AbstractC745620T6n implements InterfaceC745740T6z {

    @SerializedName("pack_info")
    public final List<C0TQU> LJ;

    @Override // X.InterfaceC745740T6z
    public final List<C0TQU> LIZ() {
        return this.LJ;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C745640T6p(String creationId, C0TQN c0tqn, List<C0TQU> packInfo) {
        super(creationId, "compile_success", c0tqn);
        Intrinsics.checkNotNullParameter(creationId, "creationId");
        Intrinsics.checkNotNullParameter(packInfo, "packInfo");
        this.LJ = packInfo;
    }
}
