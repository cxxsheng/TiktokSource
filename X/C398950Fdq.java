package X;

import android.content.Context;
import androidx.appcompat.widget.SwitchCompat;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.im.core.client.callback.IRequestListener;
import com.bytedance.im.core.model.Conversation;
import com.bytedance.im.core.model.IMError;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.im.sdk.chatprofile.block.base.CommonSettingSwitchBlock;
import com.ss.android.ugc.aweme.im.sdk.core.ConversationExtKt;
import com.ss.android.ugc.aweme.im.service.utils.IMLog2;
import com.ss.android.ugc.aweme.im.service.utils.IMModuleTag;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;

/* renamed from: X.0Fdq, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes54.dex */
public final class C398950Fdq extends CommonSettingSwitchBlock {
    public boolean y;

    @Override // com.ss.android.ugc.aweme.im.sdk.chatprofile.block.base.CommonSettingSwitchBlock, X.AbstractC1755130vfI, X.AbstractC1832320xfn, com.ss.android.ugc.aweme.im.sdk.chatprofile.block.core.Block, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.chatprofile.block.base.CommonSettingSwitchBlock, X.AbstractC1755130vfI
    public final void LJJIIZI() {
        super.LJJIIZI();
        LJJJ(this);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C398950Fdq(C0FQ7 data) {
        super(data);
        Intrinsics.checkNotNullParameter(data, "data");
    }

    public static void LJJJ(C398950Fdq c398950Fdq) {
        c398950Fdq.getClass();
        Conversation conversationLJII = C1723450uqC.LIZ().LJII(c398950Fdq.f3733t);
        SwitchCompat switchCompatLJJIJL = c398950Fdq.LJJIJL();
        int iLJJIIZ = ConversationExtKt.LJJIIZ(conversationLJII);
        boolean z = true;
        if (iLJJIIZ == 1) {
            z = false;
        }
        switchCompatLJJIJL.setChecked(z);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.ss.android.ugc.aweme.im.sdk.chatprofile.block.base.CommonSettingSwitchBlock
    public final void LJJIZ(boolean z) {
        Conversation conversationLJII;
        T t2;
        if (!this.y && (conversationLJII = C1723450uqC.LIZ().LJII(this.f3733t)) != null) {
            long conversationShortId = conversationLJII.getConversationShortId();
            this.y = true;
            final Ref.ObjectRef objectRef = new Ref.ObjectRef();
            if (LJJIJL().isChecked()) {
                t2 = "on";
            } else {
                t2 = "off";
            }
            objectRef.element = t2;
            C399510Fek.LIZ().LIZJ(conversationShortId, Integer.parseInt("62"), String.valueOf(!z ? 1 : 0), new IRequestListener<Object>() { // from class: X.0Fdr
                @Override // com.bytedance.im.core.client.callback.IRequestListener
                public final void onSuccess(Object obj) {
                    C398950Fdq c398950Fdq = this.a;
                    c398950Fdq.y = false;
                    C1854550yFe.LJJLJ(c398950Fdq.f3733t, "group_number", objectRef.element);
                }

                @Override // com.bytedance.im.core.client.callback.IRequestListener
                public final void onFailure(IMError iMError) {
                    Context context;
                    C398950Fdq c398950Fdq = this.a;
                    c398950Fdq.y = false;
                    C398950Fdq.LJJJ(c398950Fdq);
                    IMModuleTag iMModuleTag = IMModuleTag.GROUP_SETTING;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("modify search by number failed: ");
                    sb.append(iMError);
                    IMLog2.LIZJ(iMModuleTag, StringBuilderCache.release(sb));
                    C394640FSp c394640FSp = this.a.d;
                    if (c394640FSp != null && (context = c394640FSp.LIZ) != null) {
                        C398470Fd4.LIZJ(context, iMError, true);
                    }
                }
            });
        }
    }

    @Override // X.AbstractC1755130vfI, X.InterfaceC1755150vfK
    public final void onUpdateConversation(Conversation conversation, int i) {
        Intrinsics.checkNotNullParameter(conversation, "conversation");
        LJJJ(this);
    }
}
