package X;

import android.view.View;
import com.bytedance.im.core.model.Message;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.im.sdk.chat.SessionInfo;
import com.ss.android.ugc.aweme.im.sdk.resource.IMResourceManager;
import com.ss.android.ugc.aweme.im.service.sub.ecommerce.IMEcommerceGiftManager;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import java.util.List;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0usx, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public final class C1725160usx implements InterfaceC1725130usu {
    public static final /* synthetic */ int LIZJ = 0;
    public final SessionInfo LIZ;
    public View LIZIZ;

    @Override // X.InterfaceC1725130usu
    public final int LIZJ() {
        return C1725190ut0.LIZ();
    }

    public C1725160usx(SessionInfo sessionInfo) {
        this.LIZ = sessionInfo;
    }

    @Override // X.InterfaceC1725130usu
    public final InterfaceC1725230ut4 LIZLLL(InterfaceC1711580uX3 resourceTrigger) {
        C1725210ut2 c1725210ut2;
        List<Message> list;
        Intrinsics.checkNotNullParameter(resourceTrigger, "resourceTrigger");
        if (!(resourceTrigger instanceof C1725210ut2) || (c1725210ut2 = (C1725210ut2) resourceTrigger) == null || (list = c1725210ut2.LIZ) == null || list.isEmpty()) {
            return null;
        }
        for (Message message : list) {
            if (C1725170usy.LIZ(message)) {
                String strLIZLLL = IMResourceManager.LIZLLL();
                String str = "";
                if (strLIZLLL == null) {
                    strLIZLLL = "";
                }
                StringBuilder sb = StringBuilderCache.get();
                sb.append("trigger check commerce gift source, videoUrl = ");
                sb.append(strLIZLLL);
                IMLog.i(StringBuilderCache.release(sb));
                if (strLIZLLL.length() == 0) {
                    IMLog.LIZJ("play error--->url is not available");
                    return null;
                }
                String str2 = IMEcommerceGiftManager.LIZ;
                if (str2 != null) {
                    str = str2;
                }
                if (str.length() == 0) {
                    IMLog.i("resolve ecommerce gift Source, no cache");
                    return new C1725200ut1(message, str, true);
                }
                return new C1725200ut1(4, message, str);
            }
        }
        return null;
    }

    @Override // X.InterfaceC1725130usu
    public final boolean LIZIZ(final Function2 callback, InterfaceC1725230ut4 interfaceC1725230ut4) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        if (interfaceC1725230ut4 instanceof C1725200ut1) {
            IMLog.i("resolve ecommerce gift Source, tryDownloadPlaySource");
            IMEcommerceGiftManager.LIZIZ(new Function1<String, Unit>() { // from class: com.ss.android.ugc.aweme.im.business.chat.feature.fullscreenemoji.interactive.EcommerceGiftHandler$tryDownloadPlaySource$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                /* JADX WARN: Multi-variable type inference failed */
                {
                    super(1);
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(String str) {
                    callback.invoke(Boolean.TRUE, str);
                    return Unit.INSTANCE;
                }
            });
            return true;
        }
        return false;
    }

    @Override // X.InterfaceC1725130usu
    public final void LJ(InterfaceC1725340utF<?> player, InterfaceC1725230ut4 source) {
        C1725200ut1 c1725200ut1;
        Intrinsics.checkNotNullParameter(player, "player");
        Intrinsics.checkNotNullParameter(source, "source");
        C1725190ut0.LIZIZ(player, source);
        boolean z = source instanceof C1725200ut1;
        if (z) {
            C1725200ut1 c1725200ut12 = (C1725200ut1) source;
            Message message = c1725200ut12.LIZIZ;
            if (message != null) {
                Map<String, String> localExt = message.getLocalExt();
                Intrinsics.checkNotNullExpressionValue(localExt, "getLocalExt(...)");
                localExt.put("key_ecommerce_gift_has_showed_ext", "value_ecommerce_gift_showed_ext");
            }
            Message message2 = c1725200ut12.LIZIZ;
            if (message2 != null) {
                C1745320vPT.LIZ().LJIIL(message2, false);
            }
        }
        View view = this.LIZIZ;
        SessionInfo sessionInfo = this.LIZ;
        Message message3 = null;
        if (z && (c1725200ut1 = (C1725200ut1) source) != null) {
            message3 = c1725200ut1.LIZIZ;
        }
        C1725510utW.LIZ("gift_receiver_specialeffects_show", "a1128.b17614.c9824", view, sessionInfo, message3);
    }

    @Override // X.InterfaceC1725130usu
    public final void LIZ(InterfaceC1725340utF<?> player, InterfaceC1725230ut4 interfaceC1725230ut4, boolean z) {
        Intrinsics.checkNotNullParameter(player, "player");
    }
}
