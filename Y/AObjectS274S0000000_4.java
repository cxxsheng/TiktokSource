package Y;

import android.content.Context;
import android.text.TextUtils;
import com.bytedance.ies.dmt.ui.toast.DmtToast;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import kotlin.jvm.functions.Function2;

/* loaded from: classes45.dex */
public class AObjectS274S0000000_4 implements Function2 {
    public final int $t;

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        switch (this.$t) {
            case 0:
                return invoke$0(this, obj, obj2);
            case 1:
                return invoke$1(this, obj, obj2);
            case 2:
                return invoke$2(this, obj, obj2);
            default:
                return null;
        }
    }

    public AObjectS274S0000000_4(int i) {
        this.$t = i;
    }

    public static final Object invoke$0(AObjectS274S0000000_4 aObjectS274S0000000_4, Object obj, Object obj2) {
        DmtToast.makeNegativeToast((Context) obj, ((Integer) obj2).intValue()).show();
        return null;
    }

    public static final Object invoke$2(AObjectS274S0000000_4 aObjectS274S0000000_4, Object obj, Object obj2) {
        return Boolean.valueOf(TextUtils.equals(((Aweme) obj).getAid(), ((Aweme) obj2).getAid()));
    }

    public static final Object invoke$1(AObjectS274S0000000_4 aObjectS274S0000000_4, Object obj, Object obj2) {
        boolean z;
        Aweme aweme = (Aweme) obj;
        Aweme aweme2 = (Aweme) obj2;
        if (aweme != null && aweme2 != null && aweme.getAid() != null && aweme2.getAid() != null && TextUtils.equals(aweme.getAid(), aweme2.getAid())) {
            z = true;
        } else {
            z = false;
        }
        return Boolean.valueOf(z);
    }
}
