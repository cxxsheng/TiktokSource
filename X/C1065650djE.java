package X;

import Y.ACListenerS18S0200000_4;
import android.text.SpannableString;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.facebook.drawee.drawable.ScalingUtils;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.ui.AvatarImageWithVerify;
import com.ss.android.ugc.aweme.common.adapter.BaseAdapter;
import com.ss.android.ugc.aweme.friends.model.SummonFriendItem;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.utils.UserVerify;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0djE, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1065650djE extends BaseAdapter<Object> {
    public final InterfaceC2146508Mi x;

    public C1065650djE(C1065590dj8 itemClickListener) {
        Intrinsics.checkNotNullParameter(itemClickListener, "itemClickListener");
        this.x = itemClickListener;
    }

    @Override // com.ss.android.ugc.aweme.common.adapter.RecyclerViewWithFooterAdapter
    public final RecyclerView.ViewHolder onCreateBasicViewHolder(ViewGroup parent, int i) throws Throwable {
        Intrinsics.checkNotNullParameter(parent, "parent");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(parent.getContext()), R.layout.__res_0x7f0d2a21, parent, false);
        Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
        return new C1065660djF(this, viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
    }

    @Override // com.ss.android.ugc.aweme.common.adapter.RecyclerViewWithFooterAdapter
    public final void onBindBasicViewHolder(RecyclerView.ViewHolder viewHolder, int i) {
        C1065660djF c1065660djF;
        String nickname;
        if ((this.mItems.get(i) instanceof SummonFriendItem) && (viewHolder instanceof C1065660djF) && (c1065660djF = (C1065660djF) viewHolder) != null) {
            Object obj = this.mItems.get(i);
            Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type com.ss.android.ugc.aweme.friends.model.SummonFriendItem");
            SummonFriendItem item = (SummonFriendItem) obj;
            Intrinsics.checkNotNullParameter(item, "item");
            User user = item.getUser();
            if (user != null) {
                if (user.getNickname() == null) {
                    nickname = "";
                } else if (!TextUtils.isEmpty(user.getRemarkName())) {
                    nickname = user.getRemarkName();
                } else {
                    nickname = user.getNickname();
                }
                SpannableString spannableString = new SpannableString(nickname);
                AvatarImageWithVerify avatarImageWithVerify = c1065660djF.a;
                avatarImageWithVerify.getAvatarImageView().getHierarchy().setPlaceholderImage(R.color.BGInputReverse, ScalingUtils.ScaleType.CENTER_CROP);
                String customVerify = user.getCustomVerify();
                int verificationType = user.getVerificationType();
                avatarImageWithVerify.setUserData(new UserVerify(user.getAvatarThumb(), customVerify, user.getEnterpriseVerifyReason(), Integer.valueOf(verificationType), user.getWeiboVerify(), user.getAccountCertInfoStruct()));
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(c1065660djF.c, new ACListenerS18S0200000_4(c1065660djF.d, item, 311));
                c1065660djF.b.setText(spannableString);
            }
        }
    }
}
