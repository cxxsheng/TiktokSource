package X;

import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1ICE, reason: invalid class name */
/* loaded from: classes49.dex */
public final class C1ICE extends C1ICF implements InterfaceC2383271IBe {

    @SerializedName("shoot_type")
    public final String LJ;

    @SerializedName("effect_info")
    public final C702230RZq LJFF;

    @SerializedName("files_info")
    public final List<C761100Tmb> LJI;

    @Override // X.InterfaceC2383271IBe
    public final List<C761100Tmb> LIZIZ() {
        return this.LJI;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1ICE(String creationId, C0TQS c0tqs, String str, C702230RZq c702230RZq, List<C761100Tmb> filesInfo) {
        super(creationId, "stop_shoot", c0tqs);
        Intrinsics.checkNotNullParameter(creationId, "creationId");
        Intrinsics.checkNotNullParameter(filesInfo, "filesInfo");
        this.LJ = str;
        this.LJFF = c702230RZq;
        this.LJI = filesInfo;
    }
}
