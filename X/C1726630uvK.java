package X;

import com.ss.android.ugc.aweme.im.sdk.chat.SessionInfo;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0uvK, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public final class C1726630uvK extends C1718140uhd {
    @Override // com.ss.android.ugc.aweme.im.sdk.utils.report.IMMobEvent
    public final List<String> LJFF() {
        return CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{"click_bottom_voice_bar", "long_press_bottom_voice_bar"});
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1726630uvK(String enterMethod, SessionInfo sessionInfo) {
        super(sessionInfo, "im_audio_record_start", enterMethod);
        Intrinsics.checkNotNullParameter(enterMethod, "enterMethod");
        Intrinsics.checkNotNullParameter(sessionInfo, "sessionInfo");
    }
}
