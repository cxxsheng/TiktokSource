package X;

import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.15YA, reason: invalid class name */
/* loaded from: classes38.dex */
public final class C15YA extends C15YR {
    public final String LIZJ;
    public final String LIZLLL;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C15YA(String label, String textHighlight, String textNotHighlight) {
        super(label);
        Intrinsics.checkNotNullParameter(label, "label");
        Intrinsics.checkNotNullParameter(textHighlight, "textHighlight");
        Intrinsics.checkNotNullParameter(textNotHighlight, "textNotHighlight");
        this.LIZJ = textHighlight;
        this.LIZLLL = textNotHighlight;
    }
}
