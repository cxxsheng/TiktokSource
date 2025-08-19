package X;

import com.bytedance.kmp.play_feedback.network.PlayerFeedbackUsecaseKt$getVideoHistoryUseCase$2;
import com.bytedance.kmp.play_feedback.network.PlayerFeedbackUsecaseKt$sendFeedbackUseCase$2;
import java.util.List;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;

/* renamed from: X.0EXl, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes54.dex */
public final class C370420EXl {
    public static final Flow LIZ() {
        return FlowKt.flow(new PlayerFeedbackUsecaseKt$getVideoHistoryUseCase$2(10, null));
    }

    public static final Flow LIZIZ(String str, String str2, String str3, String str4, List list) {
        return FlowKt.flow(new PlayerFeedbackUsecaseKt$sendFeedbackUseCase$2(str, str2, str3, str4, list, null));
    }
}
