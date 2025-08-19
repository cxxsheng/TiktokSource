package Y;

import X.C0LNW;
import X.C10ZO;
import X.C10ZV;
import X.C112J;
import X.C15D6;
import X.C15DJ;
import X.C19348610g5;
import X.C19358710hi;
import X.C19359710hs;
import X.C19460310y6;
import X.C19512111Fk;
import X.C2180481AFf;
import android.view.View;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.ies.popviewmanager.PopViewManager;
import com.bytedance.ies.uikit.base.AbsFragment;
import com.ss.android.ugc.aweme.contact.ui.ContactsActivity;
import com.ss.android.ugc.aweme.im.IMProxy;
import com.ss.android.ugc.aweme.metrics.FollowUserEvent;
import com.ss.android.ugc.aweme.profile.model.FollowStatus;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.profile.popview.OtherProfileFollowPopViewTrigger;
import com.ss.android.ugc.aweme.setting.ui.DouYinSettingNewVersionActivity;
import com.ss.android.ugc.awemepushapi.IPushApi;
import com.ss.android.ugc.awemepushapi.PermissionScene;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;

/* loaded from: classes33.dex */
public class ARunnableS169S0200000_38 implements Runnable {
    public final int $t;
    public Object l0;
    public Object l1;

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
        }
    }

    public String toString() {
        return this.$t + "_" + super.toString();
    }

    public static final void run$1(ARunnableS169S0200000_38 aRunnableS169S0200000_38) {
        ContactsActivity contactsActivity = (ContactsActivity) aRunnableS169S0200000_38.l0;
        contactsActivity.f9263m.LLLLZI((List) aRunnableS169S0200000_38.l1);
    }

    public static final void run$10(ARunnableS169S0200000_38 aRunnableS169S0200000_38) {
        DouYinSettingNewVersionActivity douYinSettingNewVersionActivity = (DouYinSettingNewVersionActivity) aRunnableS169S0200000_38.l0;
        User user = (User) aRunnableS169S0200000_38.l1;
        douYinSettingNewVersionActivity.getClass();
        if (user != null && user.getUserStoryCount() > 0) {
            douYinSettingNewVersionActivity.g2.setVisibility(0);
        }
    }

    public static final void run$3(ARunnableS169S0200000_38 aRunnableS169S0200000_38) {
        String str;
        C19348610g5 c19348610g5 = (C19348610g5) aRunnableS169S0200000_38.l0;
        FollowUserEvent followUserEvent = (FollowUserEvent) aRunnableS169S0200000_38.l1;
        c19348610g5.LIZIZ.getClass();
        followUserEvent.LJJLIIIJ = null;
        if (c19348610g5.LIZIZ.LJJJJL == 1) {
            str = "card";
        } else {
            str = "item";
        }
        followUserEvent.LJJLJ = str;
    }

    public static final void run$4(ARunnableS169S0200000_38 aRunnableS169S0200000_38) {
        C19348610g5 c19348610g5 = (C19348610g5) aRunnableS169S0200000_38.l0;
        FollowUserEvent followUserEvent = (FollowUserEvent) aRunnableS169S0200000_38.l1;
        c19348610g5.LIZIZ.getClass();
        followUserEvent.LJJLIIIJ = null;
    }

    public static final void run$8(ARunnableS169S0200000_38 aRunnableS169S0200000_38) {
        ((IPushApi) aRunnableS169S0200000_38.l0).registerPitayaPushPermissionGuideTriggerListener(PermissionScene.SCENE_AFTER_USER_FOLLOW, new C15D6((AbsFragment) aRunnableS169S0200000_38.l1));
    }

    public static final void run$9(ARunnableS169S0200000_38 aRunnableS169S0200000_38) {
        ((IPushApi) aRunnableS169S0200000_38.l0).registerPitayaPushPermissionGuideTriggerListener(PermissionScene.SCENE_AFTER_USER_FOLLOW, new C15DJ((AbsFragment) aRunnableS169S0200000_38.l1));
    }

    public static final void run$0(ARunnableS169S0200000_38 aRunnableS169S0200000_38) {
        Runnable runnable = (Runnable) aRunnableS169S0200000_38.l0;
        C2180481AFf this$0 = (C2180481AFf) aRunnableS169S0200000_38.l1;
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        runnable.run();
        if (!((ArrayList) this$0.LJIIIIZZ).isEmpty()) {
            Iterator it = ((ArrayList) this$0.LJIIIIZZ).iterator();
            while (it.hasNext()) {
                ((Runnable) it.next()).run();
            }
            ((ArrayList) this$0.LJIIIIZZ).clear();
        }
    }

    public static final void run$5(ARunnableS169S0200000_38 aRunnableS169S0200000_38) {
        C19359710hs c19359710hs = (C19359710hs) aRunnableS169S0200000_38.l0;
        Exception exc = (Exception) aRunnableS169S0200000_38.l1;
        C19358710hi c19358710hi = c19359710hs.a;
        if (c19358710hi != null) {
            Map<Integer, String> map = C19460310y6.LIZ;
            String str = c19358710hi.LIZ;
            int i = c19359710hs.b.d;
            if (i == -1) {
                i = c19358710hi.LJIIJJI;
            }
            C19460310y6.LJIILJJIL(i, str, c19358710hi.LJI, exc, c19358710hi.LJJ, c19358710hi.LIZLLL);
        }
    }

    public static final void run$6(ARunnableS169S0200000_38 aRunnableS169S0200000_38) {
        C19359710hs c19359710hs = (C19359710hs) aRunnableS169S0200000_38.l0;
        Exception exc = (Exception) aRunnableS169S0200000_38.l1;
        C19358710hi c19358710hi = c19359710hs.a;
        if (c19358710hi != null) {
            Map<Integer, String> map = C19460310y6.LIZ;
            String str = c19358710hi.LIZ;
            int i = c19359710hs.b.d;
            if (i == -1) {
                i = c19358710hi.LJIIJJI;
            }
            C19460310y6.LJIILJJIL(i, str, c19358710hi.LJI, exc, c19358710hi.LJJ, c19358710hi.LIZLLL);
        }
    }

    public static final void run$7(ARunnableS169S0200000_38 aRunnableS169S0200000_38) throws JSONException {
        C10ZV c10zv = (C10ZV) aRunnableS169S0200000_38.l0;
        View view = (View) aRunnableS169S0200000_38.l1;
        if (c10zv.LJJIFFI()) {
            C19512111Fk c19512111Fk = C19512111Fk.LIZIZ;
            c19512111Fk.openEcomImPage(view, c10zv.D.LJJLL);
            c19512111Fk.ecomImEvent("click_customer_contact_btn", c10zv.D.LJJLL, "middle_page", view);
            return;
        }
        c10zv.LJJJJ(IMProxy.get(), Boolean.FALSE);
    }

    public static final void run$2(ARunnableS169S0200000_38 aRunnableS169S0200000_38) {
        C10ZO c10zo = (C10ZO) aRunnableS169S0200000_38.l0;
        FollowStatus followStatus = (FollowStatus) aRunnableS169S0200000_38.l1;
        LifecycleOwner lifecycleOwnerLJIJJLI = c10zo.b.LJIJJLI();
        if (c10zo.b != null && c10zo.isViewValid() && lifecycleOwnerLJIJJLI != null && c10zo.b.i) {
            OtherProfileFollowPopViewTrigger otherProfileFollowPopViewTrigger = OtherProfileFollowPopViewTrigger.LIZ;
            otherProfileFollowPopViewTrigger.getClass();
            PopViewManager.LJIIIIZZ(lifecycleOwnerLJIJJLI, new String[]{C0LNW.LIZ(otherProfileFollowPopViewTrigger)}, new AObjectS516S0100000_38(followStatus, 9));
            PopViewManager.LJIIIIZZ(lifecycleOwnerLJIJJLI, new String[]{"key_familiar_scene_popview_trigger_params"}, new AObjectS342S0200000_38(c10zo, followStatus, 1));
            PopViewManager.LJIIIIZZ(lifecycleOwnerLJIJJLI, new String[]{"EditRemarkNameGuideRegistry"}, new AObjectS342S0200000_38(c10zo, followStatus, 2));
            PopViewManager.LJIIJJI(C112J.LIZIZ(c10zo.b.LJFF(), lifecycleOwnerLJIJJLI), otherProfileFollowPopViewTrigger);
        }
    }

    public ARunnableS169S0200000_38(Object obj, Object obj2, int i) {
        this.$t = i;
        this.l0 = obj2;
        this.l1 = obj;
    }
}
