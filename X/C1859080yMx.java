package X;

import android.view.View;
import android.view.ViewStub;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.bytedance.im.core.model.Conversation;
import java.util.HashMap;

/* renamed from: X.0yMx, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public final class C1859080yMx {
    public static final HashMap<String, Integer> LIZLLL = new HashMap<>();
    public final ViewStub LIZ;
    public View LIZIZ;
    public DmtTextView LIZJ;

    public C1859080yMx(ViewStub viewStub) {
        this.LIZ = viewStub;
    }

    public static int LIZ(String str) {
        String localKV;
        HashMap<String, Integer> map = LIZLLL;
        if (map.containsKey(str)) {
            Integer num = map.get(str);
            if (num == null) {
                return 0;
            }
            return num.intValue();
        }
        Conversation conversationLJII = C1723450uqC.LIZ().LJII(str);
        if (conversationLJII == null || (localKV = conversationLJII.getLocalKV("key_strange_tag_show_times")) == null) {
            return 0;
        }
        return Integer.parseInt(localKV);
    }
}
