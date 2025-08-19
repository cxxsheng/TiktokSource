package X;

import android.content.Context;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.im.core.model.Conversation;
import com.ss.android.ugc.aweme.im.group.impl.service.sub.SettingServiceImpl;
import com.ss.android.ugc.aweme.im.sdk.chatprofile.block.base.CommonSettingTextBlock;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0FPF, reason: invalid class name */
/* loaded from: classes54.dex */
public final class C0FPF extends CommonSettingTextBlock<C0FPF> {
    @Override // com.ss.android.ugc.aweme.im.sdk.chatprofile.block.base.CommonSettingTextBlock, X.AbstractC1755130vfI, X.AbstractC1832320xfn, com.ss.android.ugc.aweme.im.sdk.chatprofile.block.core.Block, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.chatprofile.block.base.CommonSettingTextBlock
    public final void LJJIZ() {
        String conversationId;
        String conversationId2;
        Conversation conversationLJII = C1723450uqC.LIZ().LJII(this.f3733t);
        String str = C1848800y6N.LIZ;
        String str2 = "";
        if (conversationLJII == null || (conversationId = conversationLJII.getConversationId()) == null) {
            conversationId = "";
        }
        C1848800y6N.LJJIIJ(conversationId, "group_management_page");
        SettingServiceImpl settingServiceImpl = SettingServiceImpl.LIZ;
        Context context = LJIILJJIL().getContext();
        Intrinsics.checkNotNull(context, "null cannot be cast to non-null type androidx.fragment.app.FragmentActivity");
        FragmentActivity fragmentActivity = (FragmentActivity) context;
        if (conversationLJII != null && (conversationId2 = conversationLJII.getConversationId()) != null) {
            str2 = conversationId2;
        }
        settingServiceImpl.LJIIL(fragmentActivity, str2, MapsKt__MapsJVMKt.mapOf(TuplesKt.to("enter_from", "group_management_page")));
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0FPF(C0FQ7 data) {
        super(data);
        Intrinsics.checkNotNullParameter(data, "data");
    }
}
