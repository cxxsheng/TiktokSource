package X;

import com.bytedance.im.core.model.Message;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.CellInteract;
import com.ss.android.ugc.aweme.im.sdk.chat.model.TextContent;
import com.ss.android.ugc.aweme.rips.InjectionAware;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0MT8, reason: invalid class name */
/* loaded from: classes6.dex */
public final class C0MT8 extends C577040MdP<TextContent> {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0MT8(Message msg) {
        super(msg);
        Intrinsics.checkNotNullParameter(msg, "msg");
    }

    @Override // X.C0MXR, X.InterfaceC573180MTh
    public final boolean LIZ(Message eachMsg) {
        Intrinsics.checkNotNullParameter(eachMsg, "eachMsg");
        if (C1717240ugB.LIZIZ(eachMsg) && !C1717240ugB.LJFF(eachMsg) && !C1705330uMy.LIZLLL(eachMsg)) {
            return true;
        }
        return false;
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.SplitDataEx
    public final CellInteract LJI(InjectionAware injectionAware) {
        Intrinsics.checkNotNullParameter(injectionAware, "injectionAware");
        if (C1731250v2m.LIZIZ(100055)) {
            return new C0MKS(injectionAware, this);
        }
        return LJFF(injectionAware);
    }
}
