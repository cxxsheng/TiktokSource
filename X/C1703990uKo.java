package X;

import com.bytedance.im.core.model.Message;
import com.ss.android.ugc.aweme.im.sdk.chat.model.SystemContent;
import com.ss.android.ugc.aweme.im.streak.impl.StreakServiceProvider;
import kotlin.Deprecated;
import kotlin.jvm.internal.Intrinsics;

@Deprecated(message = "will not consumed!")
/* renamed from: X.0uKo, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public final class C1703990uKo extends C577040MdP<SystemContent> {
    @Override // X.C577040MdP, X.C0MXR, X.InterfaceC1702790uIs
    public final boolean LIZIZ() {
        return false;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1703990uKo(Message msg) {
        super(msg, null);
        Intrinsics.checkNotNullParameter(msg, "msg");
    }

    @Override // X.C0MXR, X.InterfaceC573180MTh
    public final boolean LIZ(Message eachMsg) {
        Intrinsics.checkNotNullParameter(eachMsg, "eachMsg");
        InterfaceC581370MkO interfaceC581370MkO = (InterfaceC581370MkO) StreakServiceProvider.LIZJ.getValue();
        if ((interfaceC581370MkO instanceof C1747380vSn) && interfaceC581370MkO != null && C1747380vSn.LJI(eachMsg)) {
            return true;
        }
        return false;
    }
}
