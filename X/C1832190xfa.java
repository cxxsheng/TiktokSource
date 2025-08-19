package X;

import Y.ACListenerS40S0100000_2;
import android.content.Context;
import android.graphics.drawable.Drawable;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.core.content.ContextCompat;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.GlobalProxyLancet;
import com.bytedance.dux.text.DuxTextView;
import com.bytedance.im.core.model.Conversation;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.im.sdk.chat.HintNotice;
import com.ss.android.ugc.aweme.im.sdk.chatprofile.model.GroupUpgradeInfoResponse;
import com.ss.android.ugc.aweme.im.sdk.core.ConversationExtKt;
import com.ss.android.ugc.aweme.im.sdk.group.config.GroupConfigsManager;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS867S0100000_36;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0xfa, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public final class C1832190xfa extends AbstractC1832320xfn<C1832190xfa> {
    public final InterfaceC1276904sO s;
    public GroupUpgradeInfoResponse v;

    /* renamed from: t, reason: collision with root package name */
    public final Lazy f3795t = LazyKt__LazyJVMKt.lazy(new ALambdaS867S0100000_36(this, 384));
    public final Lazy u = LazyKt__LazyJVMKt.lazy(new ALambdaS867S0100000_36(this, 383));
    public final C1832180xfZ w = new AbstractC1832210xfc<GroupUpgradeInfoResponse>() { // from class: X.0xfZ
        {
            super(true);
        }

        @Override // X.AbstractC1832210xfc
        public final void LIZIZ(GroupUpgradeInfoResponse groupUpgradeInfoResponse) {
            int iLJJJJJ;
            boolean zBooleanValue;
            boolean zAreEqual;
            HintNotice nextStepHintMsg;
            Boolean allowUpgrade;
            Integer numValueOf;
            C1832190xfa c1832190xfa = this.LIZIZ;
            c1832190xfa.v = groupUpgradeInfoResponse;
            String str = "";
            Conversation conversationLJII = C1723450uqC.LIZ().LJII("");
            c1832190xfa.LJJIIJZLJL().setVisibility(0);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(c1832190xfa.LJJIIJZLJL(), null);
            GroupUpgradeInfoResponse groupUpgradeInfoResponse2 = c1832190xfa.v;
            if (groupUpgradeInfoResponse2 != null && (numValueOf = Integer.valueOf(groupUpgradeInfoResponse2.getNextGroupMemberLimit())) != null) {
                GroupConfigsManager groupConfigsManager = GroupConfigsManager.LIZ;
                iLJJJJJ = numValueOf.intValue();
            } else {
                iLJJJJJ = GroupConfigsManager.LJJJJJ(conversationLJII);
            }
            GroupUpgradeInfoResponse groupUpgradeInfoResponse3 = c1832190xfa.v;
            if (groupUpgradeInfoResponse3 != null && (allowUpgrade = groupUpgradeInfoResponse3.getAllowUpgrade()) != null) {
                zBooleanValue = allowUpgrade.booleanValue();
            } else {
                zBooleanValue = false;
            }
            GroupUpgradeInfoResponse groupUpgradeInfoResponse4 = c1832190xfa.v;
            if (groupUpgradeInfoResponse4 != null) {
                zAreEqual = Intrinsics.areEqual(groupUpgradeInfoResponse4.getReachGroupCountLimit(), Boolean.TRUE);
            } else {
                zAreEqual = false;
            }
            if (zAreEqual) {
                c1832190xfa.LJJIIZ(R.string.__res_0x7f114223, R.color.__res_0x7f060187, ContextCompat.getDrawable(c1832190xfa.LJIILJJIL().getContext(), R.drawable.im_bg_upgrade_group_not_submit), false);
            } else if (ConversationExtKt.LJJJJIZL(conversationLJII) < iLJJJJJ) {
                if (zBooleanValue) {
                    c1832190xfa.LJJIIZ(R.string.__res_0x7f114222, R.color.ConstTextInverse, ContextCompat.getDrawable(c1832190xfa.LJIILJJIL().getContext(), R.drawable.im_bg_upgrade_group_submit), true);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(c1832190xfa.LJJIIJZLJL(), new ACListenerS40S0100000_2(c1832190xfa, 2628));
                } else {
                    c1832190xfa.LJJIIZ(R.string.__res_0x7f114222, R.color.__res_0x7f060187, ContextCompat.getDrawable(c1832190xfa.LJIILJJIL().getContext(), R.drawable.im_bg_upgrade_group_not_submit), false);
                }
            } else {
                c1832190xfa.LJJIIZ(R.string.__res_0x7f114224, R.color.__res_0x7f060187, ContextCompat.getDrawable(c1832190xfa.LJIILJJIL().getContext(), R.drawable.im_bg_upgrade_group_not_submit), false);
            }
            C1832190xfa c1832190xfa2 = this.LIZIZ;
            String strLJ = c1832190xfa2.LJIILLIIL().LJ("conversation_id");
            if (strLJ != null) {
                str = strLJ;
            }
            GroupUpgradeInfoResponse groupUpgradeInfoResponse5 = c1832190xfa2.v;
            if (groupUpgradeInfoResponse5 != null && (nextStepHintMsg = groupUpgradeInfoResponse5.getNextStepHintMsg()) != null) {
                ((View) c1832190xfa2.f3795t.getValue()).setVisibility(0);
                C1832380xft.LIZ((DuxTextView) c1832190xfa2.f3795t.getValue(), str, nextStepHintMsg);
            } else {
                ((View) c1832190xfa2.f3795t.getValue()).setVisibility(8);
            }
            ((TextView) c1832190xfa2.f3795t.getValue()).setHighlightColor(0);
        }
    };

    @Override // X.AbstractC1832320xfn, com.ss.android.ugc.aweme.im.sdk.chatprofile.block.core.Block, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.chatprofile.block.core.Block
    public final void LJIIJJI() {
        LJIILLIIL().LJFF("group_upgrade_info_response", this.w);
    }

    public final DuxTextView LJJIIJZLJL() {
        return (DuxTextView) this.u.getValue();
    }

    @Override // X.AbstractC1832320xfn, com.ss.android.ugc.aweme.im.sdk.chatprofile.block.core.Block
    public final void onDestroy() {
        super.onDestroy();
        LJIILLIIL().LJII("group_upgrade_info_response", this.w);
    }

    /* JADX WARN: Type inference failed for: r0v4, types: [X.0xfZ] */
    public C1832190xfa(C1498505n2 c1498505n2) {
        this.s = c1498505n2;
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.chatprofile.block.core.Block
    public final View LJIIZILJ(Context context, ViewGroup.MarginLayoutParams layoutConfig) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(layoutConfig, "layoutConfig");
        View viewInflate = LayoutInflater.from(context).inflate(R.layout.__res_0x7f0d1824, (ViewGroup) null);
        Intrinsics.checkNotNullExpressionValue(viewInflate, "inflate(...)");
        return viewInflate;
    }

    public final void LJJIIZ(int i, int i2, Drawable drawable, boolean z) {
        LJJIIJZLJL().setText(i);
        LJJIIJZLJL().setBackground(drawable);
        DuxTextView duxTextViewLJJIIJZLJL = LJJIIJZLJL();
        C394640FSp c394640FSp = this.d;
        Intrinsics.checkNotNull(c394640FSp);
        duxTextViewLJJIIJZLJL.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(c394640FSp.LIZ.getResources(), i2));
        LJJIIJZLJL().setEnabled(z);
    }
}
