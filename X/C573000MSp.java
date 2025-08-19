package X;

import com.bytedance.im.core.model.Message;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.CellInteract;
import com.ss.android.ugc.aweme.im.compatible.CommonExtKt;
import com.ss.android.ugc.aweme.im.sdk.chat.model.ExchangeMediaContent;
import com.ss.android.ugc.aweme.im.sdk.chat.model.ExchangeMediaContentKt;
import com.ss.android.ugc.aweme.im.sdk.chat.model.StoryVideoContent;
import com.ss.android.ugc.aweme.rips.InjectionAware;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0MSp, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C573000MSp extends C572990MSo {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C573000MSp(Message msg) {
        super(msg);
        Intrinsics.checkNotNullParameter(msg, "msg");
    }

    @Override // X.C572990MSo, com.ss.android.ugc.aweme.im.business.chat.msgcell.SplitDataEx
    public final CellInteract LJI(InjectionAware injectionAware) {
        Intrinsics.checkNotNullParameter(injectionAware, "injectionAware");
        if (C1731250v2m.LIZIZ(100053)) {
            return new C572950MSk(injectionAware, this);
        }
        return super.LJI(injectionAware);
    }

    @Override // X.C572990MSo, X.C0MXR, X.InterfaceC573180MTh
    public final boolean LIZ(Message eachMsg) {
        Intrinsics.checkNotNullParameter(eachMsg, "eachMsg");
        if (eachMsg.getMsgType() == 116) {
            ExchangeMediaContent exchangeMediaContent = (ExchangeMediaContent) CommonExtKt.LJJJZ(eachMsg, StoryVideoContent.class, true);
            if (C20456814uR.LIZIZ(eachMsg) && ExchangeMediaContentKt.isGroupPFPType(exchangeMediaContent) && !eachMsg.isRecalled()) {
                return true;
            }
            return false;
        }
        return false;
    }
}
