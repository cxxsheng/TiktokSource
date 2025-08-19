package X;

import com.ss.android.ugc.aweme.aicreation.lora.AiPortraitTaskStatusEnum;

/* renamed from: X.0GIs, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C417550GIs {
    public static final AiPortraitTaskStatusEnum LIZ(Integer num) {
        AiPortraitTaskStatusEnum aiPortraitTaskStatusEnum = AiPortraitTaskStatusEnum.AiPortraitRunning;
        int value = aiPortraitTaskStatusEnum.getValue();
        if (num == null || num.intValue() != value) {
            AiPortraitTaskStatusEnum aiPortraitTaskStatusEnum2 = AiPortraitTaskStatusEnum.AiPortraitFinished;
            int value2 = aiPortraitTaskStatusEnum2.getValue();
            if (num != null && num.intValue() == value2) {
                return aiPortraitTaskStatusEnum2;
            }
            aiPortraitTaskStatusEnum = AiPortraitTaskStatusEnum.AiPortraitFailed;
            aiPortraitTaskStatusEnum.getValue();
            if (num != null) {
                num.intValue();
                return aiPortraitTaskStatusEnum;
            }
        }
        return aiPortraitTaskStatusEnum;
    }
}
