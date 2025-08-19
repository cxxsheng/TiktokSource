package X;

import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0T6v, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C745700T6v extends AbstractC745630T6o implements InterfaceC745740T6z {

    @SerializedName("business_data")
    public final C750600TPr LJ;

    @SerializedName("pack_info")
    public final List<C0TQU> LJFF;

    @Override // X.InterfaceC745740T6z
    public final List<C0TQU> LIZ() {
        return this.LJFF;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C745700T6v(String creationId, C0TQO c0tqo, C750600TPr c750600TPr, List<C0TQU> packInfo) {
        super(creationId, "leave_page", c0tqo);
        Intrinsics.checkNotNullParameter(creationId, "creationId");
        Intrinsics.checkNotNullParameter(packInfo, "packInfo");
        this.LJ = c750600TPr;
        this.LJFF = packInfo;
    }
}
