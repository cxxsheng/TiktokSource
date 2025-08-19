package X;

import androidx.recyclerview.widget.RecyclerView;
import com.google.gson.JsonObject;
import com.ss.android.ugc.aweme.search.monitor.card.RenderType;
import java.util.HashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Z8H, reason: invalid class name */
/* loaded from: classes15.dex */
public final class C0Z8H {
    public final String LIZ;
    public final int LIZIZ;
    public final int LIZJ;
    public final RenderType LIZLLL;
    public final RecyclerView.ViewHolder LJ;
    public final int LJFF;
    public final long LJI;
    public final Map<String, String> LJII;
    public long LJIIIIZZ;
    public long LJIIIZ;
    public long LJIIJ;
    public long LJIIJJI;
    public long LJIIL;
    public long LJIILIIL;
    public boolean LJIILJJIL;
    public final int LJIILL;
    public String LJIILLIIL;
    public String LJIIZILJ;
    public JsonObject LJIJ;
    public boolean LJIJI;
    public boolean LJIJJ;
    public boolean LJIJJLI;
    public int LJIL;
    public long LJJ;

    public /* synthetic */ C0Z8H(String str, int i, int i2, RenderType renderType, int i3) {
        this(str, i, i2, renderType, null, i3, -1L, new HashMap());
    }

    public C0Z8H(String scene, int i, int i2, RenderType renderType, RecyclerView.ViewHolder viewHolder, int i3, long j, Map<String, String> extraParams) {
        Intrinsics.checkNotNullParameter(scene, "scene");
        Intrinsics.checkNotNullParameter(renderType, "renderType");
        Intrinsics.checkNotNullParameter(extraParams, "extraParams");
        this.LIZ = scene;
        this.LIZIZ = i;
        this.LIZJ = i2;
        this.LIZLLL = renderType;
        this.LJ = viewHolder;
        this.LJFF = i3;
        this.LJI = j;
        HashMap map = new HashMap();
        this.LJII = map;
        map.putAll(extraParams);
        this.LJIILL = i;
        this.LJIILLIIL = "";
        this.LJIIZILJ = "";
        this.LJIJI = true;
        this.LJJ = -1L;
    }
}
