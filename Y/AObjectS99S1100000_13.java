package Y;

import X.C1723450uqC;
import X.C1740710vI2;
import X.C572820MRx;
import android.net.Uri;
import android.text.TextUtils;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.detail.ui.DetailActivity;
import com.ss.android.ugc.aweme.im.sdk.core.ConversationExtKt;
import com.ss.android.ugc.aweme.im.service.model.IMUser;
import kotlin.jvm.functions.Function0;

/* loaded from: classes6.dex */
public class AObjectS99S1100000_13 implements Function0 {
    public final int $t;
    public Object l1;
    public String s0;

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

    public static final Object invoke$0(AObjectS99S1100000_13 aObjectS99S1100000_13) {
        DetailActivity detailActivity = (DetailActivity) aObjectS99S1100000_13.l1;
        String str = aObjectS99S1100000_13.s0;
        String strN4 = detailActivity.n4();
        if (!TextUtils.isEmpty(strN4)) {
            str = strN4;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("snssdk1128://aweme/detail?id=");
        sb.append(str);
        Uri uri = Uri.parse(StringBuilderCache.release(sb));
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("handover: detailActivity, uri");
        sb2.append(uri);
        ALog.i("DetailActivity", StringBuilderCache.release(sb2));
        return uri;
    }

    public static final Object invoke$1(AObjectS99S1100000_13 aObjectS99S1100000_13) {
        String str = aObjectS99S1100000_13.s0;
        IMUser iMUser = (IMUser) aObjectS99S1100000_13.l1;
        C572820MRx.LIZ("stranger_message", "long_press", false);
        ConversationExtKt.LLJJJJLIIL(C1723450uqC.LIZ().LJII(str), C1740710vI2.LJ(), iMUser, iMUser.getReportUniqueId(), 1, null, "stranger_message_long_press", null);
        return null;
    }

    public AObjectS99S1100000_13(Object obj, String str, int i) {
        this.$t = i;
        this.l1 = obj;
        this.s0 = str;
    }
}
