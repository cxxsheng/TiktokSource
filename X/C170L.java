package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.util.Map;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.170L, reason: invalid class name */
/* loaded from: classes39.dex */
public final class C170L extends C170M {

    @SerializedName("rtc_push_mode")
    public Map<Integer, Integer> LJIIIIZZ = MapsKt__MapsJVMKt.mapOf(TuplesKt.to(0, 0));

    @SerializedName("liveCore_push_mode")
    public Map<Integer, Integer> LJIIIZ = MapsKt__MapsJVMKt.mapOf(TuplesKt.to(0, 0));

    @SerializedName("push_info_index")
    public int LJIIJ = -1;

    public final void LJIJI() {
        this.LJIIJ = 2;
    }

    public final Map<Integer, Integer> LJIILLIIL() {
        return this.LJIIIZ;
    }

    public final Map<Integer, Integer> LJIIZILJ() {
        return this.LJIIIIZZ;
    }

    @Override // X.C170M
    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Region(x=");
        sb.append(LJFF());
        sb.append(", y=");
        sb.append(LJI());
        sb.append(", w=");
        sb.append(LJ());
        sb.append(", h=");
        sb.append(LIZ());
        sb.append(", position=");
        sb.append(LIZIZ());
        sb.append(", zOrder=");
        sb.append(LJII());
        sb.append(", visible=");
        sb.append(LIZLLL());
        sb.append(", rtcPushMode=");
        sb.append(this.LJIIIIZZ);
        sb.append(", liveCorePushMode=");
        sb.append(this.LJIIIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final void LJIJ(Map<Integer, Integer> map) {
        Intrinsics.checkNotNullParameter(map, "<set-?>");
        this.LJIIIZ = map;
    }

    public final void LJIJJ(Map<Integer, Integer> map) {
        Intrinsics.checkNotNullParameter(map, "<set-?>");
        this.LJIIIIZZ = map;
    }
}
