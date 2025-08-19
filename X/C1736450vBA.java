package X;

import android.text.TextUtils;
import com.bytedance.im.core.model.Message;
import com.ss.android.ugc.aweme.emoji.service.EmojiServiceProxy;
import com.ss.android.ugc.aweme.im.sdk.abtest.ABImDiskOptimize;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import com.ss.android.ugc.aweme.im.utils.specialemoji.check.SpecialEmojiType;
import java.util.List;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0vBA, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public final class C1736450vBA implements InterfaceC1736540vBJ<Message> {
    public String LIZ;
    public String LIZIZ;

    @Override // X.InterfaceC1736540vBJ
    public final boolean LIZ(SpecialEmojiType specialEmojiType, List mutableList) {
        Message message;
        Intrinsics.checkNotNullParameter(mutableList, "mutableList");
        Intrinsics.checkNotNullParameter(specialEmojiType, "specialEmojiType");
        if (C1736590vBO.h && ((message = (Message) CollectionsKt___CollectionsKt.firstOrNull(mutableList)) == null || !message.isSelf())) {
            if (specialEmojiType == SpecialEmojiType.CONTINUOUS) {
                IMLog.i("SpecialResManager", "is CONTINUOUS emoji checking,continue");
            } else {
                if (specialEmojiType != SpecialEmojiType.ENFORCE) {
                    return false;
                }
                IMLog.i("SpecialResManager", "is ENFORCE emoji checking,continue");
            }
        }
        if (specialEmojiType == SpecialEmojiType.ENFORCE) {
            specialEmojiType = SpecialEmojiType.SINGLE;
        }
        this.LIZIZ = C1736440vB9.LIZ(specialEmojiType, mutableList);
        EmojiServiceProxy.get().LJJIL();
        this.LIZ = C1737240vCR.LIZ.LJIIIIZZ(this.LIZIZ, ABImDiskOptimize.LIZIZ, true);
        if (!TextUtils.isEmpty(this.LIZIZ) && !TextUtils.isEmpty(this.LIZ)) {
            return true;
        }
        return false;
    }
}
