package X;

import com.bytedance.android.bcm.api.model.BcmParams;
import com.bytedance.android.bcm.api.model.BcmRawChain;
import java.util.Iterator;
import java.util.List;
import org.json.JSONObject;

/* renamed from: X.0O6O, reason: invalid class name */
/* loaded from: classes7.dex */
public final class C0O6O {
    public static C0O6Q LIZ(C0O6P c0o6p, List<? extends BcmRawChain.Item> list) {
        BcmParams page;
        JSONObject jSONObject;
        C0O6Q c0o6q = new C0O6Q(null, -1);
        if (list == null) {
            return c0o6q;
        }
        Iterator<? extends BcmRawChain.Item> it = list.iterator();
        int i = 0;
        int i2 = 0;
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            i++;
            BcmRawChain.Item next = it.next();
            i2 = c0o6p.LIZLLL()[i2][c0o6p.LIZJ(next)];
            if (i2 == c0o6p.LIZIZ()) {
                BcmRawChain.Item.Content content = next.getContent();
                if (content != null && (page = content.getPage()) != null && (jSONObject = page.toJSONObject()) != null && jSONObject.length() != 0) {
                    return new C0O6Q(next, i);
                }
            }
        }
        return c0o6q;
    }
}
