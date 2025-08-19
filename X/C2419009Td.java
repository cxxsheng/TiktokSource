package X;

import com.bytedance.android.live.room.api.messagewindow.model.CommonCardResponse;
import java.util.Map;
import java.util.Set;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.collections.SetsKt__SetsKt;

/* renamed from: X.09Td, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes51.dex */
public final class C2419009Td extends AbstractC21246917ya {
    public static final C2418809Tb LJ = new AbstractC21247017yb(0) { // from class: X.09Tb
        @Override // X.AbstractC21247017yb
        public final AbstractC21246917ya LIZ() {
            return C2419009Td.LJFF;
        }
    };
    public static final C2419009Td LJFF = new C2419009Td();
    public final Set<Class<?>> LIZJ = SetsKt__SetsKt.setOf((Object[]) new Class[]{C2423409Uv.class, CommonCardResponse.class, CommonCardResponse.Data.class});
    public final Set<String> LIZLLL = SetsKt__SetsKt.setOf((Object[]) new String[]{"webcast.api.room.CommonCardRequest", "webcast.api.room.CommonCardResponse", "webcast.api.room.CommonCardResponseData"});

    @Override // X.AbstractC21246917ya
    public final Set<String> LIZIZ() {
        return this.LIZLLL;
    }

    @Override // X.AbstractC21246917ya
    public final Set<Class<?>> LIZJ() {
        return this.LIZJ;
    }

    @Override // X.AbstractC21246917ya
    public final Map<Class<?>, InterfaceC21248117ym<?>> LIZ() {
        return MapsKt__MapsKt.hashMapOf(TuplesKt.to(C2423409Uv.class, C2423409Uv.f), TuplesKt.to(CommonCardResponse.class, CommonCardResponse.c), TuplesKt.to(CommonCardResponse.Data.class, CommonCardResponse.Data.e));
    }
}
