package X;

import android.view.View;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.flowfeed.utils.ScrollStateObserver;
import com.ss.android.ugc.aweme.flowfeed.utils.a0;
import com.ss.android.ugc.aweme.o.oplayer.config.RenderType;
import com.ss.android.ugc.aweme.search.mob.ItemMobParam;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Y4M, reason: invalid class name */
/* loaded from: classes15.dex */
public final class C0Y4M {
    public C0Y11 LIZ;
    public C0Y4O LIZIZ;
    public a0 LIZJ;
    public ScrollStateObserver LIZLLL;
    public C0Y4R LJ;
    public C09DR LJFF;
    public int LJI;
    public Aweme LJII;
    public boolean LJIIIIZZ;
    public int LJIIIZ;
    public ItemMobParam LJIIJ;
    public RenderType LJIIJJI;
    public Function2<? super String, ? super Map<String, ? extends Object>, Unit> LJIIL;
    public boolean LJIILIIL;
    public boolean LJIILJJIL;
    public boolean LJIILL;
    public final InterfaceC873680Y9b LJIILLIIL;
    public C870990XzS LJIIZILJ;
    public Function0<Unit> LJIJ;
    public InterfaceC872300Y3t LJIJI;
    public View LJIJJ;
    public C0Y4L LJIJJLI;

    public C0Y4M() {
        this(null);
    }

    public C0Y4M(Object obj) {
        RenderType fitType = RenderType.FIT_CROP;
        Intrinsics.checkNotNullParameter(fitType, "fitType");
        this.LIZ = null;
        this.LIZIZ = null;
        this.LIZJ = null;
        this.LIZLLL = null;
        this.LJ = null;
        this.LJFF = null;
        this.LJI = 0;
        this.LJII = null;
        this.LJIIIIZZ = false;
        this.LJIIIZ = 0;
        this.LJIIJ = null;
        this.LJIIJJI = fitType;
        this.LJIIL = null;
        this.LJIILIIL = false;
        this.LJIILJJIL = true;
        this.LJIILL = true;
        this.LJIILLIIL = null;
        this.LJIIZILJ = null;
        this.LJIJ = null;
    }
}
