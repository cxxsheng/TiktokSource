package X;

import com.bytedance.android.live.base.model.message.ICommonMessageData;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0sdt, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1638940sdt {
    public static final Long LIZ(InterfaceC1638720sdX interfaceC1638720sdX) {
        Intrinsics.checkNotNullParameter(interfaceC1638720sdX, "<this>");
        ICommonMessageData commonData = interfaceC1638720sdX.getCommonData();
        if (commonData != null) {
            return Long.valueOf(commonData.getMessageId());
        }
        return null;
    }
}
