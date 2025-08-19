package X;

import android.content.Context;
import com.ss.android.ugc.aweme.emoji.elfemoji.ElfEmojiDataManager;
import com.ss.android.ugc.aweme.emoji.elfemoji.ElfEmojiResponse;
import com.ss.android.ugc.aweme.emoji.emojichoose.EmojiChooseParams;
import com.ss.android.ugc.aweme.emoji.emojichoose.model.Resources;
import com.ss.android.ugc.aweme.emoji.model.Emoji;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0vIC, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public final class C1740810vIC {
    public static final C1740810vIC LIZ = new C1740810vIC();

    public static boolean LIZIZ(long j) {
        Iterator<Resources> it = C1741020vIX.LIZJ.iterator();
        while (it.hasNext()) {
            Resources next = it.next();
            if (next.getId() == j) {
                if (next != null) {
                    return true;
                }
                return false;
            }
        }
        return false;
    }

    public final void LIZLLL(Context context, EmojiChooseParams emojiChooseParams) {
        Intrinsics.checkNotNullParameter(context, "context");
        C1742330vKe.LIZ(context, emojiChooseParams);
    }

    public final Emoji LIZ(long j, String emojiName) {
        ElfEmojiResponse elfEmojiResponse;
        Integer numLJJLIIIJLJLI;
        List<Emoji> emojiList;
        Intrinsics.checkNotNullParameter(emojiName, "emojiName");
        LinkedHashMap<Long, ElfEmojiResponse> linkedHashMap = ElfEmojiDataManager.LIZ;
        Object obj = null;
        if (!linkedHashMap.containsKey(Long.valueOf(j)) || (elfEmojiResponse = linkedHashMap.get(Long.valueOf(j))) == null || (numLJJLIIIJLJLI = elfEmojiResponse.LJJLIIIJLJLI()) == null || numLJJLIIIJLJLI.intValue() != 0 || (emojiList = elfEmojiResponse.getEmojiList()) == null) {
            return null;
        }
        Iterator<T> it = emojiList.iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            Object next = it.next();
            if (Intrinsics.areEqual(((Emoji) next).getDisplayName(), emojiName)) {
                obj = next;
                break;
            }
        }
        return (Emoji) obj;
    }

    public final void LIZJ(Context context, String str, long j, String str2) {
        Intrinsics.checkNotNullParameter(context, "context");
        C1742300vKb.LIZ(0, j, context, str, str2, false);
    }

    public final void LJ(long j, long j2, long j3, List<? extends Emoji> emojiList) {
        Intrinsics.checkNotNullParameter(emojiList, "emojiList");
        ElfEmojiDataManager.LIZIZ.put(Long.valueOf(j), Long.valueOf(j3));
        ElfEmojiResponse elfEmojiResponse = new ElfEmojiResponse();
        elfEmojiResponse.LJJLIIJ(Long.valueOf(j2));
        elfEmojiResponse.LJJLJLI(Long.valueOf(j3));
        elfEmojiResponse.setEmojiList(emojiList);
        elfEmojiResponse.LJJLJ(23);
        ElfEmojiDataManager.LIZ.put(Long.valueOf(j), elfEmojiResponse);
        EventBusWrapper.post(new C1741860vJt(-1L, 4));
        EventBusWrapper.post(new C1740720vI3(j));
    }
}
