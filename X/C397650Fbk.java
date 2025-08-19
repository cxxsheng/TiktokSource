package X;

import com.GlobalProxyLancet;
import com.bytedance.dux.text.DuxTextView;
import com.im.platform.PlatformAbility;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.im.service.model.IMUser;
import com.ss.android.ugc.aweme.im.utils.CloseFriendRelationUtils;
import com.ss.ugc.aweme.MateRelationStructData;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Fbk, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes54.dex */
public final class C397650Fbk {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZ(IMUser user, DuxTextView duxTextView, boolean z) {
        Integer numValueOf;
        Intrinsics.checkNotNullParameter(user, "user");
        if (duxTextView == null) {
            return;
        }
        duxTextView.setVisibility(8);
        IMUser.Companion companion = IMUser.Companion;
        String uid = user.getUid();
        companion.getClass();
        if (IMUser.Companion.LIZJ(uid)) {
            return;
        }
        if (CloseFriendRelationUtils.LIZLLL(user.getUid())) {
            duxTextView.setVisibility(0);
            duxTextView.setText(C817760Vvn.LJFF(R.string.__res_0x7f114b95));
            duxTextView.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(duxTextView.getContext().getResources(), R.color.__res_0x7f060152));
            duxTextView.setBackground(duxTextView.getContext().getResources().getDrawable(R.drawable.im_bg_close_friend_tv));
            return;
        }
        InterfaceC1851520yAl friends = PlatformAbility.LIZIZ.getFriends();
        MateRelationStructData mateRelation = user.getMateRelation();
        if (mateRelation != null) {
            numValueOf = Integer.valueOf(mateRelation.getMateStatus());
        } else {
            numValueOf = null;
        }
        if (friends.LJIIIZ(numValueOf)) {
            duxTextView.setVisibility(0);
            duxTextView.setText(C817760Vvn.LJFF(R.string.__res_0x7f114b96));
            duxTextView.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(duxTextView.getContext().getResources(), R.color.__res_0x7f060153));
            duxTextView.setBackground(duxTextView.getContext().getResources().getDrawable(R.drawable.im_bg_friend_tv));
            return;
        }
        if (z && C0FEC.LIZ(user) == 0) {
            duxTextView.setVisibility(0);
            duxTextView.setText(duxTextView.getContext().getResources().getString(R.string.__res_0x7f113c72));
            duxTextView.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(duxTextView.getContext().getResources(), R.color.__res_0x7f060198));
            duxTextView.setBackground(duxTextView.getContext().getResources().getDrawable(R.drawable.im_bg_friend_follow_each_other));
        }
    }
}
