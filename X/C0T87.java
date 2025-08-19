package X;

import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0T87, reason: invalid class name */
/* loaded from: classes11.dex */
public final class C0T87 extends C0T8A implements InterfaceC745740T6z {

    @SerializedName("business_data")
    public final C750600TPr LJ;

    @SerializedName("pack_info")
    public final List<C0TQU> LJFF;

    @SerializedName("where")
    public final String LJI;

    @Override // X.InterfaceC745740T6z
    public final List<C0TQU> LIZ() {
        return this.LJFF;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0T87(String creationId, C0TQM c0tqm, C750600TPr c750600TPr, List<C0TQU> packInfo, String str) {
        super(creationId, "goto_page", c0tqm);
        Intrinsics.checkNotNullParameter(creationId, "creationId");
        Intrinsics.checkNotNullParameter(packInfo, "packInfo");
        this.LJ = c750600TPr;
        this.LJFF = packInfo;
        this.LJI = str;
    }
}
