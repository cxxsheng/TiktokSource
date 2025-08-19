package X;

import com.google.gson.annotations.SerializedName;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0DhI, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public final class C350130DhI implements InterfaceC349950Dh0 {

    @SerializedName("ex_params")
    public final C350100DhF LIZ;

    @SerializedName("yata_version")
    public final String LIZIZ;

    @SerializedName("yata_protocol_info")
    public final Map<String, Object> LIZJ;

    public C350130DhI(C350100DhF exParams, String yataVersion, Map<String, ? extends Object> map) {
        Intrinsics.checkNotNullParameter(exParams, "exParams");
        Intrinsics.checkNotNullParameter(yataVersion, "yataVersion");
        this.LIZ = exParams;
        this.LIZIZ = yataVersion;
        this.LIZJ = map;
    }
}
