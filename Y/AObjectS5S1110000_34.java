package Y;

import X.C1726060uuP;
import com.ss.android.ugc.aweme.im.service.model.IMUser;
import kotlin.jvm.functions.Function0;

/* loaded from: classes29.dex */
public class AObjectS5S1110000_34 implements Function0 {
    public final int $t;
    public Object l1;
    public String s0;
    public boolean z2;

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        switch (this.$t) {
            case 0:
                return invoke$0(this);
            case 1:
                return invoke$1(this);
            default:
                return null;
        }
    }

    public static final Object invoke$0(AObjectS5S1110000_34 aObjectS5S1110000_34) {
        boolean z = aObjectS5S1110000_34.z2;
        String str = aObjectS5S1110000_34.s0;
        IMUser iMUser = (IMUser) aObjectS5S1110000_34.l1;
        StringBuilder sb = new StringBuilder();
        if (z) {
            sb.append("aweme://im/conversation_unblock?");
        } else {
            sb.append("aweme://im/conversation_block?");
        }
        sb.append("conversation_id=");
        sb.append(str);
        sb.append("&user_id=");
        sb.append(iMUser.getUid());
        sb.append("&show_report=1&enter_from=message&enter_method=long_press");
        C1726060uuP.LIZJ(sb.toString(), "top_window", "smart_router");
        return null;
    }

    public static final Object invoke$1(AObjectS5S1110000_34 aObjectS5S1110000_34) {
        boolean z = aObjectS5S1110000_34.z2;
        String str = aObjectS5S1110000_34.s0;
        IMUser iMUser = (IMUser) aObjectS5S1110000_34.l1;
        StringBuilder sb = new StringBuilder();
        if (z) {
            sb.append("aweme://im/conversation_unblock?");
        } else {
            sb.append("aweme://im/conversation_block?");
        }
        sb.append("conversation_id=");
        sb.append(str);
        sb.append("&user_id=");
        sb.append(iMUser.getUid());
        sb.append("&show_report=1&enter_from=stranger_message&enter_method=long_press");
        C1726060uuP.LIZJ(sb.toString(), "top_window", "smart_router");
        return null;
    }

    public AObjectS5S1110000_34(IMUser iMUser, String str, boolean z, int i) {
        this.$t = i;
        this.z2 = z;
        this.s0 = str;
        this.l1 = iMUser;
    }
}
