package X;

import com.bytedance.im.core.model.Message;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.CellInteract;
import com.ss.android.ugc.aweme.im.compatible.CommonExtKt;
import com.ss.android.ugc.aweme.im.sdk.chat.model.BaseContent;
import com.ss.android.ugc.aweme.im.sdk.chat.model.IncentiveContent;
import com.ss.android.ugc.aweme.rips.InjectionAware;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0uMk, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public final class C1705190uMk extends C0MM6 {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1705190uMk(Message msg) {
        super(null, msg);
        Intrinsics.checkNotNullParameter(msg, "msg");
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.SplitDataEx
    public final CellInteract LJI(InjectionAware injectionAware) {
        Intrinsics.checkNotNullParameter(injectionAware, "injectionAware");
        if (C1731250v2m.LIZIZ(100025)) {
            return new C1705160uMh(injectionAware, this);
        }
        return LJFF(injectionAware);
    }

    @Override // X.C0MXR, X.InterfaceC573180MTh
    public final boolean LIZ(Message eachMsg) {
        Intrinsics.checkNotNullParameter(eachMsg, "eachMsg");
        BaseContent baseContent = (BaseContent) CommonExtKt.LJJJZ(eachMsg, IncentiveContent.class, true);
        if (eachMsg.getMsgType() == 138 && baseContent != null && baseContent.getType() == 13803) {
            return true;
        }
        return false;
    }
}
