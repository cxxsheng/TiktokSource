package X;

import com.bytedance.memoryx.StringBuilderCache;
import io.reactivex.subjects.BehaviorSubject;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.07Q8, reason: invalid class name */
/* loaded from: classes34.dex */
public final class C07Q8 {
    public final boolean LIZ;
    public final int LIZIZ;
    public final int LIZJ;
    public final BehaviorSubject<String> LIZLLL;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C07Q8)) {
            return false;
        }
        C07Q8 c07q8 = (C07Q8) obj;
        return this.LIZ == c07q8.LIZ && this.LIZIZ == c07q8.LIZIZ && this.LIZJ == c07q8.LIZJ && Intrinsics.areEqual(this.LIZLLL, c07q8.LIZLLL);
    }

    public final int hashCode() {
        int i = (((((this.LIZ ? 1231 : 1237) * 31) + this.LIZIZ) * 31) + this.LIZJ) * 31;
        BehaviorSubject<String> behaviorSubject = this.LIZLLL;
        return i + (behaviorSubject == null ? 0 : behaviorSubject.hashCode());
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ReplayDanmakuEmojiPanelProviderParam(isVertical=");
        sb.append(this.LIZ);
        sb.append(", keyboardHeight=");
        sb.append(this.LIZIZ);
        sb.append(", emojiPanelType=");
        sb.append(this.LIZJ);
        sb.append(", emojiPanelSwitcher=");
        sb.append(this.LIZLLL);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C07Q8() {
        this(false, 0, 2, BehaviorSubject.create());
    }

    public C07Q8(boolean z, int i, int i2, BehaviorSubject<String> behaviorSubject) {
        this.LIZ = z;
        this.LIZIZ = i;
        this.LIZJ = i2;
        this.LIZLLL = behaviorSubject;
    }
}
