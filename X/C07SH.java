package X;

import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livehostapi.business.IMiddleWareHostEmoji;
import com.bytedance.android.livehostapi.business.model.emoji.BaseEmoji;
import java.util.Iterator;

/* renamed from: X.07SH, reason: invalid class name */
/* loaded from: classes34.dex */
public final class C07SH {
    public static boolean LIZIZ(char c) {
        if (c == 0 || c == '\t' || c == '\n' || c == '\r') {
            return false;
        }
        if (c < ' ') {
            return true;
        }
        if (c <= 55295) {
            return false;
        }
        if (c < 57344) {
            return true;
        }
        if (c > 65533) {
            return c < 0 || c > 65535;
        }
        return false;
    }

    public static boolean LIZ(String str) {
        IMiddleWareHostEmoji iMiddleWareHostEmoji = (IMiddleWareHostEmoji) ServiceManager.getService(IMiddleWareHostEmoji.class);
        if (iMiddleWareHostEmoji == null) {
            return false;
        }
        Iterator<BaseEmoji> it = iMiddleWareHostEmoji.loadAllBaseEmoji().iterator();
        while (it.hasNext()) {
            if (str.contains(it.next().getDescription())) {
                return true;
            }
        }
        return false;
    }
}
