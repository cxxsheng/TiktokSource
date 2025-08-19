package X;

import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.im.core.model.Conversation;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.im.sdk.chatprofile.ChatProfileLogger;
import com.ss.android.ugc.aweme.im.sdk.chatprofile.block.base.CommonSettingTextBlock;
import com.ss.android.ugc.aweme.im.sdk.core.ConversationExtKt;
import com.ss.android.ugc.aweme.im.service.model.IMUser;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0vev, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public class C1754900vev extends CommonSettingTextBlock<C1754900vev> {
    @Override // com.ss.android.ugc.aweme.im.sdk.chatprofile.block.base.CommonSettingTextBlock, X.AbstractC1755130vfI, X.AbstractC1832320xfn, com.ss.android.ugc.aweme.im.sdk.chatprofile.block.core.Block, androidx.lifecycle.LifecycleEventObserver
    public void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    public C1754900vev() {
        super(new C0FQ7(C1740710vI2.LIZJ().getString(R.string.__res_0x7f113cb6), null, 0, 62));
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.chatprofile.block.base.CommonSettingTextBlock
    public void LJJIZ() {
        int i;
        Object obj = LJIILLIIL().LIZ.get("chat_conversation");
        if (obj == null || !(obj instanceof Conversation)) {
            obj = null;
        }
        Conversation conversation = (Conversation) obj;
        if (conversation == null) {
            return;
        }
        Object obj2 = LJIILLIIL().LIZ.get("init_chat_profile");
        if (obj2 == null || !(obj2 instanceof IMUser)) {
            obj2 = null;
        }
        IMUser iMUser = (IMUser) obj2;
        if (iMUser == null) {
            return;
        }
        Boolean boolLIZ = LJIILLIIL().LIZ("is_stranger");
        Boolean bool = Boolean.TRUE;
        if (Intrinsics.areEqual(boolLIZ, bool)) {
            i = 1;
        } else if (Intrinsics.areEqual(LJIILLIIL().LIZ("is_author_supporter"), bool)) {
            i = 4;
        } else if (iMUser.getCommerceUserLevel() > 0) {
            i = 2;
        } else {
            i = 0;
        }
        C572820MRx.LIZ("chat_detail", null, false);
        if (!ConversationExtKt.LLJJJJLIIL(conversation, C1740710vI2.LJ(), iMUser, iMUser.getReportUniqueId(), Integer.valueOf(i), null, "chat_detail", null)) {
            return;
        }
        ChatProfileLogger.LJIIIZ(conversation, null, null, 6);
    }
}
