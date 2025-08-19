package X;

import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1IC8, reason: invalid class name */
/* loaded from: classes49.dex */
public final class C1IC8 extends C1IC9 implements InterfaceC2383271IBe {

    @SerializedName("select_file_type")
    public final String LJ;

    @SerializedName("files_info")
    public final List<C761100Tmb> LJFF;

    @Override // X.InterfaceC2383271IBe
    public final List<C761100Tmb> LIZIZ() {
        return this.LJFF;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1IC8(String creationId, C0TQR c0tqr, String str, List<C761100Tmb> filesInfo) {
        super(creationId, "select_media", c0tqr);
        Intrinsics.checkNotNullParameter(creationId, "creationId");
        Intrinsics.checkNotNullParameter(filesInfo, "filesInfo");
        this.LJ = str;
        this.LJFF = filesInfo;
    }
}
