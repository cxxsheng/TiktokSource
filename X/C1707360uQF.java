package X;

import Y.ACListenerS46S0200000_34;
import android.view.View;
import android.view.ViewStub;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.root.sharevideo.backreply.BaseReplyMsgViewRightLayout;
import com.ss.android.ugc.aweme.im.sdk.chat.SessionInfo;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0uQF, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public final class C1707360uQF extends BaseReplyMsgViewRightLayout {
    public final SessionInfo d;

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.root.sharevideo.backreply.BaseReplyMsgViewRightLayout
    public final void LIZLLL() {
    }

    @Override // com.ss.android.ugc.exview.ExViewStub
    public final int layoutDesc() {
        return R.layout.__res_0x7f0d1690;
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.root.sharevideo.backreply.BaseReplyMsgViewRightLayout
    public final void onShow() {
        C1849320y7D c1849320y7D = (C1849320y7D) C1866710yZG.LIZLLL();
        c1849320y7D.LJJIFFI("type", C1707370uQG.LIZ(this.a));
        C1866710yZG.LJFF("chat_video_quick_reply_show", c1849320y7D.builder());
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.root.sharevideo.backreply.BaseReplyMsgViewRightLayout, com.ss.android.ugc.exview.ExViewStub
    public final void init(View parentView) {
        Intrinsics.checkNotNullParameter(parentView, "parentView");
        super.init(parentView);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(parentView, R.id.k4v), new ACListenerS46S0200000_34(this, parentView, 7));
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1707360uQF(ViewStub viewStub, SessionInfo sessionInfo) {
        super(viewStub);
        Intrinsics.checkNotNullParameter(sessionInfo, "sessionInfo");
        this.d = sessionInfo;
    }
}
