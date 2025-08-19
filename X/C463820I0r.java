package X;

import com.bytedance.fastgjson.FastJSONObject;
import com.bytedance.user.engagement.service.model.DonationType;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONArray;

/* renamed from: X.0I0r, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C463820I0r implements InterfaceC463870I0w {
    @Override // X.InterfaceC463870I0w
    public final String getFeatureName() {
        return "oftenWatchUser";
    }

    @Override // X.InterfaceC463870I0w
    public final DonationType LIZIZ() {
        return DonationType.CLIENT;
    }

    @Override // X.InterfaceC463870I0w
    public final JSONArray LIZ(C0I0L messageBody) {
        String strLIZIZ;
        String strLIZ;
        Intrinsics.checkNotNullParameter(messageBody, "messageBody");
        JSONArray jSONArray = new JSONArray();
        if (messageBody.LIZ() != null) {
            List<C463750I0k> listLIZ = messageBody.LIZ();
            Intrinsics.checkNotNull(listLIZ);
            for (C463750I0k c463750I0k : listLIZ) {
                String str = c463750I0k.LIZ;
                C463800I0p c463800I0pLJ = c463750I0k.LJ();
                if (c463800I0pLJ != null) {
                    strLIZIZ = c463800I0pLJ.LIZIZ();
                } else {
                    strLIZIZ = null;
                }
                C463800I0p c463800I0pLJ2 = c463750I0k.LJ();
                if (c463800I0pLJ2 != null) {
                    strLIZ = c463800I0pLJ2.LIZ();
                } else {
                    strLIZ = null;
                }
                jSONArray.put(FastJSONObject.anyToJSONObject(new C968070bBq(str, strLIZIZ, strLIZ, c463750I0k.LIZLLL())));
            }
            return jSONArray;
        }
        C463080Hz5.LIZ("xiaoyi_donation_smp", "messageList is null, return null");
        return null;
    }
}
