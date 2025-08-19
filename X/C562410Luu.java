package X;

import android.content.res.Resources;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.ies.im.core.client.ConversationModelImpl;
import com.bytedance.im.core.model.Conversation;
import com.ss.android.ugc.aweme.im.sdk.chatprofile.block.base.CommonSettingTextBlock;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Luu, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C562410Luu extends CommonSettingTextBlock<C562410Luu> {
    public ConversationModelImpl z;

    @Override // com.ss.android.ugc.aweme.im.sdk.chatprofile.block.base.CommonSettingTextBlock, X.AbstractC1755130vfI, X.AbstractC1832320xfn, com.ss.android.ugc.aweme.im.sdk.chatprofile.block.core.Block, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.chatprofile.block.base.CommonSettingTextBlock, X.AbstractC1755130vfI
    public final void LJJIIZI() throws Resources.NotFoundException {
        super.LJJIIZI();
        ConversationModelImpl conversationModelImplLIZ = C1754620veT.LIZ(this.f3733t);
        this.z = conversationModelImplLIZ;
        LJJJ(conversationModelImplLIZ.LIZIZ());
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.chatprofile.block.base.CommonSettingTextBlock
    public final void LJJIZ() {
        Conversation conversationLJII = C1723450uqC.LIZ().LJII(this.f3733t);
        if (conversationLJII == null) {
            return;
        }
        C1754270vdu.LJFF().LJJI(LJIILL(), conversationLJII, false, "chat_setting");
        String str = this.f3733t;
        C1849320y7D c1849320y7D = (C1849320y7D) C1866710yZG.LIZLLL();
        c1849320y7D.LJJIFFI("enter_from", "chat_setting");
        c1849320y7D.LJJIFFI("conversation_id", str);
        C1866710yZG.LJFF("click_group_notification_setting", c1849320y7D.builder());
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C562410Luu(C0FQ7 data) {
        super(data);
        Intrinsics.checkNotNullParameter(data, "data");
    }

    /* JADX WARN: Removed duplicated region for block: B:40:0x0095  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJJJ(com.bytedance.im.core.model.Conversation r7) throws android.content.res.Resources.NotFoundException {
        /*
            r6 = this;
            boolean r0 = com.ss.android.ugc.aweme.im.sdk.core.ConversationExtKt.LLJJ(r7)
            r4 = 1
            r3 = 0
            if (r0 != 0) goto L3b
            boolean r0 = com.ss.android.ugc.aweme.im.sdk.core.ConversationExtKt.LLJILLL(r7)
            if (r0 != 0) goto L3b
            com.bytedance.ies.im.core.client.ConversationModelImpl r0 = r6.z
            if (r0 == 0) goto L3b
            com.bytedance.im.core.model.Conversation r0 = r0.LIZIZ()
            if (r0 == 0) goto L3b
            java.util.List r0 = com.ss.android.ugc.aweme.im.sdk.core.ConversationExtKt.LJJLIL(r0)
            if (r0 == 0) goto L3b
            java.util.Iterator r2 = r0.iterator()
            r5 = 0
        L23:
            boolean r0 = r2.hasNext()
            if (r0 == 0) goto L3c
            java.lang.Object r0 = r2.next()
            X.05cj r0 = (X.C1434605cj) r0
            java.lang.String r1 = r0.LIZIZ
            java.lang.String r0 = "1"
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
            if (r0 == 0) goto L23
            r5 = 1
            goto L23
        L3b:
            r5 = 0
        L3c:
            if (r7 == 0) goto L95
            boolean r0 = r7.isFolded()
            if (r0 != r4) goto L93
            r0 = 1
        L45:
            r1 = 2131838149(0x7f1144c5, float:1.9309513E38)
            if (r0 == 0) goto L6c
            android.content.Context r0 = X.C1740710vI2.LIZJ()
            android.content.res.Resources r0 = r0.getResources()
            java.lang.String r1 = r0.getString(r1)
        L56:
            kotlin.jvm.internal.Intrinsics.checkNotNull(r1)
            com.bytedance.dux.text.DuxTextView r0 = r6.LJJIL()
            if (r0 == 0) goto L62
            r0.setText(r1)
        L62:
            com.bytedance.dux.text.DuxTextView r0 = r6.LJJIL()
            if (r0 == 0) goto L6b
            r0.setVisibility(r3)
        L6b:
            return
        L6c:
            if (r7 == 0) goto L95
            boolean r0 = r7.isMute()
            if (r0 != r4) goto L95
            if (r5 != 0) goto L83
            android.content.Context r0 = X.C1740710vI2.LIZJ()
            android.content.res.Resources r0 = r0.getResources()
            java.lang.String r1 = r0.getString(r1)
            goto L56
        L83:
            android.content.Context r0 = X.C1740710vI2.LIZJ()
            android.content.res.Resources r1 = r0.getResources()
            r0 = 2131838470(0x7f114606, float:1.9310164E38)
            java.lang.String r1 = r1.getString(r0)
            goto L56
        L93:
            r0 = 0
            goto L45
        L95:
            android.content.Context r0 = X.C1740710vI2.LIZJ()
            android.content.res.Resources r1 = r0.getResources()
            r0 = 2131835688(0x7f113b28, float:1.9304522E38)
            java.lang.String r1 = r1.getString(r0)
            goto L56
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C562410Luu.LJJJ(com.bytedance.im.core.model.Conversation):void");
    }

    @Override // X.AbstractC1755130vfI, X.InterfaceC1755150vfK
    public final void onUpdateConversation(Conversation conversation, int i) throws Resources.NotFoundException {
        Intrinsics.checkNotNullParameter(conversation, "conversation");
        LJJJ(conversation);
    }
}
