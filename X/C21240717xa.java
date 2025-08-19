package X;

import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.17xa, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public final class C21240717xa {
    public static final /* synthetic */ int LIZJ = 0;
    public final Map<String, String> LIZ = new LinkedHashMap();
    public String LIZIZ = "";

    public final void LIZ(String eventName, Function0<? extends Map<String, String>> paramsBuilder) {
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        Intrinsics.checkNotNullParameter(paramsBuilder, "paramsBuilder");
        C17O0.LIZ(eventName, MapsKt__MapsKt.plus(paramsBuilder.invoke(), this.LIZ));
    }
}
