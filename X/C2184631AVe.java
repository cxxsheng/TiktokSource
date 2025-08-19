package X;

import Y.ACListenerS59S0100000_22;
import Y.AObjectS182S0100000_46;
import android.app.Activity;
import android.text.TextUtils;
import android.view.View;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.base.ui.AvatarImageView;
import com.ss.android.ugc.aweme.base.utils.UnitUtils;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.metrics.FollowUserEvent;
import com.ss.android.ugc.aweme.profile.model.FollowStatus;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.service.RelationService;
import com.ss.android.ugc.incentive_social.sendgold.adapter.GoldInteractionDialogViewHolder$4;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS344S0000000_46;
import kotlin.jvm.internal.ALambdaS869S0100000_38;
import kotlin.jvm.internal.ALambdaS877S0100000_46;
import kotlin.jvm.internal.ALambdaS922S0100000_38;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1AVe, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes42.dex */
public final class C2184631AVe extends RecyclerView.ViewHolder {
    public final Activity a;
    public final String b;
    public final Lazy c;
    public final Lazy d;
    public final AvatarImageView e;
    public final TextView f;
    public final TextView g;
    public User h;
    public C2184761AVr i;
    public final C19442610vF j;
    public final Lazy k;

    public final C2184731AVo h2() {
        return (C2184731AVo) this.c.getValue();
    }

    public final boolean i2() {
        String uid;
        Aweme aweme;
        String authorUid;
        User curUser = AccountProxyService.userService().getCurUser();
        String str = "";
        if (curUser == null || (uid = curUser.getUid()) == null) {
            uid = "";
        }
        C2184731AVo c2184731AVoH2 = h2();
        if (c2184731AVoH2 != null && (aweme = c2184731AVoH2.g) != null && (authorUid = aweme.getAuthorUid()) != null) {
            str = authorUid;
        }
        return TextUtils.equals(uid, str);
    }

    public final void j2() {
        this.g.setText("领取");
        this.g.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#FFFFFF"));
        this.g.setBackgroundResource(R.drawable.__res_0x7f0822f1);
        this.g.setVisibility(0);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2184631AVe(Activity activity, View view, String str) {
        super(view);
        Intrinsics.checkNotNullParameter(view, "view");
        this.a = activity;
        this.b = str;
        this.c = LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.NONE, (Function0) AFLambdaS344S0000000_46.get$arr$(568));
        Lazy lazy = LazyKt__LazyJVMKt.lazy(new ALambdaS877S0100000_46(this, 1018));
        this.d = lazy;
        this.e = (AvatarImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.iv_avatar);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.user_name);
        this.f = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.v8i);
        TextView mImBtn = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.k44);
        this.g = mImBtn;
        this.k = LazyKt__LazyJVMKt.lazy(new ALambdaS869S0100000_38(this, 1034));
        Intrinsics.checkNotNullExpressionValue(mImBtn, "mImBtn");
        C1317904z0 c1317904z0LIZ = C1317804yz.LIZ(mImBtn);
        c1317904z0LIZ.LIZ(R.color.__res_0x7f06103a);
        c1317904z0LIZ.LIZJ.setCornerRadius(UnitUtils.dp2px(4.0d));
        c1317904z0LIZ.LIZJ();
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this.itemView, new ACListenerS59S0100000_22(this, 48));
        C556160Lkp.LIZ.LJJJ(C08CP.LIZ(new ALambdaS922S0100000_38(this, 990)), new AObjectS182S0100000_46(this, 236));
        C19442610vF c19442610vF = new C19442610vF((C2184711AVm) lazy.getValue(), new C19321610bj() { // from class: X.1AWJ
            @Override // X.C19321610bj, X.InterfaceC19442910vI
            public final int LIZ() {
                return 28;
            }

            @Override // X.C19321610bj, X.InterfaceC19442910vI
            public final String getEnterFrom() {
                String str2;
                C2184731AVo c2184731AVoH2 = this.LIZ.h2();
                if (c2184731AVoH2 == null || (str2 = c2184731AVoH2.h) == null) {
                    return "";
                }
                return str2;
            }

            @Override // X.C19321610bj, X.InterfaceC19442910vI
            public final String getPreviousPage() {
                String str2;
                C2184731AVo c2184731AVoH2 = this.LIZ.h2();
                if (c2184731AVoH2 == null || (str2 = c2184731AVoH2.k) == null) {
                    return "";
                }
                return str2;
            }

            @Override // X.C19321610bj, X.InterfaceC19442910vI
            public final int LIZIZ() {
                String str2;
                C2184731AVo c2184731AVoH2 = this.LIZ.h2();
                if (c2184731AVoH2 == null || (str2 = c2184731AVoH2.k) == null) {
                    str2 = "";
                }
                switch (str2.hashCode()) {
                    case -1289597002:
                        if (!str2.equals("homepage_familiar")) {
                            return -1;
                        }
                        return 24;
                    case -562830579:
                        if (!str2.equals("personal_homepage")) {
                            return -1;
                        }
                        return 31;
                    case 809483594:
                        if (!str2.equals("others_homepage")) {
                            return -1;
                        }
                        return 19;
                    case 1691937916:
                        if (!str2.equals("homepage_hot")) {
                            return -1;
                        }
                        return 13;
                    default:
                        return -1;
                }
            }

            @Override // X.C19321610bj, X.InterfaceC19442910vI
            public final void LJ(int i, User user) {
                String str2;
                String str3;
                Aweme aweme;
                String str4;
                String str5;
                String str6;
                Intrinsics.checkNotNullParameter(user, "user");
                Object value = this.LIZ.d.getValue();
                user.getFollowerStatus();
                value.getClass();
                if (i == 0) {
                    str2 = "follow_cancel";
                } else {
                    str2 = "follow";
                }
                FollowUserEvent followUserEvent = new FollowUserEvent(str2);
                C2184731AVo c2184731AVoH2 = this.LIZ.h2();
                String str7 = "";
                if (c2184731AVoH2 == null || (str3 = c2184731AVoH2.h) == null) {
                    str3 = "";
                }
                followUserEvent.LIZJ = str3;
                String uid = user.getUid();
                followUserEvent.LJJJLL = uid;
                followUserEvent.LLFII = uid;
                C2184731AVo c2184731AVoH22 = this.LIZ.h2();
                if (c2184731AVoH22 != null && (str6 = c2184731AVoH22.k) != null) {
                    str7 = str6;
                }
                followUserEvent.LJJJJZI = str7;
                C2184631AVe c2184631AVe = this.LIZ;
                c2184631AVe.getClass();
                RelationService relationService = RelationService.INSTANCE;
                C2184731AVo c2184731AVoH23 = c2184631AVe.h2();
                if (c2184731AVoH23 != null) {
                    aweme = c2184731AVoH23.g;
                } else {
                    aweme = null;
                }
                followUserEvent.LJL = relationService.isAwemeFamiliar(aweme) ? 1 : 0;
                followUserEvent.LJLI = C192241102q.LIZIZ(user);
                followUserEvent.LJZI = this.LIZ.b;
                if (Intrinsics.areEqual(str2, "follow_cancel")) {
                    if (user.getFollowStatus() == 2) {
                        str5 = "be_followed";
                    } else {
                        str5 = "unfollow";
                    }
                    followUserEvent.LJJZ = str5;
                } else {
                    if (user.getFollowerStatus() == 1) {
                        str4 = "mutual";
                    } else {
                        str4 = "single";
                    }
                    followUserEvent.LJJZ = str4;
                }
                followUserEvent.post();
            }
        }, new GoldInteractionDialogViewHolder$4(this));
        this.j = c19442610vF;
        c19442610vF.e = new InterfaceC19443510vO() { // from class: X.1AVh
            @Override // X.InterfaceC19443510vO
            public final void LIZ(FollowStatus followStatus) {
                if (this.LIZ.h2() != null) {
                    Intrinsics.checkNotNull(followStatus);
                    Intrinsics.checkNotNullParameter(followStatus, "followStatus");
                }
            }
        };
        c19442610vF.k = new InterfaceC19443610vP() { // from class: X.1AVl
            @Override // X.InterfaceC19443610vP
            public final boolean LIZ(int i) {
                return false;
            }
        };
    }
}
