package X;

import com.bytedance.android.shopping.anchorv4.dto.business.ComponentDTO;
import com.bytedance.android.shopping.anchorv4.dto.business.UI;
import com.bytedance.android.shopping.anchorv4.dto.business.VO;
import com.bytedance.fastgjson.FastJSONObject;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.JsonObject;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.0Ck0, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public final class C326330Ck0 {
    public static C0CZX LIZ(ComponentDTO componentDTO) {
        String resourceAddress;
        JsonObject meta;
        String resourceAddress2;
        JSONObject jSONObject;
        JsonObject meta2;
        Intrinsics.checkNotNullParameter(componentDTO, "componentDTO");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("parseLynxAir DTO >>>>>componentID:");
        sb.append(componentDTO.getComponentId());
        sb.append(", >>>>>>track:");
        sb.append(componentDTO.getTrack());
        sb.append(", >>>>>schema:");
        UI ui = componentDTO.getUi();
        String string = null;
        if (ui != null) {
            resourceAddress = ui.getResourceAddress();
        } else {
            resourceAddress = null;
        }
        sb.append(resourceAddress);
        sb.append(", >>>>>meta:");
        VO vo = componentDTO.getVo();
        if (vo != null) {
            meta = vo.getMeta();
        } else {
            meta = null;
        }
        sb.append(meta);
        StringBuilderCache.release(sb);
        UI ui2 = componentDTO.getUi();
        if (ui2 != null) {
            resourceAddress2 = ui2.getResourceAddress();
        } else {
            resourceAddress2 = null;
        }
        VO vo2 = componentDTO.getVo();
        if (vo2 != null && (meta2 = vo2.getMeta()) != null) {
            string = meta2.toString();
        }
        JsonObject track = componentDTO.getTrack();
        if (track == null || (jSONObject = FastJSONObject.LIZIZ(track)) == null) {
            jSONObject = new JSONObject("{}");
        }
        return new C0CZX(resourceAddress2, string, jSONObject, componentDTO, 8);
    }
}
