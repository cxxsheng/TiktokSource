package Y;

import X.C1849320y7D;
import X.C1866710yZG;
import X.C381440Eqh;
import X.C397310FbC;
import X.C397340FbF;
import X.C397360FbH;
import X.C540660L2f;
import X.C575280MaZ;
import android.graphics.Bitmap;
import android.text.TextUtils;
import com.bytedance.im.core.model.Message;
import com.bytedance.ugc.glue.monitor.UGCMonitor;
import com.ss.android.ugc.aweme.base.utils.ThreadUtils;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.search.ai.specificbiz.container.module.agent.SearchAiAgentModule;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.io.File;
import java.util.List;
import java.util.concurrent.Callable;
import kotlin.Unit;
import t.TimonTransmit;

/* loaded from: classes54.dex */
public class ACallableS4S1100000_8 implements Callable {
    public final int $t;
    public Object l1;
    public String s0;

    @Override // java.util.concurrent.Callable
    public final Object call() {
        switch (this.$t) {
            case 0:
                return call$0(this);
            case 1:
                return call$1(this);
            case 2:
                return call$2(this);
            case 3:
                return call$3(this);
            case 4:
                return call$4(this);
            case 5:
                return call$5(this);
            case 6:
                return call$6(this);
            case 7:
                return call$7(this);
            case 8:
                return call$8(this);
            case 9:
                return call$9(this);
            case 10:
                return call$10(this);
            case 11:
                return call$11(this);
            default:
                return null;
        }
    }

    public static final Object call$0(ACallableS4S1100000_8 aCallableS4S1100000_8) {
        C381440Eqh.LIZLLL(aCallableS4S1100000_8.s0, (List) aCallableS4S1100000_8.l1);
        return Unit.INSTANCE;
    }

    public static final Object call$2(ACallableS4S1100000_8 aCallableS4S1100000_8) {
        return C397340FbF.LIZIZ(aCallableS4S1100000_8.s0, (List) aCallableS4S1100000_8.l1);
    }

    public static final Object call$4(ACallableS4S1100000_8 aCallableS4S1100000_8) {
        return C397310FbC.LIZ(aCallableS4S1100000_8.s0, (List) aCallableS4S1100000_8.l1, true);
    }

    public static final Object call$6(ACallableS4S1100000_8 aCallableS4S1100000_8) {
        return C397310FbC.LIZ(aCallableS4S1100000_8.s0, (List) aCallableS4S1100000_8.l1, true);
    }

    public static final Object call$1(ACallableS4S1100000_8 aCallableS4S1100000_8) {
        C397360FbH c397360FbHLJFF = C397360FbH.LJFF();
        List list = (List) aCallableS4S1100000_8.l1;
        String str = aCallableS4S1100000_8.s0;
        c397360FbHLJFF.getClass();
        return C397360FbH.LJI(str, list, true, false, false);
    }

    public static final Object call$10(ACallableS4S1100000_8 aCallableS4S1100000_8) {
        return Boolean.valueOf(C540660L2f.LJII(100, Bitmap.CompressFormat.PNG, (Bitmap) aCallableS4S1100000_8.l1, new File(aCallableS4S1100000_8.s0)));
    }

    public static final Object call$11(ACallableS4S1100000_8 aCallableS4S1100000_8) {
        String str = aCallableS4S1100000_8.s0;
        Bitmap bitmap = (Bitmap) aCallableS4S1100000_8.l1;
        if (!TextUtils.isEmpty(str) && bitmap != null) {
            C540660L2f.LJII(60, Bitmap.CompressFormat.PNG, bitmap, new File(str));
            return null;
        }
        return null;
    }

    public static final Object call$3(ACallableS4S1100000_8 aCallableS4S1100000_8) {
        C397360FbH c397360FbHLJFF = C397360FbH.LJFF();
        List list = (List) aCallableS4S1100000_8.l1;
        String str = aCallableS4S1100000_8.s0;
        c397360FbHLJFF.getClass();
        return C397360FbH.LJI(str, list, true, true, false);
    }

    public static final Object call$5(ACallableS4S1100000_8 aCallableS4S1100000_8) {
        C397360FbH c397360FbHLJFF = C397360FbH.LJFF();
        List list = (List) aCallableS4S1100000_8.l1;
        String str = aCallableS4S1100000_8.s0;
        c397360FbHLJFF.getClass();
        return C397360FbH.LJI(str, list, true, true, false);
    }

    public static final Object call$7(ACallableS4S1100000_8 aCallableS4S1100000_8) {
        C397360FbH c397360FbHLJFF = C397360FbH.LJFF();
        List list = (List) aCallableS4S1100000_8.l1;
        String str = aCallableS4S1100000_8.s0;
        c397360FbHLJFF.getClass();
        return C397360FbH.LJI(str, list, true, true, false);
    }

    public static final Object call$9(ACallableS4S1100000_8 aCallableS4S1100000_8) {
        SearchAiAgentModule searchAiAgentModule = (SearchAiAgentModule) aCallableS4S1100000_8.l1;
        String str = aCallableS4S1100000_8.s0;
        searchAiAgentModule.getClass();
        final List listLIZJ = SearchAiAgentModule.LIZJ(str);
        if (listLIZJ != null && !listLIZJ.isEmpty()) {
            final SearchAiAgentModule searchAiAgentModule2 = (SearchAiAgentModule) aCallableS4S1100000_8.l1;
            TimonTransmit.android_app_Activity_runOnUiThread(searchAiAgentModule2.LIZ, new Runnable() { // from class: X.0Eie
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    searchAiAgentModule2.LJ(listLIZJ);
                }
            });
        } else {
            final SearchAiAgentModule searchAiAgentModule3 = (SearchAiAgentModule) aCallableS4S1100000_8.l1;
            ThreadUtils.runOnUiThread(new Runnable() { // from class: X.0FVw
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    searchAiAgentModule3.LJFF(true);
                }
            });
        }
        return Unit.INSTANCE;
    }

    public static final Object call$8(ACallableS4S1100000_8 aCallableS4S1100000_8) {
        String str;
        List<Integer> list = C575280MaZ.LIZ;
        Message messageLIZJ = C575280MaZ.LIZJ((Aweme) aCallableS4S1100000_8.l1, false);
        if (messageLIZJ != null && aCallableS4S1100000_8.s0 != null) {
            int msgType = messageLIZJ.getMsgType();
            if (msgType != 27) {
                if (msgType != 30) {
                    str = "";
                } else {
                    str = UGCMonitor.TYPE_VIDEO;
                }
            } else {
                str = "pic";
            }
            C1849320y7D c1849320y7D = (C1849320y7D) C1866710yZG.LIZLLL();
            c1849320y7D.LJJIFFI("enter_method", aCallableS4S1100000_8.s0);
            c1849320y7D.LJJIFFI("enter_from", "chat");
            c1849320y7D.LJJIFFI("file_type", str);
            c1849320y7D.LJJIFFI("conversation_id", messageLIZJ.getConversationId());
            c1849320y7D.LJIJJLI(messageLIZJ.getSender(), "to_user_id");
            C1866710yZG.LJFF("im_message_download", c1849320y7D.builder());
        }
        return Unit.INSTANCE;
    }

    public ACallableS4S1100000_8(Object obj, String str, int i) {
        this.$t = i;
        this.l1 = obj;
        this.s0 = str;
    }

    public ACallableS4S1100000_8(Bitmap bitmap, String str, int i) {
        this.$t = i;
        if (10 - i != 0) {
            this.s0 = str;
            this.l1 = bitmap;
        } else {
            this.l1 = bitmap;
            this.s0 = str;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public ACallableS4S1100000_8(List list, List<? extends User> list2, String str, String str2) {
        this.$t = str2;
        this.l1 = list;
        this.s0 = list2;
    }
}
