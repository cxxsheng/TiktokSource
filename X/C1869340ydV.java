package X;

import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0ydV, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes32.dex */
public final class C1869340ydV implements InterfaceC1869210ydI {
    public static final C1869340ydV a = new C1869340ydV();

    @Override // X.InterfaceC1869210ydI
    public final void LIZ(String tag, String msg, C1869230ydK tempoLogContext) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        Intrinsics.checkNotNullParameter(msg, "msg");
        Intrinsics.checkNotNullParameter(tempoLogContext, "tempoLogContext");
    }

    @Override // X.InterfaceC1869210ydI
    public final void LIZJ(String tag, String msg, JSONObject params, C1869230ydK tempoLogContext) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        Intrinsics.checkNotNullParameter(msg, "msg");
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(tempoLogContext, "tempoLogContext");
    }

    @Override // X.InterfaceC1869210ydI
    public final void LIZLLL(String tag, String msg, JSONObject params, C1869230ydK tempoLogContext) throws JSONException {
        Intrinsics.checkNotNullParameter(tag, "tag");
        Intrinsics.checkNotNullParameter(msg, "msg");
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(tempoLogContext, "tempoLogContext");
        C1870220yev.LJ();
        C1869350ydW c1869350ydW = C1869350ydW.LIZ;
        params.put("msg", msg);
        c1869350ydW.LIZIZ("tempo2_error_event", params);
    }

    @Override // X.InterfaceC1869210ydI
    public final void LJ(String tag, String msg, JSONObject params, C1869230ydK tempoLogContext) throws JSONException {
        Intrinsics.checkNotNullParameter(tag, "tag");
        Intrinsics.checkNotNullParameter(msg, "msg");
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(tempoLogContext, "tempoLogContext");
        C1870220yev.LJ();
        C1869350ydW c1869350ydW = C1869350ydW.LIZ;
        params.put("msg", msg);
        c1869350ydW.LIZIZ("tempo2_warn_event", params);
    }
}
