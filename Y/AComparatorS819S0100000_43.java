package Y;

import X.C17IS;
import X.ViewOnClickListenerC210119174g;
import android.text.TextUtils;
import com.bytedance.android.live.base.model.user.IBaseUser;
import com.bytedance.android.live.liveinteract.multianchor.model.AnchorLinkUser;
import com.bytedance.android.livesdk.link.model.IAnchorLinkUser;
import com.bytedance.android.livesdk.link.model.api.IPkLinkUserInfo;
import java.util.Comparator;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes39.dex */
public class AComparatorS819S0100000_43 implements Comparator {
    public final int $t;
    public Object l0;

    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        switch (this.$t) {
            case 0:
                return compare$0(this, obj, obj2);
            case 1:
                return compare$1(this, obj, obj2);
            case 2:
                return compare$2(this, obj, obj2);
            case 3:
                return compare$3(this, obj, obj2);
            case 4:
                return compare$4(this, obj, obj2);
            default:
                return 0;
        }
    }

    public AComparatorS819S0100000_43(Object obj, int i) {
        this.$t = i;
        this.l0 = obj;
    }

    public static final int compare$2(AComparatorS819S0100000_43 aComparatorS819S0100000_43, Object obj, Object obj2) {
        return ((Number) ((Function2) aComparatorS819S0100000_43.l0).invoke(obj, obj2)).intValue();
    }

    public static final int compare$3(AComparatorS819S0100000_43 aComparatorS819S0100000_43, Object obj, Object obj2) {
        return ((Number) ((Function2) aComparatorS819S0100000_43.l0).invoke(obj, obj2)).intValue();
    }

    public static final int compare$4(AComparatorS819S0100000_43 aComparatorS819S0100000_43, Object obj, Object obj2) {
        return ((Number) ((Function2) aComparatorS819S0100000_43.l0).invoke(obj, obj2)).intValue();
    }

    public static final int compare$0(AComparatorS819S0100000_43 aComparatorS819S0100000_43, Object obj, Object obj2) {
        C17IS c17is = (C17IS) aComparatorS819S0100000_43.l0;
        c17is.getClass();
        if (TextUtils.equals(((AnchorLinkUser) obj).getUser().getIdString(), c17is.p.getUser().getIdString())) {
            return -1;
        }
        return 0;
    }

    public static final int compare$1(AComparatorS819S0100000_43 aComparatorS819S0100000_43, Object obj, Object obj2) {
        String idString;
        IBaseUser user;
        IBaseUser user2;
        ViewOnClickListenerC210119174g viewOnClickListenerC210119174g = (ViewOnClickListenerC210119174g) aComparatorS819S0100000_43.l0;
        IPkLinkUserInfo iPkLinkUserInfo = (IPkLinkUserInfo) obj;
        if (viewOnClickListenerC210119174g.q != null) {
            String idString2 = null;
            if (iPkLinkUserInfo != null && (user2 = iPkLinkUserInfo.getUser()) != null) {
                idString = user2.getIdString();
            } else {
                idString = null;
            }
            IAnchorLinkUser iAnchorLinkUser = viewOnClickListenerC210119174g.q;
            if (iAnchorLinkUser != null && (user = iAnchorLinkUser.getUser()) != null) {
                idString2 = user.getIdString();
            }
            if (Intrinsics.areEqual(idString, idString2)) {
                return -1;
            }
            return 0;
        }
        return 0;
    }
}
