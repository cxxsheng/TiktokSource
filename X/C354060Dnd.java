package X;

import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Dnd, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public final class C354060Dnd {
    public static final void LIZ(InterfaceC354070Dne abilities, String selfEventName, String message, C0E62 eventInput) {
        Intrinsics.checkNotNullParameter(abilities, "abilities");
        Intrinsics.checkNotNullParameter(selfEventName, "selfEventName");
        Intrinsics.checkNotNullParameter(message, "message");
        Intrinsics.checkNotNullParameter(eventInput, "eventInput");
        abilities.LIZ().tracker("yata_business_sdk_error", MapsKt__MapsKt.mapOf(TuplesKt.to("type", "self_event_error"), TuplesKt.to("message", message), TuplesKt.to("event_name", selfEventName)));
    }
}
