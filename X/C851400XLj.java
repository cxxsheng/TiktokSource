package X;

import Y.ACListenerS16S0200000_2;
import Y.ACListenerS40S0100000_2;
import android.view.View;
import android.widget.TextView;
import androidx.fragment.app.FragmentActivity;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.router.SmartRoute;
import com.bytedance.router.SmartRouter;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.following.group.view.AddUserButton;
import com.ss.android.ugc.aweme.following.group.viewModel.FollowingGroupSelectViewModel;
import com.ss.android.ugc.aweme.im.service.model.IMUser;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.relation.view.RelationUserNameBlock;
import java.util.Set;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.ALambdaS563S0200000_38;
import kotlin.jvm.internal.ALambdaS833S0100000_2;
import kotlin.jvm.internal.ALambdaS869S0100000_38;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0XLj, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes14.dex */
public final class C851400XLj extends RecyclerView.ViewHolder {
    public final Lazy a;
    public Function4<? super Integer, ? super Integer, ? super IMUser, ? super String, Unit> b;
    public final Lazy c;
    public User d;
    public final TextView e;
    public final TextView f;
    public final AddUserButton g;
    public final Lazy h;

    public final void i2() {
        User user = this.d;
        if (user != null) {
            String uid = user.getUid();
            String str = "";
            if (uid == null) {
                uid = "";
            }
            String secUid = user.getSecUid();
            if (secUid != null) {
                str = secUid;
            }
            SmartRoute smartRouteBuildRoute = SmartRouter.buildRoute(this.itemView.getContext(), "//user/profile");
            smartRouteBuildRoute.withParam("enter_from", "follow_group_detail");
            smartRouteBuildRoute.withParam("uid", uid);
            smartRouteBuildRoute.withParam("sec_user_id", str);
            smartRouteBuildRoute.open();
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C851400XLj(FragmentActivity fragmentActivity, View view) {
        super(view);
        Intrinsics.checkNotNullParameter(view, "view");
        this.a = LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.NONE, (Function0) new ALambdaS833S0100000_2(fragmentActivity, 263));
        this.c = LazyKt__LazyJVMKt.lazy(new ALambdaS869S0100000_38(this, 276));
        this.e = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.f0w);
        this.f = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id._3pz_res_0x7f0ac0e0);
        this.g = (AddUserButton) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id._5n_res_0x7f0a0546);
        this.h = LazyKt__LazyJVMKt.lazy(new ALambdaS563S0200000_38(this, fragmentActivity, 54));
    }

    public final void h2(IMUser imUser, int i, String searchKeyWord) {
        int i2;
        Set<String> set;
        Intrinsics.checkNotNullParameter(imUser, "imUser");
        Intrinsics.checkNotNullParameter(searchKeyWord, "searchKeyWord");
        IMUser.Companion.getClass();
        User userLIZLLL = IMUser.Companion.LIZLLL(imUser);
        this.d = userLIZLLL;
        AddUserButton addUserButton = this.g;
        FollowingGroupSelectViewModel followingGroupSelectViewModel = (FollowingGroupSelectViewModel) this.a.getValue();
        if (followingGroupSelectViewModel != null && (set = followingGroupSelectViewModel.k) != null && CollectionsKt___CollectionsKt.contains(set, imUser.getUid())) {
            i2 = 1;
        } else {
            i2 = 0;
        }
        addUserButton.setAddUserStatus(i2);
        C1034290cue c1034290cue = (C1034290cue) this.c.getValue();
        getAdapterPosition();
        c1034290cue.LIZ(userLIZLLL);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this.g, new ACListenerS16S0200000_2(this, imUser, 568));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this.itemView, new ACListenerS40S0100000_2(this, 2218));
        C110E.LIZJ(this.e, imUser, searchKeyWord, null);
        if (i != 0) {
            if (i == 1) {
                RelationUserNameBlock relationUserNameBlock = (RelationUserNameBlock) this.h.getValue();
                getAdapterPosition();
                relationUserNameBlock.LIZ(userLIZLLL);
                return;
            }
            return;
        }
        C110E.LJ(this.f, imUser, searchKeyWord);
    }
}
