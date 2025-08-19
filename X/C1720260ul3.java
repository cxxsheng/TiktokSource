package X;

import com.ss.android.ugc.aweme.im.business.chat.feature.actionbar.dataconfig.BaseActionbarDataConfig;
import com.ss.android.ugc.aweme.im.business.chat.feature.actionbar.dataconfig.SingleActionbarDataConfig;
import com.ss.android.ugc.aweme.im.sdk.chat.GroupSessionInfo;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0ul3, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public final class C1720260ul3 implements InterfaceC1720270ul4 {
    @Override // X.InterfaceC1720270ul4
    public final BaseActionbarDataConfig LIZ(final GroupSessionInfo sessionInfo) {
        Intrinsics.checkNotNullParameter(sessionInfo, "sessionInfo");
        return new SingleActionbarDataConfig(sessionInfo) { // from class: X.0ul1
            @Override // com.ss.android.ugc.aweme.im.business.chat.feature.actionbar.dataconfig.SingleActionbarDataConfig, com.ss.android.ugc.aweme.im.business.chat.feature.actionbar.dataconfig.BaseActionbarDataConfig
            public final boolean LIZLLL() {
                if (C1838840xqJ.LIZIZ.LIZJ().LIZIZ(this.LIZ.getConversationId())) {
                    return false;
                }
                return true;
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(sessionInfo);
                Intrinsics.checkNotNullParameter(sessionInfo, "sessionInfo");
            }
        };
    }
}
