package Y;

import X.AbstractC19892712le;
import X.C2241741Cht;
import android.text.TextUtils;
import com.ss.android.ugc.aweme.feed.panel.IBaseListFragmentPanel;
import java.util.HashMap;
import kotlin.jvm.functions.Function2;

/* loaded from: classes36.dex */
public class AObjectS750S0100000_40 implements Function2 {
    public final int $t;
    public Object l0;

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        switch (this.$t) {
            case 0:
                return invoke$0(this, obj, obj2);
            case 1:
                return invoke$1(this, obj, obj2);
            default:
                return null;
        }
    }

    public AObjectS750S0100000_40(Object obj, int i) {
        this.$t = i;
        this.l0 = obj;
    }

    public static final Object invoke$0(AObjectS750S0100000_40 aObjectS750S0100000_40, Object obj, Object obj2) {
        ((IBaseListFragmentPanel) aObjectS750S0100000_40.l0).getFeedContext().feedPlayerContext().LJJIIZI(new AbstractC19892712le() { // from class: X.12lU
        }, false);
        return null;
    }

    public static final Object invoke$1(AObjectS750S0100000_40 aObjectS750S0100000_40, Object obj, Object obj2) {
        C2241741Cht c2241741Cht = (C2241741Cht) aObjectS750S0100000_40.l0;
        String str = (String) obj;
        String str2 = (String) obj2;
        c2241741Cht.getClass();
        if (!TextUtils.isEmpty(str) && !TextUtils.isEmpty(str2)) {
            ((HashMap) c2241741Cht.LIZ).put(str, str2);
            return null;
        }
        return null;
    }
}
