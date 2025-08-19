package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.0yee, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes32.dex */
public final class C1870050yee implements InterfaceC1869210ydI {
    public static final C1870050yee a = new C1870050yee();

    @Override // X.InterfaceC1869210ydI
    public final void LIZ(String tag, String msg, C1869230ydK tempoLogContext) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        Intrinsics.checkNotNullParameter(msg, "msg");
        Intrinsics.checkNotNullParameter(tempoLogContext, "tempoLogContext");
        C1870220yev.LIZLLL().LJIIJJI();
        C1870060yef c1870060yef = C1870060yef.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("tempo2-");
        sb.append(tag);
        c1870060yef.LIZ(StringBuilderCache.release(sb), msg);
    }

    @Override // X.InterfaceC1869210ydI
    public final void LIZJ(String tag, String msg, JSONObject params, C1869230ydK tempoLogContext) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        Intrinsics.checkNotNullParameter(msg, "msg");
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(tempoLogContext, "tempoLogContext");
        C1870220yev.LIZLLL().LJIIJJI();
        C1870060yef c1870060yef = C1870060yef.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("tempo2-");
        sb.append(tag);
        c1870060yef.LIZJ(StringBuilderCache.release(sb), msg);
    }

    @Override // X.InterfaceC1869210ydI
    public final void LIZLLL(String tag, String msg, JSONObject params, C1869230ydK tempoLogContext) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        Intrinsics.checkNotNullParameter(msg, "msg");
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(tempoLogContext, "tempoLogContext");
        C1870220yev.LIZLLL().LJIIJJI();
        C1870060yef c1870060yef = C1870060yef.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("tempo2-");
        sb.append(tag);
        c1870060yef.LIZIZ(StringBuilderCache.release(sb), msg);
    }

    @Override // X.InterfaceC1869210ydI
    public final void LJ(String tag, String msg, JSONObject params, C1869230ydK tempoLogContext) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        Intrinsics.checkNotNullParameter(msg, "msg");
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(tempoLogContext, "tempoLogContext");
        C1870220yev.LIZLLL().LJIIJJI();
        C1870060yef c1870060yef = C1870060yef.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("tempo2-");
        sb.append(tag);
        c1870060yef.LIZLLL(StringBuilderCache.release(sb), msg);
    }
}
