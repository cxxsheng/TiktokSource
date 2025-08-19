package Y;

import X.C1732540v4r;
import com.ss.android.ugc.aweme.im.sdk.chat.model.ShareAwemeContent;
import com.ss.android.ugc.aweme.im.service.model.IMUser;
import kotlin.jvm.functions.Function1;

/* loaded from: classes29.dex */
public class AObjectS200S0200000_34 implements Function1 {
    public final int $t;
    public Object l0;
    public Object l1;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        switch (this.$t) {
            case 0:
                return invoke$0(this, obj);
            case 1:
                return invoke$1(this, obj);
            default:
                return null;
        }
    }

    public static final Object invoke$0(AObjectS200S0200000_34 aObjectS200S0200000_34, Object obj) {
        C1732540v4r c1732540v4r = (C1732540v4r) aObjectS200S0200000_34.l0;
        ShareAwemeContent shareAwemeContent = (ShareAwemeContent) aObjectS200S0200000_34.l1;
        IMUser iMUser = (IMUser) obj;
        c1732540v4r.getClass();
        if (iMUser != null) {
            c1732540v4r.p4(shareAwemeContent, iMUser.getNickName(), iMUser.getAvatarThumb());
            return null;
        }
        c1732540v4r.p4(shareAwemeContent, shareAwemeContent.getContentName(), shareAwemeContent.getContentThumb());
        return null;
    }

    public static final Object invoke$1(AObjectS200S0200000_34 aObjectS200S0200000_34, Object obj) {
        C1732540v4r c1732540v4r = (C1732540v4r) aObjectS200S0200000_34.l0;
        ShareAwemeContent shareAwemeContent = (ShareAwemeContent) aObjectS200S0200000_34.l1;
        IMUser iMUser = (IMUser) obj;
        c1732540v4r.getClass();
        if (iMUser != null) {
            c1732540v4r.p4(shareAwemeContent, iMUser.getNickName(), iMUser.getAvatarThumb());
            return null;
        }
        c1732540v4r.p4(shareAwemeContent, shareAwemeContent.getContentName(), shareAwemeContent.getContentThumb());
        return null;
    }

    public AObjectS200S0200000_34(C1732540v4r c1732540v4r, ShareAwemeContent shareAwemeContent, int i) {
        this.$t = i;
        this.l0 = c1732540v4r;
        this.l1 = shareAwemeContent;
    }
}
