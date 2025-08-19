package X;

import Y.ACListenerS26S0200000_13;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.lighten.core.Lighten;
import com.bytedance.lighten.core.LightenImageRequestBuilder;
import com.bytedance.lighten.loader.SmartImageView;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.metrics.FollowUserEvent;
import com.ss.android.ugc.aweme.mix.model.MixCollectedUserStruct;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.relation.view.FollowUserButton;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.10wd, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes33.dex */
public final class C19451210wd extends C14CV<C556110Lkk> {
    public final List<MixCollectedUserStruct> b = new ArrayList();
    public Map<String, String> c;

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemCount() {
        return ((ArrayList) this.b).size();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final RecyclerView.ViewHolder onCreateViewHolder(ViewGroup parent, int i) throws Throwable {
        Intrinsics.checkNotNullParameter(parent, "parent");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(parent.getContext()), R.layout.__res_0x7f0d0a0d, parent, false);
        Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
        return new C556110Lkk(this, viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onBindViewHolder(RecyclerView.ViewHolder viewHolder, int i) {
        int iIntValue;
        int iIntValue2;
        int iIntValue3;
        C556110Lkk holder = (C556110Lkk) viewHolder;
        Intrinsics.checkNotNullParameter(holder, "holder");
        MixCollectedUserStruct mixCollectedUserStruct = (MixCollectedUserStruct) CollectionsKt___CollectionsKt.getOrNull(this.b, i);
        if (mixCollectedUserStruct == null) {
            holder.getClass();
            return;
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(holder.itemView, R.id._0sd_res_0x7f0aae5c);
        SmartImageView smartImageView = (SmartImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(holder.itemView, R.id._3z5_res_0x7f0ac27a);
        TextView textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(holder.itemView, R.id._32t_res_0x7f0ac2e6);
        FollowUserButton followUserButton = (FollowUserButton) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(holder.itemView, R.id.jbq);
        boolean z = true;
        followUserButton.setTheme(1);
        LightenImageRequestBuilder lightenImageRequestBuilderLoad = Lighten.load(C2227308hI.LIZ(mixCollectedUserStruct.getAvatarThumb()));
        lightenImageRequestBuilderLoad.into(smartImageView);
        lightenImageRequestBuilderLoad.display();
        textView.setText(mixCollectedUserStruct.getNickname());
        C094Z.LIZLLL(textView, 15.0f, 1.15f, 1.3f);
        C094Z.LIZLLL(followUserButton.getTextView(), 13.0f, 1.15f, 1.3f);
        if (mixCollectedUserStruct.isFromNotice()) {
            holder.itemView.setBackgroundResource(R.color.__res_0x7f06004e);
        } else {
            holder.itemView.setBackgroundResource(R.color.BGReverse);
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, new ACListenerS26S0200000_13(holder, mixCollectedUserStruct, 67));
        if (Intrinsics.areEqual(mixCollectedUserStruct.getUid(), AccountProxyService.userService().getCurUserId())) {
            followUserButton.setVisibility(8);
            return;
        }
        followUserButton.setVisibility(0);
        final C19451210wd c19451210wd = holder.a;
        C19442610vF c19442610vF = new C19442610vF((InterfaceC1382030lxW) followUserButton, (InterfaceC19442910vI) new C19321610bj() { // from class: X.10XB
            @Override // X.C19321610bj, X.InterfaceC19442910vI
            public final int LIZ() {
                return 258;
            }

            @Override // X.C19321610bj, X.InterfaceC19442910vI
            public final String getEnterFrom() {
                return "compilation_detail";
            }

            @Override // X.C19321610bj, X.InterfaceC19442910vI
            public final String getPreviousPage() {
                String str;
                Map<String, String> map = this.LIZ.c;
                if (map == null || (str = map.get("previous_page")) == null) {
                    return "";
                }
                return str;
            }

            @Override // X.C19321610bj, X.InterfaceC19442910vI
            public final int LIZIZ() {
                String str;
                Map<String, String> map = this.LIZ.c;
                if (map == null || (str = map.get("enter_method")) == null) {
                    str = "";
                }
                if (Intrinsics.areEqual(str, "auto") || !Intrinsics.areEqual(str, "click")) {
                    return 69;
                }
                return 280;
            }

            @Override // X.C19321610bj, X.InterfaceC19442910vI
            public final void LJ(int i2, User user) {
                String str;
                String str2;
                String str3;
                Intrinsics.checkNotNullParameter(user, "user");
                if (i2 == 0) {
                    if (user.getFollowStatus() == 2) {
                        str = "be_followed";
                    } else {
                        str = "unfollow";
                    }
                    str2 = "follow_cancel";
                } else {
                    if (user.getFollowerStatus() == 1) {
                        str = "mutual";
                    } else {
                        str = "single";
                    }
                    str2 = "follow";
                }
                FollowUserEvent followUserEvent = new FollowUserEvent(str2);
                followUserEvent.LIZJ = "favorite_compilation_users";
                Map<String, String> map = this.LIZ.c;
                if (map != null) {
                    str3 = map.get("previous_page");
                } else {
                    str3 = null;
                }
                followUserEvent.LJJJJZI = str3;
                String uid = user.getUid();
                followUserEvent.LJJJLL = uid;
                followUserEvent.LLFII = uid;
                followUserEvent.LJJZ = str;
                followUserEvent.post();
            }
        }, false);
        User user = new User();
        user.setUid(mixCollectedUserStruct.getUid());
        user.setSecUid(mixCollectedUserStruct.getSecUid());
        user.setNickname(mixCollectedUserStruct.getNickname());
        user.setAvatarThumb(mixCollectedUserStruct.getAvatarThumb());
        Integer followStatus = mixCollectedUserStruct.getFollowStatus();
        if (followStatus != null) {
            iIntValue = followStatus.intValue();
        } else {
            iIntValue = 0;
        }
        user.setFollowStatus(iIntValue);
        Integer followerStatus = mixCollectedUserStruct.getFollowerStatus();
        if (followerStatus != null) {
            iIntValue2 = followerStatus.intValue();
        } else {
            iIntValue2 = 0;
        }
        user.setFollowerStatus(iIntValue2);
        Integer userNotSee = mixCollectedUserStruct.getUserNotSee();
        if (userNotSee != null) {
            iIntValue3 = userNotSee.intValue();
        } else {
            iIntValue3 = 0;
        }
        user.userNotSee = iIntValue3;
        Integer secret = mixCollectedUserStruct.getSecret();
        if (secret == null || secret.intValue() == 0) {
            z = false;
        }
        user.setSecret(z);
        c19442610vF.LJ(user);
    }
}
