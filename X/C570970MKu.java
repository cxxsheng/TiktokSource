package X;

import com.bytedance.im.core.model.Message;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.CellInteract;
import com.ss.android.ugc.aweme.im.sdk.chat.model.FastEnterPersonalHomeContent;
import com.ss.android.ugc.aweme.rips.InjectionAware;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0MKu, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C570970MKu extends C577040MdP<FastEnterPersonalHomeContent> {
    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.SplitDataEx
    public final int LJIIIIZZ() {
        return 1;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C570970MKu(Message msg) {
        super(msg);
        Intrinsics.checkNotNullParameter(msg, "msg");
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.SplitDataEx
    public final CellInteract LJI(InjectionAware injectionAware) {
        Intrinsics.checkNotNullParameter(injectionAware, "injectionAware");
        return new C570960MKt(injectionAware, this);
    }

    @Override // X.C0MXR, X.InterfaceC573180MTh
    public final boolean LIZ(Message eachMsg) {
        Intrinsics.checkNotNullParameter(eachMsg, "eachMsg");
        if (eachMsg.getMsgType() == 9987) {
            return true;
        }
        return false;
    }
}
