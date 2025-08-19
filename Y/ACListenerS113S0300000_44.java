package Y;

import X.C09HE;
import X.C09HG;
import X.C09HI;
import X.C19MP;
import X.C21423318lw;
import android.content.Context;
import android.content.DialogInterface;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.keva.Keva;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.feed.cocreate.CoCreateActionPresenter;
import com.ss.android.ugc.aweme.feed.cocreate.model.CoCreatorInvitationAction;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.quick.presenter.BottomBarDiversionController;
import com.ss.android.ugc.aweme.lvideo.theater.LVTheaterPageFragmentV2;
import com.ss.android.ugc.aweme.lvideo.theater.coupon.CouponResponse;
import io.reactivex.SingleEmitter;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;

/* loaded from: classes40.dex */
public class ACListenerS113S0300000_44 implements DialogInterface.OnClickListener {
    public final int $t;
    public Object l0;
    public Object l1;
    public Object l2;

    @Override // android.content.DialogInterface.OnClickListener
    public final void onClick(DialogInterface dialogInterface, int i) {
        switch (this.$t) {
            case 0:
                onClick$0(this, dialogInterface, i);
                break;
            case 1:
                onClick$1(this, dialogInterface, i);
                break;
            case 2:
                onClick$2(this, dialogInterface, i);
                break;
            case 3:
                onClick$3(this, dialogInterface, i);
                break;
            case 4:
                onClick$4(this, dialogInterface, i);
                break;
        }
    }

    public static final void onClick$0(ACListenerS113S0300000_44 aCListenerS113S0300000_44, DialogInterface dialogInterface, int i) {
        ((CoCreateActionPresenter) aCListenerS113S0300000_44.l0).LJ((CoCreatorInvitationAction) aCListenerS113S0300000_44.l1);
        ((SingleEmitter) aCListenerS113S0300000_44.l2).onSuccess(Boolean.TRUE);
    }

    public static final void onClick$1(ACListenerS113S0300000_44 aCListenerS113S0300000_44, DialogInterface dialogInterface, int i) {
        ((CoCreateActionPresenter) aCListenerS113S0300000_44.l0).LJ((CoCreatorInvitationAction) aCListenerS113S0300000_44.l1);
        ((Keva) ((CoCreateActionPresenter) aCListenerS113S0300000_44.l0).LJFF.getValue()).storeBoolean("co_creator_accept_confirm", true);
        ((SingleEmitter) aCListenerS113S0300000_44.l2).onSuccess(Boolean.TRUE);
    }

    public static final void onClick$2(ACListenerS113S0300000_44 aCListenerS113S0300000_44, DialogInterface dialogInterface, int i) {
        if (((Ref.BooleanRef) aCListenerS113S0300000_44.l0).element) {
            BottomBarDiversionController.LIZLLL(2, 1);
        }
        dialogInterface.dismiss();
        ((C19MP) aCListenerS113S0300000_44.l1).LJIJJ((Aweme) aCListenerS113S0300000_44.l2, true, ((Ref.BooleanRef) aCListenerS113S0300000_44.l0).element);
    }

    public static final void onClick$3(ACListenerS113S0300000_44 aCListenerS113S0300000_44, DialogInterface dialogInterface, int i) {
        if (((Ref.BooleanRef) aCListenerS113S0300000_44.l0).element) {
            BottomBarDiversionController.LIZLLL(2, 2);
        }
        dialogInterface.dismiss();
        ((C19MP) aCListenerS113S0300000_44.l1).LJ((Aweme) aCListenerS113S0300000_44.l2, true, ((Ref.BooleanRef) aCListenerS113S0300000_44.l0).element);
    }

    public static final void onClick$4(ACListenerS113S0300000_44 aCListenerS113S0300000_44, DialogInterface dialogInterface, int i) {
        String str;
        Context contextRequireContext = ((LVTheaterPageFragmentV2) aCListenerS113S0300000_44.l0).requireContext();
        String strLIZLLL = ((C21423318lw) aCListenerS113S0300000_44.l1).LIZLLL();
        if (strLIZLLL == null) {
            strLIZLLL = "";
        }
        C09HI c09hiXV = ((LVTheaterPageFragmentV2) aCListenerS113S0300000_44.l0).xV();
        c09hiXV.getClass();
        C09HG.LJIIIIZZ(contextRequireContext, strLIZLLL, new C09HE(c09hiXV));
        String strLJJLIIIJLJLI = ((CouponResponse) aCListenerS113S0300000_44.l2).LJJLIIIJLJLI();
        Boolean boolLJJLJLI = ((CouponResponse) aCListenerS113S0300000_44.l2).LJJLJLI();
        String str2 = ((LVTheaterPageFragmentV2) aCListenerS113S0300000_44.l0).xV().g;
        String str3 = ((LVTheaterPageFragmentV2) aCListenerS113S0300000_44.l0).xV().h;
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("enter_from", str2);
        eventMapBuilderNewBuilder.appendParam("ticket_id", strLJJLIIIJLJLI);
        eventMapBuilderNewBuilder.appendParam("previous_page", str3);
        if (Intrinsics.areEqual(boolLJJLJLI, Boolean.TRUE)) {
            str = "success";
        } else {
            str = "fail";
        }
        eventMapBuilderNewBuilder.appendParam("type", str);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("lvideo_ticket_snackbar_click", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.lvideo.theater.coupon.BusinessEventsKt", "com.ss.android.ugc.aweme.lvideo.theater.coupon.BusinessEventsKt", "emitCouponClickEvent", "(Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/String;)V", ProfileManager.VERSION);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public ACListenerS113S0300000_44(Object obj, CoCreateActionPresenter coCreateActionPresenter, CoCreatorInvitationAction coCreatorInvitationAction, SingleEmitter<Boolean> singleEmitter) {
        this.$t = singleEmitter;
        this.l0 = obj;
        this.l1 = coCreateActionPresenter;
        this.l2 = coCreatorInvitationAction;
    }
}
