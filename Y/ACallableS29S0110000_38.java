package Y;

import X.C1352590lC2;
import X.C19440910uy;
import com.bytedance.contactsKit.internal.util.CommonUtilsKt;
import com.bytedance.keva.Keva;
import com.ss.android.ugc.aweme.following.model.FollowerItemList;
import com.ss.android.ugc.aweme.profile.model.User;
import java.util.List;
import java.util.concurrent.Callable;
import kotlin.Unit;
import kotlin.jvm.internal.ALambdaS149S0110000_38;

/* loaded from: classes33.dex */
public class ACallableS29S0110000_38 implements Callable {
    public final int $t;
    public Object l0;
    public boolean z1;

    @Override // java.util.concurrent.Callable
    public final Object call() {
        switch (this.$t) {
            case 0:
                return call$0(this);
            case 1:
                return call$1(this);
            default:
                return null;
        }
    }

    public static final Object call$0(ACallableS29S0110000_38 aCallableS29S0110000_38) {
        CommonUtilsKt.LJFF(new ALambdaS149S0110000_38(aCallableS29S0110000_38, C19440910uy.LIZIZ.LIZIZ(aCallableS29S0110000_38.z1), 0));
        return Unit.INSTANCE;
    }

    public static final Object call$1(ACallableS29S0110000_38 aCallableS29S0110000_38) {
        if (aCallableS29S0110000_38.z1) {
            C1352590lC2.LIZ.clear();
        }
        List<User> items = ((FollowerItemList) aCallableS29S0110000_38.l0).getItems();
        if (items != null) {
            for (User user : items) {
                Keva keva = C1352590lC2.LIZ;
                String strLIZ = C1352590lC2.LIZ(user.getUid());
                if (strLIZ != null) {
                    C1352590lC2.LIZ.storeInt(strLIZ, user.userNotShow);
                }
            }
            return items;
        }
        return null;
    }

    public ACallableS29S0110000_38(Object obj, boolean z, int i) {
        this.$t = i;
        this.z1 = z;
        this.l0 = obj;
    }
}
