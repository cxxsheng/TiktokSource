package X;

import com.bytedance.im.core.model.Conversation;
import com.ss.android.ugc.aweme.im.sdk.abtest.ImPetElfFireConfig;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0vSx, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public final class C1747480vSx implements InterfaceC1747490vSy {
    public static final C1747480vSx LIZ = new C1747480vSx();

    @Override // X.InterfaceC1747490vSy
    public final String getSchema() {
        C967750bBK c967750bBKLIZ = ImPetElfFireConfig.LIZ().LIZ();
        if (c967750bBKLIZ != null) {
            return c967750bBKLIZ.LIZ();
        }
        return null;
    }

    @Override // X.InterfaceC1747490vSy
    public final boolean LIZ(Conversation conversation, C15NB data, boolean z, boolean z2) {
        Intrinsics.checkNotNullParameter(conversation, "conversation");
        Intrinsics.checkNotNullParameter(data, "data");
        return C1747730vTM.LJIIIIZZ(conversation, data, z, z2);
    }
}
