package X;

import com.bytedance.android.shopping.anchorv4.dto.PackParsedDTO;
import com.bytedance.android.shopping.anchorv4.dto.PackResponseDTO;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Cnr, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public final class C328720Cnr {
    public static C328650Cnk LIZ(PackResponseDTO packDTO) {
        PackParsedDTO parsedDTO;
        Intrinsics.checkNotNullParameter(packDTO, "packDTO");
        if (!(!packDTO.getFromCache()) || (parsedDTO = packDTO.getParsedDTO()) == null) {
            return null;
        }
        return parsedDTO.getActionGroup();
    }
}
