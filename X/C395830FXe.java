package X;

import Y.ACListenerS21S0200000_8;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.GlobalProxyLancet;
import com.bytedance.dux.text.DuxTextView;
import com.bytedance.im.core.model.Member;
import com.bytedance.im.sugar.input.IMViewExtKt;
import com.common.utils.UExKt;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.ui.AvatarImageView;
import com.ss.android.ugc.aweme.im.sdk.chat.group.model.IMMember;
import com.ss.android.ugc.aweme.im.sdk.common.ImFrescoHelper;
import com.ss.android.ugc.aweme.im.sdk.group.GroupMemberManager;
import com.ss.android.ugc.exview.ImImageView;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS892S0100000_8;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0FXe, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes54.dex */
public final class C395830FXe extends C395820FXd {
    public static final /* synthetic */ int f = 0;
    public IMMember a;
    public final FrameLayout b;
    public final AvatarImageView c;
    public final ImImageView d;
    public final DuxTextView e;

    public final void i2(IMMember iMMember) {
        ImFrescoHelper.LIZ(this.c, iMMember.getDisplayAvatar(), "ImFrescoHelper.bindAvatar1");
        this.e.setText(C1729700v0H.LJIIIIZZ(iMMember, iMMember.getConversationId()));
        this.d.setVisibility(8);
    }

    @Override // X.C395820FXd
    public final void h2(IMMember member) {
        Intrinsics.checkNotNullParameter(member, "member");
        this.a = member;
        if (member.getImUser() == null) {
            GroupMemberManager groupMemberManager = GroupMemberManager.LIZ;
            Member member2 = member.getMember();
            Intrinsics.checkNotNull(member2);
            String conversationId = member2.getConversationId();
            Intrinsics.checkNotNullExpressionValue(conversationId, "getConversationId(...)");
            long uid = member.getUid();
            member.getSecUid();
            GroupMemberManager.LJIILL(uid, new ALambdaS892S0100000_8(this, 221), conversationId, "GroupMemberHorizontalListViewHolder");
            return;
        }
        i2(member);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C395830FXe(View itemView, C395840FXf config, Function0<Unit> callback) {
        super(itemView);
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        Intrinsics.checkNotNullParameter(config, "config");
        Intrinsics.checkNotNullParameter(callback, "callback");
        this.b = (FrameLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.be5);
        this.c = (AvatarImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.avatar);
        this.d = (ImImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.vh);
        DuxTextView duxTextView = (DuxTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.ob2);
        this.e = duxTextView;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(itemView, new ACListenerS21S0200000_8(callback, this, 25));
        ViewGroup.LayoutParams layoutParams = duxTextView.getLayoutParams();
        layoutParams.width = config.LIZ;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(duxTextView, layoutParams);
        itemView.setPadding(0, UExKt.LIZIZ(5), 0, UExKt.LIZIZ(8));
        IMViewExtKt.setTopMargin(duxTextView, UExKt.LIZIZ(1));
    }
}
