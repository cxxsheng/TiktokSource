package X;

import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.im.core.model.Conversation;
import com.bytedance.im.core.model.IMError;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.im.sdk.chatprofile.block.base.CommonSettingSwitchBlock;
import com.ss.android.ugc.aweme.im.sdk.core.ConversationExtKt;
import com.ss.android.ugc.aweme.im.service.utils.IMLog2;
import com.ss.android.ugc.aweme.im.service.utils.IMModuleTag;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Fei, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes54.dex */
public final class C399490Fei extends CommonSettingSwitchBlock {
    @Override // com.ss.android.ugc.aweme.im.sdk.chatprofile.block.base.CommonSettingSwitchBlock, X.AbstractC1755130vfI, X.AbstractC1832320xfn, com.ss.android.ugc.aweme.im.sdk.chatprofile.block.core.Block, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.chatprofile.block.base.CommonSettingSwitchBlock, X.AbstractC1755130vfI
    public final void LJJIIZI() {
        super.LJJIIZI();
        LJJIJL().setChecked(ConversationExtKt.LJLJJL(C1723450uqC.LIZ().LJII(this.f3733t)));
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C399490Fei(C0FQ7 data) {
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
        c399500FejLIZ.LIZ(conversationShortId, 11, str, new AbstractC1834280xix<Object>(str2) { // from class: X.0Feh
            @Override // X.AbstractC1834280xix
            public final C1834290xiy LIZ() {
                String str3;
                if (z) {
                    str3 = "on";
                } else {
                    str3 = "off";
                }
                return new C1834290xiy("v3/conversation/update_group", jCurrentTimeMillis, "member_edit_info_permission", "GroupModifyNameAvatarBlock", MapsKt__MapsJVMKt.mapOf(TuplesKt.to("to_status", str3)));
            }

            @Override // X.AbstractC1834280xix, com.bytedance.im.core.client.callback.IRequestListener
            public final void onFailure(IMError iMError) {
                super.onFailure(iMError);
                IMModuleTag iMModuleTag = IMModuleTag.GROUP_SETTING;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("group modify name block ");
                sb.append(iMError);
                IMLog2.LIZJ(iMModuleTag, StringBuilderCache.release(sb));
                C398470Fd4.LIZJ(C1740710vI2.LIZJ(), iMError, true);
                C399490Fei c399490Fei = this;
                c399490Fei.getClass();
                c399490Fei.LJJIJL().setChecked(ConversationExtKt.LJLJJL(C1723450uqC.LIZ().LJII(c399490Fei.f3733t)));
            }

            @Override // X.AbstractC1834280xix, com.bytedance.im.core.client.callback.IRequestListener
            public final void onSuccess(Object obj) {
                String str3;
                super.onSuccess(obj);
                Pair[] pairArr = new Pair[4];
                pairArr[0] = TuplesKt.to("enter_from", "group_management_page");
                pairArr[1] = TuplesKt.to("group_type", ConversationExtKt.LJJJLZIJ(conversationLJII));
                pairArr[2] = TuplesKt.to("conversation_id", this.a);
                if (z) {
                    str3 = "on";
                } else {
                    str3 = "off";
                }
                pairArr[3] = TuplesKt.to("to_status", str3);
                C1866710yZG.LJFF("click_owner_admin_change_group_name_logo_switch", MapsKt__MapsKt.mapOf(pairArr));
            }
        });
    }
}
