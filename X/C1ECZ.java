package X;

import android.net.Uri;
import com.bytedance.android.blender.base.core.container.ContainerType;
import com.bytedance.android.blender.base.core.render.LoadPattern;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringNumberConversionsKt;

/* renamed from: X.1ECZ, reason: invalid class name */
/* loaded from: classes46.dex */
public final class C1ECZ {
    public final C2282551EFu LIZ;
    public String LIZIZ;
    public String LIZJ;
    public String LIZLLL;
    public String LJ;
    public String LJFF;
    public String LJI;
    public boolean LJII;
    public int LJIIIIZZ;
    public int LJIIIZ;
    public float LJIIJ;
    public boolean LJIIJJI;
    public int LJIIL;
    public int LJIILIIL;
    public int LJIILJJIL;
    public int LJIILL;
    public int LJIILLIIL;
    public boolean LJIIZILJ;
    public boolean LJIJ;
    public boolean LJIJI;
    public final Map<String, Object> LJIJJ;

    public C1ECZ(C2282551EFu blenderParams) {
        Intrinsics.checkNotNullParameter(blenderParams, "blenderParams");
        this.LIZ = blenderParams;
        this.LIZIZ = "";
        this.LIZJ = LoadPattern.LOAD_AFTER_ALL_PREFETCH_END.getValue();
        this.LIZLLL = "";
        this.LJ = "";
        this.LJFF = ContainerType.FULLSCREEN.getValue();
        this.LJI = "";
        this.LJII = true;
        this.LJIIIIZZ = 73;
        this.LJIIIZ = 80;
        this.LJIIJ = 0.6f;
        this.LJIIJJI = true;
        this.LJIIL = 8;
        this.LJIILIIL = 8;
        this.LJIILJJIL = 8;
        this.LJIILL = 8;
        this.LJIILLIIL = 8;
        this.LJIIZILJ = true;
        this.LJIJ = true;
        this.LJIJI = true;
        this.LJIJJ = new LinkedHashMap();
    }

    public static int LIZ(Uri uri, int i, String str) {
        Integer intOrNull;
        String queryParameter = uri.getQueryParameter(str);
        if (queryParameter != null && (intOrNull = StringsKt__StringNumberConversionsKt.toIntOrNull(queryParameter)) != null) {
            return intOrNull.intValue();
        }
        return i;
    }
}
