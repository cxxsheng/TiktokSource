package X;

import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.15aj, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes38.dex */
public final class C20589415aj {
    public final C20589215ah LIZ;
    public final C20588815ad LIZIZ;
    public final String LIZJ;
    public final String LIZLLL;
    public final Object LJ;
    public final Function2<Boolean, String, Unit> LJFF;

    /* JADX WARN: Multi-variable type inference failed */
    public C20589415aj(C20589215ah c20589215ah, C20588815ad c20588815ad, String str, String str2, Object obj, Function2<? super Boolean, ? super String, Unit> onFinished) {
        Intrinsics.checkNotNullParameter(onFinished, "onFinished");
        this.LIZ = c20589215ah;
        this.LIZIZ = c20588815ad;
        this.LIZJ = str;
        this.LIZLLL = str2;
        this.LJ = obj;
        this.LJFF = onFinished;
    }
}
