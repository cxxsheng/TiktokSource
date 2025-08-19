package X;

import android.content.Context;
import com.ss.android.ugc.aweme.emoji.base.BaseEmoji;
import com.ss.android.ugc.aweme.emoji.lastedemoji.SmallEmojiServiceImpl;
import com.ss.android.ugc.aweme.emoji.smallemoji.utils.EmojiResHelper;
import java.util.List;

/* renamed from: X.0vHV, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public final class C1740380vHV {
    public static final List<String> LIZIZ;
    public final Context LIZ;

    static {
        SmallEmojiServiceImpl.INSTANCE.getClass();
        LIZIZ = (List) SmallEmojiServiceImpl.LIZLLL.getValue();
    }

    public C1740380vHV(Context context) {
        this.LIZ = context;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final List LIZ(int i, List list) {
        if (list == null || list.size() < i) {
            list = LIZIZ;
        }
        List<BaseEmoji> listLoadBaseEmojiAndEnsureSize = EmojiResHelper.getInstance(this.LIZ).loadBaseEmojiAndEnsureSize(list, i);
        if (listLoadBaseEmojiAndEnsureSize.size() > i) {
            return listLoadBaseEmojiAndEnsureSize.subList(0, i);
        }
        return listLoadBaseEmojiAndEnsureSize;
    }
}
