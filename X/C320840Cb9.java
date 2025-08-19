package X;

import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.0Cb9, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public final class C320840Cb9 {
    public final String LIZ;
    public final Function1<JSONObject, Unit> LIZIZ;

    /* JADX WARN: Multi-variable type inference failed */
    public C320840Cb9(String eventName, Function1<? super JSONObject, Unit> function1) {
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        this.LIZ = eventName;
        this.LIZIZ = function1;
    }
}
