package X;

import com.ss.android.ugc.aweme.emoji.base.BaseEmoji;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0uQB, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public final class C1707320uQB extends AbstractC1707310uQA {
    public final BaseEmoji LIZJ;

    public final boolean equals(Object obj) {
        if (!(obj instanceof C1707320uQB)) {
            return false;
        }
        C1707320uQB c1707320uQB = (C1707320uQB) obj;
        if (!Intrinsics.areEqual(c1707320uQB.LIZ, this.LIZ) || !Intrinsics.areEqual(this.LIZJ, c1707320uQB.LIZJ) || !Intrinsics.areEqual(this.LIZ, c1707320uQB.LIZ)) {
            return false;
        }
        return true;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1707320uQB(int i, BaseEmoji baseEmoji, String text) {
        super(text, i);
        Intrinsics.checkNotNullParameter(baseEmoji, "baseEmoji");
        Intrinsics.checkNotNullParameter(text, "text");
        this.LIZJ = baseEmoji;
    }
}
