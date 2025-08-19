package X;

import com.bytedance.fastgjson.FastJSONObject;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.user.engagement.service.model.DonationType;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONArray;

/* renamed from: X.0I0q, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C463810I0q implements InterfaceC463870I0w {
    @Override // X.InterfaceC463870I0w
    public final String getFeatureName() {
        return "dailyRecommend";
    }

    @Override // X.InterfaceC463870I0w
    public final DonationType LIZIZ() {
        return DonationType.CLIENT;
    }

    @Override // X.InterfaceC463870I0w
    public final JSONArray LIZ(C0I0L messageBody) {
        String strLIZ;
        String strLIZIZ;
        Intrinsics.checkNotNullParameter(messageBody, "messageBody");
        JSONArray jSONArray = new JSONArray();
        if (messageBody.LIZ() != null) {
            List<C463750I0k> listLIZ = messageBody.LIZ();
            Intrinsics.checkNotNull(listLIZ);
            for (C463750I0k c463750I0k : listLIZ) {
                String strLIZIZ2 = c463750I0k.LIZIZ();
                String strLIZ2 = c463750I0k.LIZ();
                String str = c463750I0k.LIZ;
                C463800I0p c463800I0pLJ = c463750I0k.LJ();
                if (c463800I0pLJ != null) {
                    strLIZ = c463800I0pLJ.LIZ();
                } else {
                    strLIZ = null;
                }
                C463800I0p c463800I0pLJ2 = c463750I0k.LJ();
                if (c463800I0pLJ2 != null) {
                    strLIZIZ = c463800I0pLJ2.LIZIZ();
                } else {
                    strLIZIZ = null;
                }
                jSONArray.put(FastJSONObject.anyToJSONObject(new C968080bBr(strLIZIZ2, strLIZ2, str, strLIZ, strLIZIZ, c463750I0k.LIZLLL())));
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append("convertToDonationData return: ");
            sb.append(jSONArray);
            C463080Hz5.LIZ("xiaoyi_donation_smp", StringBuilderCache.release(sb));
            return jSONArray;
        }
        C463080Hz5.LIZ("xiaoyi_donation_smp", "messageList is null, return null");
        return null;
    }
}
