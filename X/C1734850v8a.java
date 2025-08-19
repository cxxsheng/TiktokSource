package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.emoji.model.Emoji;
import com.ss.android.ugc.aweme.emoji.service.EmojiServiceProxy;

/* renamed from: X.0v8a, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public final class C1734850v8a {
    public static String LIZLLL() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append(C1737230vCQ.LIZLLL(0L, "STICKER", "0"));
        sb.append("/animate/");
        return StringBuilderCache.release(sb);
    }

    public static String LJ() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append(C1737230vCQ.LIZLLL(0L, "STICKER", "0"));
        sb.append("/static/");
        return StringBuilderCache.release(sb);
    }

    public static String LIZ(Emoji emoji) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append(emoji.getId());
        sb.append(".");
        sb.append(emoji.getAnimateType());
        return StringBuilderCache.release(sb);
    }

    public static String LJFF(Emoji emoji) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append(emoji.getId());
        sb.append(".");
        sb.append(emoji.getStaticType());
        return StringBuilderCache.release(sb);
    }

    public static String LIZIZ(Emoji emoji) {
        if (emoji.isInteractiveEmoji()) {
            String displayName = emoji.getDisplayName();
            emoji.getResourcesId();
            emoji.getVersion();
            emoji.getId();
            String staticType = emoji.getStaticType();
            EmojiServiceProxy.get().LJJIL();
            return C1737240vCR.LIZ.LJII(displayName, staticType);
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append(C1737230vCQ.LIZLLL(emoji.getResourcesId(), "STICKER", emoji.getVersion()));
        sb.append("/static/");
        sb.append(emoji.getId());
        sb.append(".");
        sb.append(emoji.getStaticType());
        return StringBuilderCache.release(sb);
    }

    public static String LIZJ(long j, long j2, String str, String str2) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append(C1737230vCQ.LIZLLL(j, "STICKER", str));
        sb.append("/animate/");
        sb.append(j2);
        sb.append(".");
        sb.append(str2);
        return StringBuilderCache.release(sb);
    }
}
