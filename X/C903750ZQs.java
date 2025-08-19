package X;

import com.bytedance.android.livesdkapi.roomplayer.ILivePlayerClient;
import com.bytedance.android.livesdkapi.roomplayer.PlayerClientType;
import com.bytedance.android.livesdkapi.view.IRenderView;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0ZQs, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class C903750ZQs {
    public static final /* synthetic */ int LJIILJJIL = 0;
    public C0ZP4 LIZ;
    public String LIZIZ;
    public PlayerClientType LIZJ;
    public boolean LIZLLL;
    public ILivePlayerClient LJ;
    public boolean LJFF;
    public boolean LJI;
    public IRenderView.RenderViewType LJII;
    public final int LJIIIIZZ;
    public final boolean LJIIIZ;
    public long LJIIJ;
    public boolean LJIIJJI;
    public boolean LJIIL;
    public boolean LJIILIIL;

    public C903750ZQs(C0ZP4 scene, String identifier, PlayerClientType type, boolean z, boolean z2, boolean z3, IRenderView.RenderViewType renderViewType, boolean z4, int i) {
        int i2;
        identifier = (i & 2) != 0 ? "" : identifier;
        type = (i & 4) != 0 ? PlayerClientType.NORMAL : type;
        z = (i & 8) != 0 ? false : z;
        z2 = (i & 32) != 0 ? false : z2;
        z3 = (i & 64) != 0 ? false : z3;
        renderViewType = (i & 128) != 0 ? IRenderView.RenderViewType.TEXTURE_VIEW : renderViewType;
        if ((i & 512) != 0) {
            i2 = 17;
        } else {
            i2 = 0;
        }
        z4 = (i & 1024) != 0 ? true : z4;
        Intrinsics.checkNotNullParameter(scene, "scene");
        Intrinsics.checkNotNullParameter(identifier, "identifier");
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(renderViewType, "renderViewType");
        this.LIZ = scene;
        this.LIZIZ = identifier;
        this.LIZJ = type;
        this.LIZLLL = z;
        this.LJ = null;
        this.LJFF = z2;
        this.LJI = z3;
        this.LJII = renderViewType;
        this.LJIIIIZZ = i2;
        this.LJIIIZ = z4;
        this.LJIIJ = -1L;
        if (identifier.length() == 0 || Intrinsics.areEqual(this.LIZIZ, "0")) {
            this.LIZIZ = String.valueOf(hashCode());
        }
    }
}
