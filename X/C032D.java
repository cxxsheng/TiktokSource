package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import io.reactivex.subjects.BehaviorSubject;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.032D, reason: invalid class name */
/* loaded from: classes12.dex */
public final class C032D {
    public final int LIZ = R.drawable.__res_0x7f0872f7;
    public final BehaviorSubject<String> LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C032D)) {
            return false;
        }
        C032D c032d = (C032D) obj;
        return this.LIZ == c032d.LIZ && Intrinsics.areEqual(this.LIZIZ, c032d.LIZIZ);
    }

    public final int hashCode() {
        int i = this.LIZ * 31;
        BehaviorSubject<String> behaviorSubject = this.LIZIZ;
        return i + (behaviorSubject == null ? 0 : behaviorSubject.hashCode());
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ReplayEmojiSelectPanelParam(smallEmojiPanelBtn=");
        sb.append(this.LIZ);
        sb.append(", switchPanelSubject=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C032D(BehaviorSubject behaviorSubject) {
        this.LIZIZ = behaviorSubject;
    }
}
