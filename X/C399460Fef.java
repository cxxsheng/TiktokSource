package X;

import androidx.appcompat.widget.SwitchCompat;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.im.core.model.Conversation;
import com.bytedance.im.core.model.ConversationCoreInfo;
import com.bytedance.im.core.model.IMError;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.im.sdk.chatprofile.block.base.CommonSettingSwitchBlock;
import com.ss.android.ugc.aweme.im.sdk.core.ConversationExtKt;
import com.ss.android.ugc.aweme.im.service.utils.IMLog2;
import com.ss.android.ugc.aweme.im.service.utils.IMModuleTag;
import java.util.Map;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Fef, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes54.dex */
public final class C399460Fef extends CommonSettingSwitchBlock {
    @Override // com.ss.android.ugc.aweme.im.sdk.chatprofile.block.base.CommonSettingSwitchBlock, X.AbstractC1755130vfI, X.AbstractC1832320xfn, com.ss.android.ugc.aweme.im.sdk.chatprofile.block.core.Block, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.chatprofile.block.base.CommonSettingSwitchBlock, X.AbstractC1755130vfI
    public final void LJJIIZI() {
        super.LJJIIZI();
        LJJJ();
    }

    public final void LJJJ() {
        ConversationCoreInfo coreInfo;
        Map<String, String> ext;
        String str;
        Map<String, String> map;
        String str2;
        ConversationCoreInfo coreInfo2;
        Map<String, String> ext2;
        Conversation conversationLJII = C1723450uqC.LIZ().LJII(this.f3733t);
        String str3 = null;
        if (conversationLJII != null && (coreInfo2 = conversationLJII.getCoreInfo()) != null && (ext2 = coreInfo2.getExt()) != null) {
            str3 = ext2.get("a:group_history_visibility");
        }
        boolean zAreEqual = false;
        if (str3 == null && (map = this.s.LJFF) != null && (str2 = map.get("group_history_switcher_default_value")) != null) {
            if (Intrinsics.areEqual(str2, "0")) {
                LJJIJL().setChecked(false);
                return;
            } else if (Intrinsics.areEqual(str2, ProfileManager.VERSION)) {
                LJJIJL().setChecked(true);
                return;
            }
        }
        SwitchCompat switchCompatLJJIJL = LJJIJL();
        if (conversationLJII != null && (coreInfo = conversationLJII.getCoreInfo()) != null && (ext = coreInfo.getExt()) != null && (str = ext.get("a:group_history_visibility")) != null) {
            zAreEqual = Intrinsics.areEqual(str, ProfileManager.VERSION);
        }
        switchCompatLJJIJL.setChecked(zAreEqual);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C399460Fef(C0FQ7 data) {
        super(data);
        Intrinsics.checkNotNullParameter(data, "data");
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.chatprofile.block.base.CommonSettingSwitchBlock
    public final void LJJIZ(final boolean z) {
        long conversationShortId;
        String str;
        final Conversation conversationLJII = C1723450uqC.LIZ().LJII(this.f3733t);
        final long jCurrentTimeMillis = System.currentTimeMillis();
        C399500Fej c399500FejLIZ = C399510Fek.LIZ();
        if (conversationLJII != null) {
            conversationShortId = conversationLJII.getConversationShortId();
        } else {
            conversationShortId = 0;
        }
        if (z) {
            str = ProfileManager.VERSION;
        } else {
            str = "0";
        }
        final String str2 = this.f3733t;
        c399500FejLIZ.LIZ(conversationShortId, 12, str, new AbstractC1834280xix<Object>(str2) { // from class: X.0Fee
            @Override // X.AbstractC1834280xix
            public final C1834290xiy LIZ() {
                String str3;
                String str4;
                Pair[] pairArr = new Pair[2];
                if (ConversationExtKt.LLILL(conversationLJII)) {
                    str3 = "owner";
                } else {
                    str3 = "admin";
                }
                pairArr[0] = TuplesKt.to("user_role", str3);
                if (z) {
                    str4 = "on";
                } else {
                    str4 = "off";
                }
                pairArr[1] = TuplesKt.to("to_status", str4);
                return new C1834290xiy("v3/conversation/update_group", jCurrentTimeMillis, "new_member_history_visibility", "GroupNewMemberHistoryBlock", MapsKt__MapsKt.mapOf(pairArr));
            }

            @Override // X.AbstractC1834280xix, com.bytedance.im.core.client.callback.IRequestListener
            public final void onFailure(IMError iMError) {
                super.onFailure(iMError);
                this.LJJJ();
                IMModuleTag iMModuleTag = IMModuleTag.GROUP_SETTING;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("group new member history block ");
                sb.append(iMError);
                IMLog2.LIZJ(iMModuleTag, StringBuilderCache.release(sb));
                C398470Fd4.LIZJ(C1740710vI2.LIZJ(), iMError, true);
            }

            @Override // X.AbstractC1834280xix, com.bytedance.im.core.client.callback.IRequestListener
            public final void onSuccess(Object obj) {
                String strLJJJJ;
                String str3;
                String str4;
                super.onSuccess(obj);
                Conversation conversation = conversationLJII;
                String strLJJLIIIJLLLLLLLZ = null;
                if (conversation != null) {
                    strLJJJJ = ConversationExtKt.LJJJJ(conversation);
                } else {
                    strLJJJJ = null;
                }
                Conversation conversation2 = conversationLJII;
                if (conversation2 != null) {
                    strLJJLIIIJLLLLLLLZ = ConversationExtKt.LJJLIIIJLLLLLLLZ(conversation2);
                }
                String strLJ = this.LJIILLIIL().LJ("enter_from");
                if (strLJ == null) {
                    strLJ = "chat_setting";
                }
                Pair[] pairArr = new Pair[7];
                if (ConversationExtKt.LLILL(conversationLJII)) {
                    str3 = "owner";
                } else {
                    str3 = "admin";
                }
                pairArr[0] = TuplesKt.to("user_role", str3);
                pairArr[1] = TuplesKt.to("group_category", ConversationExtKt.LJJJI(conversationLJII));
                pairArr[2] = TuplesKt.to("enter_from", strLJ);
                pairArr[3] = TuplesKt.to("group_create_type", strLJJJJ);
                pairArr[4] = TuplesKt.to("group_create_type_new", strLJJLIIIJLLLLLLLZ);
                pairArr[5] = TuplesKt.to("conversation_id", this.a);
                if (z) {
                    str4 = "on";
                } else {
                    str4 = "off";
                }
                pairArr[6] = TuplesKt.to("to_status", str4);
                C1866710yZG.LJFF("group_history_visible_to_new_switch", MapsKt__MapsKt.mapOf(pairArr));
            }
        });
    }
}
