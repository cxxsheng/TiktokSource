package X;

import com.bytedance.creationkit.jni.NPCustomSlotInfo;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Kqi, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C534330Kqi {
    public final String LIZ;
    public final Function2<NPCustomSlotInfo, Continuation<? super String>, Object> LIZIZ;

    /* JADX WARN: Multi-variable type inference failed */
    public C534330Kqi(String search, Function2<? super NPCustomSlotInfo, ? super Continuation<? super String>, ? extends Object> replacement) {
        Intrinsics.checkNotNullParameter(search, "search");
        Intrinsics.checkNotNullParameter(replacement, "replacement");
        this.LIZ = search;
        this.LIZIZ = replacement;
    }
}
