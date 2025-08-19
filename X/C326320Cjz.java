package X;

import com.bytedance.android.shopping.anchorv4.dto.business.ComponentDTO;
import com.bytedance.android.shopping.anchorv4.dto.business.UI;
import com.bytedance.android.shopping.anchorv4.dto.business.VO;
import com.bytedance.fastgjson.FastJSONObject;
import com.google.gson.JsonObject;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Cjz, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public final class C326320Cjz {
    public static C0CZY LIZ(ComponentDTO componentDTO) {
        String resourceAddress;
        Intrinsics.checkNotNullParameter(componentDTO, "componentDTO");
        UI ui = componentDTO.getUi();
        JsonObject meta = null;
        if (ui != null) {
            resourceAddress = ui.getResourceAddress();
        } else {
            resourceAddress = null;
        }
        VO vo = componentDTO.getVo();
        if (vo != null) {
            meta = vo.getMeta();
        }
        return new C0CZY(resourceAddress, String.valueOf(meta), FastJSONObject.LIZIZ(componentDTO.getTrack()), componentDTO, 8);
    }
}
