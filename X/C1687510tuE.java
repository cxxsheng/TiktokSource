package X;

import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.o.oplayer.config.RenderType;
import java.util.HashMap;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0tuE, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes28.dex */
public final class C1687510tuE {
    public C09DR LIZ;
    public Aweme LIZIZ;
    public int LIZJ;
    public RenderType LIZLLL;
    public boolean LJ;
    public boolean LJFF;
    public C1687530tuG LJI;
    public Function2<? super String, ? super Map<String, ? extends Object>, Unit> LJII;
    public HashMap<String, String> LJIIIIZZ;

    public C1687510tuE() {
        this(null);
    }

    public C1687510tuE(Object obj) {
        RenderType fitType = RenderType.FIT_CROP;
        Intrinsics.checkNotNullParameter(fitType, "fitType");
        this.LIZ = null;
        this.LIZIZ = null;
        this.LIZJ = 0;
        this.LIZLLL = fitType;
        this.LJ = false;
        this.LJFF = true;
        this.LJI = null;
        this.LJII = null;
        this.LJIIIIZZ = null;
    }
}
