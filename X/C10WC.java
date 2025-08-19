package X;

import android.content.Context;
import android.view.View;
import android.view.inputmethod.InputMethodManager;
import android.widget.PopupWindow;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.ViewModelProviders;
import com.bytedance.dux.popover.DuxPopover;
import com.bytedance.keva.Keva;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.closefriends.relation.sk2.CloseFriendsRelationService;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.friends.friendlist.RawFriendListViewModel;
import com.ss.android.ugc.aweme.friends.ui.popup.FamiliarNoticeController;
import com.ss.android.ugc.aweme.friends.viewmodel.RawFamiliarFriendsViewModel;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.userservice.api.IUserService;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import kotlin.Lazy;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* renamed from: X.10WC, reason: invalid class name */
/* loaded from: classes33.dex */
public final class C10WC implements InterfaceC19393110nG, PopupWindow.OnDismissListener {
    public static boolean j;
    public final User a;
    public final LifecycleOwner b;
    public final Context c;
    public final View d;
    public final C19299410Vp e;
    public final RawFamiliarFriendsViewModel f;
    public final RawFriendListViewModel g;
    public final InterfaceC19299710Vs h;
    public final int i;

    @Override // X.InterfaceC19393110nG
    public final void show() {
        InputMethodManager inputMethodManager;
        if (j) {
            return;
        }
        j = true;
        Object systemService = this.c.getSystemService("input_method");
        if ((systemService instanceof InputMethodManager) && (inputMethodManager = (InputMethodManager) systemService) != null) {
            inputMethodManager.hideSoftInputFromWindow(this.d.getWindowToken(), 0);
        }
        TimonTransmit.android_view_View_postDelayed(this.d, new Runnable() { // from class: X.10WD
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                C10WC c10wc = this.a;
                c10wc.e.LIZIZ(c10wc.d);
            }
        }, 100L);
        if (C194921117s.LIZIZ.isExperimentOn()) {
            EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
            eventMapBuilderNewBuilder.appendParam("enter_from", "click_friend_more");
            eventMapBuilderNewBuilder.appendParam("enter_method", "friends_list");
            eventMapBuilderNewBuilder.appendParam("to_user_id", this.a.getUid());
            TrackerAttributionWrapper.mobClickHelperOnEventV3("close_friends_modal_view_show", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.friends.ui.popup.MoreOptionManager", "com.ss.android.ugc.aweme.friends.ui.popup.MoreOptionManager", "show", "()V", "0");
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v1, types: [int] */
    /* JADX WARN: Type inference failed for: r2v4 */
    /* JADX WARN: Type inference failed for: r2v5 */
    @Override // android.widget.PopupWindow.OnDismissListener
    public final void onDismiss() {
        String uid;
        ?? BooleanValue;
        User user = this.a;
        if (user != null) {
            uid = user.getUid();
        } else {
            uid = null;
        }
        if (uid != null && uid.length() != 0 && Intrinsics.areEqual(this.h.PR0(), Boolean.TRUE)) {
            User user2 = this.a;
            if (user2.newFriendType == 2) {
                IUserService iUserService = C556160Lkp.LIZ;
                String uid2 = user2.getUid();
                if (uid2 == null) {
                    uid2 = "";
                }
                iUserService.LIZLLL(new C1024740cfF(uid2));
            }
        }
        j = false;
        this.f.wl1(this.a);
        this.g.getClass();
        if (!CloseFriendsRelationService.LIZIZ.getTwoWayCloseFriendEnable()) {
            Boolean bool = (Boolean) this.h.qt().getValue();
            if (bool != null) {
                BooleanValue = bool.booleanValue();
            } else {
                BooleanValue = this.i;
            }
            if (this.i != BooleanValue) {
                Lazy lazy = FamiliarNoticeController.LIZ;
                Context context = this.c;
                Intrinsics.checkNotNullParameter(context, "context");
                Lazy lazy2 = FamiliarNoticeController.LIZ;
                if (!((Keva) lazy2.getValue()).getBoolean("has_shown", false) && !C2397761Imx.LIZIZ.isNotificationEnabled(context)) {
                    Context context2 = this.c;
                    Intrinsics.checkNotNullParameter(context2, "context");
                    ((Keva) lazy2.getValue()).storeBoolean("has_shown", true);
                    C2397761Imx.LIZIZ.showNoticeSettingWhenChangeDialog(context2);
                } else if (BooleanValue == 1) {
                    C194944118p.LIZ(new C194944118p(), true, this.a, null, true, 20);
                } else {
                    C194944118p.LIZ(new C194944118p(), false, this.a, null, true, 20);
                }
                EventBusWrapper.post(new C407660Frt(this.a, BooleanValue));
            }
        }
        this.h.resetData();
    }

    public C10WC(User mUser, LifecycleOwner owner, Context mContext, View parentView, boolean z) {
        Intrinsics.checkNotNullParameter(mUser, "mUser");
        Intrinsics.checkNotNullParameter(owner, "owner");
        Intrinsics.checkNotNullParameter(mContext, "mContext");
        Intrinsics.checkNotNullParameter(parentView, "parentView");
        this.a = mUser;
        this.b = owner;
        this.c = mContext;
        this.d = parentView;
        C19299410Vp c19299410Vp = new C19299410Vp(mContext, owner, z, false);
        this.e = c19299410Vp;
        Intrinsics.checkNotNull(owner, "null cannot be cast to non-null type androidx.fragment.app.Fragment");
        Fragment fragment = (Fragment) owner;
        this.f = (RawFamiliarFriendsViewModel) ViewModelProviders.of(fragment).get(RawFamiliarFriendsViewModel.class);
        Intrinsics.checkNotNull(owner, "null cannot be cast to non-null type androidx.fragment.app.Fragment");
        this.g = (RawFriendListViewModel) ViewModelProviders.of(fragment).get(RawFriendListViewModel.class);
        C19512111Fk c19512111Fk = C19512111Fk.LIZIZ;
        Intrinsics.checkNotNull(owner, "null cannot be cast to non-null type androidx.fragment.app.Fragment");
        this.h = c19512111Fk.getProfileMoreItemViewModel(fragment);
        c19299410Vp.LJI = new C19299810Vt(this, c19299410Vp);
        DuxPopover duxPopover = c19299410Vp.LJFF;
        if (duxPopover != null) {
            duxPopover.setOnDismissListener(this);
        }
        this.i = mUser.getIsCloseFriend();
    }
}
