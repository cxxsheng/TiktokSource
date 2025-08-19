package X;

import android.os.Bundle;
import android.util.TypedValue;
import android.view.View;
import com.GlobalProxyLancet;
import java.util.List;
import java.util.Map;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;

/* renamed from: X.0tnM, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes28.dex */
public final class C1683250tnM {
    public final String LIZ;
    public final C0Y56 LIZIZ;
    public InterfaceC1685040tqF LIZJ;
    public InterfaceC1685070tqI LIZLLL;
    public InterfaceC1689750txq LJ;
    public final boolean LJFF;
    public boolean LJI;
    public boolean LJII;
    public View.OnClickListener LJIIIIZZ;
    public View.OnClickListener LJIIIZ;
    public List<Float> LJIIJ;
    public C1683440tnf LJIIJJI;
    public final boolean LJIIL;
    public final int LJIILIIL;
    public Integer LJIILJJIL;
    public Integer LJIILL;
    public final long LJIILLIIL;
    public Function0<Unit> LJIIZILJ;
    public Function1<? super Bundle, Unit> LJIJ;
    public Function1<? super Integer, Unit> LJIJI;
    public boolean LJIJJ;
    public boolean LJIJJLI;
    public final long LJIL;
    public boolean LJJ;
    public final String LJJI;
    public String LJJIFFI;
    public Map<String, String> LJJII;
    public boolean LJJIII;

    public C1683250tnM(C0Y56 model) {
        Intrinsics.checkNotNullParameter(model, "model");
        this.LIZ = "landscape";
        this.LIZIZ = model;
        this.LJFF = true;
        this.LJI = true;
        this.LJII = true;
        this.LJIIJ = CollectionsKt__CollectionsKt.listOf((Object[]) new Float[]{Float.valueOf(1.0f), Float.valueOf(1.1f), Float.valueOf(Float.MAX_VALUE)});
        this.LJIIJJI = new C1683440tnf(540, 360);
        this.LJIIL = true;
        this.LJIILIIL = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 15.0f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
        this.LJIILLIIL = 300L;
        this.LJIL = 1000L;
        this.LJJI = "switch_to_background";
        this.LJJIFFI = "";
        this.LJJII = MapsKt__MapsKt.emptyMap();
    }
}
