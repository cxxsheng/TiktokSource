package X;

import com.bytedance.android.live.base.model.message.ICommonMessageData;
import com.bytedance.android.livesdk.gift.model.IGift;
import com.bytedance.android.livesdk.message.model.IGiftMessage;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0sZ2, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1635930sZ2 {
    public static final String LIZ(IGiftMessage iGiftMessage) {
        String describe;
        Intrinsics.checkNotNullParameter(iGiftMessage, "<this>");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("mId:");
        sb.append(iGiftMessage.getMessageId());
        sb.append(",gId:");
        sb.append(iGiftMessage.getGiftId());
        sb.append(",rEd:");
        sb.append(iGiftMessage.getRepeatEnd());
        sb.append(",ban");
        sb.append(iGiftMessage.getBannedDisplayEffects());
        sb.append(",gNm:");
        IGift gift = iGiftMessage.getGift();
        if (gift == null || (describe = gift.getName()) == null) {
            ICommonMessageData commonData = iGiftMessage.getCommonData();
            if (commonData != null) {
                describe = commonData.getDescribe();
            } else {
                describe = null;
            }
        }
        sb.append(describe);
        return StringBuilderCache.release(sb);
    }
}
