package X;

import android.app.Activity;
import android.text.TextUtils;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.dux.text.DuxTextView;
import com.bytedance.im.core.model.Conversation;
import com.bytedance.im.core.model.Member;
import com.ss.android.ugc.aweme.im.sdk.chatprofile.ChatProfileLogger;
import com.ss.android.ugc.aweme.im.sdk.chatprofile.block.base.CommonSettingTextBlock;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0FPZ, reason: invalid class name */
/* loaded from: classes54.dex */
public final class C0FPZ extends CommonSettingTextBlock<C0FPZ> {
    @Override // com.ss.android.ugc.aweme.im.sdk.chatprofile.block.base.CommonSettingTextBlock, X.AbstractC1755130vfI, X.AbstractC1832320xfn, com.ss.android.ugc.aweme.im.sdk.chatprofile.block.core.Block, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.chatprofile.block.base.CommonSettingTextBlock, X.AbstractC1755130vfI
    public final void LJJIIZI() {
        super.LJJIIZI();
        DuxTextView duxTextViewLJJIL = LJJIL();
        if (duxTextViewLJJIL != null) {
            duxTextViewLJJIL.setVisibility(0);
        }
        DuxTextView duxTextViewLJJIL2 = LJJIL();
        if (duxTextViewLJJIL2 != null) {
            duxTextViewLJJIL2.setText(LJJJ());
        }
    }

    public final String LJJJ() {
        String nickname;
        Member member;
        Conversation conversationLJII = C1723450uqC.LIZ().LJII(this.f3733t);
        if ((conversationLJII != null && (member = conversationLJII.getMember()) != null && (nickname = member.getAlias()) != null && !TextUtils.isEmpty(nickname)) || (nickname = C0FQE.LIZIZ().getNickname()) != null) {
            return nickname;
        }
        return "";
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.chatprofile.block.base.CommonSettingTextBlock
    public final void LJJIZ() {
        FragmentActivity fragmentActivity;
        FragmentManager supportFragmentManager;
        String alias;
        Member member;
        Conversation conversationLJII = C1723450uqC.LIZ().LJII(this.f3733t);
        Activity activityLJ = C1740710vI2.LJ();
        if ((activityLJ instanceof FragmentActivity) && (fragmentActivity = (FragmentActivity) activityLJ) != null && (supportFragmentManager = fragmentActivity.getSupportFragmentManager()) != null) {
            C1839270xr0 c1839270xr0 = C1839270xr0.LIZIZ;
            if (conversationLJII == null || (member = conversationLJII.getMember()) == null || (alias = member.getAlias()) == null) {
                alias = "";
            }
            c1839270xr0.LJJIII(conversationLJII, alias).show(supportFragmentManager, "GroupChatMyNickBlock");
        }
        C1849320y7D c1849320y7D = (C1849320y7D) ChatProfileLogger.LIZJ(conversationLJII);
        c1849320y7D.LJJIFFI("enter_from", "chat_setting");
        C1866710yZG.LJFF("group_nick_click", c1849320y7D.builder());
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0FPZ(C0FQ7 data) {
        super(data);
        Intrinsics.checkNotNullParameter(data, "data");
    }

    @Override // X.AbstractC1755130vfI, X.InterfaceC1755150vfK
    public final void onUpdateConversation(Conversation conversation, int i) {
        Intrinsics.checkNotNullParameter(conversation, "conversation");
        DuxTextView duxTextViewLJJIL = LJJIL();
        if (duxTextViewLJJIL != null) {
            duxTextViewLJJIL.setVisibility(0);
        }
        DuxTextView duxTextViewLJJIL2 = LJJIL();
        if (duxTextViewLJJIL2 != null) {
            duxTextViewLJJIL2.setText(LJJJ());
        }
    }
}
