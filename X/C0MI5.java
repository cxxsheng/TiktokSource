package X;

import android.content.Context;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.text.DuxTextView;
import com.bytedance.ies.im.core.client.ConversationModelImpl;
import com.bytedance.im.core.model.Conversation;
import com.bytedance.im.core.model.IMError;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.im.group.api.exp.ImThreadConfigsSetting;
import com.ss.android.ugc.aweme.im.sdk.chatprofile.block.base.CommonSettingSwitchBlock;
import com.ss.android.ugc.aweme.im.sdk.core.ConversationExtKt;
import com.ss.android.ugc.aweme.im.service.utils.IMLog2;
import com.ss.android.ugc.aweme.im.service.utils.IMModuleTag;
import java.util.HashMap;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;
import kotlin.text.StringsKt__StringsKt;

/* renamed from: X.0MI5, reason: invalid class name */
/* loaded from: classes6.dex */
public final class C0MI5 extends CommonSettingSwitchBlock {
    public ConversationModelImpl y;

    @Override // com.ss.android.ugc.aweme.im.sdk.chatprofile.block.base.CommonSettingSwitchBlock, X.AbstractC1755130vfI, X.AbstractC1832320xfn, com.ss.android.ugc.aweme.im.sdk.chatprofile.block.core.Block, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    public final void LJJJ() {
        LJJIJL().setChecked(ConversationExtKt.LJIILLIIL(C1723450uqC.LIZ().LJII(this.f3733t)));
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.chatprofile.block.base.CommonSettingSwitchBlock, X.AbstractC1755130vfI
    public final void LJJIIZI() {
        String strReplace$default;
        Context context;
        super.LJJIIZI();
        LJJJ();
        String str = this.s.LIZ;
        String string = null;
        if (str != null && StringsKt__StringsKt.contains$default((CharSequence) str, (CharSequence) "讨论", false, 2, (Object) null) && !Intrinsics.areEqual(ImThreadConfigsSetting.LIZLLL(), "讨论")) {
            DuxTextView duxTextViewLJJIL = LJJIL();
            String str2 = this.s.LIZ;
            if (str2 != null) {
                strReplace$default = StringsKt__StringsJVMKt.replace$default(str2, "讨论", ImThreadConfigsSetting.LIZLLL(), false, 4, (Object) null);
            } else {
                strReplace$default = null;
            }
            duxTextViewLJJIL.setText(strReplace$default);
            DuxTextView duxTextViewLJJIJLIJ = LJJIJLIJ();
            C394640FSp c394640FSp = this.d;
            if (c394640FSp != null && (context = c394640FSp.LIZ) != null) {
                string = context.getString(R.string.__res_0x7f114211);
            }
            duxTextViewLJJIJLIJ.setText(string);
            LJJIJLIJ().setVisibility(0);
            return;
        }
        LJJIL().setText(this.s.LIZ);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0MI5(C0FQ7 data) {
        super(data);
        Intrinsics.checkNotNullParameter(data, "data");
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.chatprofile.block.base.CommonSettingSwitchBlock
    public final void LJJIZ(final boolean z) {
        String str;
        final long jCurrentTimeMillis = System.currentTimeMillis();
        final Conversation conversationLJII = C1723450uqC.LIZ().LJII(this.f3733t);
        if (this.y == null) {
            this.y = C1754620veT.LIZ(this.f3733t);
        }
        ConversationModelImpl conversationModelImpl = this.y;
        if (conversationModelImpl != null) {
            final String str2 = this.f3733t;
            AbstractC1834280xix<Conversation> abstractC1834280xix = new AbstractC1834280xix<Conversation>(str2) { // from class: X.0xiq
                @Override // X.AbstractC1834280xix
                public final C1834290xiy LIZ() {
                    String str3;
                    if (z) {
                        str3 = "on";
                    } else {
                        str3 = "off";
                    }
                    return new C1834290xiy("v1/conversation/set_setting_info", jCurrentTimeMillis, "thread", "GroupThreadBlock", MapsKt__MapsJVMKt.mapOf(TuplesKt.to("to_status", str3)));
                }

                @Override // X.AbstractC1834280xix, com.bytedance.im.core.client.callback.IRequestListener
                public final void onFailure(IMError iMError) {
                    super.onFailure(iMError);
                    IMLog2.LIZJ(IMModuleTag.GROUP_SETTING, String.valueOf(iMError));
                    C398470Fd4.LIZJ(this.LJIILJJIL().getContext(), iMError, true);
                    this.LJJJ();
                }

                @Override // X.AbstractC1834280xix, com.bytedance.im.core.client.callback.IRequestListener
                public final void onSuccess(Object obj) {
                    String str3;
                    String strLJJJJ;
                    String strLJJJI;
                    super.onSuccess(obj);
                    String str4 = this.a;
                    if (z) {
                        str3 = "on";
                    } else {
                        str3 = "off";
                    }
                    Conversation conversation = conversationLJII;
                    String strLJJLIIIJLLLLLLLZ = null;
                    if (conversation != null) {
                        strLJJJJ = ConversationExtKt.LJJJJ(conversation);
                    } else {
                        strLJJJJ = null;
                    }
                    Conversation conversation2 = conversationLJII;
                    if (conversation2 != null) {
                        strLJJJI = ConversationExtKt.LJJJI(conversation2);
                    } else {
                        strLJJJI = null;
                    }
                    Conversation conversation3 = conversationLJII;
                    if (conversation3 != null) {
                        strLJJLIIIJLLLLLLLZ = ConversationExtKt.LJJLIIIJLLLLLLLZ(conversation3);
                    }
                    HashMap map = new HashMap();
                    map.put("enter_from", "group_management_page");
                    map.put("conversation_id", str4);
                    map.put("to_status", str3);
                    map.put("group_create_type", strLJJJJ);
                    map.put("group_category", strLJJJI);
                    map.put("group_create_type_new", strLJJLIIIJLLLLLLLZ);
                    C1866710yZG.LJFF("click_group_thread_settings_button", map);
                }
            };
            if (z) {
                str = ProfileManager.VERSION;
            } else {
                str = "0";
            }
            conversationModelImpl.LJIILJJIL(MapsKt__MapsKt.mutableMapOf(TuplesKt.to("a:enable_thread", str)), abstractC1834280xix);
        }
    }

    @Override // X.AbstractC1755130vfI, X.InterfaceC1755150vfK
    public final void onUpdateConversation(Conversation conversation, int i) {
        Intrinsics.checkNotNullParameter(conversation, "conversation");
        LJJJ();
    }
}
