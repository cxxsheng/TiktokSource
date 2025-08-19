package X;

import com.bytedance.android.live.recharge.IWalletInfo;
import java.util.Map;
import java.util.Set;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.collections.SetsKt__SetsKt;

/* renamed from: X.09Sx, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes51.dex */
public final class C2418409Sx extends AbstractC21246917ya {
    public static final C2418309Sw LJ;
    public static final C2418409Sx LJFF = new C2418409Sx();
    public final Set<Class<?>> LIZJ = SetsKt__SetsKt.setOf((Object[]) new Class[]{IWalletInfo.class});
    public final Set<String> LIZLLL = SetsKt__SetsKt.setOf((Object[]) new String[]{"webcast.api.wallet.InfoResult.InfoData"});

    @Override // X.AbstractC21246917ya
    public final Set<String> LIZIZ() {
        return this.LIZLLL;
    }

    @Override // X.AbstractC21246917ya
    public final Set<Class<?>> LIZJ() {
        return this.LIZJ;
    }

    /* JADX WARN: Type inference failed for: r1v0, types: [X.09Sw] */
    static {
        final int i = 0;
        LJ = new AbstractC21247017yb(i) { // from class: X.09Sw
            @Override // X.AbstractC21247017yb
            public final AbstractC21246917ya LIZ() {
                return C2418409Sx.LJFF;
            }
        };
    }

    @Override // X.AbstractC21246917ya
    public final Map<Class<?>, InterfaceC21248117ym<?>> LIZ() {
        IWalletInfo.Companion.getClass();
        return MapsKt__MapsKt.hashMapOf(TuplesKt.to(IWalletInfo.class, C09WS.LIZLLL));
    }
}
