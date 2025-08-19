package Y;

import android.os.Bundle;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.profile.ui.UserProfileActivity;
import com.ss.android.ugc.pendant.IVideoPendant;
import com.ss.aweme.paas.CallScope;
import kotlin.jvm.functions.Function1;

/* loaded from: classes19.dex */
public class AObjectS193S0200000_25 implements Function1 {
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

    public static final Object invoke$0(AObjectS193S0200000_25 aObjectS193S0200000_25, Object obj) {
        CallScope callScope = (CallScope) obj;
        callScope.on(2, new ARunnableS159S0200000_25((Aweme) aObjectS193S0200000_25.l0, (IVideoPendant) aObjectS193S0200000_25.l1, 4));
        return callScope.onDefault(new ARunnableS154S0000000_25(0));
    }

    public static final Object invoke$1(AObjectS193S0200000_25 aObjectS193S0200000_25, Object obj) {
        UserProfileActivity userProfileActivity = (UserProfileActivity) aObjectS193S0200000_25.l0;
        Bundle bundle = (Bundle) aObjectS193S0200000_25.l1;
        CallScope callScope = (CallScope) obj;
        userProfileActivity.getClass();
        callScope.on(2, new ARunnableS159S0200000_25(userProfileActivity, bundle, 6));
        return callScope.onDefault(new ARunnableS154S0000000_25(3));
    }

    public AObjectS193S0200000_25(Object obj, Object obj2, int i) {
        this.$t = i;
        this.l0 = obj;
        this.l1 = obj2;
    }
}
