package X;

import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.im.core.model.Conversation;
import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.im.sdk.chatprofile.ChatProfileLogger;
import com.ss.android.ugc.aweme.im.sdk.chatprofile.block.base.CommonSettingTextBlock;
import com.ss.android.ugc.aweme.im.sdk.core.ConversationExtKt;
import java.util.Map;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0FPk, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes54.dex */
public final class C393810FPk extends CommonSettingTextBlock<C393810FPk> {
    @Override // com.ss.android.ugc.aweme.im.sdk.chatprofile.block.base.CommonSettingTextBlock, X.AbstractC1755130vfI, X.AbstractC1832320xfn, com.ss.android.ugc.aweme.im.sdk.chatprofile.block.core.Block, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.chatprofile.block.base.CommonSettingTextBlock
    public final void LJJIZ() {
        Conversation conversationLJII = C1723450uqC.LIZ().LJII(this.f3733t);
        if (conversationLJII != null) {
            C1754050vdY c1754050vdYLJ = C1754050vdY.LJ();
            String conversationId = conversationLJII.getConversationId();
            Keva keva = c1754050vdYLJ.LIZ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("has_enter_group_manager_page:");
            sb.append(conversationId);
            if (!keva.getBoolean(StringBuilderCache.release(sb), false)) {
                C1754050vdY c1754050vdYLJ2 = C1754050vdY.LJ();
                String conversationId2 = conversationLJII.getConversationId();
                Keva keva2 = c1754050vdYLJ2.LIZ;
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("has_enter_group_manager_page:");
                sb2.append(conversationId2);
                keva2.storeBoolean(StringBuilderCache.release(sb2), true);
            }
            LJJIJ();
            C395710FWs.LIZ(conversationLJII, LJJI(), "chat_setting");
            C1854550yFe.LJJL(conversationLJII.getConversationId(), "chat_setting");
            String strLJJJI = ConversationExtKt.LJJJI(conversationLJII);
            String strLJJJJ = ConversationExtKt.LJJJJ(conversationLJII);
            String strLJJLIIIJLLLLLLLZ = ConversationExtKt.LJJLIIIJLLLLLLLZ(conversationLJII);
            Pair[] pairArr = new Pair[4];
            if (strLJJJI == null) {
                strLJJJI = "";
            }
            pairArr[0] = TuplesKt.to("group_category", strLJJJI);
            pairArr[1] = TuplesKt.to("conversation_id", conversationLJII.getConversationId());
            pairArr[2] = TuplesKt.to("group_create_type", strLJJJJ);
            if (strLJJLIIIJLLLLLLLZ == null) {
                strLJJLIIIJLLLLLLLZ = "";
            }
            pairArr[3] = TuplesKt.to("group_create_type_new", strLJJLIIIJLLLLLLLZ);
            Map mapMapOf = MapsKt__MapsKt.mapOf(pairArr);
            C1849320y7D c1849320y7D = (C1849320y7D) ChatProfileLogger.LIZJ(conversationLJII);
            c1849320y7D.LJJIFFI("enter_from", "chat_setting");
            c1849320y7D.LJIIZILJ(mapMapOf);
            C1866710yZG.LJFF("group_manage_click", c1849320y7D.builder());
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C393810FPk(C0FQ7 data) {
        super(data);
        Intrinsics.checkNotNullParameter(data, "data");
    }
}
