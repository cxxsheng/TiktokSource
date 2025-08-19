package X;

import Y.ACListenerS71S0100000_34;
import Y.ASListenerS23S0100000_34;
import android.view.View;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.bytedance.im.core.model.Message;
import com.bytedance.im.core.proto.GroupRole;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.emoji.model.Emoji;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.BasicViewHolder;
import com.ss.android.ugc.aweme.im.business.chat.root.ChatRoomState;
import com.ss.android.ugc.aweme.im.sdk.chat.GroupSessionInfo;
import com.ss.android.ugc.aweme.im.sdk.chat.SessionInfo;
import com.ss.android.ugc.aweme.im.sdk.chat.model.BaseContent;
import com.ss.android.ugc.aweme.im.sdk.widget.AutoRTLImageView;
import com.ss.android.ugc.aweme.views.InterceptTouchLinearLayout;
import java.util.HashMap;
import java.util.List;
import kotlin.jvm.internal.ALambdaS971S0100000_34;
import kotlin.jvm.internal.Intrinsics;
import org.greenrobot.eventbus.Subscribe;

/* renamed from: X.0uZ4, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public final class C1712830uZ4 extends BasicViewHolder<C0MP4> {
    public View M4;
    public InterceptTouchLinearLayout N4;
    public DmtTextView O4;
    public AutoRTLImageView P4;
    public RecyclerView Q4;
    public DmtTextView R4;
    public List<? extends Emoji> S4;
    public C1730810v24 T4;
    public int U4;
    public String V4;

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.BasicViewHolder
    public final boolean G3() {
        return true;
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.BasicViewHolder, X.AbstractViewOnClickListenerC1702500uIP
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        Message messageZ2 = Z2();
        if (messageZ2 != null && messageZ2.getMsgType() == 9997) {
            long jLJ = C1754620veT.LJ(messageZ2.getConversationId());
            if (jLJ > 0) {
                new C1854550yFe();
                String strValueOf = String.valueOf(jLJ);
                HashMap map = new HashMap();
                map.put("to_user_id", strValueOf);
                C1866710yZG.LJFF("birthday_gif_show", map);
            }
        }
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.BasicViewHolder
    public final void B3() {
        String str;
        String str2;
        BaseContent baseContent;
        BaseContent baseContent2;
        int groupRole;
        GroupSessionInfo groupSessionInfo;
        SessionInfo sessionInfo = this.n4;
        if (sessionInfo != null && sessionInfo.isGroupChat()) {
            str = "group";
        } else {
            str = "private";
        }
        SessionInfo sessionInfo2 = this.n4;
        if (sessionInfo2 != null && sessionInfo2.isGroupChat()) {
            SessionInfo sessionInfo3 = this.n4;
            if ((sessionInfo3 instanceof GroupSessionInfo) && (groupSessionInfo = (GroupSessionInfo) sessionInfo3) != null) {
                groupRole = groupSessionInfo.getGroupRole();
            } else {
                groupRole = 0;
            }
            if (groupRole == GroupRole.OWNER.getValue()) {
                str2 = "owner";
            } else {
                str2 = "member";
            }
        } else {
            str2 = "";
        }
        if (Z2().getMsgType() == 1002 && (baseContent2 = this.C1) != null && baseContent2.getType() == 100202) {
            C1854550yFe.LJJLIIIJJIZ("host_active_lead", str, str2);
            return;
        }
        if (Z2().getMsgType() == 1002 && (baseContent = this.C1) != null && baseContent.getType() == 100203) {
            C1854550yFe.LJJLIIIJJIZ("online_greet", str, str2);
        } else {
            if (Z2().getMsgType() != 1002) {
                return;
            }
            C1854550yFe.LJJLIIIJJIZ("enter_group", str, str2);
        }
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.BasicViewHolder
    public final void s3() {
        super.s3();
        View itemView = this.y;
        if (itemView == null) {
            itemView = this.itemView;
            Intrinsics.checkNotNullExpressionValue(itemView, "itemView");
        }
        this.M4 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.f_f_res_0x7f0a2cea);
        this.N4 = (InterceptTouchLinearLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.root_view);
        this.O4 = (DmtTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.j8i);
        this.P4 = (AutoRTLImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.cjk);
        this.Q4 = (RecyclerView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.j8g);
        this.R4 = (DmtTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.y_9_res_0x7f0aa4a6);
        this.T4 = new C1730810v24();
        RecyclerView recyclerView = this.Q4;
        C1730810v24 c1730810v24 = null;
        if (recyclerView != null) {
            recyclerView.setLayoutManager(new LinearLayoutManager(itemView.getContext(), 0, false));
            C1730810v24 c1730810v242 = this.T4;
            if (c1730810v242 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
                c1730810v242 = null;
            }
            recyclerView.setAdapter(c1730810v242);
        }
        RecyclerView recyclerView2 = this.Q4;
        if (recyclerView2 != null) {
            recyclerView2.addOnScrollListener(new ASListenerS23S0100000_34(this, 13));
        }
        AutoRTLImageView autoRTLImageView = this.P4;
        if (autoRTLImageView != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(autoRTLImageView, new ACListenerS71S0100000_34(this, 26));
        }
        C1730810v24 c1730810v243 = this.T4;
        if (c1730810v243 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
        } else {
            c1730810v24 = c1730810v243;
        }
        c1730810v24.y = new ALambdaS971S0100000_34(this, 34);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1712830uZ4(View itemView) {
        super(itemView);
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        this.U4 = -1;
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.BasicViewHolder
    public final void L3(ChatRoomState chatRoomState) {
        boolean z;
        Intrinsics.checkNotNullParameter(chatRoomState, "chatRoomState");
        super.L3(chatRoomState);
        InterceptTouchLinearLayout interceptTouchLinearLayout = this.N4;
        if (interceptTouchLinearLayout != null) {
            if (chatRoomState != ChatRoomState.NORMAL) {
                z = true;
            } else {
                z = false;
            }
            interceptTouchLinearLayout.setIntercept(z);
        }
    }

    @Subscribe
    public final void onDeleteMessage(C0MQ2 event) {
        AutoRTLImageView autoRTLImageView;
        Intrinsics.checkNotNullParameter(event, "event");
        SessionInfo sessionInfo = this.n4;
        if (sessionInfo != null && sessionInfo.isSameConversation(event.LIZ) && Z2().getMsgType() != 9997 && (autoRTLImageView = this.P4) != null) {
            autoRTLImageView.performClick();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:69:0x0167  */
    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.BasicViewHolder
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void r2(com.ss.android.ugc.aweme.im.business.chat.msgcell.SplitDataEx r12, int r13, java.util.List r14) {
        /*
            Method dump skipped, instructions count: 550
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1712830uZ4.r2(com.ss.android.ugc.aweme.im.business.chat.msgcell.SplitDataEx, int, java.util.List):void");
    }
}
