package X;

import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1ICL, reason: invalid class name */
/* loaded from: classes49.dex */
public final class C1ICL extends C1ICK implements InterfaceC2383271IBe {

    @SerializedName("files_info")
    public final List<C761100Tmb> LJ;

    @Override // X.InterfaceC2383271IBe
    public final List<C761100Tmb> LIZIZ() {
        return this.LJ;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1ICL(String creationId, C0TQQ c0tqq, List<C761100Tmb> filesInfo) {
        super(creationId, "copy_file", c0tqq);
        Intrinsics.checkNotNullParameter(creationId, "creationId");
        Intrinsics.checkNotNullParameter(filesInfo, "filesInfo");
        this.LJ = filesInfo;
    }
}
