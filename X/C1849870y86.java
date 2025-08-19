package X;

import Y.ACListenerS48S0200000_36;
import com.GlobalProxyLancet;
import com.common.utils.UExKt;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.ui.RemoteImageView;
import com.ss.android.ugc.aweme.im.sdk.core.IMUserRepository;
import com.ss.android.ugc.aweme.im.sdk.core.UserRequestParam;
import com.ss.android.ugc.aweme.im.sdk.relations.core.onlinelist.model.LiveInfo;
import com.ss.android.ugc.aweme.im.sdk.relations.core.onlinelist.model.RecommendFriendsInfo;
import kotlin.jvm.internal.ALambdaS920S0100000_36;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0y86, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public final class C1849870y86 extends C1849950y8E<LiveInfo> {
    public boolean LJ;

    @Override // X.C1849950y8E
    public final void LIZIZ() {
        RemoteImageView remoteImageViewLIZJ;
        InterfaceC1849940y8D interfaceC1849940y8D = this.LIZLLL;
        if (interfaceC1849940y8D != null && (remoteImageViewLIZJ = interfaceC1849940y8D.LIZJ()) != null) {
            remoteImageViewLIZJ.setActualImageResource(R.drawable.im_skylight_live);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(remoteImageViewLIZJ, new ACListenerS48S0200000_36(this, this.LIZIZ, 18));
            C563540Lwj.LIZ(remoteImageViewLIZJ, UExKt.dp(11), UExKt.dp(11), (int) UExKt.dp(6), (int) UExKt.dp(6));
            C0FF8 c0ff8 = new C0FF8();
            c0ff8.LIZ.LIZIZ = ((RecommendFriendsInfo) this.LIZ).LJIIL();
            c0ff8.LIZIZ(UserRequestParam.Scene.CACHE_DB);
            UserRequestParam userRequestParam = c0ff8.LIZ;
            userRequestParam.LJ = "TopRecommendOnlineUserListViewHolder-bind";
            IMUserRepository.LJIILJJIL(userRequestParam, new ALambdaS920S0100000_36(this, 391));
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1849870y86(LiveInfo info, Integer num) {
        super(info, num);
        Intrinsics.checkNotNullParameter(info, "info");
    }
}
