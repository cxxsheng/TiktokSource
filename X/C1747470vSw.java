package X;

import com.bytedance.im.core.model.Conversation;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.im.sdk.abtest.ImPetElfFireConfig;
import com.ss.android.ugc.aweme.im.service.utils.IMLog2;
import com.ss.android.ugc.aweme.im.service.utils.IMModuleTag;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0vSw, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public final class C1747470vSw implements InterfaceC1747490vSy {
    public static final C1747470vSw LIZ = new C1747470vSw();

    @Override // X.InterfaceC1747490vSy
    public final String getSchema() {
        C967750bBK c967750bBKLJII = ImPetElfFireConfig.LIZ().LJII();
        if (c967750bBKLJII != null) {
            return c967750bBKLJII.LIZ();
        }
        return null;
    }

    @Override // X.InterfaceC1747490vSy
    public final boolean LIZ(Conversation conversation, C15NB data, boolean z, boolean z2) {
        Intrinsics.checkNotNullParameter(conversation, "conversation");
        Intrinsics.checkNotNullParameter(data, "data");
        if (z && C1750640vY3.LIZ(data.a)) {
            IMModuleTag iMModuleTag = IMModuleTag.STREAK;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("PetSpaceAchievePageDelegate 火花消失了 ");
            sb.append(data);
            IMLog2.LJIIJ(iMModuleTag, StringBuilderCache.release(sb), null);
            if (!z2) {
                int i = C1730140v0z.LIZ;
                if (C1730140v0z.LIZ(conversation.getConversationId())) {
                    return true;
                }
                return false;
            }
            return true;
        }
        return false;
    }
}
