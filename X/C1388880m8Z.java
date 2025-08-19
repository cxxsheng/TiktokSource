package X;

import java.lang.ref.WeakReference;
import java.util.Map;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0m8Z, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes24.dex */
public final class C1388880m8Z {
    public static final void LJIIIIZZ(C706280RgN c706280RgN, String name, Map<String, ? extends Object> map) {
        C0CXT c0cxt;
        Intrinsics.checkNotNullParameter(c706280RgN, "<this>");
        Intrinsics.checkNotNullParameter(name, "name");
        c706280RgN.getClass();
        WeakReference<C0CXT> weakReference = c706280RgN.LIZ;
        if (weakReference != null && (c0cxt = weakReference.get()) != null) {
            c0cxt.sendEvent(name, map);
        }
    }

    public static final void LJII(C706280RgN c706280RgN, int i, float f) {
        Intrinsics.checkNotNullParameter(c706280RgN, "<this>");
        LJIIIIZZ(c706280RgN, "updatePublishProgressEvent", MapsKt__MapsKt.mapOf(TuplesKt.to("type", Integer.valueOf(i)), TuplesKt.to("progress", Float.valueOf(f))));
    }

    public static final void LIZJ(C706280RgN c706280RgN, int i, int i2, int i3, String message) {
        Intrinsics.checkNotNullParameter(c706280RgN, "<this>");
        Intrinsics.checkNotNullParameter(message, "message");
        LJIIIIZZ(c706280RgN, "studioDownloadSourceProgress", MapsKt__MapsKt.mapOf(TuplesKt.to("progress", Integer.valueOf(i)), TuplesKt.to("result", Integer.valueOf(i2)), TuplesKt.to("code", Integer.valueOf(i3)), TuplesKt.to("message", message)));
    }

    public static final void LJ(C706280RgN c706280RgN, int i, float f, Integer num, String str) {
        Intrinsics.checkNotNullParameter(c706280RgN, "<this>");
        Map mapMutableMapOf = MapsKt__MapsKt.mutableMapOf(TuplesKt.to("type", Integer.valueOf(i)), TuplesKt.to("recordTime", Float.valueOf(f)));
        if (str != null) {
            mapMutableMapOf.put("videoID", str);
        }
        if (num != null) {
            mapMutableMapOf.put("stopType", Integer.valueOf(num.intValue()));
        }
        LJIIIIZZ(c706280RgN, "recordStateEvent", mapMutableMapOf);
    }

    public static final void LIZ(C706280RgN c706280RgN, String callId, int i, int i2, String message, float f) {
        Intrinsics.checkNotNullParameter(c706280RgN, "<this>");
        Intrinsics.checkNotNullParameter(callId, "callId");
        Intrinsics.checkNotNullParameter(message, "message");
        LJIIIIZZ(c706280RgN, "downloadImageEvent", MapsKt__MapsKt.mapOf(TuplesKt.to("callID", callId), TuplesKt.to("type", Integer.valueOf(i)), TuplesKt.to("code", Integer.valueOf(i2)), TuplesKt.to("message", message), TuplesKt.to("progress", Float.valueOf(f))));
    }

    public static final void LIZIZ(C706280RgN c706280RgN, String callId, int i, int i2, String message, float f) {
        Intrinsics.checkNotNullParameter(c706280RgN, "<this>");
        Intrinsics.checkNotNullParameter(callId, "callId");
        Intrinsics.checkNotNullParameter(message, "message");
        LJIIIIZZ(c706280RgN, "downloadTemplateEvent", MapsKt__MapsKt.mapOf(TuplesKt.to("callID", callId), TuplesKt.to("type", Integer.valueOf(i)), TuplesKt.to("code", Integer.valueOf(i2)), TuplesKt.to("message", message), TuplesKt.to("progress", Float.valueOf(f))));
    }

    public static final void LIZLLL(C706280RgN c706280RgN, String callID, int i, int i2, int i3, String message) {
        Intrinsics.checkNotNullParameter(c706280RgN, "<this>");
        Intrinsics.checkNotNullParameter(callID, "callID");
        Intrinsics.checkNotNullParameter(message, "message");
        LJIIIIZZ(c706280RgN, "fetchEffectEvent", MapsKt__MapsKt.mapOf(TuplesKt.to("callID", callID), TuplesKt.to("type", Integer.valueOf(i)), TuplesKt.to("code", Integer.valueOf(i2)), TuplesKt.to("progress", Integer.valueOf(i3)), TuplesKt.to("message", message)));
    }

    public static final void LJFF(C706280RgN c706280RgN, String callId, int i, int i2, String message, float f, String str, String str2) {
        Intrinsics.checkNotNullParameter(c706280RgN, "<this>");
        Intrinsics.checkNotNullParameter(callId, "callId");
        Intrinsics.checkNotNullParameter(message, "message");
        Map mapMutableMapOf = MapsKt__MapsKt.mutableMapOf(TuplesKt.to("callID", callId), TuplesKt.to("type", Integer.valueOf(i)), TuplesKt.to("code", Integer.valueOf(i2)), TuplesKt.to("message", message), TuplesKt.to("progress", Float.valueOf(f)));
        if (str != null) {
            mapMutableMapOf.put("videoID", str);
        }
        if (str2 != null) {
            mapMutableMapOf.put("taskID", str2);
        }
        LJIIIIZZ(c706280RgN, "synthesizeTemplateVideoEvent", mapMutableMapOf);
    }
}
