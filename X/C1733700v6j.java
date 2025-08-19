package X;

import com.ss.android.ugc.aweme.emoji.model.Emoji;
import com.ss.android.ugc.aweme.emoji.service.EmojiServiceProxy;
import java.util.concurrent.CopyOnWriteArrayList;

/* renamed from: X.0v6j, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public final class C1733700v6j {
    public static final CopyOnWriteArrayList<Emoji> LIZ = new CopyOnWriteArrayList<>();

    public static Emoji LIZ(String str) {
        if (EmojiServiceProxy.get().getSmartAdapter().getRealDrawable(C1740710vI2.LIZJ(), str) != null) {
            Emoji emoji = new Emoji();
            emoji.setDisplayName(str);
            return emoji;
        }
        return null;
    }
}
