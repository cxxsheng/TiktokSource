package Y;

import X.C0WN1;
import X.C1HPU;
import X.C2344001GiR;
import X.C2352751GwY;
import X.C2352821Gwf;
import android.content.DialogInterface;
import androidx.appcompat.app.AppCompatActivity;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.router.SmartRouter;
import com.bytedance.sdk.account.common.model.SendAuth$Response;
import com.ixigua.videomanage.entity.CreateVideoItem;
import com.ss.android.ugc.aweme.openauthorize.AwemeAuthSilentActivity;
import com.ss.android.ugc.aweme.openauthorize.AwemeAuthorizedActivity;
import com.ss.android.ugc.aweme.shortvideo.ui.common.utils.AnchorPermissionChecker;
import org.json.JSONException;

/* loaded from: classes48.dex */
public class ACListenerS266S0200000_51 implements DialogInterface.OnClickListener {
    public final int $t;
    public Object l0;
    public Object l1;

    @Override // android.content.DialogInterface.OnClickListener
    public final void onClick(DialogInterface dialogInterface, int i) throws JSONException {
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
            case 5:
                onClick$5(this, dialogInterface, i);
                break;
            case 6:
                onClick$6(this, dialogInterface, i);
                break;
        }
    }

    public ACListenerS266S0200000_51(Object obj, Object obj2, int i) {
        this.$t = i;
        this.l1 = obj;
        this.l0 = obj2;
    }

    public static final void onClick$1(ACListenerS266S0200000_51 aCListenerS266S0200000_51, DialogInterface dialogInterface, int i) throws JSONException {
        ((AwemeAuthSilentActivity) aCListenerS266S0200000_51.l0).sendResponse((SendAuth$Response) aCListenerS266S0200000_51.l1);
    }

    public static final void onClick$2(ACListenerS266S0200000_51 aCListenerS266S0200000_51, DialogInterface dialogInterface, int i) throws JSONException {
        ((AwemeAuthSilentActivity) aCListenerS266S0200000_51.l0).sendResponse((SendAuth$Response) aCListenerS266S0200000_51.l1);
    }

    public static final void onClick$3(ACListenerS266S0200000_51 aCListenerS266S0200000_51, DialogInterface dialogInterface, int i) throws JSONException {
        ((AwemeAuthorizedActivity) aCListenerS266S0200000_51.l0).sendResponse((SendAuth$Response) aCListenerS266S0200000_51.l1);
    }

    public static final void onClick$4(ACListenerS266S0200000_51 aCListenerS266S0200000_51, DialogInterface dialogInterface, int i) throws JSONException {
        ((AwemeAuthorizedActivity) aCListenerS266S0200000_51.l0).sendResponse((SendAuth$Response) aCListenerS266S0200000_51.l1);
    }

    public static final void onClick$0(final ACListenerS266S0200000_51 aCListenerS266S0200000_51, DialogInterface dialogInterface, int i) {
        C2352821Gwf c2352821Gwf = ((C2352751GwY) aCListenerS266S0200000_51.l1).LIZ;
        C2344001GiR.LIZ(c2352821Gwf.k, true, (CreateVideoItem) aCListenerS266S0200000_51.l0, c2352821Gwf.f4938t, new C0WN1() { // from class: X.1GwX
            @Override // X.C0WN1
            public final void LIZ() {
                StringBuilder sb = StringBuilderCache.get();
                sb.append(((C2352751GwY) this.LIZ.l1).LIZ.getUserId());
                sb.append("");
                C492601pB.onEvent("stick_on_top", "user_id", StringBuilderCache.release(sb), "has_top_video", "yes", "incentive_user", String.valueOf(((C2352751GwY) this.LIZ.l1).LIZ.I));
                ((C2352751GwY) this.LIZ.l1).LIZ.zV();
            }
        });
    }

    public static final void onClick$5(ACListenerS266S0200000_51 aCListenerS266S0200000_51, DialogInterface dialogInterface, int i) {
        AppCompatActivity appCompatActivity = ((AnchorPermissionChecker) aCListenerS266S0200000_51.l0).LIZ;
        String strLIZ = ((C1HPU) aCListenerS266S0200000_51.l1).LIZ();
        if (strLIZ == null) {
            strLIZ = "";
        }
        SmartRouter.buildRoute(appCompatActivity, strLIZ).open();
    }

    public static final void onClick$6(ACListenerS266S0200000_51 aCListenerS266S0200000_51, DialogInterface dialogInterface, int i) {
        AppCompatActivity appCompatActivity = ((AnchorPermissionChecker) aCListenerS266S0200000_51.l0).LIZ;
        String strLIZ = ((C1HPU) aCListenerS266S0200000_51.l1).LIZ();
        if (strLIZ == null) {
            strLIZ = "";
        }
        SmartRouter.buildRoute(appCompatActivity, strLIZ).open();
    }
}
