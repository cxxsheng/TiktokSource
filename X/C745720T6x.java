package X;

import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0T6x, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C745720T6x extends AbstractC745630T6o implements InterfaceC745740T6z {

    @SerializedName("pack_info")
    public final List<C0TQU> LJ;

    @Override // X.InterfaceC745740T6z
    public final List<C0TQU> LIZ() {
        return this.LJ;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C745720T6x(String creationId, C0TQO c0tqo, List<C0TQU> packInfo) {
        super(creationId, "remove_anchor", c0tqo);
        Intrinsics.checkNotNullParameter(creationId, "creationId");
        Intrinsics.checkNotNullParameter(packInfo, "packInfo");
        this.LJ = packInfo;
    }
}
