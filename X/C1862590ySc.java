package X;

import android.content.Context;
import com.GlobalProxyLancet;
import com.bytedance.im.core.model.Message;
import com.bytedance.memoryx.StringBuilderCache;
import com.im.platform.PlatformAbility;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.im.sdk.chat.model.SystemContent;
import com.ss.android.ugc.aweme.im.sdk.chat.model.tickle.TickleMessageInfo;
import com.ss.android.ugc.aweme.im.sdk.chat.model.tickle.TickleMessageInfoKt;
import com.ss.android.ugc.aweme.im.service.utils.IMLog2;
import com.ss.android.ugc.aweme.im.service.utils.IMModuleTag;
import java.util.List;
import java.util.regex.Pattern;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* renamed from: X.0ySc, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public final class C1862590ySc implements InterfaceC1863000yTH {
    @Override // X.InterfaceC1863000yTH
    public final List<Integer> LIZ() {
        return null;
    }

    @Override // X.InterfaceC1863000yTH
    public final int LIZLLL() {
        return 58;
    }

    @Override // X.InterfaceC1863000yTH
    public final void LIZIZ(InterfaceC1862950yTC hintContext) {
        Intrinsics.checkNotNullParameter(hintContext, "hintContext");
    }

    @Override // X.InterfaceC1863000yTH
    public final boolean LJ(InterfaceC1862950yTC hintContext, C1862060yRl outResult) {
        final int iLastIndexOf$default;
        String receiver;
        int i;
        Intrinsics.checkNotNullParameter(hintContext, "hintContext");
        Intrinsics.checkNotNullParameter(outResult, "outResult");
        Message messageLIZ = C515850K4u.LIZ(hintContext.getConversation());
        if (messageLIZ == null) {
            IMLog2.LIZJ(IMModuleTag.IM_TICKLE, "tickle hint last msg is null");
            return true;
        }
        if (!TickleMessageInfoKt.isTickleNotice(messageLIZ)) {
            return true;
        }
        Object contentObj = messageLIZ.getContentObj();
        if (contentObj == null) {
            contentObj = C1754270vdu.LIZIZ().LJLIL(messageLIZ, true);
        }
        if (!(contentObj instanceof SystemContent)) {
            contentObj = null;
        }
        SystemContent systemContent = (SystemContent) contentObj;
        if (systemContent == null) {
            IMLog2.LIZJ(IMModuleTag.IM_TICKLE, "tickle hint baseContent == null");
            return true;
        }
        TickleMessageInfoKt.tryRemoveRecallBtn(systemContent);
        String strWrapMsgHint = systemContent.wrapMsgHint(true ^ messageLIZ.isSelf(), false, null, hintContext.getConversation().getConversationId());
        Pattern pattern = C1860740yPd.LIZ;
        outResult.LIZIZ.addAll(C1860740yPd.LIZIZ(hintContext.getContext(), strWrapMsgHint, 0));
        outResult.LIZ.append((CharSequence) strWrapMsgHint);
        if (strWrapMsgHint != null && (iLastIndexOf$default = StringsKt__StringsKt.lastIndexOf$default((CharSequence) strWrapMsgHint, "弹了弹", 0, false, 6, (Object) null)) >= 0) {
            String strLIZ = C0FQE.LIZ();
            TickleMessageInfo tickleMessageInfoTickleInfo = TickleMessageInfoKt.tickleInfo(messageLIZ);
            if (tickleMessageInfoTickleInfo != null) {
                receiver = tickleMessageInfoTickleInfo.getReceiver();
            } else {
                receiver = null;
            }
            if (Intrinsics.areEqual(strLIZ, String.valueOf(receiver)) && TickleMessageInfoKt.isTickleUnread(hintContext.getConversation(), messageLIZ.getOrderIndex()) && !hintContext.getConversation().isFolded()) {
                IMModuleTag iMModuleTag = IMModuleTag.IM_TICKLE;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("tickle hint bold content: ");
                sb.append((Object) strWrapMsgHint);
                IMLog2.LIZ(iMModuleTag, StringBuilderCache.release(sb), null);
                final int i2 = iLastIndexOf$default + 3;
                outResult.LIZIZ.add(new AbstractC1860890yPs(iLastIndexOf$default, i2) { // from class: X.0yQU
                });
                List<AbstractC1860890yPs> list = outResult.LIZIZ;
                Context context = hintContext.getContext();
                if (PlatformAbility.LIZIZ.getApplication().isNightMode()) {
                    i = R.color.__res_0x7f0601af;
                } else {
                    i = R.color.__res_0x7f0601ac;
                }
                list.add(new C1863050yTM(iLastIndexOf$default, i2, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(context, i)));
            }
        }
        return false;
    }

    @Override // X.InterfaceC1863000yTH
    public final void LIZJ(InterfaceC1862950yTC interfaceC1862950yTC, InterfaceC1863000yTH interfaceC1863000yTH, C1862060yRl c1862060yRl) {
        C1862780ySv.LIZIZ(interfaceC1862950yTC, c1862060yRl, interfaceC1863000yTH);
    }
}
