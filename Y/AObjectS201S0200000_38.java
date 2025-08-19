package Y;

import X.C10ZO;
import X.C10ZV;
import X.C19297510Uw;
import X.C19303510Xe;
import X.C19348610g5;
import X.C19359710hs;
import X.C20525315Dc;
import android.content.Context;
import android.view.View;
import androidx.fragment.app.FragmentActivity;
import com.bytedance.ies.uikit.base.AbsFragment;
import com.ss.android.ugc.aweme.metrics.FollowUserEvent;
import com.ss.android.ugc.aweme.profile.model.FollowStatus;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.setting.ui.DouYinSettingNewVersionActivity;
import com.ss.android.ugc.awemepushapi.IPushApi;
import com.ss.aweme.paas.CallScope;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes33.dex */
public class AObjectS201S0200000_38 implements Function1 {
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
            case 2:
                return invoke$2(this, obj);
            case 3:
                return invoke$3(this, obj);
            case 4:
                return invoke$4(this, obj);
            case 5:
                return invoke$5(this, obj);
            case 6:
                return invoke$6(this, obj);
            case 7:
                return invoke$7(this, obj);
            case 8:
                return invoke$8(this, obj);
            default:
                return null;
        }
    }

    public static final Object invoke$0(AObjectS201S0200000_38 aObjectS201S0200000_38, Object obj) {
        C10ZO c10zo = (C10ZO) aObjectS201S0200000_38.l0;
        FollowStatus followStatus = (FollowStatus) aObjectS201S0200000_38.l1;
        C19303510Xe c19303510Xe = (C19303510Xe) obj;
        c19303510Xe.LIZ = c10zo.g;
        c19303510Xe.LIZIZ = followStatus;
        String strLJJIJL = c10zo.LJJIJL();
        Intrinsics.checkNotNullParameter(strLJJIJL, "<set-?>");
        c19303510Xe.LIZJ = strLJJIJL;
        c19303510Xe.LIZLLL = "others_homepage_follow_btn";
        return null;
    }

    public static final Object invoke$1(AObjectS201S0200000_38 aObjectS201S0200000_38, Object obj) {
        C19297510Uw c19297510Uw = (C19297510Uw) aObjectS201S0200000_38.l0;
        FragmentActivity fragmentActivity = (FragmentActivity) aObjectS201S0200000_38.l1;
        CallScope callScope = (CallScope) obj;
        c19297510Uw.getClass();
        callScope.on(5, new ARunnableS147S0000000_10(11));
        return callScope.onDefault(new ARunnableS374S0100000_38(c19297510Uw, fragmentActivity, 3));
    }

    public static final Object invoke$2(AObjectS201S0200000_38 aObjectS201S0200000_38, Object obj) {
        C19348610g5 c19348610g5 = (C19348610g5) aObjectS201S0200000_38.l0;
        FollowUserEvent followUserEvent = (FollowUserEvent) aObjectS201S0200000_38.l1;
        CallScope callScope = (CallScope) obj;
        c19348610g5.getClass();
        callScope.on(2, new ARunnableS169S0200000_38(followUserEvent, c19348610g5, 3));
        return callScope.onDefault(new ARunnableS147S0000000_10(11));
    }

    public static final Object invoke$3(AObjectS201S0200000_38 aObjectS201S0200000_38, Object obj) {
        C19348610g5 c19348610g5 = (C19348610g5) aObjectS201S0200000_38.l0;
        FollowUserEvent followUserEvent = (FollowUserEvent) aObjectS201S0200000_38.l1;
        CallScope callScope = (CallScope) obj;
        c19348610g5.getClass();
        callScope.on(2, new ARunnableS169S0200000_38(followUserEvent, c19348610g5, 4));
        return callScope.onDefault(new ARunnableS147S0000000_10(11));
    }

    public static final Object invoke$4(AObjectS201S0200000_38 aObjectS201S0200000_38, Object obj) {
        C19359710hs c19359710hs = (C19359710hs) aObjectS201S0200000_38.l0;
        Exception exc = (Exception) aObjectS201S0200000_38.l1;
        CallScope callScope = (CallScope) obj;
        c19359710hs.getClass();
        callScope.on(3, new ARunnableS169S0200000_38(exc, c19359710hs, 5));
        callScope.on(4, new ARunnableS169S0200000_38(exc, c19359710hs, 6));
        return callScope.onDefault(new ARunnableS147S0000000_10(11));
    }

    public static final Object invoke$5(AObjectS201S0200000_38 aObjectS201S0200000_38, Object obj) {
        C10ZV c10zv = (C10ZV) aObjectS201S0200000_38.l0;
        View view = (View) aObjectS201S0200000_38.l1;
        CallScope callScope = (CallScope) obj;
        c10zv.getClass();
        callScope.on(5, new ARunnableS169S0200000_38(view, c10zv, 7));
        return callScope.onDefault(new ARunnableS374S0100000_38(c10zv, 8));
    }

    public static final Object invoke$6(AObjectS201S0200000_38 aObjectS201S0200000_38, Object obj) {
        IPushApi iPushApi = (IPushApi) aObjectS201S0200000_38.l0;
        AbsFragment absFragment = (AbsFragment) aObjectS201S0200000_38.l1;
        CallScope callScope = (CallScope) obj;
        callScope.on(4, new ARunnableS169S0200000_38(absFragment, iPushApi, 8));
        return callScope.onDefault(new ARunnableS169S0200000_38(absFragment, iPushApi, 9));
    }

    public static final Object invoke$7(AObjectS201S0200000_38 aObjectS201S0200000_38, Object obj) {
        DouYinSettingNewVersionActivity douYinSettingNewVersionActivity = (DouYinSettingNewVersionActivity) aObjectS201S0200000_38.l0;
        User user = (User) aObjectS201S0200000_38.l1;
        CallScope callScope = (CallScope) obj;
        douYinSettingNewVersionActivity.getClass();
        callScope.on(3, new ARunnableS162S0000000_38(5));
        callScope.on(6, new ARunnableS162S0000000_38(5));
        return callScope.onDefault(new ARunnableS169S0200000_38(user, douYinSettingNewVersionActivity, 10));
    }

    public static final Object invoke$8(AObjectS201S0200000_38 aObjectS201S0200000_38, Object obj) {
        Context context = (Context) aObjectS201S0200000_38.l0;
        C20525315Dc c20525315Dc = (C20525315Dc) aObjectS201S0200000_38.l1;
        CallScope callScope = (CallScope) obj;
        callScope.on(4, new ARunnableS374S0100000_38(context, 13));
        return callScope.onDefault(new ARunnableS374S0100000_38(c20525315Dc, 14));
    }

    public AObjectS201S0200000_38(Object obj, Object obj2, int i) {
        this.$t = i;
        this.l0 = obj;
        this.l1 = obj2;
    }
}
