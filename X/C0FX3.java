package X;

import android.content.Context;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.dux.text.DuxTextView;
import com.bytedance.im.core.model.Conversation;
import com.ss.android.ugc.aweme.im.group.impl.business.setting.ui.GroupActiveTagsRulesDialog;
import com.ss.android.ugc.aweme.im.sdk.chatprofile.block.base.CommonSettingTextBlock;
import com.ss.android.ugc.aweme.im.sdk.group.GroupMemberManager;
import kotlin.jvm.internal.ALambdaS481S0200000_8;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0FX3, reason: invalid class name */
/* loaded from: classes54.dex */
public final class C0FX3 extends CommonSettingTextBlock<C0FX3> {
    public boolean z;

    @Override // com.ss.android.ugc.aweme.im.sdk.chatprofile.block.base.CommonSettingTextBlock, X.AbstractC1755130vfI, X.AbstractC1832320xfn, com.ss.android.ugc.aweme.im.sdk.chatprofile.block.core.Block, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.chatprofile.block.base.CommonSettingTextBlock, X.AbstractC1755130vfI
    public final void LJJIIZI() throws NumberFormatException {
        long j;
        super.LJJIIZI();
        Conversation conversationLJII = C1723450uqC.LIZ().LJII(this.f3733t);
        GroupMemberManager groupMemberManager = GroupMemberManager.LIZ;
        String str = this.f3733t;
        String uid = C0FQE.LIZIZ().getUid();
        if (uid != null) {
            j = Long.parseLong(uid);
        } else {
            j = 0;
        }
        C0FQE.LIZIZ().getSecUid();
        GroupMemberManager.LJIILL(j, new ALambdaS481S0200000_8(this, conversationLJII, 65), str, "GroupActiveTagBlock");
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.chatprofile.block.base.CommonSettingTextBlock
    public final void LJJIZ() {
        Context context;
        CharSequence text;
        C0FX5 c0fx5 = GroupActiveTagsRulesDialog.Companion;
        C394640FSp c394640FSp = this.d;
        String string = null;
        if (c394640FSp != null) {
            context = c394640FSp.LIZ;
        } else {
            context = null;
        }
        String str = this.f3733t;
        DuxTextView duxTextViewLJJIL = LJJIL();
        if (duxTextViewLJJIL != null && (text = duxTextViewLJJIL.getText()) != null) {
            string = text.toString();
        }
        C0FX4.LIZ(string);
        c0fx5.getClass();
        C0FX5.LIZ(context, str, "chat_setting");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0FX3(C0FQ7 data) {
        super(data);
        Intrinsics.checkNotNullParameter(data, "data");
    }
}
