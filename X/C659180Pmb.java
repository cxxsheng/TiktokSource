package X;

import com.bytedance.android.live.liveinteract.videotalk.emoji.widget.DynamicEmojiCoreInfo;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Pmb, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C659180Pmb extends AbstractC659210Pme {
    public final DynamicEmojiCoreInfo LIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C659180Pmb) && Intrinsics.areEqual(this.LIZ, ((C659180Pmb) obj).LIZ);
    }

    public final int hashCode() {
        DynamicEmojiCoreInfo dynamicEmojiCoreInfo = this.LIZ;
        if (dynamicEmojiCoreInfo == null) {
            return 0;
        }
        return dynamicEmojiCoreInfo.hashCode();
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("EmojiOnStartEvent(coreInfo=");
        sb.append(this.LIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C659180Pmb(DynamicEmojiCoreInfo dynamicEmojiCoreInfo) {
        this.LIZ = dynamicEmojiCoreInfo;
    }
}
