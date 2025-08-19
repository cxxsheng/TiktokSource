package X;

import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0T6t, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C745680T6t extends AbstractC745630T6o implements InterfaceC745740T6z {

    @SerializedName("business_data")
    public final C750600TPr LJ;

    @SerializedName("pack_info")
    public final List<C0TQU> LJFF;

    @SerializedName("start_from")
    public final String LJI;

    @Override // X.InterfaceC745740T6z
    public final List<C0TQU> LIZ() {
        return this.LJFF;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C745680T6t(String creationId, C0TQO c0tqo, C750600TPr c750600TPr, List<C0TQU> packInfo, String str) {
        super(creationId, "enter_page", c0tqo);
        Intrinsics.checkNotNullParameter(creationId, "creationId");
        Intrinsics.checkNotNullParameter(packInfo, "packInfo");
        this.LJ = c750600TPr;
        this.LJFF = packInfo;
        this.LJI = str;
    }
}
