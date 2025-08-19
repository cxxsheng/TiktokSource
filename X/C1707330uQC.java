package X;

import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.emoji.model.Emoji;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0uQC, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public final class C1707330uQC extends AbstractC1707310uQA {
    public final Emoji LIZJ;
    public final UrlModel LIZLLL;

    public final boolean equals(Object obj) {
        if (!(obj instanceof C1707330uQC)) {
            return false;
        }
        C1707330uQC c1707330uQC = (C1707330uQC) obj;
        if (!Intrinsics.areEqual(c1707330uQC.LIZ, this.LIZ) || !Intrinsics.areEqual(this.LIZJ, c1707330uQC.LIZJ) || !Intrinsics.areEqual(this.LIZ, c1707330uQC.LIZ)) {
            return false;
        }
        return true;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1707330uQC(Emoji emoji, int i, String text, UrlModel urlModel) {
        super(text, i);
        Intrinsics.checkNotNullParameter(emoji, "emoji");
        Intrinsics.checkNotNullParameter(text, "text");
        Intrinsics.checkNotNullParameter(urlModel, "urlModel");
        this.LIZJ = emoji;
        this.LIZLLL = urlModel;
    }
}
