package X;

import Y.ACListenerS42S0100000_4;
import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.widget.ImageView;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.bytedance.lighten.core.Lighten;
import com.bytedance.lighten.core.LightenImageRequestBuilder;
import com.bytedance.lighten.loader.SmartCircleImageView;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.account.service.AccountVerifyInfo;
import com.ss.android.ugc.aweme.profile.model.User;
import kotlin.jvm.internal.AFLambdaS391S0000000_33;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.08bo, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes45.dex */
public final class C2193308bo extends RecyclerView.ViewHolder {
    public final C08P9 a;
    public final SmartCircleImageView b;
    public final View c;
    public final DmtTextView d;
    public final View e;
    public final DmtTextView f;
    public final DmtTextView g;
    public final DmtTextView h;
    public final ImageView i;
    public User j;
    public int k;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2193308bo(View itemView, C10IE userAction) {
        super(itemView);
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        Intrinsics.checkNotNullParameter(userAction, "userAction");
        this.a = userAction;
        this.b = (SmartCircleImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.avatar_iv);
        this.c = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.bes);
        this.d = (DmtTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.jev);
        this.e = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.ot__res_0x7f0a62f7);
        this.f = (DmtTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id._32p_res_0x7f0ac2e2);
        this.g = (DmtTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.je3);
        this.h = (DmtTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.gb_);
        this.i = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id._33c_res_0x7f0ac2fd);
        this.k = -1;
    }

    public final void h2(int i, User user) {
        String secUid;
        String uid;
        boolean z;
        boolean z2;
        User user2;
        String nickname;
        long followerCount;
        AccountVerifyInfo accountVerifyInfoFromUser;
        Integer numValueOf;
        if (user == null) {
            return;
        }
        this.j = user;
        this.k = i;
        LightenImageRequestBuilder lightenImageRequestBuilderLoad = Lighten.load(C2227308hI.LIZ(user.getAvatarMedium()));
        User user3 = this.j;
        String uniqueId = null;
        if (user3 != null) {
            secUid = user3.getSecUid();
        } else {
            secUid = null;
        }
        lightenImageRequestBuilderLoad.callerId(secUid);
        lightenImageRequestBuilderLoad.into(this.b);
        lightenImageRequestBuilderLoad.display();
        String curUserId = AccountProxyService.userService().getCurUserId();
        User user4 = this.j;
        if (user4 != null) {
            uid = user4.getUid();
        } else {
            uid = null;
        }
        if (TextUtils.equals(curUserId, uid)) {
            C2193408bp.LIZ(this.d);
        } else {
            User user5 = this.j;
            if (user5 != null && user5.getFollowStatus() == 2) {
                z = true;
            } else {
                z = false;
            }
            if (z) {
                this.d.setBackgroundResource(R.drawable.__res_0x7f081fab);
                this.d.setText(R.string.__res_0x7f1130f9);
            } else {
                User user6 = this.j;
                if (user6 != null && user6.getFollowStatus() == 1) {
                    this.d.setBackgroundResource(R.drawable.__res_0x7f081fab);
                    this.d.setText(R.string.__res_0x7f1130fa);
                } else {
                    User user7 = this.j;
                    if (user7 != null && user7.getFollowStatus() == 0) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    if (z2 && (user2 = this.j) != null && user2.getFollowerStatus() == 1) {
                        this.d.setBackgroundResource(R.drawable.__res_0x7f081fd8);
                        this.d.setText(R.string.__res_0x7f1130f8);
                    } else {
                        this.d.setBackgroundResource(R.drawable.__res_0x7f081fd8);
                        this.d.setText(R.string.__res_0x7f1130f7);
                    }
                }
            }
            C2193408bp.LIZIZ(this.d);
            DmtTextView dmtTextView = this.d;
            if (dmtTextView != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(dmtTextView, new ACListenerS42S0100000_4(this, 631));
            }
        }
        User user8 = this.j;
        if (user8 != null && (accountVerifyInfoFromUser = AccountProxyService.accountPrivilegesService().getAccountVerifyInfoFromUser(user8, AFLambdaS391S0000000_33.get$arr$(142))) != null && (numValueOf = Integer.valueOf(accountVerifyInfoFromUser.getIcon())) != null) {
            this.i.setBackgroundResource(numValueOf.intValue());
            C2193408bp.LIZIZ(this.i);
        } else {
            C2193408bp.LIZ(this.i);
        }
        DmtTextView dmtTextView2 = this.f;
        User user9 = this.j;
        if (user9 != null) {
            nickname = user9.getNickname();
        } else {
            nickname = null;
        }
        dmtTextView2.setText(nickname);
        User user10 = this.j;
        if (user10 != null) {
            followerCount = user10.getFollowerCount();
        } else {
            followerCount = 0;
        }
        this.g.setText(C817760Vvn.LIZ().getString(R.string.__res_0x7f1130fb, C1HGI.LIZ(followerCount)));
        DmtTextView dmtTextView3 = this.h;
        Context contextLIZ = C817760Vvn.LIZ();
        Object[] objArr = new Object[1];
        User user11 = this.j;
        if (user11 != null) {
            uniqueId = user11.getUniqueId();
        }
        objArr[0] = uniqueId;
        dmtTextView3.setText(contextLIZ.getString(R.string.__res_0x7f113142, objArr));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this.e, new ACListenerS42S0100000_4(this, 629));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this.c, new ACListenerS42S0100000_4(this, 630));
    }
}
