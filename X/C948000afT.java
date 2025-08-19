package X;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0afT, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class C948000afT {
    public final Function0<String> LIZ;
    public final Function0<Integer> LIZIZ;
    public final Function0<Integer> LIZJ;

    public C948000afT(Function0<String> imageSrc, Function0<Integer> width, Function0<Integer> height) {
        Intrinsics.checkNotNullParameter(imageSrc, "imageSrc");
        Intrinsics.checkNotNullParameter(width, "width");
        Intrinsics.checkNotNullParameter(height, "height");
        this.LIZ = imageSrc;
        this.LIZIZ = width;
        this.LIZJ = height;
    }
}
