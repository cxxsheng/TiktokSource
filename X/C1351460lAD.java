package X;

import com.bytedance.android.livesdkapi.roomplayer.ILivePlayerClient;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.LongPressDialogAnchorConfig;
import java.lang.ref.WeakReference;
import java.util.Map;

/* renamed from: X.0lAD, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes24.dex */
public final class C1351460lAD {
    public final boolean LIZ;
    public final int LIZIZ;
    public final float LIZJ;
    public final float LIZLLL;
    public final int LJ;
    public final int LJFF;
    public final boolean LJI;
    public boolean LJII;
    public long LJIIIIZZ;
    public String LJIIIZ;
    public String LJIIJ;
    public Aweme LJIIJJI;
    public LongPressDialogAnchorConfig LJIIL;
    public String LJIILIIL;
    public boolean LJIILJJIL;
    public WeakReference<ILivePlayerClient> LJIILL;
    public Map<String, String> LJIILLIIL;

    public C1351460lAD(boolean z, int i, int i2) {
        this(i, 0.0f, i2, 0.0f, 0, z);
    }

    public C1351460lAD(boolean z, int i, int i2, int i3) {
        this(i, 0.0f, i3, 0.0f, i2, z);
    }

    public C1351460lAD(int i, float f, int i2, float f2, int i3, boolean z) {
        this.LJI = true;
        this.LJIIJ = "";
        this.LJIILJJIL = true;
        this.LIZ = z;
        this.LIZIZ = i;
        this.LIZJ = f;
        this.LIZLLL = f2;
        this.LJ = i2;
        this.LJFF = i3;
    }
}
