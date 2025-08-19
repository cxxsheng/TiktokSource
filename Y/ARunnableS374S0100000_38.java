package Y;

import X.AbstractC673860QOn;
import X.C0QLV;
import X.C10RI;
import X.C10ZV;
import X.C15D6;
import X.C19297510Uw;
import X.C19512111Fk;
import X.C20525315Dc;
import X.C454070HkY;
import X.C673850QOm;
import X.C784780Ujh;
import X.InterfaceC1017790cU2;
import X.InterfaceC1992507kW;
import android.content.Context;
import android.text.TextUtils;
import androidx.fragment.app.FragmentActivity;
import com.im.platform.PlatformAbility;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.contact.ui.ContactsActivity;
import com.ss.android.ugc.aweme.im.IMProxy;
import com.ss.android.ugc.aweme.im.service.IIMService;
import com.ss.android.ugc.aweme.metrics.FollowUserEvent;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.profile.panda.utils.PandaViewUtils;
import com.ss.android.ugc.aweme.socialnotice.view.activity.NotificationDetailActivity;
import com.ss.android.ugc.aweme.views.DmtLoadingDialog;
import com.ss.android.ugc.awemepushapi.IBasePushPermissionLoadStrategy;
import com.ss.android.ugc.awemepushapi.IPushPermissionGuideData;
import com.ss.android.ugc.awemepushapi.IPushPermissionUIGuideLoadListener;
import com.ss.android.ugc.awemepushapi.PermissionScene;
import com.ss.android.ugc.awemepushapi.PermissionType;
import com.ss.aweme.paas.AwemePaasTargetUtilsKt;
import com.ss.aweme.paas.CallResult;
import com.ss.aweme.paas.CallScope;
import java.util.HashMap;
import kotlin.Lazy;
import kotlin.Unit;
import org.json.JSONException;

/* loaded from: classes33.dex */
public class ARunnableS374S0100000_38 implements Runnable {
    public final int $t;
    public Object l0;

    @Override // java.lang.Runnable
    public final void run() throws JSONException {
        switch (this.$t) {
            case 0:
                run$0(this);
                break;
            case 1:
                run$1(this);
                break;
            case 2:
                run$2(this);
                break;
            case 3:
                run$3(this);
                break;
            case 4:
                run$4(this);
                break;
            case 5:
                run$5(this);
                break;
            case 6:
                run$6(this);
                break;
            case 7:
                run$7(this);
                break;
            case 8:
                run$8(this);
                break;
            case 9:
                run$9(this);
                break;
            case 10:
                run$10(this);
                break;
            case 11:
                run$11(this);
                break;
            case 12:
                run$12(this);
                break;
            case 13:
                run$13(this);
                break;
            case 14:
                run$14(this);
                break;
        }
    }

    public String toString() {
        return this.$t + "_" + super.toString();
    }

    public static final void run$0(ARunnableS374S0100000_38 aRunnableS374S0100000_38) {
        ((DmtLoadingDialog) aRunnableS374S0100000_38.l0).dismiss();
    }

    public static final void run$12(ARunnableS374S0100000_38 aRunnableS374S0100000_38) {
        ((NotificationDetailActivity) aRunnableS374S0100000_38.l0).X3();
    }

    public static final void run$3(ARunnableS374S0100000_38 aRunnableS374S0100000_38) {
        ((C19297510Uw) aRunnableS374S0100000_38.l0).getClass();
    }

    public static final void run$9(ARunnableS374S0100000_38 aRunnableS374S0100000_38) {
        ((C10ZV) aRunnableS374S0100000_38.l0).LJJI(true);
    }

    public static final void run$13(ARunnableS374S0100000_38 aRunnableS374S0100000_38) {
        Context context = (Context) aRunnableS374S0100000_38.l0;
        if (context instanceof FragmentActivity) {
            C454070HkY.LIZ().registerPitayaPushPermissionGuideTriggerListener(PermissionScene.SCENE_AFTER_PUBLISH, new C15D6((FragmentActivity) context));
        }
    }

    public static final void run$14(ARunnableS374S0100000_38 aRunnableS374S0100000_38) {
        final C20525315Dc c20525315Dc = (C20525315Dc) aRunnableS374S0100000_38.l0;
        C454070HkY.LIZ().registerPitayaPushPermissionGuideTriggerListener(PermissionScene.SCENE_AFTER_PUBLISH, new IBasePushPermissionLoadStrategy<IPushPermissionGuideData>() { // from class: X.15Cw
            @Override // com.ss.android.ugc.awemepushapi.IBasePushPermissionLoadStrategy
            public final PermissionType getPermissionType() {
                return PermissionType.PERMISSION_TYPE_FUNCTIONAL;
            }

            @Override // com.ss.android.ugc.awemepushapi.IBasePushPermissionLoadStrategy
            public final IPushPermissionUIGuideLoadListener<IPushPermissionGuideData> getPushPermissionUIComponentLoadListener() {
                return c20525315Dc;
            }
        });
    }

    public static final void run$2(ARunnableS374S0100000_38 aRunnableS374S0100000_38) {
        FollowUserEvent followUserEvent = (FollowUserEvent) aRunnableS374S0100000_38.l0;
        if (!TextUtils.isEmpty(followUserEvent.LLIFFJFJJ)) {
            followUserEvent.LJ("register_from", followUserEvent.LLIFFJFJJ, InterfaceC1992507kW.LIZ);
        }
    }

    public static final void run$5(ARunnableS374S0100000_38 aRunnableS374S0100000_38) {
        C10ZV c10zv = (C10ZV) aRunnableS374S0100000_38.l0;
        if (c10zv.i.size() > 0) {
            c10zv.LJIIIZ(!c10zv.i.remove(0).LIZ);
        }
    }

    public static final void run$6(ARunnableS374S0100000_38 aRunnableS374S0100000_38) {
        C10ZV c10zv = (C10ZV) aRunnableS374S0100000_38.l0;
        if (c10zv.LJJIFFI()) {
            c10zv.p.setText(R.string.__res_0x7f1129a5);
        }
    }

    public static final void run$1(ARunnableS374S0100000_38 aRunnableS374S0100000_38) {
        ContactsActivity contactsActivity = (ContactsActivity) aRunnableS374S0100000_38.l0;
        if (!contactsActivity.isFinishing()) {
            contactsActivity.b.LJIILL(new C784780Ujh(20, -2, 0, 0, contactsActivity.c, contactsActivity.a));
            contactsActivity.c4();
        }
    }

    public static final void run$10(ARunnableS374S0100000_38 aRunnableS374S0100000_38) {
        C10ZV c10zv = (C10ZV) aRunnableS374S0100000_38.l0;
        if (c10zv.LJJIFFI()) {
            c10zv.p.setText(R.string.__res_0x7f1129a5);
            C19512111Fk.LIZIZ.ecomImEvent("show_customer_contact_btn", c10zv.D.LJJLL, "middle_page", c10zv.b);
        }
    }

    public static final void run$11(ARunnableS374S0100000_38 aRunnableS374S0100000_38) {
        NotificationDetailActivity notificationDetailActivity = (NotificationDetailActivity) aRunnableS374S0100000_38.l0;
        int intExtra = notificationDetailActivity.getIntent().getIntExtra("from_where", -1);
        if (intExtra != 1822 && intExtra != 1842) {
            notificationDetailActivity.X3();
        } else {
            PlatformAbility.LIZIZ.getBizSessionLegou().LJIILIIL(new HashMap(), new AObjectS327S0100000_38(notificationDetailActivity, 29));
        }
    }

    public static final void run$7(ARunnableS374S0100000_38 aRunnableS374S0100000_38) {
        C10ZV c10zv = (C10ZV) aRunnableS374S0100000_38.l0;
        if (c10zv.LJJIFFI()) {
            c10zv.p.setText(R.string.__res_0x7f1129a5);
            C19512111Fk.LIZIZ.ecomImEvent("show_customer_contact_btn", c10zv.D.LJJLL, "middle_page", c10zv.b);
        }
    }

    public static final void run$8(ARunnableS374S0100000_38 aRunnableS374S0100000_38) throws JSONException {
        C10ZV c10zv = (C10ZV) aRunnableS374S0100000_38.l0;
        c10zv.getClass();
        IIMService iIMService = IMProxy.get();
        User user = c10zv.D.LJJLL;
        if (user != null && !TextUtils.isEmpty(user.getImPigeonSchema())) {
            c10zv.LJJJJ(iIMService, Boolean.TRUE);
        } else {
            c10zv.LJJJJ(iIMService, Boolean.FALSE);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v15, types: [T, kotlin.Unit] */
    public static final void run$4(ARunnableS374S0100000_38 aRunnableS374S0100000_38) {
        C0QLV c0qlv;
        FragmentActivity fragmentActivity = (FragmentActivity) aRunnableS374S0100000_38.l0;
        Lazy lazy = PandaViewUtils.LIZ;
        if (!C10RI.LJIILIIL(fragmentActivity)) {
            InterfaceC1017790cU2 inflater = null;
            if ((fragmentActivity instanceof C0QLV) && (c0qlv = (C0QLV) fragmentActivity) != null) {
                inflater = c0qlv.getInflater();
            }
            if (inflater instanceof AbstractC673860QOn) {
                C673850QOm c673850QOmLJ = ((AbstractC673860QOn) inflater).LJ();
                CallScope callScope = new CallScope();
                AwemePaasTargetUtilsKt.getCurrentAppTarget();
                if (!callScope.getHasMatched()) {
                    CallResult callResult = callScope.getCallResult();
                    c673850QOmLJ.LIZ(R.layout.__res_0x7f0d2b8b, 1);
                    c673850QOmLJ.LIZ(R.layout.__res_0x7f0d2b8f, 1);
                    c673850QOmLJ.LIZ(R.layout.__res_0x7f0d2b91, 1);
                    c673850QOmLJ.LIZ(R.layout.__res_0x7f0d2b94, 1);
                    c673850QOmLJ.LIZ(R.layout.__res_0x7f0d2b88, 1);
                    c673850QOmLJ.LIZ(R.layout.__res_0x7f0d2bef, 1);
                    c673850QOmLJ.LIZ(R.layout.__res_0x7f0d2ab6, 1);
                    c673850QOmLJ.LIZ(R.layout.__res_0x7f0d2b2f, 4);
                    c673850QOmLJ.LIZ(R.layout.__res_0x7f0d2a99, 3);
                    c673850QOmLJ.LIZIZ.LIZLLL(c673850QOmLJ, 0L);
                    callResult.value = Unit.INSTANCE;
                }
                callScope.getCallResult();
            }
        }
    }

    public ARunnableS374S0100000_38(Object obj, int i) {
        this.$t = i;
        this.l0 = obj;
    }

    public ARunnableS374S0100000_38(C19297510Uw c19297510Uw, FragmentActivity fragmentActivity, int i) {
        this.$t = i;
        this.l0 = c19297510Uw;
    }
}
