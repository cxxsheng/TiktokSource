package X;

import android.content.Context;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.GlobalProxyLancet;
import com.bytedance.im.core.client.callback.IRequestListener;
import com.bytedance.im.core.model.Conversation;
import com.bytedance.im.core.model.IMError;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.im.sdk.chatprofile.block.base.CommonSettingSwitchBlock;
import com.ss.android.ugc.aweme.im.service.utils.IMLog2;
import com.ss.android.ugc.aweme.im.service.utils.IMModuleTag;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0FdC, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes54.dex */
public final class C398550FdC extends CommonSettingSwitchBlock {
    public boolean y;

    @Override // com.ss.android.ugc.aweme.im.sdk.chatprofile.block.base.CommonSettingSwitchBlock, X.AbstractC1755130vfI, X.AbstractC1832320xfn, com.ss.android.ugc.aweme.im.sdk.chatprofile.block.core.Block, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.chatprofile.block.base.CommonSettingSwitchBlock, X.AbstractC1755130vfI
    public final void LJJIIZI() {
        super.LJJIIZI();
        LJJJ();
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x002e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJJJ() {
        /*
            r5 = this;
            androidx.appcompat.widget.SwitchCompat r4 = r5.LJJIJL()
            com.bytedance.im.core.model.Conversation r0 = r5.LJJIJIIJI()
            if (r0 == 0) goto L2e
            com.bytedance.im.core.model.ConversationCoreInfo r0 = r0.getCoreInfo()
            if (r0 == 0) goto L2e
            java.util.Map r1 = r0.getExt()
            if (r1 == 0) goto L2e
            java.lang.String r0 = "a:cannot_search_by_keywords"
            java.lang.Object r3 = r1.get(r0)
            java.lang.String r3 = (java.lang.String) r3
            r2 = 0
            r1 = 1
            if (r3 == 0) goto L2e
            int r0 = r3.length()
            if (r0 == 0) goto L2e
            int r0 = java.lang.Integer.parseInt(r3)
            if (r0 == r1) goto L2f
        L2e:
            r2 = 1
        L2f:
            r4.setChecked(r2)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C398550FdC.LJJJ():void");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C398550FdC(C0FQ7 data) {
        super(data);
        Intrinsics.checkNotNullParameter(data, "data");
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.ss.android.ugc.aweme.im.sdk.chatprofile.block.base.CommonSettingSwitchBlock
    public final void LJJIZ(boolean z) throws JSONException, NumberFormatException {
        Conversation conversationLJJIJIIJI;
        T t2;
        if (!this.y && (conversationLJJIJIIJI = LJJIJIIJI()) != null) {
            long conversationShortId = conversationLJJIJIIJI.getConversationShortId();
            this.y = true;
            final Ref.ObjectRef objectRef = new Ref.ObjectRef();
            if (LJJIJL().isChecked()) {
                t2 = "on";
            } else {
                t2 = "off";
            }
            objectRef.element = t2;
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("a:cannot_search_by_keywords", String.valueOf(!z ? 1 : 0));
            C399500Fej c399500FejLIZ = C399510Fek.LIZ();
            int i = Integer.parseInt("84");
            String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject);
            Intrinsics.checkNotNullExpressionValue(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, "toString(...)");
            c399500FejLIZ.LIZJ(conversationShortId, i, strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, new IRequestListener<Object>() { // from class: X.0FdD
                @Override // com.bytedance.im.core.client.callback.IRequestListener
                public final void onSuccess(Object obj) {
                    C398550FdC c398550FdC = this.a;
                    c398550FdC.y = false;
                    C1854550yFe.LJJLJ(c398550FdC.f3733t, "keyword", objectRef.element);
                }

                @Override // com.bytedance.im.core.client.callback.IRequestListener
                public final void onFailure(IMError iMError) {
                    Context context;
                    C398550FdC c398550FdC = this.a;
                    c398550FdC.y = false;
                    c398550FdC.LJJJ();
                    IMModuleTag iMModuleTag = IMModuleTag.GROUP_SETTING;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("modify search by keyword failed: ");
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
        LJJJ();
    }
}
