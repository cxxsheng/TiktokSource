package Y;

import X.C10YT;
import X.C10ZO;
import X.C19303510Xe;
import X.C19311010a1;
import X.C19344110fM;
import X.C19348710g6;
import android.os.Bundle;
import com.ss.android.ugc.aweme.contact.bean.ContactFriendList;
import com.ss.android.ugc.aweme.contact.ui.ContactsActivity;
import com.ss.android.ugc.aweme.profile.model.FollowStatus;
import kotlin.jvm.functions.Function0;

/* loaded from: classes33.dex */
public class AObjectS342S0200000_38 implements Function0 {
    public final int $t;
    public Object l0;
    public Object l1;

    public static final Object invoke$0(AObjectS342S0200000_38 aObjectS342S0200000_38) {
        ContactsActivity.X3((ContactsActivity) aObjectS342S0200000_38.l0, (Bundle) aObjectS342S0200000_38.l1);
        return null;
    }

    public static final Object invoke$3(AObjectS342S0200000_38 aObjectS342S0200000_38) {
        C19344110fM.LJIIJJI((C19344110fM) aObjectS342S0200000_38.l0, (ContactFriendList) aObjectS342S0200000_38.l1);
        return null;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        switch (this.$t) {
            case 0:
                return invoke$0(this);
            case 1:
                return invoke$1(this);
            case 2:
                return invoke$2(this);
            case 3:
                return invoke$3(this);
            default:
                return null;
        }
    }

    public static final Object invoke$2(AObjectS342S0200000_38 aObjectS342S0200000_38) {
        C10ZO c10zo = (C10ZO) aObjectS342S0200000_38.l0;
        FollowStatus followStatus = (FollowStatus) aObjectS342S0200000_38.l1;
        c10zo.getClass();
        AObjectS201S0200000_38 aObjectS201S0200000_38 = new AObjectS201S0200000_38(c10zo, followStatus, 0);
        C19303510Xe c19303510Xe = new C19303510Xe();
        aObjectS201S0200000_38.invoke(c19303510Xe);
        return c19303510Xe.LIZ();
    }

    public static final Object invoke$1(AObjectS342S0200000_38 aObjectS342S0200000_38) {
        C10ZO c10zo = (C10ZO) aObjectS342S0200000_38.l0;
        FollowStatus followStatus = (FollowStatus) aObjectS342S0200000_38.l1;
        c10zo.getClass();
        C10YT c10yt = new C10YT(c10zo.b.LJFF(), c10zo.g);
        C19348710g6 c19348710g6LJJJJLL = c10zo.LJJJJLL();
        if (c19348710g6LJJJJLL != null) {
            c10yt.LJFF = C19311010a1.LIZIZ(c19348710g6LJJJJLL);
        }
        c10yt.LIZJ = "others_homepage";
        c10yt.LIZLLL = followStatus;
        return c10yt;
    }

    public AObjectS342S0200000_38(Object obj, Object obj2, int i) {
        this.$t = i;
        this.l0 = obj;
        this.l1 = obj2;
    }
}
