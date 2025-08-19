package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.im.sdk.group.model.ChatThemeBubble;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0LgX, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C553500LgX {
    public static final C553500LgX LIZJ = new C553500LgX(0);
    public final UrlModel LIZ;
    public final ChatThemeBubble LIZIZ;

    public C553500LgX() {
        this(0);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C553500LgX)) {
            return false;
        }
        C553500LgX c553500LgX = (C553500LgX) obj;
        return Intrinsics.areEqual(this.LIZ, c553500LgX.LIZ) && Intrinsics.areEqual(this.LIZIZ, c553500LgX.LIZIZ);
    }

    public final int hashCode() {
        int iHashCode = this.LIZ.hashCode() * 31;
        ChatThemeBubble chatThemeBubble = this.LIZIZ;
        return iHashCode + (chatThemeBubble == null ? 0 : chatThemeBubble.hashCode());
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ConvChatThemeUiState(urlModel=");
        sb.append(this.LIZ);
        sb.append(", chatThemeBubble=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C553500LgX(int i) {
        UrlModel urlModel = new UrlModel();
        ChatThemeBubble.Companion.getClass();
        this(urlModel, ChatThemeBubble.DEFAULT);
    }

    public C553500LgX(UrlModel urlModel, ChatThemeBubble chatThemeBubble) {
        Intrinsics.checkNotNullParameter(urlModel, "urlModel");
        this.LIZ = urlModel;
        this.LIZIZ = chatThemeBubble;
    }
}
