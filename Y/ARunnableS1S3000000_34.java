package Y;

import com.ss.android.ugc.aweme.im.sdk.module.session.session.ChatSession;
import com.ss.android.ugc.aweme.im.service.utils.IMLog2;
import com.ss.android.ugc.aweme.im.service.utils.IMModuleTag;
import java.util.HashMap;

/* loaded from: classes29.dex */
public class ARunnableS1S3000000_34 implements Runnable {
    public final int $t;
    public String s0;
    public String s1;
    public String s2;

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.$t) {
            case 0:
                run$0(this);
                break;
            case 1:
                run$1(this);
                break;
        }
    }

    public String toString() {
        return this.$t + "_" + super.toString();
    }

    public static final void run$0(ARunnableS1S3000000_34 aRunnableS1S3000000_34) {
        String str = aRunnableS1S3000000_34.s0;
        String str2 = aRunnableS1S3000000_34.s1;
        String str3 = aRunnableS1S3000000_34.s2;
        HashMap map = new HashMap();
        map.put("cid", str);
        map.put("enterFrom", str2);
        map.put("enterMethod", str3);
        IMLog2.LJIIJ(IMModuleTag.SESSION_LIST, "ChatSession_deleteConversation", map);
        ChatSession.LJJLIL(str, str3);
    }

    public static final void run$1(ARunnableS1S3000000_34 aRunnableS1S3000000_34) {
        String str = aRunnableS1S3000000_34.s0;
        String str2 = aRunnableS1S3000000_34.s1;
        String str3 = aRunnableS1S3000000_34.s2;
        HashMap map = new HashMap();
        map.put("cid", str);
        map.put("enterFrom", str2);
        map.put("enterMethod", str3);
        IMLog2.LJIIJ(IMModuleTag.SESSION_LIST, "ChatSession_deleteConversation", map);
        ChatSession.LJJLIL(str, str3);
    }

    public ARunnableS1S3000000_34(String str, String str2, String str3, int i) {
        this.$t = i;
        this.s0 = str;
        this.s1 = str2;
        this.s2 = str3;
    }
}
