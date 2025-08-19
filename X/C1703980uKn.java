package X;

import com.bytedance.im.core.model.Message;
import com.ss.android.ugc.aweme.im.compatible.CommonExtKt;
import com.ss.android.ugc.aweme.im.sdk.chat.model.BaseContent;
import com.ss.android.ugc.aweme.im.sdk.chat.model.SystemContent;
import kotlin.Deprecated;
import kotlin.jvm.internal.Intrinsics;

@Deprecated(message = "will not consumed!")
/* renamed from: X.0uKn, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public final class C1703980uKn extends C577040MdP<SystemContent> {
    @Override // X.C577040MdP, X.C0MXR, X.InterfaceC1702790uIs
    public final boolean LIZIZ() {
        return false;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1703980uKn(Message msg) {
        super(msg, null);
        Intrinsics.checkNotNullParameter(msg, "msg");
    }

    @Override // X.C0MXR, X.InterfaceC573180MTh
    public final boolean LIZ(Message msg) {
        BaseContent baseContent;
        Intrinsics.checkNotNullParameter(msg, "msg");
        if (msg.getMsgType() == 1 && (baseContent = (BaseContent) CommonExtKt.LJJJZ(msg, SystemContent.class, true)) != null && baseContent.getType() == 186) {
            return true;
        }
        return false;
    }
}
