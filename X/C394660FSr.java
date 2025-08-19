package X;

import androidx.appcompat.widget.SwitchCompat;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.im.core.client.ConversationModelImpl;
import com.bytedance.im.core.client.callback.IRequestListener;
import com.bytedance.im.core.model.Conversation;
import com.bytedance.im.core.model.ConversationCoreInfo;
import com.bytedance.im.core.model.IMError;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.im.sdk.chatprofile.block.base.CommonSettingSwitchBlock;
import com.ss.android.ugc.aweme.im.service.utils.IMLog2;
import com.ss.android.ugc.aweme.im.service.utils.IMModuleTag;
import java.util.Map;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0FSr, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes54.dex */
public final class C394660FSr extends CommonSettingSwitchBlock {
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
        Conversation conversationLJII = C1723450uqC.LIZ().LJII(this.f3733t);
        SwitchCompat switchCompatLJJIJL = LJJIJL();
        boolean zAreEqual = false;
        if (conversationLJII != null && (coreInfo = conversationLJII.getCoreInfo()) != null && (ext = coreInfo.getExt()) != null && (str = ext.get("a:s_live_auto_sync")) != null && str.length() != 0) {
            zAreEqual = Intrinsics.areEqual(str, ProfileManager.VERSION);
        }
        switchCompatLJJIJL.setChecked(zAreEqual);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C394660FSr(C0FQ7 data) {
        super(data);
        Intrinsics.checkNotNullParameter(data, "data");
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.chatprofile.block.base.CommonSettingSwitchBlock
    public final void LJJIZ(final boolean z) {
        if (C0FQE.LIZIZ().isSecret()) {
            C1745020vOz.LJII(C1740710vI2.LIZJ(), R.string.__res_0x7f1143ee, 0, 12);
            LJJIJL().setChecked(false);
        } else {
            ConversationModelImpl conversationModelImplLIZ = C1754620veT.LIZ(this.f3733t);
            C1723450uqC.LIZ().LJII(this.f3733t);
            conversationModelImplLIZ.LJIILJJIL(MapsKt__MapsKt.mutableMapOf(TuplesKt.to("a:s_live_auto_sync", String.valueOf(z ? 1 : 0))), new IRequestListener<Conversation>() { // from class: X.0FEz
                @Override // com.bytedance.im.core.client.callback.IRequestListener
                public final void onFailure(IMError iMError) {
                    IMModuleTag iMModuleTag = IMModuleTag.GROUP_SETTING;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("group live auto sync block ");
                    sb.append(iMError);
                    IMLog2.LIZJ(iMModuleTag, StringBuilderCache.release(sb));
                    C398470Fd4.LIZJ(C1740710vI2.LIZJ(), iMError, true);
                    this.a.LJJJ();
                }

                @Override // com.bytedance.im.core.client.callback.IRequestListener
                public final void onSuccess(Conversation conversation) {
                    String str;
                    String str2 = C1848800y6N.LIZ;
                    String conversationId = this.a.f3733t;
                    if (z) {
                        str = "on";
                    } else {
                        str = "off";
                    }
                    Intrinsics.checkNotNullParameter(conversationId, "conversationId");
                    C1849320y7D c1849320y7D = (C1849320y7D) C1848800y6N.LIZLLL(C1723450uqC.LIZ().LJII(conversationId));
                    c1849320y7D.LJJIFFI("enter_from", "chat_setting");
                    c1849320y7D.LJJIFFI("to_status", str);
                    C1866710yZG.LJFF("chat_live_auto_sync_click", c1849320y7D.builder());
                }
            });
        }
    }
}
